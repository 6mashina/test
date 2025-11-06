document.addEventListener('DOMContentLoaded', function () {
    const table = document.getElementById('table');
    const labelId = document.getElementById('labelId');
    const updId = document.getElementById('updId');
    const rows = table.getElementsByTagName('tr');
    let row_chs = 0;
    for (let i = 1; i < rows.length; i++) {
        rows[i].addEventListener('click', function () {
            rows[row_chs].classList.remove('insert');
            row_chs = i;
            this.classList.add('insert');

            labelId.value = rows[row_chs].getElementsByTagName('td')[0].textContent;
            updId.value = labelId.value;
            console.log(updId.value);



        });
    }

    document.getElementById('BtnSave').addEventListener('click', function () {
        document.getElementById('mdSave').style.display = 'block';
    });


    document.getElementById('BtnUpd').addEventListener('click', function () {
        document.getElementById('mdUpd').style.display = 'block';
    });

    document.querySelectorAll('.close').forEach(function(closeBtn) {
        closeBtn.addEventListener('click', function () {
            document.getElementById('mdUpd').style.display = 'none';
            document.getElementById('mdSave').style.display = 'none';
        });
    });


   window.addEventListener('click', function (event) {
       if (event.target === document.getElementById('mdUpd') || event.target === document.getElementById('mdSave')) {
           document.getElementById('mdUpd').style.display = 'none';
           document.getElementById('mdSave').style.display = 'none';
       }
   });

});

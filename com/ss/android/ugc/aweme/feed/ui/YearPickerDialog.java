package com.ss.android.ugc.aweme.feed.ui;

import X.C0X4M;
import X.C0X4N;
import X.C19398910oC;
import android.content.Context;
import android.content.DialogInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.datepicker.NumberPicker;
import java.util.Calendar;

/* loaded from: classes14.dex */
public class YearPickerDialog extends BottomSheetDialog {
    public C0X4N mOnYearChangeListener;
    public NumberPicker mYearPicker;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C0X4N c0x4n = this.mOnYearChangeListener;
        if (c0x4n != null) {
            ((C19398910oC) c0x4n).LIZ(this.mYearPicker.getCurrentNumber());
        }
        super.dismiss();
    }

    private void init() {
        setContentView(R.layout.__res_0x7f0d217c);
        NumberPicker numberPicker = (NumberPicker) findViewById(R.id._2iq_res_0x7f0ab96a);
        this.mYearPicker = numberPicker;
        numberPicker.LJI(Calendar.getInstance().get(1));
        this.mYearPicker.P = new C0X4M() { // from class: X.0X4J
            @Override // X.C0X4M
            public final void LIZ(NumberPicker numberPicker2, int i, int i2) {
            }
        };
    }

    public void setOnYearChangeListener(C0X4N c0x4n) {
        this.mOnYearChangeListener = c0x4n;
    }

    public void setYear(int i) {
        this.mYearPicker.LJFF(i);
    }

    public YearPickerDialog(Context context) {
        super(context);
        init();
    }

    public YearPickerDialog(Context context, int i) {
        super(context, i);
        init();
    }

    public YearPickerDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        init();
    }
}

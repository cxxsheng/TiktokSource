package com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface;

import android.content.DialogInterface;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomPicker;
import java.util.List;

/* loaded from: classes30.dex */
public interface IMultiPicker<T> extends CustomPicker {
    List<List> getItems();

    List<IWheelView> getWheelViews();

    void setItems(List<List<T>> list);

    void setOnCancelListener(OnCancelListener onCancelListener);

    void setOnConfirmListener(onConfirmListener onconfirmlistener);

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener);

    void setOnMultiPickerOneWheelSelectedListener(OnMultiPickerOneWheelSelectedListener onMultiPickerOneWheelSelectedListener);

    void setOnWheelListener(OnWheelListener onWheelListener);

    void show();

    void updateMultiPickerView(int i, List<T> list, int i2);
}

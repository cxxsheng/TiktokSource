package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.AbstractC2295951En8;
import X.C2296031EnG;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnMultiPickerOneWheelSelectedListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class MultiPicker<T> extends AbstractC2295951En8 implements IMultiPicker<T> {
    public final List<List<String>> f;
    public int[] g;
    public String h;
    public onConfirmListener i;
    public List<List<T>> items;
    public OnMultiPickerOneWheelSelectedListener mOnMultiPickerOneWheelSelectedListener;
    public OnWheelListener mOnWheelListener;
    public List<IWheelView> mWheelViews;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public List getItems() {
        return this.items;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public List<IWheelView> getWheelViews() {
        return this.mWheelViews;
    }

    @Override // X.C1ESQ
    public void onSubmit() {
        List<IWheelView> list;
        if (this.i != null && (list = this.mWheelViews) != null) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = this.mWheelViews.get(i).getSelectedIndex();
            }
            this.i.onConfirm(iArr);
        }
    }

    @Override // X.C1ESQ
    public View makeCenterView() {
        int i;
        if (this.items.size() != 0) {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            int size = this.items.size();
            this.mWheelViews = new ArrayList();
            int screenAvailableWidth = (int) ((WindowAdapterUtil.getScreenAvailableWidth(this.activity) / 1.0f) / size);
            for (int i2 = 0; i2 < size; i2++) {
                final WheelView wheelViewCreateWheelView = createWheelView();
                this.mWheelViews.add(wheelViewCreateWheelView);
                wheelViewCreateWheelView.getWheelView();
                linearLayout.addView(wheelViewCreateWheelView);
                if (TextUtils.isEmpty(this.h)) {
                    wheelViewCreateWheelView.setLayoutParams(new LinearLayout.LayoutParams(screenAvailableWidth, -2));
                }
                int[] iArr = this.g;
                if (iArr != null) {
                    i = iArr[i2];
                } else {
                    i = 0;
                }
                wheelViewCreateWheelView.setItems((List<?>) ((ArrayList) this.f).get(i2), i);
                wheelViewCreateWheelView.setTag(Integer.valueOf(i2));
                wheelViewCreateWheelView.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.MultiPicker.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                    public void onSelected(int i3) {
                        MultiPicker.this.onOneWheelSelected(wheelViewCreateWheelView, i3);
                        OnMultiPickerOneWheelSelectedListener onMultiPickerOneWheelSelectedListener = MultiPicker.this.mOnMultiPickerOneWheelSelectedListener;
                        if (onMultiPickerOneWheelSelectedListener != null) {
                            onMultiPickerOneWheelSelectedListener.onOneWheelSelected(wheelViewCreateWheelView, i3);
                        }
                    }
                });
            }
            return linearLayout;
        }
        throw new IllegalArgumentException("Items can't be empty");
    }

    public void setLabel(String str) {
        this.h = str;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnConfirmListener(onConfirmListener onconfirmlistener) {
        this.i = onconfirmlistener;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnMultiPickerOneWheelSelectedListener(OnMultiPickerOneWheelSelectedListener onMultiPickerOneWheelSelectedListener) {
        this.mOnMultiPickerOneWheelSelectedListener = onMultiPickerOneWheelSelectedListener;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnWheelListener(OnWheelListener onWheelListener) {
        this.mOnWheelListener = onWheelListener;
    }

    public void setSelectedItem(int[] iArr) {
        this.g = iArr;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setItems(List<List<T>> list) {
        String string;
        if (list != null && list.size() != 0) {
            this.items = list;
            ((ArrayList) this.f).clear();
            for (List<T> list2 : list) {
                ArrayList arrayList = new ArrayList();
                for (T t2 : list2) {
                    list.size();
                    if (this.textSizeAutoFit) {
                        string = t2.toString();
                    } else if (!(t2 instanceof Float) && !(t2 instanceof Double)) {
                        string = t2.toString();
                    } else {
                        string = new DecimalFormat("0.00").format(t2);
                    }
                    arrayList.add(string);
                }
                ((ArrayList) this.f).add(arrayList);
            }
        }
    }

    public MultiPicker(Activity activity, List<List<T>> list) {
        super(activity);
        this.items = new ArrayList();
        this.f = new ArrayList();
        this.h = "";
        setItems(list);
        C2296031EnG.LIZ.LIZ = new WeakReference<>(this);
    }

    public void onOneWheelSelected(IWheelView iWheelView, int i) {
        List<T> list;
        int iIntValue = ((Integer) iWheelView.getTag()).intValue();
        if (this.mOnWheelListener != null && (list = this.items.get(iIntValue)) != null && list.size() != 0 && list.size() > i) {
            this.mOnWheelListener.onWheeled(iIntValue, i, this.items.get(iIntValue).get(i));
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void updateMultiPickerView(int i, List<T> list, int i2) {
        List<IWheelView> list2 = this.mWheelViews;
        if (list2 != null && list2.size() >= i + 1) {
            IWheelView iWheelView = this.mWheelViews.get(i);
            ArrayList arrayList = new ArrayList();
            for (T t2 : list) {
                if ((t2 instanceof String) && this.items != null && !this.textSizeAutoFit) {
                    arrayList.add(t2.toString());
                }
            }
            List<T> list3 = this.items.get(i);
            list3.clear();
            if (!arrayList.isEmpty()) {
                list3.addAll(arrayList);
                iWheelView.setItems(arrayList);
            } else {
                list3.addAll(list);
                iWheelView.setItems((List<?>) list);
            }
            iWheelView.setSelectedIndex(i2);
        }
    }
}

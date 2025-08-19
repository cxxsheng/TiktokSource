package com.bytedance.bdp.bdpplatform.service.ui.picker.wheel;

import X.AbstractC2295951En8;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes46.dex */
public class SinglePicker<T> extends AbstractC2295951En8 {
    public final List<String> f;
    public WheelView g;
    public OnItemPickListener<T> h;
    public String i;
    public List<T> items;
    public int j;
    public OnWheelListener<T> onWheelListener;
    public int selectedItemIndex;

    public interface OnItemPickListener<T> {
        void onItemPicked(int i, T t2);
    }

    public interface OnWheelListener<T> {
        void onWheeled(int i, T t2);
    }

    public int getSelectedIndex() {
        return this.selectedItemIndex;
    }

    public WheelView getWheelView() {
        return this.g;
    }

    public T getSelectedItem() {
        return this.items.get(this.selectedItemIndex);
    }

    @Override // X.C1ESQ
    public void onSubmit() {
        OnItemPickListener<T> onItemPickListener = this.h;
        if (onItemPickListener != null) {
            onItemPickListener.onItemPicked(this.g.getSelectedIndex(), getSelectedItem());
        }
    }

    @Override // X.C1ESQ
    public View makeCenterView() {
        if (this.items.size() != 0) {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            WheelView wheelViewCreateWheelView = createWheelView();
            this.g = wheelViewCreateWheelView;
            linearLayout.addView(wheelViewCreateWheelView);
            if (TextUtils.isEmpty(this.i)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, new LinearLayout.LayoutParams(this.screenWidthPixels, -2));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, new LinearLayout.LayoutParams(-2, -2));
                TextView textViewCreateLabelView = createLabelView();
                textViewCreateLabelView.setText(this.i);
                linearLayout.addView(textViewCreateLabelView);
            }
            this.g.setItems(this.f, this.selectedItemIndex);
            this.g.setOnItemSelectListener(new OnWheelViewItemSelectListener() { // from class: com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.SinglePicker.1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelViewItemSelectListener
                public void onSelected(int i) {
                    SinglePicker singlePicker = SinglePicker.this;
                    singlePicker.selectedItemIndex = i;
                    OnWheelListener<T> onWheelListener = singlePicker.onWheelListener;
                    if (onWheelListener != null) {
                        onWheelListener.onWheeled(i, singlePicker.items.get(i));
                    }
                }
            });
            if (this.j != -99) {
                ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
                layoutParams.width = (int) UIUtils.dip2Px(this.activity, this.j);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
            }
            return linearLayout;
        }
        throw new IllegalArgumentException("Items can't be empty");
    }

    public void setLabel(String str) {
        this.i = str;
    }

    public void setOnItemPickListener(OnItemPickListener<T> onItemPickListener) {
        this.h = onItemPickListener;
    }

    public void setOnWheelListener(OnWheelListener<T> onWheelListener) {
        this.onWheelListener = onWheelListener;
    }

    public void setItems(T[] tArr) {
        setItems(Arrays.asList(tArr));
    }

    public void setSelectedIndex(int i) {
        if (i >= 0 && i < this.items.size()) {
            this.selectedItemIndex = i;
        }
    }

    public void setSelectedItem(T t2) {
        setSelectedIndex(((ArrayList) this.f).indexOf(LIZ(t2)));
    }

    public static String LIZ(Object obj) {
        if (!(obj instanceof Float) && !(obj instanceof Double)) {
            return obj.toString();
        }
        return new DecimalFormat("0.00").format(obj);
    }

    public void addItem(T t2) {
        this.items.add(t2);
        ((ArrayList) this.f).add(LIZ(t2));
    }

    public void removeItem(T t2) {
        this.items.remove(t2);
        ((ArrayList) this.f).remove(LIZ(t2));
    }

    public void setItemWidth(int i) {
        WheelView wheelView = this.g;
        if (wheelView != null) {
            ViewGroup.LayoutParams layoutParams = wheelView.getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(this.activity, i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
            return;
        }
        this.j = i;
    }

    public void setItems(List<T> list) {
        if (list != null && list.size() != 0) {
            this.items = list;
            ((ArrayList) this.f).clear();
            for (T t2 : list) {
                ((ArrayList) this.f).add(LIZ(t2));
            }
            WheelView wheelView = this.g;
            if (wheelView != null) {
                wheelView.setItems(this.f, this.selectedItemIndex);
            }
        }
    }

    public SinglePicker(Activity activity, T[] tArr) {
        this(activity, Arrays.asList(tArr));
    }

    public SinglePicker(Activity activity, List<T> list) {
        super(activity);
        this.items = new ArrayList();
        this.f = new ArrayList();
        this.selectedItemIndex = 0;
        this.i = "";
        this.j = -99;
        setItems(list);
    }
}

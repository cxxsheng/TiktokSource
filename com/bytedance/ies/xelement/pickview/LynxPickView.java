package com.bytedance.ies.xelement.pickview;

import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UIView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxPickView extends UIView {
    public String tempIndicatorStyle;
    public String tempMaskStyle;
    public String tempVisibleCount;

    public final String getTempIndicatorStyle() {
        return this.tempIndicatorStyle;
    }

    public final String getTempMaskStyle() {
        return this.tempMaskStyle;
    }

    public final String getTempVisibleCount() {
        return this.tempVisibleCount;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void measureChildren() throws NumberFormatException {
        List<LynxBaseUI> list;
        List<LynxBaseUI> list2;
        List<LynxBaseUI> list3;
        String str = this.tempIndicatorStyle;
        if (str != null && (list3 = this.mChildren) != null) {
            Iterator it = CollectionsKt___CollectionsJvmKt.filterIsInstance(list3, LynxPickerViewColumn.class).iterator();
            while (it.hasNext()) {
                ((LynxPickerViewColumn) it.next()).setIndicatorStyle(str);
            }
        }
        String str2 = this.tempMaskStyle;
        if (str2 != null && (list2 = this.mChildren) != null) {
            Iterator it2 = CollectionsKt___CollectionsJvmKt.filterIsInstance(list2, LynxPickerViewColumn.class).iterator();
            while (it2.hasNext()) {
                ((LynxPickerViewColumn) it2.next()).setMaskStyle(str2);
            }
        }
        String str3 = this.tempVisibleCount;
        if (str3 != null && (list = this.mChildren) != null) {
            Iterator it3 = CollectionsKt___CollectionsJvmKt.filterIsInstance(list, LynxPickerViewColumn.class).iterator();
            while (it3.hasNext()) {
                ((LynxPickerViewColumn) it3.next()).setVisibleCount(str3);
            }
        }
        super.measureChildren();
    }

    public final void setTempIndicatorStyle(String str) {
        this.tempIndicatorStyle = str;
    }

    public final void setTempMaskStyle(String str) {
        this.tempMaskStyle = str;
    }

    public final void setTempVisibleCount(String str) {
        this.tempVisibleCount = str;
    }

    @LynxProp(name = "indicator-style")
    public final void setIndicatorStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.tempIndicatorStyle = style;
    }

    @LynxProp(name = "mask-style")
    public final void setMaskStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.tempMaskStyle = style;
    }

    @LynxProp(name = "visible-count")
    public final void setVisibleCount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.tempVisibleCount = value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxPickView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

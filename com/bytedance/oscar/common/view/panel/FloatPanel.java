package com.bytedance.oscar.common.view.panel;

import X.C0G0J;
import androidx.lifecycle.MutableLiveData;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class FloatPanel {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final MutableLiveData LIZJ;
    public static final FloatPanel LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FloatPanel.class), "view", "getView()Lcom/bytedance/oscar/common/view/panel/PanelView;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new FloatPanel();
        LIZIZ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(120));
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(RecordStatusEnum.RECORDING_NOT_START);
        LIZJ = mutableLiveData;
    }

    public static void LIZ(RecordStatusEnum recordStatusEnum) {
        MutableLiveData mutableLiveData = LIZJ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(recordStatusEnum);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.bytedance.oscar.common.view.panel.RecordStatusEnum>");
    }
}

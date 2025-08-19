package com.ss.android.ugc.aweme.im.picker.rips.container.root;

import X.AbstractC1838680xq3;
import X.C1708080uRP;
import X.C1838000xox;
import X.C1838550xpq;
import X.C1840270xsc;
import X.C1841180xu5;
import X.C1841750xv0;
import X.C1841760xv1;
import X.C1841770xv2;
import X.C847820X7p;
import X.InterfaceC1728110uxi;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1841320xuJ;
import X.InterfaceC555920LkR;
import android.content.Context;
import android.util.TypedValue;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.CellStyle;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RootUI;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public abstract class PickerRootUI extends RootUI<PickerRootLogic> implements PickerRootUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Lazy cellSizeConfig$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final C1841180xu5 params;
    public final Lazy pickerContext$delegate;
    public final Lazy pickerDataApi$delegate;
    public final Lazy pickerUIApi$delegate;
    public final ReadOnlyProperty stateServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1841180xu5 getParams() {
        return this.params;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        injectContext();
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.root.PickerRootUIApi
    public InterfaceC1838040xp1 pickerContext() {
        return getPickerContext();
    }

    private final InterfaceC1838040xp1 getPickerContext() {
        return (InterfaceC1838040xp1) this.pickerContext$delegate.getValue();
    }

    public final C1838550xpq getCellSizeConfig() {
        return (C1838550xpq) this.cellSizeConfig$delegate.getValue();
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC555920LkR getPickerDataApi() {
        return (InterfaceC555920LkR) this.pickerDataApi$delegate.getValue();
    }

    public final InterfaceC1838030xp0 getPickerUIApi() {
        return (InterfaceC1838030xp0) this.pickerUIApi$delegate.getValue();
    }

    public final PickerCellStateServiceLogic getStateServiceLogic() {
        return (PickerCellStateServiceLogic) this.stateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerRootUI.class, "stateServiceLogic", "getStateServiceLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerCellStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerRootUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void injectContext() {
        List<? extends AbstractC1838680xq3> list;
        List<? extends AbstractC1838680xq3> list2;
        List<? extends AbstractC1838680xq3> list3;
        InterfaceC1838040xp1 pickerContext = getPickerContext();
        C1841770xv2 c1841770xv2 = this.params.LJFF;
        if (c1841770xv2 != null && (list3 = c1841770xv2.LIZ) != null) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                ((AbstractC1838680xq3) it.next()).LIZ = pickerContext;
            }
        }
        C1841760xv1 c1841760xv1 = this.params.LJIIIIZZ.LIZ;
        if (c1841760xv1 != null && (list2 = c1841760xv1.LIZ) != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                ((AbstractC1838680xq3) it2.next()).LIZ = pickerContext;
            }
        }
        C1841750xv0 c1841750xv0 = this.params.LJIIIZ;
        if (c1841750xv0 != null && (list = c1841750xv0.LIZ) != null) {
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                ((AbstractC1838680xq3) it3.next()).LIZ = pickerContext;
            }
        }
        C1841180xu5 c1841180xu5 = this.params;
        c1841180xu5.LJIIIIZZ.LIZIZ.LIZ = pickerContext;
        InterfaceC1841320xuJ interfaceC1841320xuJ = c1841180xu5.LIZIZ;
        if (interfaceC1841320xuJ != null) {
            interfaceC1841320xuJ.LJII(pickerContext);
        }
    }

    public final C1838550xpq buildCellSizeConfig() {
        LOCATION location;
        boolean z;
        boolean z2;
        int iRoundToInt;
        Integer num;
        Integer num2;
        Integer num3;
        int iLJI;
        LOCATION location2;
        boolean z3;
        boolean z4;
        int iRoundToInt2;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        C1840270xsc c1840270xscLJII = this.params.LJIIIIZZ.LIZIZ.LJII();
        CellStyle cellStyleLJI = this.params.LJIIIIZZ.LIZIZ.LJI();
        CellStyle cellStyle = CellStyle.SMALL;
        int iIntValue = R.color.__res_0x7f060198;
        int iIntValue2 = R.color.TextPrimary;
        boolean z5 = false;
        if (cellStyleLJI == cellStyle) {
            if (c1840270xscLJII != null && (num7 = c1840270xscLJII.LJI) != null) {
                iLJI = num7.intValue();
            } else {
                iLJI = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10);
            }
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iLJI2 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 36);
            if (c1840270xscLJII == null || (location2 = c1840270xscLJII.LIZ) == null) {
                location2 = LOCATION.DEFAULT;
            }
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iLJI3 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16);
            Context context = (Context) getInjectionAware().get(Context.class, null);
            if (c1840270xscLJII != null && (num6 = c1840270xscLJII.LIZIZ) != null) {
                iIntValue2 = num6.intValue();
            }
            int iAdapterForceColor = adapterForceColor(context, iIntValue2);
            int iLJI4 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 14);
            Context context2 = (Context) getInjectionAware().get(Context.class, null);
            if (c1840270xscLJII != null && (num5 = c1840270xscLJII.LIZJ) != null) {
                iIntValue = num5.intValue();
            }
            int iAdapterForceColor2 = adapterForceColor(context2, iIntValue);
            if (c1840270xscLJII != null) {
                z3 = c1840270xscLJII.LIZLLL;
                z4 = c1840270xscLJII.LJ;
            } else {
                z3 = false;
                z4 = true;
            }
            int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (c1840270xscLJII != null && (num4 = c1840270xscLJII.LJII) != null) {
                iRoundToInt2 = num4.intValue();
            } else {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (c1840270xscLJII != null) {
                }
                return new C1838550xpq(iLJI, iRoundToInt3, iLJI2, location2, iRoundToInt4, iLJI3, iAdapterForceColor, iLJI4, iAdapterForceColor2, z3, z4, iRoundToInt5, iRoundToInt2, z5, 1);
            }
            z5 = c1840270xscLJII.LJFF;
            return new C1838550xpq(iLJI, iRoundToInt3, iLJI2, location2, iRoundToInt4, iLJI3, iAdapterForceColor, iLJI4, iAdapterForceColor2, z3, z4, iRoundToInt5, iRoundToInt2, z5, 1);
        }
        int iLJI5 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8);
        int iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iLJI6 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 56);
        if (c1840270xscLJII == null || (location = c1840270xscLJII.LIZ) == null) {
            location = LOCATION.DEFAULT;
        }
        int iRoundToInt7 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iLJI7 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16);
        Context context3 = (Context) getInjectionAware().get(Context.class, null);
        if (c1840270xscLJII != null && (num3 = c1840270xscLJII.LIZIZ) != null) {
            iIntValue2 = num3.intValue();
        }
        int iAdapterForceColor3 = adapterForceColor(context3, iIntValue2);
        int iLJI8 = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 14);
        Context context4 = (Context) getInjectionAware().get(Context.class, null);
        if (c1840270xscLJII != null && (num2 = c1840270xscLJII.LIZJ) != null) {
            iIntValue = num2.intValue();
        }
        int iAdapterForceColor4 = adapterForceColor(context4, iIntValue);
        if (c1840270xscLJII != null) {
            z = c1840270xscLJII.LIZLLL;
            z2 = c1840270xscLJII.LJ;
        } else {
            z = false;
            z2 = true;
        }
        int iRoundToInt8 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (c1840270xscLJII != null && (num = c1840270xscLJII.LJII) != null) {
            iRoundToInt = num.intValue();
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (c1840270xscLJII != null) {
            }
            return new C1838550xpq(iLJI5, iRoundToInt6, iLJI6, location, iRoundToInt7, iLJI7, iAdapterForceColor3, iLJI8, iAdapterForceColor4, z, z2, iRoundToInt8, iRoundToInt, z5, 1);
        }
        z5 = c1840270xscLJII.LJFF;
        return new C1838550xpq(iLJI5, iRoundToInt6, iLJI6, location, iRoundToInt7, iLJI7, iAdapterForceColor3, iLJI8, iAdapterForceColor4, z, z2, iRoundToInt8, iRoundToInt, z5, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.stateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, PickerCellStateServiceLogic.class, null);
        this.params = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.pickerUIApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 409));
        this.cellSizeConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 407));
        this.pickerDataApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 527));
        this.pickerContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 408));
    }

    private final int adapterForceColor(Context context, int i) {
        int i2 = C1838000xox.LIZ[this.params.LIZJ.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), i);
            }
            return C847820X7p.LIZJ(i, context);
        }
        return C847820X7p.LIZ(i, context);
    }
}

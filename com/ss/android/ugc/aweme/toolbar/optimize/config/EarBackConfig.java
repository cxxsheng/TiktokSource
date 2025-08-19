package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C680150QfK;
import X.C680170QfM;
import X.C685180QnR;
import X.C690170QvU;
import X.InterfaceC419010GOi;
import X.InterfaceC685190QnS;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class EarBackConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] r;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13044m;
    public final ObjectContainer n;
    public final C685180QnR o;
    public final C680150QfK p;
    public final AObjectS286S0100000_16 q;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112703;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.EAR_BACK_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C690170QvU.LJ(this, InterfaceC685190QnS.class, new ALambdaS900S0100000_16(this, 956));
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.p.getValue(this, r[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            return R.string.__res_0x7f11236c;
        }
        return R.string.__res_0x7f112364;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 2) {
            return R.drawable.__res_0x7f08328a;
        }
        return R.drawable.__res_0x7f083289;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EarBackConfig.class, "earBackComponent", "getEarBackComponent()Lcom/ss/android/ugc/gamora/recorder/earback/EarBackComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EarBackConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685190QnS interfaceC685190QnS = (InterfaceC685190QnS) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685190QnS.class);
        if (!LJJJJ().LJJIIJ() || this.f || interfaceC685190QnS == null || !interfaceC685190QnS.UM()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r6) {
        /*
            r5 = this;
            super.onClick(r6)
            boolean r0 = X.C685110QnK.LIZ
            if (r0 == 0) goto L8
            return
        L8:
            androidx.lifecycle.MutableLiveData r0 = r5.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            if (r0 != 0) goto L19
            return
        L19:
            X.0QnR r1 = r5.o
            kotlin.reflect.KProperty<java.lang.Object>[] r4 = com.ss.android.ugc.aweme.toolbar.optimize.config.EarBackConfig.r
            r3 = 0
            r0 = r4[r3]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0QnS r0 = (X.InterfaceC685190QnS) r0
            if (r0 == 0) goto L7b
            boolean r0 = r0.QP()
            r2 = 1
            if (r0 != r2) goto L7b
        L2f:
            X.0QnR r1 = r5.o
            r0 = r4[r3]
            java.lang.Object r1 = r1.getValue(r5, r0)
            X.0QnS r1 = (X.InterfaceC685190QnS) r1
            if (r1 == 0) goto L40
            r0 = r2 ^ 1
            r1.hx0(r0)
        L40:
            kotlin.jvm.internal.ALambdaS86S0110000_16 r1 = new kotlin.jvm.internal.ALambdaS86S0110000_16
            r0 = 37
            r1.<init>(r5, r2, r0)
            java.lang.String r0 = "click_listen_back"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            androidx.fragment.app.FragmentActivity r1 = r5.LJI()
            java.lang.String r0 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r0)
            boolean r0 = r1 instanceof android.view.accessibility.AccessibilityManager
            if (r0 == 0) goto L76
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            if (r1 == 0) goto L76
            boolean r0 = r1.isEnabled()
            if (r0 == 0) goto L76
            if (r6 == 0) goto L76
            androidx.fragment.app.FragmentActivity r1 = r5.LJI()
            if (r2 != 0) goto L77
            r0 = 2131850228(0x7f1173f4, float:1.9334012E38)
        L6f:
            java.lang.String r0 = r1.getString(r0)
            X.C1473905j4.LIZ(r6, r0)
        L76:
            return
        L77:
            r0 = 2131850227(0x7f1173f3, float:1.933401E38)
            goto L6f
        L7b:
            r2 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.EarBackConfig.onClick(android.view.View):void");
    }

    public EarBackConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13044m = lifecycleOwner;
        this.n = diContainer;
        this.o = new C685180QnR(diContainer);
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = new AObjectS286S0100000_16(this, 525);
    }
}

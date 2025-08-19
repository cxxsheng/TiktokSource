package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.AbstractC2274651Dts;
import X.C0RDW;
import X.C680150QfK;
import X.C680170QfM;
import X.C687650QrQ;
import X.C691160Qx5;
import X.C691440QxX;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC682730QjU;
import X.InterfaceC682780QjZ;
import X.InterfaceC683340QkT;
import X.InterfaceC687510QrC;
import X.InterfaceC691090Qwy;
import Y.AObjectS286S0100000_16;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.config.RecordTabStructureNewSplitToolbarIcon;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SplitShootDurationConfig extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13061t;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC2274651Dts f13062m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public InterfaceC683340QkT p;
    public final boolean q;
    public final AObjectS286S0100000_16 r;
    public final C691160Qx5 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11239f;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11749a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.SPLIT_SHOOT_DURATION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final ShortVideoContext LJJJJ() {
        return (ShortVideoContext) this.o.getValue(this, f13061t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitShootDurationConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        f13061t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        if (this.q) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 981));
        }
        Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 982));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        if (LJJJI() && C691440QxX.LIZJ.LIZLLL()) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC682780QjZ interfaceC682780QjZ = (InterfaceC682780QjZ) ((InterfaceC419010GOi) objLJII).B41(InterfaceC682730QjU.class);
            if (interfaceC682780QjZ == null || !interfaceC682780QjZ.Ey0()) {
                Object objLJII2 = this.n.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC691090Qwy interfaceC691090Qwy = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC691090Qwy.class);
                if (interfaceC691090Qwy != null && interfaceC691090Qwy.IO()) {
                    return false;
                }
                Object objLJII3 = this.n.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC691090Qwy interfaceC691090Qwy2 = (InterfaceC691090Qwy) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC691090Qwy.class);
                if (interfaceC691090Qwy2 != null && interfaceC691090Qwy2.Ik1()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        CameraShootMode cameraShootModeD2;
        int i;
        CameraShootMode cameraShootModeD22;
        int i2;
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (((Boolean) RecordTabStructureNewSplitToolbarIcon.LIZ.getValue()).booleanValue()) {
            if (interfaceC687510QrC != null && (cameraShootModeD22 = interfaceC687510QrC.d2()) != null && (i2 = C687650QrQ.LIZ[cameraShootModeD22.ordinal()]) != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return R.drawable.__res_0x7f08269d;
                    }
                    return R.drawable.__res_0x7f08269b;
                }
                return R.drawable.__res_0x7f08269f;
            }
            return R.drawable.__res_0x7f08269b;
        }
        if (interfaceC687510QrC != null && (cameraShootModeD2 = interfaceC687510QrC.d2()) != null && (i = C687650QrQ.LIZ[cameraShootModeD2.ordinal()]) != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.drawable.__res_0x7f08269c;
                }
                return R.drawable.__res_0x7f08269a;
            }
            return R.drawable.__res_0x7f08269e;
        }
        return R.drawable.__res_0x7f08269a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        CameraShootMode cameraShootModeD2 = null;
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null) {
            cameraShootModeD2 = interfaceC687510QrC.d2();
        }
        if ((cameraShootModeD2 != CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND && cameraShootModeD2 != CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND && cameraShootModeD2 != CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND) || !LJJJJ().LJI().isEmpty() || LJJJJ().LJII() > 0 || this.f || LJJJJ().b.k) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIJJI(int i) {
        C691440QxX.LIZJ.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r12) {
        /*
            r11 = this;
            super.onClick(r12)
            androidx.lifecycle.MutableLiveData r0 = r11.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L14
            int r0 = r0.intValue()
            if (r0 != 0) goto L14
            return
        L14:
            com.bytedance.objectcontainer.ObjectContainer r1 = r11.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            r10 = 0
            java.lang.Object r1 = r1.LJII(r10, r0)
            java.lang.String r5 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QrC> r0 = X.InterfaceC687510QrC.class
            X.0Ety r3 = r1.B41(r0)
            X.0QrC r3 = (X.InterfaceC687510QrC) r3
            if (r3 != 0) goto L2f
            return
        L2f:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r9 = r3.d2()
            int[] r8 = X.C687650QrQ.LIZ
            int r0 = r9.ordinal()
            r0 = r8[r0]
            r7 = 2
            r1 = 1
            r2 = 3
            if (r0 == r1) goto Lcf
            if (r0 == r7) goto Lcb
            if (r0 == r2) goto Lc7
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r4 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND
        L46:
            r0 = 6
            r6 = 0
            r3.pG(r0, r4, r6)
            com.bytedance.objectcontainer.ObjectContainer r3 = r11.n
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            java.lang.Object r3 = r3.LJII(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            X.0GOi r3 = (X.InterfaceC419010GOi) r3
            java.lang.Class<X.0QoR> r0 = X.InterfaceC685800QoR.class
            X.0Ety r0 = r3.B41(r0)
            X.0QoR r0 = (X.InterfaceC685800QoR) r0
            if (r0 == 0) goto L65
            r0.SR0(r4)
        L65:
            if (r12 == 0) goto La6
            android.content.Context r5 = r12.getContext()
            if (r5 == 0) goto La6
            int r0 = r4.ordinal()
            r0 = r8[r0]
            if (r0 == r1) goto Lc4
            if (r0 == r7) goto Lc1
            if (r0 != r2) goto Lc4
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.shortvideo.config.RecordTabStructureNewSplitToolbarIcon.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbe
            r3 = 3
        L88:
            X.0QkT r0 = r11.p
            if (r0 == 0) goto L8f
            r0.hide()
        L8f:
            if (r2 != r3) goto Lba
            r2 = 2131856414(0x7f118c1e, float:1.9346559E38)
        L94:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1[r6] = r0
            java.lang.String r0 = r5.getString(r2, r1)
            X.0QkT r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r5, r0)
            r11.p = r0
        La6:
            com.bytedance.objectcontainer.ObjectContainer r0 = r11.n
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r11.LJJJJ()
            java.lang.String r2 = r9.getLabel()
            java.lang.String r3 = r4.getLabel()
            r4 = 6
            r5 = 1
            com.ss.android.ugc.aweme.shortvideo.shootmode.ChangeTabMobKt.LIZ(r0, r1, r2, r3, r4, r5)
            return
        Lba:
            r2 = 2131856413(0x7f118c1d, float:1.9346557E38)
            goto L94
        Lbe:
            r3 = 180(0xb4, float:2.52E-43)
            goto L88
        Lc1:
            r3 = 60
            goto L88
        Lc4:
            r3 = 15
            goto L88
        Lc7:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r4 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND
            goto L46
        Lcb:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r4 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND
            goto L46
        Lcf:
            com.ss.android.ugc.aweme.shootmode.CameraShootMode r4 = com.ss.android.ugc.aweme.shootmode.CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.SplitShootDurationConfig.onClick(android.view.View):void");
    }

    public SplitShootDurationConfig(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13062m = parentScene;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = RecordRatioUtils.LIZIZ(LJJJJ());
        this.r = new AObjectS286S0100000_16(this, 558);
        this.s = C691160Qx5.a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJ(SmartImageView smartImageView, View view) {
        if (smartImageView == null) {
            return false;
        }
        C691440QxX c691440QxX = C691440QxX.LIZJ;
        InterfaceC1386040m3z interfaceC1386040m3z = c691440QxX.LIZ;
        if (interfaceC1386040m3z == null || !interfaceC1386040m3z.isShowing()) {
            FragmentActivity fragmentActivityLJI = LJI();
            String string = LJI().getString(R.string.__res_0x7f11749a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c691440QxX.LIZJ(fragmentActivityLJI, smartImageView, view, string);
        }
        return false;
    }
}

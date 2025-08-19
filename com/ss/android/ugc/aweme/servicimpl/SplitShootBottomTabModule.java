package com.ss.android.ugc.aweme.servicimpl;

import X.AbstractC687310Qqs;
import X.C592302Co;
import X.C680150QfK;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C687760Qrb;
import X.C690170QvU;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC685240QnX;
import X.InterfaceC686150Qp0;
import X.InterfaceC687330Qqu;
import X.InterfaceC692890Qzs;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SplitShootBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final boolean b;
    public final C680150QfK c;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        return new C687410Qr2(C592302Co.LIZ(), C687760Qrb.LIZ, "video_15", this.b, new TabItemListener() { // from class: com.ss.android.ugc.aweme.servicimpl.SplitShootBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Object objLJII = this.LIZ.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                ((InterfaceC419010GOi) objLJII).IE0(InterfaceC686150Qp0.class, new ALambdaS370S0000000_16(3));
                C690170QvU.LJ(this.LIZ, InterfaceC685240QnX.class, AFLambdaS371S0000000_16.get$arr$(159));
                return false;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Object objLJII = this.LIZ.a.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                ((InterfaceC419010GOi) objLJII).IE0(InterfaceC686150Qp0.class, new ALambdaS900S0100000_16(extraInfo, 367));
                C690170QvU.LJ(this.LIZ, InterfaceC692890Qzs.class, AFLambdaS371S0000000_16.get$arr$(158));
                SplitShootBottomTabModule splitShootBottomTabModule = this.LIZ;
                C690170QvU.LJ(splitShootBottomTabModule, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(splitShootBottomTabModule, 368));
                return true;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitShootBottomTabModule.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SplitShootBottomTabModule.class, "aspectRatioApiComponent", "getAspectRatioApiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public SplitShootBottomTabModule(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = false;
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        String str = C687760Qrb.LIZ;
    }
}

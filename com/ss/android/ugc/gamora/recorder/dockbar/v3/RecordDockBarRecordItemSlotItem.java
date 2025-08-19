package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import X.AbstractC2274651Dts;
import X.AbstractC682440Qj1;
import X.C0R1H;
import X.C0R58;
import X.C680100QfF;
import X.C680160QfL;
import X.C680170QfM;
import X.C682660QjN;
import X.C682680QjP;
import X.C692300Qyv;
import X.C694510R5y;
import X.C701330RWe;
import X.InterfaceC419010GOi;
import X.InterfaceC428000Gjb;
import X.InterfaceC682530QjA;
import X.InterfaceC683580Qkr;
import X.InterfaceC684500QmL;
import X.InterfaceC684770Qmm;
import X.InterfaceC687550QrG;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import Y.ACListenerS53S0100000_16;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordFixCountDown;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordDockBarRecordItemSlotItem extends AbstractC682440Qj1 implements InterfaceC682530QjA {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public SimpleDraweeView i;
    public SimpleDraweeView j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC428000Gjb f13992m;
    public boolean n;
    public boolean o;
    public boolean p;

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemStyle LJI() {
        return this;
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemId LJIIJJI() {
        return RecordDockBarSlotItemId.RECORD_ITEM;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.RIGHT;
    }

    public final InterfaceC684770Qmm LJIILIIL() {
        return (InterfaceC684770Qmm) this.h.getValue(this, q[3]);
    }

    public final ShortVideoContext LJIILJJIL() {
        return (ShortVideoContext) this.g.getValue(this, q[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordDockBarRecordItemSlotItem.class, "recordControlComponent", "getRecordControlComponent()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordDockBarRecordItemSlotItem.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordDockBarRecordItemSlotItem.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordDockBarRecordItemSlotItem.class, "dockBarSlotApiComponent", "getDockBarSlotApiComponent()Lcom/ss/android/ugc/gamora/recorder/dockbar/v3/RecordDockBarSlotApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.AbstractC682500Qj7
    public final void onCreate() {
        ObjectContainerExtensionsKt.LIZIZ(this.d, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1276));
        if (StudioCreateCameraSpecificationsRecordFixCountDown.LIZ()) {
            Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(InterfaceC687550QrG.class, new ALambdaS900S0100000_16(this, 1274));
            Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII2).IE0(InterfaceC684500QmL.class, new ALambdaS900S0100000_16(this, 1275));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        C694510R5y c694510R5yDj1;
        C694510R5y c694510R5yEb1;
        C682660QjN c682660QjN;
        C692300Qyv c692300QyvDS0;
        C0R58 c0r58;
        ShortVideoContext shortVideoContextLJIILJJIL = LJIILJJIL();
        if (shortVideoContextLJIILJJIL != null && shortVideoContextLJIILJJIL.b.k) {
            Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0R1H c0r1h = (C0R1H) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690560Qw7.class);
            if (c0r1h != null && c0r1h.vD0().LIZIZ().isEmpty()) {
                return false;
            }
        }
        ShortVideoContext shortVideoContextLJIILJJIL2 = LJIILJJIL();
        if ((shortVideoContextLJIILJJIL2 == null || shortVideoContextLJIILJJIL2.x2 != 15) && !C701330RWe.LJJLI(LJIILJJIL())) {
            if (StudioCreateCameraSpecificationsRecordFixCountDown.LIZ()) {
                if (!this.p) {
                    return false;
                }
            } else {
                Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                C0R1H c0r1h2 = (C0R1H) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC687550QrG.class);
                if (c0r1h2 != null && (c694510R5yEb1 = c0r1h2.Eb1()) != null && (c682660QjN = (C682660QjN) c694510R5yEb1.LIZLLL()) != null && !c682660QjN.LIZIZ) {
                    return false;
                }
                Object objLJII3 = this.d.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) ((InterfaceC419010GOi) objLJII3).B41(InterfaceC684500QmL.class);
                if (interfaceC684500QmL != null && (c694510R5yDj1 = interfaceC684500QmL.Dj1()) != null && Intrinsics.areEqual(c694510R5yDj1.LIZLLL(), Boolean.FALSE)) {
                    return false;
                }
            }
            Object objLJII4 = this.d.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC683580Qkr.class);
            if (interfaceC692890Qzs != null && (c692300QyvDS0 = interfaceC692890Qzs.DS0()) != null && (c0r58 = (C0R58) c692300QyvDS0.getValue()) != null && c0r58.LIZIZ > 0) {
                return true;
            }
        }
        return false;
    }

    public final void LJIILL(boolean z) {
        if (z == this.k) {
            return;
        }
        if (z) {
            SimpleDraweeView simpleDraweeView = this.i;
            if (simpleDraweeView != null) {
                C682680QjP.LIZ(simpleDraweeView);
            }
            this.k = true;
            return;
        }
        SimpleDraweeView simpleDraweeView2 = this.i;
        if (simpleDraweeView2 != null) {
            C682680QjP.LIZIZ(simpleDraweeView2);
        }
        this.k = false;
    }

    public final void LJIILLIIL(boolean z) {
        if (z == this.l) {
            return;
        }
        if (z) {
            SimpleDraweeView simpleDraweeView = this.j;
            if (simpleDraweeView != null) {
                C682680QjP.LIZ(simpleDraweeView);
            }
            this.l = true;
            return;
        }
        SimpleDraweeView simpleDraweeView2 = this.j;
        if (simpleDraweeView2 != null) {
            C682680QjP.LIZIZ(simpleDraweeView2);
        }
        this.l = false;
    }

    @Override // X.InterfaceC682530QjA
    public final void LIZIZ(SimpleDraweeView imageView) {
        int i;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.i = imageView;
        imageView.setContentDescription(C680100QfF.LIZ(R.string.__res_0x7f110124));
        imageView.setAccessibilityTraversalAfter(R.id.r8w);
        imageView.setActualImageResource(R.drawable.__res_0x7f08069b);
        if (this.k) {
            i = 0;
        } else {
            i = 4;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 149));
    }

    @Override // X.InterfaceC682530QjA
    public final void LJ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.j = imageView;
        imageView.setContentDescription(C680100QfF.LIZ(R.string.__res_0x7f110123));
        imageView.setBackgroundResource(R.drawable.__res_0x7f084aaa);
        imageView.setImageResource(R.drawable.__res_0x7f082a6a);
        int i = 4;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        imageView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        if (this.l) {
            i = 0;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 150));
        if (this.o) {
            imageView.setSelected(true);
        }
    }

    public RecordDockBarRecordItemSlotItem(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC684770Qmm.class);
        this.p = true;
    }
}

package com.ss.android.ugc.gamora.recorder.exit;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.C0GWF;
import X.C0GZT;
import X.C2268221DjV;
import X.C674340QQj;
import X.C680150QfK;
import X.C680170QfM;
import X.C683310QkQ;
import X.C683330QkS;
import X.C684060Qld;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC420390GTq;
import X.InterfaceC680210QfQ;
import X.InterfaceC683320QkR;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import X.InterfaceC688720Qt9;
import X.InterfaceC688730QtA;
import X.InterfaceC691210QxA;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCamera;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.inspire.InterceptEnterFrom;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordExitComponent extends LogicComponent<InterfaceC683350QkU> implements InterfaceC683350QkU, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordExitComponent c;
    public final C692300Qyv<Pair<Float, Float>> d;
    public AVAutoRTLImageView e;
    public final FragmentActivity f;
    public final ShortVideoContext g;
    public final InterfaceC687550QrG h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C683310QkQ k;
    public final List<Function2<Boolean, Boolean, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13998m;
    public long n;
    public final RecordExitScene o;

    @Override // X.InterfaceC683350QkU
    public final long aU() {
        return this.n;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC683350QkU
    public final void W51() {
        this.n = -1L;
    }

    @Override // X.InterfaceC683350QkU
    public final void WC0() {
        s0().LIZJ("left_corner");
    }

    public final InterfaceC683320QkR s0() {
        return (InterfaceC683320QkR) this.f13998m.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordExitComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordExitComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordExitComponent.class, "mFamilrRecordPageEventConsumeComponent", "getMFamilrRecordPageEventConsumeComponent()Lcom/ss/android/ugc/aweme/eventhook/RecordPageEventConsumeComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* renamed from: com.ss.android.ugc.gamora.recorder.exit.RecordExitComponent$onCreate$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass5(Object obj) {
            super(0, obj, RecordExitComponent.class, "temporaryDisableExitKeyBackOpt", "temporaryDisableExitKeyBackOpt()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            InterfaceC420390GTq interfaceC420390GTq;
            AbstractC684070Qle abstractC684070QleQ1;
            C0GWF c0gwf;
            Pair<Boolean, InterceptEnterFrom> intercept;
            RecordExitComponent recordExitComponent = (RecordExitComponent) this.receiver;
            recordExitComponent.getClass();
            InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) recordExitComponent.findReadyComponent(recordExitComponent, InterfaceC688730QtA.class);
            boolean z = true;
            if ((interfaceC691210QxA == null || !interfaceC691210QxA.aa1()) && ((interfaceC420390GTq = (InterfaceC420390GTq) recordExitComponent.findReadyComponent(recordExitComponent, InterfaceC420390GTq.class)) == null || !interfaceC420390GTq.DY0())) {
                InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) recordExitComponent.findReadyComponent(recordExitComponent, InterfaceC688720Qt9.class);
                if (interfaceC688720Qt9 != null) {
                    abstractC684070QleQ1 = interfaceC688720Qt9.Q1();
                } else {
                    abstractC684070QleQ1 = null;
                }
                if (!Intrinsics.areEqual(abstractC684070QleQ1, C684060Qld.LIZ) && ((c0gwf = (C0GWF) recordExitComponent.findReadyComponent(recordExitComponent, C0GWF.class)) == null || (intercept = c0gwf.getIntercept()) == null || !intercept.getFirst().booleanValue() || recordExitComponent.g.b.k)) {
                    z = false;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        int i;
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl backFlowControl;
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            i = R.id.e1y;
        } else {
            i = R.id.voj;
        }
        abstractC2274651Dts.add(i, this.o, "RecordExitScene");
        this.o.h.observe(this, new C0GZT(new ALambdaS900S0100000_16(this, 1293)));
        this.h.Vd1().observe(this, new AObjectS286S0100000_16(this, 733));
        ((InterfaceC684500QmL) this.j.getValue(this, p[1])).RP().observe(this, new AObjectS286S0100000_16(this, 734));
        Creation creation = this.g.U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (backFlowControl = flowCamera.getBackFlowControl()) != null && Intrinsics.areEqual(backFlowControl.getEnable(), Boolean.TRUE)) {
            C2268221DjV.LIZ().LJL().registerFlowControlService(new C674340QQj(this.g, backFlowControl, new ALambdaS847S0100000_16(this, 1236)));
        }
        C683330QkS c683330QkS = new C683330QkS(this.f, this.g, this, new AnonymousClass5(this));
        c683330QkS.LIZJ.gw0((Function2) c683330QkS.LJIIIIZZ.getValue());
    }

    @Override // X.InterfaceC683350QkU
    public final void is(boolean z) {
        this.o.is(z);
    }

    @Override // X.InterfaceC683350QkU
    public final void gw0(Function2<? super Boolean, ? super Boolean, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.l).add(interceptor);
    }

    public final void u0(boolean z) {
        RecordExitScene recordExitScene = this.o;
        AVAutoRTLImageView aVAutoRTLImageView = recordExitScene.i;
        if (aVAutoRTLImageView != null) {
            AVAutoRTLImageView aVAutoRTLImageView2 = null;
            if (z) {
                Drawable drawable = recordExitScene.j;
                if (drawable != null) {
                    aVAutoRTLImageView.setImageDrawable(drawable);
                } else {
                    aVAutoRTLImageView.setImageResource(R.drawable.__res_0x7f0830ec);
                }
                AVAutoRTLImageView aVAutoRTLImageView3 = recordExitScene.i;
                if (aVAutoRTLImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
                } else {
                    aVAutoRTLImageView2 = aVAutoRTLImageView3;
                }
                aVAutoRTLImageView2.setContentDescription(recordExitScene.getString(R.string.__res_0x7f1114a8));
                return;
            }
            aVAutoRTLImageView.setImageResource(R.drawable.__res_0x7f08266f);
            AVAutoRTLImageView aVAutoRTLImageView4 = recordExitScene.i;
            if (aVAutoRTLImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeRecordView");
            } else {
                aVAutoRTLImageView2 = aVAutoRTLImageView4;
            }
            aVAutoRTLImageView2.setContentDescription(recordExitScene.getString(R.string.__res_0x7f1108d8));
        }
    }

    public final void t0(boolean z, boolean z2) {
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        int i = 0;
        if (z) {
            if (z2) {
                i = R.anim.fade_in;
            }
            abstractC2274651Dts.show(this.o, i);
        } else {
            if (z2) {
                i = R.anim.__res_0x7f01048f;
            }
            abstractC2274651Dts.hide(this.o, i);
        }
    }

    public RecordExitComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        C692300Qyv c692300Qyv = new C692300Qyv(null);
        C692300Qyv<Pair<Float, Float>> c692300Qyv2 = new C692300Qyv<>(null);
        this.d = c692300Qyv2;
        this.f = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        ShortVideoContext shortVideoContext = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.g = shortVideoContext;
        this.h = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.j = c680150QfKLIZ;
        this.k = new C683310QkQ(diContainer);
        this.l = new ArrayList();
        this.f13998m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1237));
        this.n = -1L;
        this.o = new RecordExitScene(diContainer, new ALambdaS900S0100000_16(this, 1295), c692300Qyv, c692300Qyv2, ((InterfaceC684500QmL) c680150QfKLIZ.getValue(this, p[1])).yH(), shortVideoContext, AFLambdaS314S0000000_16.get$arr$(853));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    @Override // X.InterfaceC683350QkU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U20(long r12, android.view.View r14, boolean r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.exit.RecordExitComponent.U20(long, android.view.View, boolean, boolean):void");
    }
}

package com.ss.android.ugc.aweme.privewedit;

import X.AbstractC2274651Dts;
import X.AbstractC721500SBt;
import X.C019R;
import X.C0R1K;
import X.C0S4R;
import X.C0S5Q;
import X.C0S7H;
import X.C0SCS;
import X.C0SCT;
import X.C0SCV;
import X.C0SCW;
import X.C0SD9;
import X.C0SXE;
import X.C0SZ4;
import X.C0SZ5;
import X.C1AR2;
import X.C2274291DtI;
import X.C2363421HWv;
import X.C620802Nn;
import X.C693630R2o;
import X.C721580SCb;
import X.C728300San;
import X.C728310Sao;
import X.C728730SbU;
import X.C733290Siq;
import X.C734560Skt;
import X.C734770SlE;
import X.C736370Sno;
import X.C737920SqJ;
import X.C742870SyI;
import X.C743890Szw;
import X.InterfaceC680210QfQ;
import X.InterfaceC719780S5d;
import X.InterfaceC726790SWc;
import X.InterfaceC727360SYh;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC737380SpR;
import X.InterfaceC742730Sy4;
import Y.AObjectS286S0100000_16;
import Y.AObjectS287S0100000_17;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interceptor.AdsorptionInterceptor;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.model.BaseStickerModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class PreviewImageItemScene extends AbstractC721500SBt implements InterfaceC680210QfQ, BaseJediView, InterfaceC742730Sy4 {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public boolean E;
    public boolean F;
    public final int e;
    public final ImageEditBean f;
    public final InterfaceC726790SWc g;
    public final C0SCW h;
    public final C0SCS i;
    public final Function2<AlsComponentBuilder, AbstractC2274651Dts, Unit> j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f11783m;
    public C721580SCb n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11784t;
    public boolean u;
    public final Lazy v;
    public Boolean w;
    public StickerContainer x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC742730Sy4
    public final int LJJJJLI() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.InterfaceC742730Sy4
    public final View pf() {
        return getView();
    }

    @Override // X.InterfaceC742730Sy4
    public final ScaleRectF B6() {
        return LLJLLIL().B6();
    }

    @Override // X.InterfaceC742730Sy4
    public final boolean LJJJJLL() {
        return LLJLLL().LJII();
    }

    public final C0S7H LLJLLIL() {
        return (C0S7H) this.o.getValue();
    }

    public final InterfaceC733950Sju LLJLLL() {
        return (InterfaceC733950Sju) this.y.getValue();
    }

    public final InterfaceC734140SkD LLJZIJLIL() {
        return (InterfaceC734140SkD) this.z.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJL() {
        InterfaceC727360SYh interfaceC727360SYh;
        if (this.u && (interfaceC727360SYh = (InterfaceC727360SYh) this.B.getValue()) != null) {
            interfaceC727360SYh.cw0(null, new C737920SqJ(SystemClock.elapsedRealtime(), C734560Skt.LIZIZ), null);
        }
    }

    @Override // X.AbstractC721500SBt, X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C721580SCb c721580SCb = this.n;
        if (c721580SCb != null) {
            c721580SCb.g = true;
            c721580SCb.LIZ();
        }
        LLJLLL().destroy();
    }

    public final void LLJJJIL() {
        ((C0SZ4) this.s.getValue()).LJJJJZ();
        InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) this.C.getValue();
        if (interfaceC719780S5d != null) {
            interfaceC719780S5d.ZE0(this.e);
        }
        InterfaceC734140SkD interfaceC734140SkDLLJZIJLIL = LLJZIJLIL();
        if (interfaceC734140SkDLLJZIJLIL != null) {
            interfaceC734140SkDLLJZIJLIL.LJJJJZ();
        }
        this.f.getStickerInfo().getStickers().clear();
        LLJLLL().LJJJJZ();
        ((C0S5Q) this.p.getValue()).be0();
    }

    @Override // X.AbstractC2201941Azt
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.u) {
            this.w = null;
            LLL(z);
        } else {
            this.w = Boolean.valueOf(z);
        }
    }

    public final void LLL(boolean z) {
        if (z) {
            InterfaceC719780S5d interfaceC719780S5d = (InterfaceC719780S5d) this.C.getValue();
            if (interfaceC719780S5d != null) {
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
                interfaceC719780S5d.VP0(this, (FrameLayout) view);
            }
            C721580SCb c721580SCb = this.n;
            if (c721580SCb != null && c721580SCb.getRenderRect().width() != 0.0f) {
                LLLFF(c721580SCb.getRenderRect());
            }
        }
    }

    public final Pair<Float, Float> LLJLIL(BaseStickerModel baseStickerModel) {
        float fLIZIZ;
        float fLJ;
        StickerContainer stickerContainer = null;
        if (C0S4R.LIZ()) {
            fLIZIZ = LLJLLL().LJJIIZI().LJIILL(baseStickerModel.getCenterX());
        } else {
            float centerX = baseStickerModel.getCenterX();
            StickerContainer stickerContainer2 = this.x;
            if (stickerContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStickerContainer");
                stickerContainer2 = null;
            }
            fLIZIZ = C734770SlE.LIZIZ(centerX, stickerContainer2);
        }
        if (C0S4R.LIZ()) {
            fLJ = LLJLLL().LJJIIZI().LJIILIIL(baseStickerModel.getCenterY());
        } else {
            float centerY = baseStickerModel.getCenterY();
            StickerContainer stickerContainer3 = this.x;
            if (stickerContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStickerContainer");
            } else {
                stickerContainer = stickerContainer3;
            }
            fLJ = C734770SlE.LJ(centerY, stickerContainer);
        }
        return TuplesKt.to(Float.valueOf(fLIZIZ), Float.valueOf(fLJ));
    }

    public final void LLLFF(RectF rectF) {
        Float fValueOf;
        InterfaceC719780S5d interfaceC719780S5d;
        List<View> listXs;
        RectF renderRect;
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        if (getActivity() == null) {
            return;
        }
        RectF rectF2 = new RectF(rectF);
        InterfaceC719780S5d interfaceC719780S5d2 = (InterfaceC719780S5d) this.C.getValue();
        if (interfaceC719780S5d2 != null) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            interfaceC719780S5d2.HE0(rectF2, (FrameLayout) view, this.e, getUserVisibleHint());
            interfaceC719780S5d2.LJJIJLIJ();
            if (getActivity() != null) {
                C721580SCb c721580SCb = this.n;
                if (c721580SCb != null && (renderRect = c721580SCb.getRenderRect()) != null) {
                    fValueOf = Float.valueOf(renderRect.width());
                } else {
                    fValueOf = null;
                }
                if (!Intrinsics.areEqual(fValueOf, 0.0f) && (interfaceC719780S5d = (InterfaceC719780S5d) this.C.getValue()) != null && (listXs = interfaceC719780S5d.Xs()) != null) {
                    for (View view2 : listXs) {
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.interact.view.InteractStickerBaseView");
                        InteractStickerStruct interactStickerStruct = ((C742870SyI) view2).getInteractStickerStruct();
                        if (interactStickerStruct != null) {
                            Integer num = interactStickerStruct.imageIndex;
                            int i = this.e;
                            if (num != null && num.intValue() == i) {
                                C620802Nn.LIZ(new ALambdaS542S0200000_17(this, view2, 17));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r14v2, types: [X.1HWw, java.lang.Float, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2] */
    @Override // X.AbstractC721500SBt, X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Boolean bool = null;
        if (!this.u) {
            this.u = true;
            C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 107), 3);
            AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 345));
            Context contextRequireSceneContext = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            C728730SbU c728730SbU = new C728730SbU(contextRequireSceneContext);
            ViewGroup viewGroup = this.k;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            viewGroup.addView(c728730SbU);
            Context contextRequireSceneContext2 = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
            C2363421HWv c2363421HWv = new C2363421HWv(contextRequireSceneContext2, new ALambdaS848S0100000_17(this, 158));
            StickerContainer stickerContainer = this.x;
            if (stickerContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStickerContainer");
                stickerContainer = null;
            }
            stickerContainer.addView(c2363421HWv);
            ?? r14 = 0;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C743890Szw(c728730SbU, null, null, null, 58), c2363421HWv, new C728300San(LLJLLL()), new C728310Sao(new ALambdaS848S0100000_17(this, 159), new ALambdaS848S0100000_17(this, BalanceExecutionNormalLow.ID)));
            Context contextRequireSceneContext3 = requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext3, "requireSceneContext(...)");
            arrayListArrayListOf.add(new AdsorptionInterceptor(contextRequireSceneContext3, null, new ALambdaS848S0100000_17(this, 156)));
            InterfaceC733950Sju interfaceC733950SjuLLJLLL = LLJLLL();
            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 106);
            StickerContainer stickerContainer2 = this.x;
            if (stickerContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newStickerContainer");
                stickerContainer2 = null;
            }
            interfaceC733950SjuLLJLLL.LJJIJIIJIL(new C736370Sno(arrayListArrayListOf, aLambdaS901S0100000_17, r14, stickerContainer2, C019R.LIZ(), r14, r14, new ALambdaS848S0100000_17(this, 157), r14, r14, r14, r14, ExtensionKt.LJIIJ(), r14, r14, 507364), null);
            ((C0SCT) this.q.getValue()).Q01().observe(this, new AObjectS287S0100000_17(this, 20));
            ((C0SZ5) this.r.getValue()).Lz0().observe(this, new AObjectS286S0100000_16(this, 131));
            bool = r14;
        }
        Boolean bool2 = this.w;
        if (bool2 != null) {
            LLL(bool2.booleanValue());
        }
        this.w = bool;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.k;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0yk_res_0x7f0aaf56);
        ViewGroup viewGroup3 = this.k;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup2 = viewGroup3;
        }
        this.f11783m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.b8n);
        View viewRequireViewById = requireViewById(R.id.r4h);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.x = (StickerContainer) viewRequireViewById;
    }

    public final void LLJJJ(Effect sticker, String str) {
        String[] strArr;
        int iLJJIII;
        float[] fArrPj1;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!LLJLLL().LJIILL()) {
            C0SXE.LIZ(null, "PreviewImageItemScene#addSticker");
            return;
        }
        if (str != null) {
            strArr = new String[]{str};
        } else {
            strArr = null;
        }
        C0SD9 c0sd9Uo0 = LLJLLIL().uo0();
        if (c0sd9Uo0 != null && (iLJJIII = c0sd9Uo0.LJJIII(sticker.getUnzipPath(), strArr, null)) >= 0 && (fArrPj1 = LLJLLIL().pj1(iLJJIII)) != null) {
            float f = fArrPj1[0];
            float f2 = fArrPj1[1];
            float f3 = fArrPj1[2];
            float f4 = fArrPj1[3];
            C0SZ4 c0sz4 = (C0SZ4) this.s.getValue();
            FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
            C733290Siq c733290SiqLIZIZ = this.i.LIZIZ.LIZIZ(f3, f4, 0.0f, 0.0f, f, f2, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0, 0, 0, 0, true, true, true, true, true, true, false, false, true, true, true, null, CollectionsKt__CollectionsKt.emptyList());
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(iLJJIII);
            infoStickerBizModel.setPath(sticker.getUnzipPath());
            infoStickerBizModel.setStickerId(sticker.getEffectId());
            infoStickerBizModel.setInfoStickerType(0);
            infoStickerBizModel.setExtras(strArr);
            c0sz4.AV(0, fragmentActivityLJ, c733290SiqLIZIZ, infoStickerBizModel, "", this.i.LIZ);
        }
        C0SD9 c0sd9Uo02 = LLJLLIL().uo0();
        if (c0sd9Uo02 != null) {
            c0sd9Uo02.LJJJI(null, false);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1e6f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C721580SCb c721580SCb = new C721580SCb(context);
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        c721580SCb.setData(this.f);
        c721580SCb.setPreview(this.f11784t);
        c721580SCb.setImageLoadSuccessListener(new C0SCV() { // from class: X.0SCR
            @Override // X.C0SCV
            public final void LIZ(RectF renderRect, RectF originRectF) {
                Intrinsics.checkNotNullParameter(renderRect, "renderRect");
                Intrinsics.checkNotNullParameter(originRectF, "originRectF");
                long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(originRectF.width());
                sb.append(" * ");
                sb.append(originRectF.height());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(renderRect.width());
                sb2.append(" * ");
                sb2.append(renderRect.height());
                ImagesProcessMonitor.LIZJ("images_edit_process_client_rendering", jCurrentTimeMillis, 0, strRelease, StringBuilderCache.release(sb2), 12);
                this.LLLFF(renderRect);
                this.h.LIZIZ();
            }
        });
        this.n = c721580SCb;
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        viewGroup.addView(this.n, 0);
        ViewGroup viewGroup2 = this.k;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup2;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    public final void LLJJIJIL(String effectId, String path, int i, int i2, StickerMobParams stickerMobParams) {
        Integer numAddImageSticker;
        int iIntValue;
        float[] fArrPj1;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!LLJLLL().LJIILL()) {
            C0SXE.LIZ(null, "PreviewImageItemScene#addImageSticker");
            return;
        }
        float[] fArrLIZ = C1AR2.LIZ(i, i2);
        float f = fArrLIZ[0];
        float f2 = fArrLIZ[1];
        ScaleRectF scaleRectFB6 = LLJLLIL().B6();
        float f3 = scaleRectFB6.a % 360.0f;
        if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(-f3, scaleRectFB6.centerX(), scaleRectFB6.centerY());
        matrix.mapRect(scaleRectFB6);
        float fWidth = f / scaleRectFB6.width();
        float fHeight = f2 / scaleRectFB6.height();
        float f4 = 2;
        float fWidth2 = (scaleRectFB6.width() - f) / f4;
        float fHeight2 = (scaleRectFB6.height() - f2) / f4;
        float fWidth3 = fWidth2 / scaleRectFB6.width();
        float fHeight3 = fHeight2 / scaleRectFB6.height();
        C0SD9 c0sd9Uo0 = LLJLLIL().uo0();
        if (c0sd9Uo0 != null && (numAddImageSticker = c0sd9Uo0.addImageSticker(path, fWidth3, fHeight3, fWidth, fHeight)) != null && (iIntValue = numAddImageSticker.intValue()) >= 0 && (fArrPj1 = LLJLLIL().pj1(iIntValue)) != null) {
            float f5 = fArrPj1[0];
            float f6 = fArrPj1[1];
            float f7 = fArrPj1[2];
            float f8 = fArrPj1[3];
            C0SZ4 c0sz4 = (C0SZ4) this.s.getValue();
            FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(this);
            C733290Siq c733290SiqLIZIZ = this.i.LIZIZ.LIZIZ(f7, f8, 0.0f, 0.0f, f5, f6, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0, 0, 0, 0, true, true, true, true, true, true, false, false, true, true, true, null, CollectionsKt__CollectionsKt.emptyList());
            InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
            infoStickerBizModel.setIndex(iIntValue);
            infoStickerBizModel.setPath(path);
            infoStickerBizModel.setStickerId(effectId);
            infoStickerBizModel.setInfoStickerType(11);
            c0sz4.AV(0, fragmentActivityLJ, c733290SiqLIZIZ, infoStickerBizModel, "", this.i.LIZ).i = stickerMobParams;
        }
        C0SD9 c0sd9Uo02 = LLJLLIL().uo0();
        if (c0sd9Uo02 != null) {
            c0sd9Uo02.LJJJI(null, false);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreviewImageItemScene(int i, ImageEditBean imageEditBean, InterfaceC726790SWc gestureService, C0SCW callback, C0SCS config, Function2<? super AlsComponentBuilder, ? super AbstractC2274651Dts, Unit> registerExternalComponents) {
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registerExternalComponents, "registerExternalComponents");
        this.e = i;
        this.f = imageEditBean;
        this.g = gestureService;
        this.h = callback;
        this.i = config;
        this.j = registerExternalComponents;
        this.o = GamoraAlsExtKt.LIZ(this, C0S7H.class);
        this.p = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
        this.q = GamoraAlsExtKt.LIZ(this, C0SCT.class);
        this.r = GamoraAlsExtKt.LIZ(this, C0SZ5.class);
        this.s = GamoraAlsExtKt.LIZ(this, C0SZ4.class);
        this.f11784t = true;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 155));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 161));
        this.z = GamoraAlsExtKt.LIZIZ(this, InterfaceC734140SkD.class);
        this.A = GamoraAlsExtKt.LIZIZ(this, InterfaceC737380SpR.class);
        this.B = GamoraAlsExtKt.LIZIZ(this, InterfaceC727360SYh.class);
        this.C = GamoraAlsExtKt.LIZIZ(this, InterfaceC719780S5d.class);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 154));
        this.E = true;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}

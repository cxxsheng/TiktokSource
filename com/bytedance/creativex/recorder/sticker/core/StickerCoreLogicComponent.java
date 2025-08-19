package com.bytedance.creativex.recorder.sticker.core;

import X.C0G6E;
import X.C0GDR;
import X.C0R3E;
import X.C0R66;
import X.C0R8K;
import X.C0RBT;
import X.C0RGB;
import X.C0RLK;
import X.C0RO2;
import X.C0RO4;
import X.C0RO5;
import X.C0RO8;
import X.C0ROA;
import X.C0ROB;
import X.C0ROC;
import X.C0RP8;
import X.C0RPX;
import X.C0RQX;
import X.C0RV0;
import X.C0RVE;
import X.C1HRF;
import X.C406090FpM;
import X.C533890Kq0;
import X.C680150QfK;
import X.C680170QfM;
import X.C681780Qhx;
import X.C689040Qtf;
import X.C694510R5y;
import X.C697770RIm;
import X.C699180RNx;
import X.C699190RNy;
import X.C699200RNz;
import X.C699290ROi;
import X.C699760RQd;
import X.C699860RQn;
import X.C700060RRh;
import X.C700220RRx;
import X.C701180RVp;
import X.HandlerC285110Azi;
import X.InterfaceC1826580xWX;
import X.InterfaceC2307171FCm;
import X.InterfaceC288860BDt;
import X.InterfaceC413960G4x;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC691960QyN;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import X.InterfaceC700130RRo;
import X.InterfaceC700170RRs;
import Y.ACallableS109S0200000_12;
import Y.AObjectS286S0100000_16;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.model.GameDuetResource;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public abstract class StickerCoreLogicComponent<API extends InterfaceC697230RGk> extends LogicComponent<API> implements InterfaceC697230RGk, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] I;
    public final C694510R5y<Effect> A;
    public final C694510R5y<Unit> B;
    public final C694510R5y<Long> C;
    public Boolean D;
    public final C694510R5y<C0R8K> E;
    public final PublishSubject<Pair<Effect, C533890Kq0>> F;
    public boolean G;
    public List<String> H;
    public final ObjectContainer a;
    public final AppCompatActivity b;
    public final IStickerMob c;
    public final InterfaceC687550QrG d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C0RPX g;
    public final CompositeDisposable h;
    public final Lazy i;
    public final Lazy j;
    public final C689040Qtf<Boolean> k;
    public final C699180RNx l;

    /* renamed from: m, reason: collision with root package name */
    public final C0RO2 f7491m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public C700220RRx q;
    public final C697770RIm r;
    public final C0RO4 s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Boolean> f7492t;
    public final C694510R5y<Boolean> u;
    public final C694510R5y<C0RGB> v;
    public final C694510R5y<Boolean> w;
    public final C681780Qhx x;
    public final C694510R5y<Boolean> y;
    public final C694510R5y<Boolean> z;

    public void A0(InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN stickerSelectedController) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerSelectedController, "stickerSelectedController");
    }

    public void X0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    public void Z0(List<? extends Effect> list) {
    }

    @Override // X.InterfaceC697230RGk
    public void Zs(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    public void b1(long j) {
    }

    @Override // X.InterfaceC697230RGk
    public void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // X.InterfaceC697230RGk
    public void t30(Effect effect) {
    }

    public void u0(C0RP8 c0rp8) {
        Intrinsics.checkNotNullParameter(c0rp8, "<this>");
    }

    @Override // X.InterfaceC697230RGk
    public void vy(String cancelScene) {
        Intrinsics.checkNotNullParameter(cancelScene, "cancelScene");
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y K41() {
        return this.C;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y Kf() {
        return this.f7492t;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y O8() {
        return this.v;
    }

    @Override // X.InterfaceC697230RGk
    public final C681780Qhx Pw0() {
        return this.x;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y U7() {
        return this.z;
    }

    public MessageCenter.Listener V0() {
        return this.s;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y eF() {
        return this.w;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y i8() {
        return this.A;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y kd() {
        return this.B;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y ln() {
        return this.y;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y n3() {
        return this.u;
    }

    @Override // X.InterfaceC697230RGk
    public final C694510R5y uh() {
        return this.E;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final C0ROC A() {
        return F0().l;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final HandlerC285110Azi C() {
        return F0().f12791m;
    }

    public final void W0() {
        F0().LIZLLL();
    }

    @Override // X.InterfaceC697230RGk
    public final void d9() {
        this.l.LIZ();
    }

    @Override // X.InterfaceC697230RGk
    public final FaceStickerBean getCurrentSticker() {
        return O0();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onPause() {
        super.onPause();
        d9();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        nb(true);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStop() {
        super.onStop();
        nb(false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700130RRo B() {
        return (InterfaceC700130RRo) this.n.getValue();
    }

    @Override // X.InterfaceC697230RGk
    public final C0RBT De() {
        return (C0RBT) this.p.getValue();
    }

    public final C699190RNy F0() {
        return (C699190RNy) this.i.getValue();
    }

    public final C0GDR I0() {
        return (C0GDR) this.f.getValue(this, I[1]);
    }

    @Override // X.InterfaceC697230RGk
    public final Observable<Pair<Effect, C533890Kq0>> J5() {
        Observable<Pair<Effect, C533890Kq0>> observableHide = this.F.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final IEffectController N0() {
        return this.d.l0().getEffectController();
    }

    public FaceStickerBean O0() {
        return C0RV0.LIZ(P0());
    }

    public final Effect P0() {
        return B().LJJJJIZL();
    }

    public final IMediaController Q0() {
        return this.d.l0().getMediaController();
    }

    public final InterfaceC692890Qzs T0() {
        return (InterfaceC692890Qzs) this.e.getValue(this, I[0]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final LifecycleOwner getLifecycleOwner() {
        return (LifecycleOwner) this.j.getValue();
    }

    @Override // X.InterfaceC697230RGk
    public final void kh() {
        N0().LJJJJZ(null);
    }

    @Override // X.InterfaceC697230RGk
    public final Effect qc() {
        return B().LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public InterfaceC691960QyN z() {
        return (InterfaceC691960QyN) this.o.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        this.h.clear();
        this.d.l0().getEffectController().LJJIIJ(new C0ROA() { // from class: X.0RO7
            @Override // X.C0ROA
            public final void onResult(String[] strArr) {
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public void onResume() {
        C0RO5 c0ro5;
        super.onResume();
        C699180RNx c699180RNx = this.l;
        c699180RNx.getClass();
        if (!C699180RNx.LIZLLL() && (c0ro5 = c699180RNx.LIZJ) != null && !c0ro5.CT()) {
            c0ro5.register();
        }
    }

    @Override // X.InterfaceC697230RGk
    public final void p7() {
        this.d.K21().observe(C0R66.LJIIIIZZ(this.a, this.b), new AObjectS286S0100000_16(this, 15));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerCoreLogicComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerCoreLogicComponent.class, "effectPlatform", "getEffectPlatform()Lcom/ss/android/ugc/tools/effectplatform/api/IEffectPlatformPrimitive;", 0);
        Reflection.property1(propertyReference1Impl2);
        I = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public void B0() {
        B().LJIIZILJ();
        if (Intrinsics.areEqual(T0().isRecording().getValue(), Boolean.FALSE)) {
            Jc("auto_open", true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo U0() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r4 = r5.O0()
            r3 = 0
            if (r4 == 0) goto L14
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = X.C700060RRh.LIZLLL(r5)
            if (r0 == 0) goto L5f
            java.lang.String r0 = r0.getResourceId()
        L11:
            r4.setResourceID(r0)
        L14:
            if (r4 == 0) goto L5c
            boolean r2 = X.C0RQY.LIZ(r4)
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = X.C700060RRh.LIZLLL(r5)
            boolean r0 = X.C0RQX.LJJIL(r0)
            if (r0 != 0) goto L2e
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = X.C700060RRh.LIZLLL(r5)
            boolean r0 = X.C0RQX.LJIIIIZZ(r0)
            if (r0 == 0) goto L5d
        L2e:
            r1 = 1
        L2f:
            X.0Ety r0 = r5.getApiComponent()
            com.ss.android.ugc.aweme.sticker.presenter.IStickerModule r0 = (com.ss.android.ugc.aweme.sticker.presenter.IStickerModule) r0
            java.util.List r0 = com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt.LIZ(r0)
            if (r0 == 0) goto L56
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L56
            java.util.ArrayList r3 = new java.util.ArrayList
            X.0Ety r0 = r5.getApiComponent()
            com.ss.android.ugc.aweme.sticker.presenter.IStickerModule r0 = (com.ss.android.ugc.aweme.sticker.presenter.IStickerModule) r0
            java.util.List r0 = com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt.LIZ(r0)
            if (r0 != 0) goto L53
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L53:
            r3.<init>(r0)
        L56:
            com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo r0 = new com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo
            r0.<init>(r4, r3, r2, r1)
            return r0
        L5c:
            r2 = 0
        L5d:
            r1 = 0
            goto L2f
        L5f:
            r0 = r3
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent.U0():com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0RNu] */
    public void a1() {
        final int size = this.d.vD0().LIZIZ().size() - 1;
        final Effect effect = (Effect) B().stickerChanges().LJIJJ().getValue();
        if (!C0RQX.LJJJJ(effect)) {
            return;
        }
        T0().hn(false);
        this.d.l0().getEffectController().LJJIIJ(new C699200RNz(new C0ROA(this) { // from class: X.0RNu
            public final /* synthetic */ StickerCoreLogicComponent<API> LIZ;

            @Override // X.C0ROA
            public final void onResult(final String[] strArr) {
                HandlerC285110Azi handlerC285110AziC = this.LIZ.C();
                final int i = size;
                final StickerCoreLogicComponent<API> stickerCoreLogicComponent = this.LIZ;
                final Effect effect2 = effect;
                handlerC285110AziC.post(new Runnable() { // from class: X.0RNs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList;
                        int i2 = i;
                        boolean z = false;
                        if (i2 >= 0 && i2 < stickerCoreLogicComponent.d.vD0().LIZIZ().size()) {
                            TimeSpeedModelExtension timeSpeedModelExtension = stickerCoreLogicComponent.d.vD0().LIZIZ().get(i);
                            String[] strArr2 = strArr;
                            Effect effect3 = effect2;
                            TimeSpeedModelExtension timeSpeedModelExtension2 = timeSpeedModelExtension;
                            if (strArr2 == null || strArr2.length == 0) {
                                z = true;
                            }
                            ArrayList arrayList2 = null;
                            if (!z) {
                                arrayList = new ArrayList(ArraysKt___ArraysKt.toList(strArr2));
                            } else {
                                arrayList = null;
                            }
                            timeSpeedModelExtension2.setBubbleText(arrayList);
                            if (C0RQX.LJIIL(effect3)) {
                                arrayList2 = arrayList;
                            }
                            timeSpeedModelExtension2.setARText(arrayList2);
                        }
                        stickerCoreLogicComponent.T0().hn(true);
                    }
                });
            }

            {
                this.LIZ = this;
            }
        }, T0(), C()));
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        B();
        this.k.observe(getLifecycleOwner(), new AObjectS286S0100000_16(this, 16));
        s0(true);
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 25));
        }
        this.d.od1().observe(getLifecycleOwner(), new AObjectS286S0100000_16(this, 21));
    }

    @Override // X.InterfaceC697230RGk
    public final void m80(Boolean bool) {
        this.D = bool;
    }

    public void s0(boolean z) {
        t0(z);
    }

    @Override // X.InterfaceC692400Qz5
    public final void LLLLLJLJLL(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        F0().LLLLLJLJLL(handler);
    }

    @Override // X.InterfaceC697230RGk
    public void NF(Effect effect) {
        getApiComponent().NF(null);
    }

    @Override // X.InterfaceC692400Qz5
    public final void c(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        F0().c(handler);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700170RRs findStickerHandler(Function1<? super InterfaceC700170RRs, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return F0().findStickerHandler(predicate);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final void D(C0ROC stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        F0().D(stickerView);
        stickerView.ES(new StickerViewStateListener(this) { // from class: X.0RGi
            public final /* synthetic */ StickerCoreLogicComponent<API> a;

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJIILLIIL() {
            }

            {
                this.a = this;
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LIZIZ(View stickerView2) {
                Intrinsics.checkNotNullParameter(stickerView2, "stickerView");
                this.a.y.LJI(Boolean.TRUE);
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJI(StickerViewStateListener.AnimateState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE) {
                    this.a.z.LJI(Boolean.FALSE);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJII(StickerViewStateListener.AnimateState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                if (state == StickerViewStateListener.AnimateState.BEFORE_ANIMATE) {
                    this.a.z.LJI(Boolean.TRUE);
                }
            }
        });
    }

    @Override // X.InterfaceC697230RGk
    public void nb(boolean z) {
        if (z) {
            N0().LJJLIIIJL(V0());
        } else {
            N0().LJJIFFI(V0());
        }
    }

    @Override // X.InterfaceC697230RGk
    public final void Ch(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            this.A.LJI(effect);
        } else {
            this.A.LJFF(effect);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // X.InterfaceC697230RGk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Q9(boolean r5) {
        /*
            r4 = this;
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = r4.P0()
            X.0QrG r0 = r4.d
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.vD0()
            java.lang.String r3 = r0.D
            if (r2 == 0) goto L5e
            java.util.List r0 = r2.getTags()
            if (r0 == 0) goto L5e
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L5e
            java.util.List r1 = r2.getTags()
            if (r1 == 0) goto L5e
            java.lang.String r0 = "strong_beat"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L5e
            X.0RPX r0 = r4.g
            kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> r0 = r0.LIZJ
            if (r0 == 0) goto L39
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r1 = r0.invoke(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L3b
        L39:
            java.lang.String r1 = ""
        L3b:
            com.ss.android.ugc.asve.recorder.effect.IEffectController r0 = r4.N0()
            r0.LJJJJZ(r1)
            if (r5 == 0) goto L5e
            r0 = 9
            kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = kotlin.jvm.internal.AFLambdaS371S0000000_16.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS371S0000000_16 r0 = (kotlin.jvm.internal.AFLambdaS371S0000000_16) r0
            X.0RRs r1 = r4.findStickerHandler(r0)
            boolean r0 = r1 instanceof X.C0RLK
            if (r0 != 0) goto L55
            r1 = 0
        L55:
            X.0RLK r1 = (X.C0RLK) r1
            if (r1 == 0) goto L5e
            X.0RRy r0 = r1.a
            r0.Ro(r2)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.recorder.sticker.core.StickerCoreLogicComponent.Q9(boolean):void");
    }

    public void t0(boolean z) {
        if (this.g.LJFF.LIZLLL) {
            InterfaceC413960G4x interfaceC413960G4xLIZIZ = B().LJJIJIIJIL().LIZIZ();
            FavoriteStickerFetcher favoriteStickerFetcher = new FavoriteStickerFetcher(LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 58)));
            Context applicationContext = this.b.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            interfaceC413960G4xLIZIZ.addCustomStickerCategory(new C406090FpM(favoriteStickerFetcher, applicationContext, z));
            c(new FavoriteViewStickerHandler(this.b, getLifecycleOwner(), (InterfaceC288860BDt) this.a.LJII(null, InterfaceC288860BDt.class), B(), this.c, (C0R3E) this.a.LJII(null, C0R3E.class), new ALambdaS953S0100000_16(this, (StickerCoreLogicComponent<InterfaceC697230RGk>) 0), new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 62), 128));
        }
    }

    public final void x0(InterfaceC700170RRs handler, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        F0().LIZ(handler, true);
    }

    @Override // X.InterfaceC697230RGk
    public void Fw0(Observable<PanelInfoModel> observable, boolean z) {
        final IStickerRepository iStickerRepositoryLJJIJIIJIL = B().LJJIJIIJIL();
        final C0G6E c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ();
        c0g6eLJIIIZ.LJIJ(true, true, null, B().getConfigure().LJII, null, false).observe(getLifecycleOwner(), new Observer<LiveDataWrapper<PanelInfoModel>>() { // from class: X.0RGV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PanelInfoModel panelInfoModel;
                String key;
                String categoryKey;
                LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
                if (liveDataWrapper != null && (panelInfoModel = (PanelInfoModel) liveDataWrapper.LIZ) != null) {
                    IStickerSource iStickerSource = c0g6eLJIIIZ;
                    StickerCoreLogicComponent<API> stickerCoreLogicComponent = this;
                    IStickerRepository iStickerRepository = iStickerRepositoryLJJIJIIJIL;
                    CategoryEffectModel categoryEffectModel = panelInfoModel.getCategoryEffectModel();
                    if (categoryEffectModel != null && (categoryKey = categoryEffectModel.getCategoryKey()) != null && categoryKey.length() != 0) {
                        CategoryEffectModel categoryEffectModel2 = panelInfoModel.getCategoryEffectModel();
                        if (categoryEffectModel2 != null) {
                            key = categoryEffectModel2.getCategoryKey();
                        } else {
                            return;
                        }
                    } else {
                        EffectCategoryModel effectCategoryModel = (EffectCategoryModel) CollectionsKt___CollectionsKt.firstOrNull((List) iStickerSource.LJFF());
                        if (effectCategoryModel == null) {
                            return;
                        } else {
                            key = effectCategoryModel.getKey();
                        }
                    }
                    if (key != null) {
                        iStickerSource.LJIJ(true, true, null, false, null, false).removeObserver(this);
                        stickerCoreLogicComponent.E0(iStickerRepository, iStickerSource, key);
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC697230RGk
    public void ID0(List<? extends Effect> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.G) {
            return;
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (objFirstOrNull != null) {
            this.x.LIZIZ.LJI(objFirstOrNull);
        }
        this.g.LJFF.LJJIIZ.invoke(new ALambdaS541S0200000_16(this, list, (List<? extends Effect>) 5));
        if (this.g.LIZ && C700060RRh.LIZLLL(this) == null) {
            this.x.LIZ.LJI(C0RV0.LIZJ(list));
        }
        this.G = z;
    }

    @Override // X.InterfaceC697230RGk
    public void Jc(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.c.LIZLLL().start();
        this.f7492t.LJI(Boolean.valueOf(z));
        if (z) {
            if (enterMethod.length() == 0) {
                IStickerMob.DefaultImpls.mobPropPanelShow$default(this.c, "main_panel", "click_entrance", null, 4, null);
            } else {
                IStickerMob.DefaultImpls.mobPropPanelShow$default(this.c, "main_panel", enterMethod, null, 4, null);
            }
        }
    }

    public void z0(FrameLayout stickerPanelContainer, InterfaceC2307171FCm onEffectShow) {
        Intrinsics.checkNotNullParameter(stickerPanelContainer, "stickerPanelContainer");
        Intrinsics.checkNotNullParameter(onEffectShow, "onEffectShow");
        c(this.r);
        C0RO8 c0ro8 = (C0RO8) this.a.LJIILIIL(null, C0RO8.class);
        if (c0ro8 != null) {
            C0RVE c0rveLIZ = c0ro8.LIZ(stickerPanelContainer);
            c0rveLIZ.getClass();
            getLifecycle().addObserver(c0rveLIZ);
            c(new C0RLK(c0rveLIZ));
            this.q = new C700220RRx(getLifecycleOwner(), B(), c0rveLIZ, new ALambdaS900S0100000_16(this, 24));
        }
    }

    @Override // X.InterfaceC697230RGk
    public void Jz0(FrameLayout stickerPanelContainer, InterfaceC2307171FCm onEffectTvShow) {
        Intrinsics.checkNotNullParameter(onEffectTvShow, "onEffectTvShow");
        Intrinsics.checkNotNullParameter(stickerPanelContainer, "stickerPanelContainer");
        z0(stickerPanelContainer, onEffectTvShow);
        C699190RNy c699190RNyF0 = F0();
        Iterator it = ((ArrayList) c699190RNyF0.h).iterator();
        while (it.hasNext()) {
            InterfaceC1826580xWX interfaceC1826580xWX = (InterfaceC1826580xWX) it.next();
            C0ROC c0roc = c699190RNyF0.l;
            if (c0roc != null) {
                c0roc.LIZIZ(interfaceC1826580xWX);
            }
        }
        InterfaceC700130RRo stickerDataManager = B();
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        C701180RVp c701180RVpLIZIZ = stickerDataManager.LJJIJIIJIL().LIZ().LIZIZ();
        if (this.d.vD0().k) {
            c701180RVpLIZIZ.LIZ(C699290ROi.LIZ);
        }
        u0(c701180RVpLIZIZ);
        c701180RVpLIZIZ.LIZIZ();
        A0(B(), z());
        W0();
        GameDuetResource gameDuetResource = this.d.vD0().A;
        if (gameDuetResource != null && gameDuetResource.getGameSticker() != null && !C699860RQn.LJIIJJI(gameDuetResource.getGameSticker())) {
            C700060RRh.LJIIIIZZ(this, gameDuetResource.getGameSticker());
        }
        this.B.LJI(null);
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0RIm] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0RO4] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0RO2] */
    public StickerCoreLogicComponent(Function1 function1, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = (AppCompatActivity) diContainer.LJII(null, AppCompatActivity.class);
        IStickerMob iStickerMob = (IStickerMob) diContainer.LJIILIIL(null, IStickerMob.class);
        this.c = iStickerMob == null ? C699760RQd.a : iStickerMob;
        InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.d = interfaceC687550QrG;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZ(diContainer, C0GDR.class);
        C0RPX c0rpx = new C0RPX(null);
        this.g = c0rpx;
        if (function1 != null) {
            function1.invoke(c0rpx);
        }
        this.h = new CompositeDisposable();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 59));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 60));
        this.k = interfaceC687550QrG.oS0();
        this.l = new C699180RNx(c0rpx.LJII, new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 63));
        this.f7491m = new C1HRF(interfaceC687550QrG.l0().getCameraController()) { // from class: X.0RO2
            public final ICameraController LIZ;

            @Override // X.C1HRF
            public final void LJI(float f) {
                this.LIZ.LLIL(f);
            }

            {
                Intrinsics.checkNotNullParameter(cameraService, "cameraService");
                this.LIZ = cameraService;
            }

            @Override // X.C1HRF
            public final void LIZJ(float[] quaternion, double d) {
                Intrinsics.checkNotNullParameter(quaternion, "quaternion");
                this.LIZ.LLJZ(quaternion, d);
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 64));
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 66));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((StickerCoreLogicComponent) this, 65));
        this.r = new InterfaceC700170RRs(this) { // from class: X.0RIm
            public final /* synthetic */ StickerCoreLogicComponent<InterfaceC697230RGk> a;

            @Override // X.InterfaceC700170RRs
            public final int getPriority() {
                return C700190RRu.LIZ();
            }

            {
                this.a = this;
            }

            @Override // X.InterfaceC700170RRs
            public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
                Bundle bundle;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                this.a.E.LJI(session);
                StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
                if (session instanceof C700330RSi) {
                    StickerCoreLogicComponent<InterfaceC697230RGk> stickerCoreLogicComponent = this.a;
                    C700330RSi session2 = (C700330RSi) session;
                    stickerCoreLogicComponent.getClass();
                    Intrinsics.checkNotNullParameter(session2, "session");
                    if (session2.LIZJ == RequestSource.MANUAL_SET && ((bundle = session2.LJ) == null || !bundle.getBoolean("share_from_green_screen_kit"))) {
                        stickerCoreLogicComponent.B().LJJIIJ();
                        Function0<Boolean> function0 = stickerCoreLogicComponent.g.LIZIZ;
                        if ((function0 == null || !function0.invoke().booleanValue()) && C0RQX.LJIIZILJ(session2.LIZ)) {
                            this.a.B0();
                        }
                    }
                }
                this.a.Q9(false);
                return stickerHandleResponseLIZ;
            }
        };
        this.s = new MessageCenter.Listener(this) { // from class: X.0RO4
            public final /* synthetic */ StickerCoreLogicComponent<InterfaceC697230RGk> a;

            {
                this.a = this;
            }

            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                this.a.D0(i, i2, i3, str);
            }
        };
        this.f7492t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        this.w = new C694510R5y<>();
        this.x = new C681780Qhx();
        this.y = new C694510R5y<>();
        this.z = new C694510R5y<>();
        this.A = new C694510R5y<>();
        new C694510R5y();
        this.B = new C694510R5y<>();
        this.C = new C694510R5y<>();
        this.E = new C694510R5y<>();
        PublishSubject<Pair<Effect, C533890Kq0>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.F = publishSubjectCreate;
    }

    public void E0(final IStickerRepository stickerRepository, final IStickerSource stickerSource, final String categoryKey) {
        Map<String, String> mapInvoke;
        Intrinsics.checkNotNullParameter(stickerRepository, "stickerRepository");
        Intrinsics.checkNotNullParameter(stickerSource, "stickerSource");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Function1<String, Map<String, String>> function1 = this.g.LJFF.LJJIJ;
        if (function1 != null) {
            mapInvoke = function1.invoke(categoryKey);
        } else {
            mapInvoke = null;
        }
        stickerSource.LJIJJ(mapInvoke, categoryKey, true, false).observe(getLifecycleOwner(), new Observer<LiveDataWrapper<CategoryEffectModel>>() { // from class: X.0ROD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CategoryEffectModel categoryEffectModel;
                LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
                if (liveDataWrapper != null && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null) {
                    IStickerSource iStickerSource = stickerSource;
                    String str = categoryKey;
                    StickerCoreLogicComponent<API> stickerCoreLogicComponent = this;
                    IStickerRepository iStickerRepository = stickerRepository;
                    iStickerSource.LJIJJ(null, str, true, false).removeObserver(this);
                    if (stickerCoreLogicComponent.g.LJIIJJI) {
                        stickerCoreLogicComponent.ID0(categoryEffectModel.getEffects(), false);
                    }
                    stickerCoreLogicComponent.Z0(categoryEffectModel.getEffects());
                    if (stickerCoreLogicComponent.A() != null) {
                        Task.callInBackground(new ACallableS109S0200000_12(((C699650RPs) C0R63.LIZJ(stickerCoreLogicComponent.a, stickerCoreLogicComponent.b).get(C699650RPs.class)).Yk1(iStickerRepository.LJIIJ(), categoryEffectModel.getCategory_key(), stickerCoreLogicComponent.I0()), categoryEffectModel, 0));
                    }
                }
            }
        });
    }

    public final void D0(int i, int i2, int i3, String str) {
        Iterator<C0ROB> it = F0().i.iterator();
        while (it.hasNext()) {
            it.next().onMessageReceived(i, i2, i3, str);
        }
        this.F.onNext(TuplesKt.to(P0(), new C533890Kq0(i, i2, i3, str)));
    }
}

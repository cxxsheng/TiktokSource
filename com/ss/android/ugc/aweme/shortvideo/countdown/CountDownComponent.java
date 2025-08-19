package com.ss.android.ugc.aweme.shortvideo.countdown;

import X.AbstractC2274651Dts;
import X.C08I5;
import X.C0GY5;
import X.C0R03;
import X.C0RBX;
import X.C2268861DkX;
import X.C2274291DtI;
import X.C2311311FSk;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680730QgG;
import X.C681690Qho;
import X.C689320Qu7;
import X.C690720QwN;
import X.C690770QwS;
import X.C692300Qyv;
import X.C694510R5y;
import X.C703150RbK;
import X.InterfaceC2311341FSn;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC692690QzY;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownComponent;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootmode.RecordFlowControlShootMode;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CountDownComponent extends LogicComponent<InterfaceC692690QzY> implements InterfaceC692690QzY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680730QgG h;
    public final C689320Qu7 i;
    public final C681690Qho j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12375m;
    public final Lazy n;
    public final C694510R5y<Integer> o;
    public int p;
    public C2311311FSk q;
    public boolean r;
    public final C694510R5y s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12376t;
    public final Lazy u;
    public CountdownShootMode v;
    public final C690720QwN w;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC692690QzY
    public final int By() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC692690QzY
    public final C694510R5y vt() {
        return this.s;
    }

    @Override // X.InterfaceC692690QzY
    public final boolean Ym() {
        if (s0() && this.v == CountdownShootMode.RECORD) {
            return true;
        }
        return false;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.c.getValue(this, x[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, x[2]);
    }

    @Override // X.InterfaceC692690QzY
    public final boolean pR() {
        if (s0() && this.v == CountdownShootMode.PHOTO) {
            return true;
        }
        return false;
    }

    public final boolean s0() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final C0R03 t0() {
        return (C0R03) this.i.getValue(this, x[6]);
    }

    public final InterfaceC692890Qzs u0() {
        return (InterfaceC692890Qzs) this.d.getValue(this, x[1]);
    }

    public final InterfaceC690730QwO x0() {
        return (InterfaceC690730QwO) this.g.getValue(this, x[4]);
    }

    public final InterfaceC687510QrC z0() {
        return (InterfaceC687510QrC) this.l.getValue(this, x[9]);
    }

    @Override // X.InterfaceC692690QzY
    public final boolean UY0() {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ != null) {
            return C703150RbK.LIZIZ(navigationSceneLIZ, C2311311FSk.class);
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvD11;
        super.onCreate();
        InterfaceC687510QrC interfaceC687510QrCZ0 = z0();
        if (interfaceC687510QrCZ0 != null && (c692300QyvD11 = interfaceC687510QrCZ0.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 171));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CountDownComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CountDownComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CountDownComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CountDownComponent.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CountDownComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CountDownComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CountDownComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CountDownComponent.class, "commentStickerComponent", "getCommentStickerComponent()Lcom/ss/android/ugc/aweme/commentsticker/CommentStickerComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CountDownComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(CountDownComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(CountDownComponent.class, "aigcEffectApi", "getAigcEffectApi()Lcom/ss/android/ugc/gamora/recorder/aigc/AIGCEffectApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0QwN] */
    public CountDownComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.h = new C680730QgG(diContainer);
        this.i = new C689320Qu7(diContainer);
        this.j = new C681690Qho(diContainer);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f12375m = C680170QfM.LIZIZ(diContainer, C0RBX.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 444));
        C694510R5y<Integer> c694510R5y = new C694510R5y<>();
        this.o = c694510R5y;
        this.s = c694510R5y;
        this.f12376t = new MutableLiveData<>();
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(496));
        this.v = CountdownShootMode.INITIAL;
        this.w = new InterfaceC2311341FSn() { // from class: X.0QwN
            @Override // X.InterfaceC2311341FSn
            public final CountdownShootMode LJ() {
                if (this.LIZ.s0()) {
                    CountDownComponent countDownComponent = this.LIZ;
                    if (countDownComponent.v == CountdownShootMode.INITIAL) {
                        InterfaceC687510QrC interfaceC687510QrCZ0 = countDownComponent.z0();
                        if (interfaceC687510QrCZ0 != null && interfaceC687510QrCZ0.pY()) {
                            this.LIZ.v = CountdownShootMode.PHOTO;
                        } else {
                            this.LIZ.v = CountdownShootMode.RECORD;
                        }
                    }
                    return this.LIZ.v;
                }
                return CountdownShootMode.INITIAL;
            }

            @Override // X.InterfaceC2311341FSn
            public final void LJII() {
                if (this.LIZ.a.getActivity() == null) {
                    return;
                }
                LJIIIIZZ(true, true);
                InterfaceC690730QwO interfaceC690730QwOX0 = this.LIZ.x0();
                if (interfaceC690730QwOX0 != null) {
                    interfaceC690730QwOX0.Tv0(false);
                }
                this.LIZ.u0().Wj(true);
                CountDownComponent countDownComponent = this.LIZ;
                C0RBX c0rbx = (C0RBX) countDownComponent.f12375m.getValue(countDownComponent, CountDownComponent.x[10]);
                if (c0rbx != null) {
                    c0rbx.EN0(this.LIZ.p);
                }
            }

            @Override // X.InterfaceC2311341FSn
            public final void LIZ() {
                NavigationScene navigationSceneLIZ;
                if (this.LIZ.a.getActivity() == null) {
                    return;
                }
                boolean zLJJJ = this.LIZ.getShortVideoContext().LJJJ();
                LJIIIIZZ(zLJJJ, zLJJJ);
                this.LIZ.u0().Wj(false);
                InterfaceC690730QwO interfaceC690730QwOX0 = this.LIZ.x0();
                if (interfaceC690730QwOX0 != null) {
                    interfaceC690730QwOX0.Qb(true);
                }
                this.LIZ.getCameraApiComponent().gR(new C704130Rcu(true, false, false));
                CountDownComponent countDownComponent = this.LIZ;
                C2311311FSk c2311311FSk = countDownComponent.q;
                if (c2311311FSk != null && (navigationSceneLIZ = C0GY5.LIZ(countDownComponent.a)) != null) {
                    navigationSceneLIZ.remove(c2311311FSk);
                }
            }

            @Override // X.InterfaceC2311341FSn
            public final boolean LIZIZ() {
                CameraShootMode cameraShootModeD2;
                CameraShootMode cameraShootModeD22;
                CameraShootMode cameraShootModeD23;
                CameraShootMode cameraShootModeD24;
                if (this.LIZ.s0()) {
                    InterfaceC687510QrC interfaceC687510QrCZ0 = this.LIZ.z0();
                    CameraShootMode cameraShootModeD25 = null;
                    if (interfaceC687510QrCZ0 != null) {
                        cameraShootModeD2 = interfaceC687510QrCZ0.d2();
                    } else {
                        cameraShootModeD2 = null;
                    }
                    if (cameraShootModeD2 != CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND) {
                        InterfaceC687510QrC interfaceC687510QrCZ02 = this.LIZ.z0();
                        if (interfaceC687510QrCZ02 != null) {
                            cameraShootModeD22 = interfaceC687510QrCZ02.d2();
                        } else {
                            cameraShootModeD22 = null;
                        }
                        if (cameraShootModeD22 != CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND) {
                            InterfaceC687510QrC interfaceC687510QrCZ03 = this.LIZ.z0();
                            if (interfaceC687510QrCZ03 != null) {
                                cameraShootModeD23 = interfaceC687510QrCZ03.d2();
                            } else {
                                cameraShootModeD23 = null;
                            }
                            if (cameraShootModeD23 != CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND) {
                                InterfaceC687510QrC interfaceC687510QrCZ04 = this.LIZ.z0();
                                if (interfaceC687510QrCZ04 != null) {
                                    cameraShootModeD24 = interfaceC687510QrCZ04.d2();
                                } else {
                                    cameraShootModeD24 = null;
                                }
                                if (cameraShootModeD24 != CameraShootMode.SHOOT_MODE_COMBINE) {
                                    InterfaceC687510QrC interfaceC687510QrCZ05 = this.LIZ.z0();
                                    if (interfaceC687510QrCZ05 != null) {
                                        cameraShootModeD25 = interfaceC687510QrCZ05.d2();
                                    }
                                    if (cameraShootModeD25 != CameraShootMode.SHOOT_MODE_SPLIT) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC2311341FSn
            public final void close(boolean z) {
                this.LIZ.cy(false, z);
            }

            @Override // X.InterfaceC2311341FSn
            public final void LJI(int i) {
                CountDownComponent countDownComponent = this.LIZ;
                countDownComponent.p = i;
                countDownComponent.o.LJI(Integer.valueOf(i));
            }

            @Override // X.InterfaceC2311341FSn
            public final void LIZLLL(CountdownShootMode shootMode) {
                Intrinsics.checkNotNullParameter(shootMode, "shootMode");
                if (this.LIZ.s0()) {
                    this.LIZ.v = shootMode;
                    if (RecordCameraFlowRefactor.LIZJ()) {
                        RecordFlowControlShootMode.Companion.getClass();
                        RecordFlowControlShootMode recordFlowControlShootModeLIZIZ = C690750QwQ.LIZIZ(shootMode);
                        if (recordFlowControlShootModeLIZIZ != null) {
                            CountDownComponent countDownComponent = this.LIZ;
                            InterfaceC690800QwV interfaceC690800QwV = (InterfaceC690800QwV) countDownComponent.findReadyComponent(countDownComponent, InterfaceC690800QwV.class);
                            if (interfaceC690800QwV != null) {
                                interfaceC690800QwV.ve1(recordFlowControlShootModeLIZIZ, true);
                            }
                        }
                    }
                }
            }

            @Override // X.InterfaceC2311341FSn
            public final void LIZJ(boolean z) {
                boolean z2 = !z;
                this.LIZ.getCameraApiComponent().gR(new C704130Rcu(z2, false, false));
                InterfaceC690730QwO interfaceC690730QwOX0 = this.LIZ.x0();
                if (interfaceC690730QwOX0 != null) {
                    interfaceC690730QwOX0.Qb(z2);
                }
                CountDownComponent countDownComponent = this.LIZ;
                C681690Qho c681690Qho = countDownComponent.j;
                KProperty<Object>[] kPropertyArr = CountDownComponent.x;
                InterfaceC683730Ql6 interfaceC683730Ql6 = (InterfaceC683730Ql6) c681690Qho.getValue(countDownComponent, kPropertyArr[7]);
                if (interfaceC683730Ql6 != null) {
                    interfaceC683730Ql6.S9();
                }
                CountDownComponent countDownComponent2 = this.LIZ;
                InterfaceC683730Ql6 interfaceC683730Ql62 = (InterfaceC683730Ql6) countDownComponent2.j.getValue(countDownComponent2, kPropertyArr[7]);
                if (interfaceC683730Ql62 != null) {
                    interfaceC683730Ql62.LIZ(true);
                }
                if (this.LIZ.s0() && RecordCameraFlowRefactor.LIZJ() && LIZIZ() && z) {
                    C690750QwQ c690750QwQ = RecordFlowControlShootMode.Companion;
                    CountdownShootMode countdownShootMode = this.LIZ.v;
                    c690750QwQ.getClass();
                    RecordFlowControlShootMode recordFlowControlShootModeLIZIZ = C690750QwQ.LIZIZ(countdownShootMode);
                    if (recordFlowControlShootModeLIZIZ != null) {
                        CountDownComponent countDownComponent3 = this.LIZ;
                        InterfaceC690800QwV interfaceC690800QwV = (InterfaceC690800QwV) countDownComponent3.findReadyComponent(countDownComponent3, InterfaceC690800QwV.class);
                        if (interfaceC690800QwV != null) {
                            interfaceC690800QwV.ve1(recordFlowControlShootModeLIZIZ, true);
                        }
                    }
                }
            }

            public final void LJIIIIZZ(boolean z, boolean z2) {
                ((ICaptureSessionProtoService) this.LIZ.n.getValue()).getEffectController().LJJIJIIJIL(z);
                ((ICaptureSessionProtoService) this.LIZ.n.getValue()).getEffectController().pauseEffectAudio(z2);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00d1  */
            @Override // X.InterfaceC2311341FSn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(int r20, long r21) {
                /*
                    Method dump skipped, instructions count: 525
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C690720QwN.LJFF(int, long):void");
            }
        };
    }

    @Override // X.InterfaceC692690QzY
    public final void cy(boolean z, boolean z2) {
        Effect currentEffect;
        InterfaceC688630Qt0 interfaceC688630Qt0;
        C694510R5y c694510R5yU7;
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ == null) {
            return;
        }
        if (z && (interfaceC688630Qt0 = (InterfaceC688630Qt0) this.h.getValue(this, x[5])) != null && (c694510R5yU7 = interfaceC688630Qt0.U7()) != null && Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
            InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) this.h.getValue(this, x[5]);
            if (interfaceC688630Qt02 != null) {
                currentEffect = interfaceC688630Qt02.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (AsyncAIEffectUtils.LIZ.LIZ(currentEffect, C2274291DtI.LJ(this), getShortVideoContext(), null, true, false) == 1) {
                return;
            }
            C0RBX c0rbx = (C0RBX) this.f12375m.getValue(this, x[10]);
            if (c0rbx != null && c0rbx.p10("count down")) {
                return;
            }
            if (!C703150RbK.LIZIZ(navigationSceneLIZ, C2311311FSk.class)) {
                if (getShortVideoContext().b.q) {
                    IMediaController.DefaultImpls.stopPrePlay$default(((ICaptureSessionProtoService) this.n.getValue()).getMediaController(), null, 1, null);
                    this.r = getShortVideoContext().b.q;
                    getShortVideoContext().b.q = false;
                }
                C0R03 c0r03T0 = t0();
                if (c0r03T0 != null) {
                    C690770QwS.LIZ(c0r03T0, true);
                }
                C0R03 c0r03T02 = t0();
                if (c0r03T02 != null) {
                    c0r03T02.t5(false);
                }
                this.f12376t.setValue(Boolean.TRUE);
                C2311311FSk c2311311FSk = new C2311311FSk(this.w, (InterfaceC688550Qss) this.f.getValue(this, x[3]));
                this.q = c2311311FSk;
                Intrinsics.checkNotNull(c2311311FSk);
                C2268861DkX c2268861DkX = new C2268861DkX();
                c2268861DkX.LIZ = true;
                c2268861DkX.LIZJ = new C08I5() { // from class: X.08I4
                    @Override // X.C08I5, X.AbstractC2275221Dun
                    public final Animator LJII(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2) {
                        if (c2275191Duk == null) {
                            return new AnimatorSet();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, c2275191Duk.LIZ.getMeasuredHeight());
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c2275191Duk, 163));
                        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat.setDuration(250L);
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        return valueAnimatorOfFloat;
                    }
                };
                navigationSceneLIZ.LLLILZLLLI(c2311311FSk, c2268861DkX.LIZ());
                return;
            }
        }
        if (C703150RbK.LIZIZ(navigationSceneLIZ, C2311311FSk.class)) {
            navigationSceneLIZ.onBackPressed();
            C0R03 c0r03T03 = t0();
            if (c0r03T03 != null) {
                C690770QwS.LIZ(c0r03T03, false);
            }
            C0R03 c0r03T04 = t0();
            if (c0r03T04 != null) {
                c0r03T04.t5(true);
            }
            if (!z2 && this.r) {
                ((ICaptureSessionProtoService) this.n.getValue()).getMediaController().LJJIIJ();
                getShortVideoContext().b.q = true;
                this.r = false;
            }
            this.f12376t.setValue(Boolean.FALSE);
        }
    }
}

package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.AbstractC2274651Dts;
import X.C0GMM;
import X.C0GPA;
import X.C0GR3;
import X.C0GRI;
import X.C0GX3;
import X.C2274291DtI;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC688550Qss;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.view.KeyEvent;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessPreloadImageCheckEffectOpt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS1S2001000_9;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class LoraPortraitManagerUIComponent extends UIStateComponent<C0GRI, C0GPA, C0GMM> implements InterfaceC680210QfQ, C0GRI, C0GR3 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13960m;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C694510R5y<Unit> d;
    public final C694510R5y<LoraPortraitChangeEvent> e;
    public final C694510R5y<Unit> f;
    public final Function0<C0GPA> g;
    public final Function0<C0GMM> h;
    public final Lazy i;
    public final C680160QfL j;
    public final C680160QfL k;
    public int l;

    @Override // X.C0GRI
    public final C694510R5y Hr0() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GPA> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GMM> getSceneActions() {
        return this.h;
    }

    @Override // X.C0GRI
    public final C694510R5y y8() {
        return this.e;
    }

    public final AICreationLoraPortraitManageParams t0() {
        return (AICreationLoraPortraitManageParams) this.k.getValue(this, f13960m[1]);
    }

    public final LoraPortraitManagerUIScene u0() {
        return (LoraPortraitManagerUIScene) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ComponentCallbacks2 componentCallbacks2RequireActivity = this.a.requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.LJJIJIIJIL(this);
        }
        EventBus.getDefault().unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LoraPortraitManagerUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LoraPortraitManagerUIComponent.class, "activityBusinessParams", "getActivityBusinessParams()Lcom/ss/android/ugc/gamora/recorder/aicreation/portrait/AICreationLoraPortraitManageParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        f13960m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void s0() {
        Class<?> cls;
        IActivityNameService iActivityNameServiceClassnameService;
        Activity activity = u0().getActivity();
        Class<? extends Activity> aICreationLoraPortraitActivity = null;
        if (activity != null) {
            cls = activity.getClass();
        } else {
            cls = null;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iActivityNameServiceClassnameService = orNull.classnameService()) != null) {
            aICreationLoraPortraitActivity = iActivityNameServiceClassnameService.getAICreationLoraPortraitActivity();
        }
        if (Intrinsics.areEqual(cls, aICreationLoraPortraitActivity)) {
            C2274291DtI.LJ(this).finish();
        } else if (this.l != -1) {
            this.a.remove(u0(), this.l);
            this.l = -1;
        } else {
            this.a.remove(u0());
        }
        this.f.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        Boolean bool;
        int iIntValue;
        AiProfileModelResponse aiProfileModelResponse;
        Integer remainingTimes;
        String str;
        AiProfileModelResponse aiProfileModelResponse2;
        AiPortraitModelStruct model;
        int iIntValue2;
        String str2;
        AiProfileModelResponse aiProfileModelResponse3;
        Integer remainingTimes2;
        C0GX3 c0gx3;
        super.onCreate();
        EventBus.getDefault().register(this);
        if (this.c.LIZLLL(InterfaceC684500QmL.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC684500QmL.class, new ALambdaS893S0100000_9(this, 1101));
        }
        if (this.c.LIZLLL(InterfaceC688550Qss.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC688550Qss.class, new ALambdaS893S0100000_9(this, 1102));
        }
        ComponentCallbacks2 activity = u0().getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LJL(this);
        }
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = t0();
        String str3 = "";
        if (aICreationLoraPortraitManageParamsT0 != null && (aiProfileModelResponse2 = aICreationLoraPortraitManageParamsT0.a) != null && (model = aiProfileModelResponse2.getModel()) != null) {
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT02 = t0();
            if (aICreationLoraPortraitManageParamsT02 != null && (aiProfileModelResponse3 = aICreationLoraPortraitManageParamsT02.a) != null && (remainingTimes2 = aiProfileModelResponse3.getRemainingTimes()) != null) {
                iIntValue2 = remainingTimes2.intValue();
            } else {
                iIntValue2 = -1;
            }
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT03 = t0();
            if (aICreationLoraPortraitManageParamsT03 == null || (str2 = aICreationLoraPortraitManageParamsT03.d) == null) {
                str2 = "";
            }
            RO0(model, iIntValue2, -1, -1, str2, null);
        } else if (t0() != null) {
            FetchPortraitScene scene = FetchPortraitScene.SinglePortrait;
            LoraPortraitCallback loraPortraitCallback = new LoraPortraitCallback() { // from class: X.0GOS
                @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                public final void onGetLoraPortraitFailed(AiProfileModelResponse aiProfileModelResponse4) {
                    LoraPortraitCallback.DefaultImpls.onGetLoraPortraitFailed(this, aiProfileModelResponse4);
                }

                @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                public final void LIZ(AiProfileModelResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
                public final void onGetLoraPortraitSuccess(AiProfileModelResponse data) throws Resources.NotFoundException {
                    String str4;
                    AiProfileModelResponse aiProfileModelResponse4;
                    Integer remainingTimes3;
                    int iIntValue3;
                    AiProfileModelResponse aiProfileModelResponse5;
                    Integer remainingTimes4;
                    String str5;
                    Intrinsics.checkNotNullParameter(data, "data");
                    String str6 = "";
                    int iIntValue4 = -1;
                    if (data.getModel() == null) {
                        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = this.LIZ;
                        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT04 = loraPortraitManagerUIComponent.t0();
                        if (aICreationLoraPortraitManageParamsT04 != null && (str5 = aICreationLoraPortraitManageParamsT04.d) != null) {
                            str6 = str5;
                        }
                        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT05 = this.LIZ.t0();
                        if (aICreationLoraPortraitManageParamsT05 != null && (aiProfileModelResponse5 = aICreationLoraPortraitManageParamsT05.a) != null && (remainingTimes4 = aiProfileModelResponse5.getRemainingTimes()) != null) {
                            iIntValue3 = remainingTimes4.intValue();
                        } else {
                            iIntValue3 = -1;
                        }
                        loraPortraitManagerUIComponent.setState(new ALambdaS1S2001000_9(iIntValue3, str6, (String) null, 6));
                        loraPortraitManagerUIComponent.l = -1;
                        loraPortraitManagerUIComponent.x0(-1);
                        AIGCMobUtils.LJJLL(1, null, str6, null);
                        return;
                    }
                    LoraPortraitManagerUIComponent loraPortraitManagerUIComponent2 = this.LIZ;
                    AiPortraitModelStruct model2 = data.getModel();
                    Intrinsics.checkNotNull(model2);
                    AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT06 = this.LIZ.t0();
                    if (aICreationLoraPortraitManageParamsT06 != null && (aiProfileModelResponse4 = aICreationLoraPortraitManageParamsT06.a) != null && (remainingTimes3 = aiProfileModelResponse4.getRemainingTimes()) != null) {
                        iIntValue4 = remainingTimes3.intValue();
                    }
                    AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT07 = this.LIZ.t0();
                    if (aICreationLoraPortraitManageParamsT07 != null && (str4 = aICreationLoraPortraitManageParamsT07.d) != null) {
                        str6 = str4;
                    }
                    loraPortraitManagerUIComponent2.RO0(model2, iIntValue4, -1, -1, str6, null);
                }
            };
            Intrinsics.checkNotNullParameter(scene, "scene");
            LoraPortraitFetcherKt.LIZJ(scene.getScene(), loraPortraitCallback);
            if (((Boolean) AICreationCreateProcessPreloadImageCheckEffectOpt.LIZ.getValue()).booleanValue()) {
                AICreationLoraPreDownloader.LIZ.getClass();
                AICreationLoraPreDownloader.LJIIL(AICreationLoraPreDownloader.LIZJ);
            }
        }
        AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT04 = t0();
        if (aICreationLoraPortraitManageParamsT04 != null) {
            bool = aICreationLoraPortraitManageParamsT04.c;
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && bool != null) {
            bool.booleanValue();
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT05 = t0();
            if (aICreationLoraPortraitManageParamsT05 != null && (str = aICreationLoraPortraitManageParamsT05.d) != null) {
                str3 = str;
            }
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT06 = t0();
            if (aICreationLoraPortraitManageParamsT06 != null && (aiProfileModelResponse = aICreationLoraPortraitManageParamsT06.a) != null && (remainingTimes = aiProfileModelResponse.getRemainingTimes()) != null) {
                iIntValue = remainingTimes.intValue();
            } else {
                iIntValue = -1;
            }
            setState(new ALambdaS1S2001000_9(iIntValue, str3, (String) null, 6));
            this.l = -1;
            x0(-1);
            AIGCMobUtils.LJJLL(1, null, str3, null);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(LoraPortraitChangeEvent event) {
        LoraPortraitChangeEvent.PortraitReCreateEvent portraitReCreateEvent;
        LoraPortraitChangeEvent.PortraitResetEvent portraitResetEvent;
        String waitingTimeTip;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event instanceof LoraPortraitChangeEvent.PortraitResetEvent;
        if (z || (event instanceof LoraPortraitChangeEvent.PortraitReCreateEvent)) {
            String str = "";
            if (z) {
                this.e.LJI(new LoraPortraitChangeEvent.PortraitResetEvent(""));
            } else {
                this.e.LJI(new LoraPortraitChangeEvent.PortraitReCreateEvent(""));
            }
            String waitingTimeTip2 = null;
            if (z && (portraitResetEvent = (LoraPortraitChangeEvent.PortraitResetEvent) event) != null && (waitingTimeTip = portraitResetEvent.getWaitingTimeTip()) != null) {
                waitingTimeTip2 = waitingTimeTip;
            } else if ((event instanceof LoraPortraitChangeEvent.PortraitReCreateEvent) && (portraitReCreateEvent = (LoraPortraitChangeEvent.PortraitReCreateEvent) event) != null) {
                waitingTimeTip2 = portraitReCreateEvent.getWaitingTimeTip();
            }
            LoraPortraitManagerUIScene loraPortraitManagerUISceneU0 = u0();
            if (waitingTimeTip2 != null) {
                str = waitingTimeTip2;
            }
            loraPortraitManagerUISceneU0.LLJJIJIIJIL(str);
        }
    }

    public final void x0(int i) throws Resources.NotFoundException {
        if (!this.a.isAdded(u0())) {
            attachStateAndAction(u0());
            if (i == -1) {
                this.a.add(this.b, u0(), "ai_portrait");
                return;
            } else {
                this.a.add(this.b, u0(), "ai_portrait", i);
                return;
            }
        }
        if (i == -1) {
            this.a.show(u0());
        } else {
            this.a.show(u0(), i);
        }
    }

    @Override // X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (u0().isVisible() && i == 4) {
            s0();
            return true;
        }
        return false;
    }

    public LoraPortraitManagerUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.vom;
        this.c = diContainer;
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = new ALambdaS840S0100000_9(this, 532);
        this.h = new ALambdaS840S0100000_9(this, 533);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(840));
        this.j = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.k = C680170QfM.LIZIZ(diContainer, AICreationLoraPortraitManageParams.class);
        this.l = -1;
    }

    @Override // X.C0GRI
    public final void RO0(AiPortraitModelStruct portraitMode, int i, int i2, int i3, String enterFrom, String str) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(portraitMode, "portraitMode");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        setState(new ALambdaS4S2101000_9(portraitMode, i, enterFrom, str, 7));
        this.l = i3;
        x0(i2);
        AIGCMobUtils.LJJLL(0, null, enterFrom, str);
    }
}

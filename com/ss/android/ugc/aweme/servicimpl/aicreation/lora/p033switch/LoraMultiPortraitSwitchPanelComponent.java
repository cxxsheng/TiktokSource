package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.AbstractC2274651Dts;
import X.C091V;
import X.C0GIK;
import X.C0GOK;
import X.C0GSH;
import X.C0GSR;
import X.C1244104n6;
import X.C417570GIu;
import X.C418990GOg;
import X.C420790GVe;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitSwitchPanelComponent extends UIStateComponent<C0GSR, C0GSH, C1244104n6> implements C0GSR, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12253m;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final boolean g;
    public InterfaceC679930Qey h;
    public final CompletableJob i;
    public final CoroutineScope j;
    public final Lazy k;
    public final boolean l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GSH> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 142);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1244104n6> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 144);
    }

    public final AICreationLoraBusinessParams s0() {
        return (AICreationLoraBusinessParams) this.d.getValue(this, f12253m[0]);
    }

    public final IAIGCLoraService.MultiPortraitMobParam t0() {
        return (IAIGCLoraService.MultiPortraitMobParam) this.f.getValue(this, f12253m[2]);
    }

    public final AICreationLoraMobParams u0() {
        return (AICreationLoraMobParams) this.e.getValue(this, f12253m[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LoraMultiPortraitSwitchPanelComponent.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LoraMultiPortraitSwitchPanelComponent.class, "mobParams", "getMobParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraMobParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LoraMultiPortraitSwitchPanelComponent.class, "chooseSingleModeMobParams", "getChooseSingleModeMobParams()Lcom/ss/android/ugc/aweme/services/external/IAIGCLoraService$MultiPortraitMobParam;", 0);
        Reflection.property1(propertyReference1Impl3);
        f12253m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        String str;
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = s0().e;
        if (aICreationLoraCreatePortraitOnly != null && (str = aICreationLoraCreatePortraitOnly.e) != null) {
            C091V.LIZJ(str);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.h;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.h = null;
        this.i.cancel(new CancellationException("onDestroy"));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlinx.coroutines.Job] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        String aiEntrance;
        String enterFrom;
        super.onCreate();
        EventBus.getDefault().register(this);
        this.a.add(this.b, (Scene) this.k.getValue(), "MultiLoraPortraitSwitchPanelComponent");
        String strLIZ = null;
        if (this.l) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new LoraMultiPortraitSwitchPanelComponent$fetchData$1(this, objectRef, null), 3, null);
        }
        String str = "";
        if (this.g) {
            IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParamT0 = t0();
            if (multiPortraitMobParamT0 != null && (enterFrom = multiPortraitMobParamT0.getEnterFrom()) != null) {
                str = enterFrom;
            }
            IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParamT02 = t0();
            if (multiPortraitMobParamT02 != null) {
                aiEntrance = multiPortraitMobParamT02.getAiEntrance();
            } else {
                aiEntrance = null;
            }
            IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParamT03 = t0();
            if (multiPortraitMobParamT03 != null) {
                strLIZ = multiPortraitMobParamT03.getShootWay();
            }
            AIGCMobUtils.LJJLIIIJLJLI(str, aiEntrance, strLIZ);
            return;
        }
        String str2 = u0().b;
        if (str2 != null) {
            str = str2;
        }
        String str3 = u0().e;
        AICreationLoraBusinessParams aICreationLoraBusinessParamsS0 = s0();
        if (aICreationLoraBusinessParamsS0 != null) {
            strLIZ = C418990GOg.LIZ(aICreationLoraBusinessParamsS0);
        }
        AIGCMobUtils.LJJLIIIJLJLI(str, str3, strLIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitChangeEvent eventType is ");
        sb.append(event.LIZ);
        ToolsLogUtil.i(c0gik, "MultiLoraPortraitSwitchPanelComponent", StringBuilderCache.release(sb));
        if (event instanceof C417570GIu) {
            setState(new ALambdaS893S0100000_9(((C417570GIu) event).LIZIZ, 401));
        }
    }

    public LoraMultiPortraitSwitchPanelComponent(ObjectContainer diContainer, C420790GVe parentScene) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, AICreationLoraBusinessParams.class);
        this.e = C680170QfM.LIZ(diContainer, AICreationLoraMobParams.class);
        this.f = C680170QfM.LIZIZ(diContainer, IAIGCLoraService.MultiPortraitMobParam.class);
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = s0().e;
        if (aICreationLoraCreatePortraitOnly != null && (str = aICreationLoraCreatePortraitOnly.e) != null && str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.i = completableJobSupervisorJob$default;
        this.j = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(completableJobSupervisorJob$default));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 143));
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = s0().f;
        this.l = aICreationLoraCustomBusinessParams == null || aICreationLoraCustomBusinessParams.j == null;
    }
}

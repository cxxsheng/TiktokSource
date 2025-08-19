package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.AbstractC2274651Dts;
import X.C0GIK;
import X.C0GMN;
import X.C0GO7;
import X.C0GOK;
import X.C0GPB;
import X.C0GVP;
import X.C2274291DtI;
import X.C417570GIu;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS0S2002000_9;
import kotlin.jvm.internal.ALambdaS1S2102000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent extends UIStateComponent<C0GO7, C0GPB, C0GMN> implements InterfaceC680210QfQ, C0GO7 {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C694510R5y<C0GOK> d;
    public final C694510R5y<Unit> e;
    public final Function0<C0GPB> f;
    public final Function0<C0GMN> g;
    public final Lazy h;
    public final C680160QfL i;
    public final C680160QfL j;
    public int k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GPB> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GMN> getSceneActions() {
        return this.g;
    }

    @Override // X.C0GO7
    public final C694510R5y y8() {
        return this.d;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    public final AICreationLoraPortraitManageParams t0() {
        return (AICreationLoraPortraitManageParams) this.j.getValue(this, l[1]);
    }

    public final LoraMultiPortraitManagerUIScene u0() {
        return (LoraMultiPortraitManagerUIScene) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LoraMultiPortraitManagerUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LoraMultiPortraitManagerUIComponent.class, "activityBusinessParams", "getActivityBusinessParams()Lcom/ss/android/ugc/gamora/recorder/aicreation/portrait/AICreationLoraPortraitManageParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void s0() {
        Class<? extends Activity> aICreationLoraPortraitActivity;
        Class<?> cls;
        Class<? extends Activity> aICreationLoraPortraitSwitchPanelActivity;
        Class<?> cls2;
        IActivityNameService iActivityNameServiceClassnameService;
        IActivityNameService iActivityNameServiceClassnameService2;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        IActivityNameService iActivityNameServiceClassnameService3;
        Class<?> cls3 = C2274291DtI.LJ(this).getClass();
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService orNull = companion.getOrNull();
        Class<? extends Activity> aICreationCreateActivity = null;
        if (orNull != null && (iActivityNameServiceClassnameService3 = orNull.classnameService()) != null) {
            aICreationLoraPortraitActivity = iActivityNameServiceClassnameService3.getAICreationLoraPortraitActivity();
        } else {
            aICreationLoraPortraitActivity = null;
        }
        if (Intrinsics.areEqual(cls3, aICreationLoraPortraitActivity)) {
            Activity previousActivity = ActivityStack.getPreviousActivity(C2274291DtI.LJ(this));
            AiPortraitModelListResponse aiPortraitModelListResponse = getState().LIZ;
            if (aiPortraitModelListResponse == null || (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) == null || (modelListImpl = modelInfoImpl.getModelListImpl()) == null || modelListImpl.isEmpty()) {
                if (previousActivity != null) {
                    cls = previousActivity.getClass();
                } else {
                    cls = null;
                }
                IExternalService orNull2 = companion.getOrNull();
                if (orNull2 != null && (iActivityNameServiceClassnameService2 = orNull2.classnameService()) != null) {
                    aICreationLoraPortraitSwitchPanelActivity = iActivityNameServiceClassnameService2.getAICreationLoraPortraitSwitchPanelActivity();
                } else {
                    aICreationLoraPortraitSwitchPanelActivity = null;
                }
                if (Intrinsics.areEqual(cls, aICreationLoraPortraitSwitchPanelActivity)) {
                    if (previousActivity != null) {
                        previousActivity.finish();
                    }
                    Activity previousActivity2 = ActivityStack.getPreviousActivity(previousActivity);
                    if (previousActivity2 != null) {
                        cls2 = previousActivity2.getClass();
                    } else {
                        cls2 = null;
                    }
                    IExternalService orNull3 = companion.getOrNull();
                    if (orNull3 != null && (iActivityNameServiceClassnameService = orNull3.classnameService()) != null) {
                        aICreationCreateActivity = iActivityNameServiceClassnameService.getAICreationCreateActivity();
                    }
                    if (Intrinsics.areEqual(cls2, aICreationCreateActivity) && previousActivity2 != null) {
                        previousActivity2.finish();
                    }
                }
            }
            C2274291DtI.LJ(this).finish();
        } else if (this.k != -1) {
            this.a.remove(u0(), this.k);
            this.k = -1;
        } else {
            this.a.remove(u0());
        }
        this.e.LJI(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0105 A[PHI: r3
      0x0105: PHI (r3v10 int) = (r3v9 int), (r3v12 int) binds: [B:83:0x0102, B:79:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent.onCreate():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0GOK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitChangeEvent eventType: ");
        sb.append(event.LIZ);
        ToolsLogUtil.i(c0gik, "LoraMultiPortraitManagerUIComponent", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS534S0200000_9(event, this, 110));
    }

    public final void z0(int i) throws Resources.NotFoundException {
        if (!this.a.isAdded(u0())) {
            attachStateAndAction(u0());
            this.a.add(this.b, u0(), "ai_portrait");
        } else {
            this.a.show(u0());
        }
    }

    public LoraMultiPortraitManagerUIComponent(ObjectContainer diContainer, C0GVP parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        new C694510R5y();
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new ALambdaS840S0100000_9(this, 530);
        this.g = new ALambdaS840S0100000_9(this, 531);
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(838));
        this.i = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZIZ(diContainer, AICreationLoraPortraitManageParams.class);
        this.k = -1;
    }

    public final void A0(int i, int i2, String str) throws Resources.NotFoundException {
        setState(new ALambdaS0S2002000_9(i, i2, str, (String) null, 2));
        this.k = -1;
        z0(-1);
        AIGCMobUtils.LJJLL(1, 0, str, null);
    }

    public final void x0(AiPortraitModelListResponse aiPortraitModelListResponse, String str, boolean z) throws Resources.NotFoundException {
        AiPortraitUserModelStruct modelInfoImpl;
        boolean z2;
        int iIntValue;
        String str2;
        int iIntValue2;
        String str3;
        this.d.LJI(new C417570GIu(aiPortraitModelListResponse, str, z));
        if (!z && aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null) {
            List<AiPortraitModelStruct> modelListImpl = modelInfoImpl.getModelListImpl();
            if (modelListImpl != null && !modelListImpl.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            String str4 = "";
            int iIntValue3 = -1;
            if (z2) {
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = t0();
                if (aICreationLoraPortraitManageParamsT0 != null && (str3 = aICreationLoraPortraitManageParamsT0.d) != null) {
                    str4 = str3;
                }
                Integer remainingCreateTimesImpl = modelInfoImpl.getRemainingCreateTimesImpl();
                if (remainingCreateTimesImpl != null) {
                    iIntValue2 = remainingCreateTimesImpl.intValue();
                } else {
                    iIntValue2 = -1;
                }
                Integer dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl();
                if (dailyRemainingCreateTimesImpl != null) {
                    iIntValue3 = dailyRemainingCreateTimesImpl.intValue();
                }
                A0(iIntValue2, iIntValue3, str4);
                return;
            }
            Integer remainingCreateTimesImpl2 = modelInfoImpl.getRemainingCreateTimesImpl();
            if (remainingCreateTimesImpl2 != null) {
                iIntValue = remainingCreateTimesImpl2.intValue();
            } else {
                iIntValue = -1;
            }
            Integer dailyRemainingCreateTimesImpl2 = modelInfoImpl.getDailyRemainingCreateTimesImpl();
            if (dailyRemainingCreateTimesImpl2 != null) {
                iIntValue3 = dailyRemainingCreateTimesImpl2.intValue();
            }
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT02 = t0();
            if (aICreationLoraPortraitManageParamsT02 != null && (str2 = aICreationLoraPortraitManageParamsT02.d) != null) {
                str4 = str2;
            }
            iv0(aiPortraitModelListResponse, iIntValue, iIntValue3, str4, null);
        }
    }

    @Override // X.C0GO7
    public final void iv0(AiPortraitModelListResponse portraitModelResp, int i, int i2, String enterFrom, String str) throws Resources.NotFoundException {
        int size;
        List<AiPortraitModelStruct> modelListImpl;
        Intrinsics.checkNotNullParameter(portraitModelResp, "portraitModelResp");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        setState(new ALambdaS1S2102000_9(portraitModelResp, i, i2, enterFrom, str, 1));
        this.k = -1;
        z0(-1);
        AiPortraitUserModelStruct modelInfoImpl = portraitModelResp.getModelInfoImpl();
        if (modelInfoImpl != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
            size = modelListImpl.size();
        } else {
            size = 0;
        }
        AIGCMobUtils.LJJLL(0, Integer.valueOf(size), enterFrom, str);
    }
}

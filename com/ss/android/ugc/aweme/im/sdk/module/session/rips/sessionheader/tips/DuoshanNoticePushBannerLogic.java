package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1740710vI2;
import X.C1747110vSM;
import X.C1750190vXK;
import X.C1856350yIY;
import X.C559630LqQ;
import X.InterfaceC1856270yIQ;
import X.InterfaceC20634315hy;
import Y.AObserverS266S0100000_36;
import android.app.Activity;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.setting.DuoshanNoticePushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public final class DuoshanNoticePushBannerLogic extends PriorityLogic<DuoShanNoticePushBannerState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1856350yIY Companion;
    public static final IMModuleTag TAG;
    public final ReadOnlyProperty messageTabClickFromOutsideObservableApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refresh();
    }

    private final MessageTabEventObservableApi getMessageTabClickFromOutsideObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabClickFromOutsideObservableApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void refresh() {
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS147S0110000_36(canShow(), this, 19));
    }

    public final void onClickClose() {
        requestToHide();
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setDuoshanNoticePushGuideBannerLastClosedTime(System.currentTimeMillis());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        DuoShanNoticePushBannerState duoShanNoticePushBannerState = (DuoShanNoticePushBannerState) getState();
        if (duoShanNoticePushBannerState != null && !duoShanNoticePushBannerState.a) {
            return;
        }
        setState(AFLambdaS394S0000000_36.get$arr$(119));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yIY] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuoshanNoticePushBannerLogic.class, "messageTabClickFromOutsideObservableApi", "getMessageTabClickFromOutsideObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0yIY
        };
        TAG = IMModuleTag.DUOSHAN_PUSH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yIR] */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getMessageTabClickFromOutsideObservableApi().getOnMessageTabClickFromOutside().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS266S0100000_36(this, 13));
        PlatformAbility.LIZIZ.getSettings().LJ(new InterfaceC20634315hy() { // from class: X.0yIR
            @Override // X.InterfaceC20634315hy
            public final void S() {
            }

            @Override // X.InterfaceC20634315hy
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IMLog2.LJFF(DuoshanNoticePushBannerLogic.TAG, e);
            }

            @Override // X.InterfaceC20634315hy
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                this.LIZ.refresh();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        DuoShanNoticePushBannerState duoShanNoticePushBannerState = (DuoShanNoticePushBannerState) getState();
        if (duoShanNoticePushBannerState != null && duoShanNoticePushBannerState.a) {
            return;
        }
        setState(AFLambdaS394S0000000_36.get$arr$(120));
        DefaultIMOpenPushService.LJIILIIL().LJ("ds_tab_banner");
    }

    private final boolean canShow() {
        if (PlatformAbility.LIZIZ.getSettings().LIZ() == null) {
            IMLog2.LJIIL(TAG, "guide banner cannot show: pushSettings null");
            return false;
        }
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        if (NotificationManagerCompat.from(C1740710vI2.LIZJ()).areNotificationsEnabled()) {
            IMLog2.LJIIJ(TAG, "guide banner cannot show: already get notification permission", null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        long duoshanNoticePushGuideBannerLastClosedTime = jCurrentTimeMillis - C1750190vXK.LIZ().getDuoshanNoticePushGuideBannerLastClosedTime();
        if (duoshanNoticePushGuideBannerLastClosedTime <= DuoshanNoticePushGuideSettings.LIZ().LIZLLL() * 86400000) {
            IMModuleTag iMModuleTag = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guide banner cannot show: currentInterval=");
            sb.append(duoshanNoticePushGuideBannerLastClosedTime);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        IMLog2.LJIIJ(TAG, "guide banner can show", null);
        return true;
    }

    private final void setNoticePushSetting(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(z, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoshanNoticePushBannerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.messageTabClickFromOutsideObservableApi$delegate = getInjectionAware().LJIIIZ(this, MessageTabEventObservableApi.class, null);
    }

    public final void onClickOpenSetting(Activity activity) {
        IMModuleTag iMModuleTag = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickOpenSetting ");
        sb.append(System.currentTimeMillis());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1747110vSM c1747110vSM = new C1747110vSM();
        new ALambdaS920S0100000_36(this, 312);
        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerLogic$setNoticePushSetting$1", f = "DuoshanNoticePushBannerUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerLogic$setNoticePushSetting$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $enabled;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PlatformAbility platformAbility;
            int i;
            BaseResponse pushSettingItem;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    platformAbility = PlatformAbility.LIZIZ;
                    InterfaceC1856270yIQ settings = platformAbility.getSettings();
                    platformAbility.getSettings().LJIIIIZZ();
                    if (this.$enabled) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    pushSettingItem = settings.setPushSettingItem("duoshan25_push", i);
                } catch (ApiServerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.tip.DuoshanNoticePushBannerLogic$setNoticePushSetting$1", "invokeSuspend", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                    IMLog2.LJFF(DuoshanNoticePushBannerLogic.TAG, e);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.tip.DuoshanNoticePushBannerLogic$setNoticePushSetting$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e2, false, false, 14);
                }
                if (pushSettingItem != null && pushSettingItem.status_code == 0) {
                    DefaultIMOpenPushService.LJIILIIL().LIZIZ("ds_tab_banner");
                    platformAbility.getSettings().LJIIL("duoshan_notice_push", null);
                    return Unit.INSTANCE;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("response=");
                sb.append(pushSettingItem);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

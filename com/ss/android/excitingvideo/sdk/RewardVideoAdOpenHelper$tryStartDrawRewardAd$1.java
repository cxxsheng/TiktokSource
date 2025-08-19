package com.ss.android.excitingvideo.sdk;

import X.C21462418sF;
import X.C21473918u6;
import X.InterfaceC19874012id;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.ExcitingVideoActivity;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartDrawRewardAd$1", f = "RewardVideoAdOpenHelper.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class RewardVideoAdOpenHelper$tryStartDrawRewardAd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoAd $ad;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ InterfaceC19874012id $listener;
    public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
    public final /* synthetic */ VideoCacheModel $videoCacheModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardVideoAdOpenHelper$tryStartDrawRewardAd$1(VideoAd videoAd, ExcitingAdParamsModel excitingAdParamsModel, Context context, VideoCacheModel videoCacheModel, InterfaceC19874012id interfaceC19874012id, Continuation<? super RewardVideoAdOpenHelper$tryStartDrawRewardAd$1> continuation) {
        super(2, continuation);
        this.$ad = videoAd;
        this.$paramsModel = excitingAdParamsModel;
        this.$context = context;
        this.$videoCacheModel = videoCacheModel;
        this.$listener = interfaceC19874012id;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardVideoAdOpenHelper$tryStartDrawRewardAd$1(this.$ad, this.$paramsModel, this.$context, this.$videoCacheModel, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartDrawRewardAd$1$1", f = "RewardVideoAdOpenHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartDrawRewardAd$1$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, ExcitingAdParamsModel excitingAdParamsModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$paramsModel = excitingAdParamsModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$paramsModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Intent intent = new Intent(this.$context, (Class<?>) ExcitingVideoActivity.class);
                if (!(this.$context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.putExtra("extra_ad_params_model", this.$paramsModel);
                intent.putExtra("extra_is_draw_reward_page", true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.$context, intent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.$ad.setAdParamsModel(this.$paramsModel);
                this.$ad.getMonitorParams().setStartExcitingVideoCurTime(System.currentTimeMillis());
                RewardLogUtils.aLogInfo(new RewardLogUtils.LogInfo("startExcitingVideo() called with", null).toString());
                C21473918u6.LIZJ(this.$context, this.$videoCacheModel);
                C21462418sF.LIZ(this.$videoCacheModel, 2);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$paramsModel, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.RewardVideoAdOpenHelper$tryStartDrawRewardAd$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC19874012id interfaceC19874012id = this.$listener;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startDrawRewardAd error, e = ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            interfaceC19874012id.onError(-1, StringBuilderCache.release(sb), null);
            RewardLogUtils.error("startExcitingVideo", e);
            ExcitingSdkMonitorUtils.monitorLogInfo(this.$ad, 22, "startExcitingVideo error", e, 1);
        }
        return Unit.INSTANCE;
    }
}

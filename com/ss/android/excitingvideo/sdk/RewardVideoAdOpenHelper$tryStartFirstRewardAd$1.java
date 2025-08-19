package com.ss.android.excitingvideo.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.ExcitingVideoActivity;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartFirstRewardAd$1", f = "RewardVideoAdOpenHelper.kt", i = {}, l = {60, 69, 72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class RewardVideoAdOpenHelper$tryStartFirstRewardAd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoAd $ad;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ IRewardCompleteListener $listener;
    public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
    public final /* synthetic */ VideoCacheModel $videoCacheModel;
    public final /* synthetic */ ExcitingVideoConfig $videoConfig;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardVideoAdOpenHelper$tryStartFirstRewardAd$1(VideoAd videoAd, ExcitingAdParamsModel excitingAdParamsModel, Context context, VideoCacheModel videoCacheModel, ExcitingVideoConfig excitingVideoConfig, IRewardCompleteListener iRewardCompleteListener, Continuation<? super RewardVideoAdOpenHelper$tryStartFirstRewardAd$1> continuation) {
        super(2, continuation);
        this.$ad = videoAd;
        this.$paramsModel = excitingAdParamsModel;
        this.$context = context;
        this.$videoCacheModel = videoCacheModel;
        this.$videoConfig = excitingVideoConfig;
        this.$listener = iRewardCompleteListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardVideoAdOpenHelper$tryStartFirstRewardAd$1(this.$ad, this.$paramsModel, this.$context, this.$videoCacheModel, this.$videoConfig, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartFirstRewardAd$1$2", f = "RewardVideoAdOpenHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartFirstRewardAd$1$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, ExcitingAdParamsModel excitingAdParamsModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$paramsModel = excitingAdParamsModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$paramsModel, continuation);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.$context, intent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4 A[Catch: Exception -> 0x00de, PostSendException -> 0x00f3, TryCatch #2 {PostSendException -> 0x00f3, Exception -> 0x00de, blocks: (B:7:0x0018, B:47:0x00c3, B:48:0x00c6, B:21:0x007a, B:22:0x007d, B:24:0x0081, B:25:0x0083, B:27:0x0089, B:28:0x008c, B:30:0x0090, B:32:0x0096, B:39:0x00a4, B:41:0x00b3, B:42:0x00b5, B:12:0x002d, B:14:0x0061, B:16:0x0067, B:18:0x006d), top: B:57:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.sdk.RewardVideoAdOpenHelper$tryStartFirstRewardAd$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

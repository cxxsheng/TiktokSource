package com.ss.android.ugc.aweme.familiar.service;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.service.SocialFamiliarSettingsManager$update$2", f = "SocialFamiliarSettingsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SocialFamiliarSettingsManager$update$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SocialFamiliarSettingData $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialFamiliarSettingsManager$update$2(SocialFamiliarSettingData socialFamiliarSettingData, Continuation<? super SocialFamiliarSettingsManager$update$2> continuation) {
        super(2, continuation);
        this.$data = socialFamiliarSettingData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialFamiliarSettingsManager$update$2(this.$data, continuation);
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
            Keva keva = SocialFamiliarSettingsManager.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(keva, "access$getKeva$p(...)");
            SocialFamiliarSettingsManager socialFamiliarSettingsManager = SocialFamiliarSettingsManager.LIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "access$getKey(...)");
            SocialFamiliarSettingData socialFamiliarSettingData = this.$data;
            try {
                if (socialFamiliarSettingData == null) {
                    keva.erase(curUserId);
                } else {
                    keva.storeString(curUserId, GsonUtil.toJson(socialFamiliarSettingData));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.se.SocialFamiliarSettingsManager$update$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CommonKevaUtils", O.C("can storeGsonObject SocialFamiliarSettingData, key=", curUserId), e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

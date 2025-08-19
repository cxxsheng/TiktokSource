package com.ss.android.ugc.aweme.promotion.manager;

import X.C2264311DdC;
import X.C634002Sp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.promotion.model.SocialPromotionApi;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.promotion.manager.SocialPromotionTaskManager$fetchFamiliarSettings$1", f = "SocialPromotionTaskManager.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class SocialPromotionTaskManager$fetchFamiliarSettings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public SocialPromotionTaskManager$fetchFamiliarSettings$1(Continuation<? super SocialPromotionTaskManager$fetchFamiliarSettings$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialPromotionTaskManager$fetchFamiliarSettings$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                SocialPromotionApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(SocialPromotionApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                obj = ((SocialPromotionApi) objCreate).fetchFamiliarSettings(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SocialFamiliarSettingData socialFamiliarSettingData = (SocialFamiliarSettingData) obj;
            ALog.i("PromotionTaskManager", "fetchFamiliarSettings success");
            SocialPromotionTaskManager socialPromotionTaskManager = SocialPromotionTaskManager.LIZ;
            C634002Sp activitySettings = socialFamiliarSettingData.getActivitySettings();
            socialPromotionTaskManager.getClass();
            SocialPromotionTaskManager.LIZLLL(activitySettings);
            C2264311DdC.LIZIZ.LJIIJJI().LIZ(socialFamiliarSettingData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.man.SocialPromotionTaskManager$fetchFamiliarSettings$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("PromotionTaskManager", "fetchFamiliarSettings failed");
        }
        return Unit.INSTANCE;
    }
}

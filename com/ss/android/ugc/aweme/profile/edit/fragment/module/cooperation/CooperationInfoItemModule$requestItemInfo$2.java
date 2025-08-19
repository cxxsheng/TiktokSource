package com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation;

import X.C098S;
import X.C414920G8p;
import X.C430120Gn1;
import X.C430130Gn2;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule$requestItemInfo$2", f = "CooperationInfoItemModule.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CooperationInfoItemModule$requestItemInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ User $user;
    public int label;
    public final /* synthetic */ C430130Gn2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CooperationInfoItemModule$requestItemInfo$2(C430130Gn2 c430130Gn2, User user, Continuation<? super CooperationInfoItemModule$requestItemInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = c430130Gn2;
        this.$user = user;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CooperationInfoItemModule$requestItemInfo$2(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        int iIntValue2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        HashMap map = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            CooperationInfoItemModule$requestItemInfo$2$info$1 cooperationInfoItemModule$requestItemInfo$2$info$1 = new CooperationInfoItemModule$requestItemInfo$2$info$1(null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, cooperationInfoItemModule$requestItemInfo$2$info$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C414920G8p c414920G8p = (C414920G8p) objWithContext;
        if (C098S.LIZ(c414920G8p.LJ())) {
            ViewExtensionsKt.makeGone(this.this$0.LIZJ());
            return Unit.INSTANCE;
        }
        String strLIZ = c414920G8p.LIZ();
        if (strLIZ != null) {
            this.this$0.getClass();
            map = new HashMap();
            try {
                C430120Gn1 c430120Gn1 = (C430120Gn1) new Gson().fromJson(strLIZ, C430120Gn1.class);
                Integer numLIZ = c430120Gn1.LIZ();
                int iIntValue3 = 0;
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                map.put("author_is_e_commerce", Integer.valueOf(iIntValue));
                Integer numLIZJ = c430120Gn1.LIZJ();
                if (numLIZJ != null) {
                    iIntValue2 = numLIZJ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                map.put("author_is_starmap", Integer.valueOf(iIntValue2));
                Integer numLIZIZ = c430120Gn1.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue3 = numLIZIZ.intValue();
                }
                map.put("author_is_life_service", Integer.valueOf(iIntValue3));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.edi.fra.mod.coo7.coo8", "thasma", "java/lang/Throwable", ProfileManager.VERSION);
                PandaLog.LIZIZ("CooperationInfoItemModule", "data:" + strLIZ + ", throwable: " + th);
            }
        }
        ViewExtensionsKt.LJIIIIZZ(this.this$0.LIZJ());
        this.this$0.LIZJ().setLeftText(c414920G8p.LIZLLL());
        this.this$0.LIZJ().setHintText(c414920G8p.LIZJ());
        ViewExtensionFunctionsKt.onDebounceClick(500L, this.this$0.LIZJ(), new ALambdaS89S0400000_9(this.this$0, (C430130Gn2) c414920G8p, (C414920G8p) this.$user, (User) map, (HashMap<String, Integer>) 6));
        this.this$0.getClass();
        C430130Gn2 c430130Gn2 = this.this$0;
        User user = this.$user;
        c430130Gn2.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
        C430130Gn2.LJIIJJI(map, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cooperate_setting_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule", "mobShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/util/HashMap;)V", "0");
        return Unit.INSTANCE;
    }
}

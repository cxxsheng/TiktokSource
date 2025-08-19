package com.ss.android.ugc.aweme.legoImp.task;

import X.C09H3;
import X.C19283210Pj;
import X.C367701Oe;
import X.C415230G9u;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.ProfileDataGroupApi;
import java.util.Set;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.legoImp.task.PreloadProfileClass$getRedDotData$1", f = "PreloadProfileClass.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreloadProfileClass$getRedDotData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<String> $dataList;
    public final /* synthetic */ String $requestTag;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadProfileClass$getRedDotData$1(String str, Set<String> set, String str2, Continuation<? super PreloadProfileClass$getRedDotData$1> continuation) {
        super(2, continuation);
        this.$requestTag = str;
        this.$dataList = set;
        this.$uid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadProfileClass$getRedDotData$1(this.$requestTag, this.$dataList, this.$uid, continuation);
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
                ProfileDataGroupApi profileDataGroupApi = (ProfileDataGroupApi) C09H3.LIZ(ProfileDataGroupApi.class);
                String str = this.$requestTag;
                Intrinsics.checkNotNull(str);
                String string = this.$dataList.toString();
                String str2 = this.$uid;
                Intrinsics.checkNotNull(str2);
                this.label = 1;
                obj = profileDataGroupApi.getProfileGroupData(str, string, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C415230G9u.LIZ("短链请求成功，通过短链进行数据更新");
            C19283210Pj.LIZLLL((C367701Oe) obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.PreloadProfileClass$getRedDotData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("e：");
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            PandaLog.LIZIZ("PANDA_PreloadProfileClass_getRedDotData", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}

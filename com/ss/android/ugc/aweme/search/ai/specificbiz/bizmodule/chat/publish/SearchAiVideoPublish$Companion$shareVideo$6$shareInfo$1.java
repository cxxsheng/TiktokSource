package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish;

import X.C1211450hWO;
import X.C2340908zc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1", f = "SearchAiVideoPublish.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1211450hWO>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Map<String, String>> $extraParams;
    public final /* synthetic */ boolean $needCustomCover;
    public final /* synthetic */ String $searchId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1(String str, boolean z, Ref.ObjectRef<Map<String, String>> objectRef, Continuation<? super SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1> continuation) {
        super(2, continuation);
        this.$searchId = str;
        this.$needCustomCover = z;
        this.$extraParams = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1(this.$searchId, this.$needCustomCover, this.$extraParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1211450hWO> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                String str = this.$searchId;
                if (this.$needCustomCover) {
                    i = 1;
                } else {
                    i = 0;
                }
                Map<String, String> map = this.$extraParams.element;
                this.label = 1;
                obj = realApiLIZ.getShareInfo(str, i, null, ProfileManager.VERSION, map, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((C2340908zc) obj).LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.pu.SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}

package com.ss.android.ugc.aweme.lvideo.theater.entry_guide;

import X.C547460LSj;
import X.C815870Vsk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideApi;
import com.ss.android.ugc.aweme.lvideo.theater.model.EntryGuideInfoResp;
import kotlin.Lazy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.entry_guide.LVTEntryGuideBloc$onRefreshGuideInfoAction$1", f = "LVTEntryGuideBloc.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LVTEntryGuideBloc$onRefreshGuideInfoAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LVTEntryGuideBloc$onRefreshGuideInfoAction$1(Continuation<? super LVTEntryGuideBloc$onRefreshGuideInfoAction$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTEntryGuideBloc$onRefreshGuideInfoAction$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EntryGuideInfoResp entryGuideInfoResp;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Lazy lazy = LVTEntryGuideApi.LIZ;
                LVTEntryGuideApi.Api api = (LVTEntryGuideApi.Api) LVTEntryGuideApi.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(api, "<get-api>(...)");
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                this.label = 1;
                obj = api.refreshEntryGuideInfo(curUserId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            entryGuideInfoResp = (EntryGuideInfoResp) obj;
            z = false;
            if (entryGuideInfoResp != null) {
                if (entryGuideInfoResp.status_code != 0) {
                    z2 = false;
                }
                z = z2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.entry_guide.LVTEntryGuideBloc$onRefreshGuideInfoAction$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("LVTEntryGuideBloc", "LVTEntryGuideApi Error", e);
        }
        if (z && entryGuideInfoResp.LJJLIIIJLJLI() != null) {
            LVTEntryGuideBloc lVTEntryGuideBloc = LVTEntryGuideBloc.LIZ;
            C815870Vsk c815870VskLJJLIIIJLJLI = entryGuideInfoResp.LJJLIIIJLJLI();
            Intrinsics.checkNotNull(c815870VskLJJLIIIJLJLI);
            lVTEntryGuideBloc.LIZIZ(new C547460LSj(c815870VskLJJLIIIJLJLI));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.feedback;

import X.C0F90;
import X.C0FYF;
import X.C1771670w5y;
import X.C664002bj;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import com.bytedance.kmp.play_feedback.model.UploadImageResponse;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class PlayerFeedbackKmpService implements IPlayerFeedbackKmpService {
    public static volatile PlayerFeedbackKmpService LJ;
    public Function0<Unit> LIZ = AFLambdaS304S0000000_8.get$arr$(153);
    public C1771670w5y LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public static PlayerFeedbackKmpService LJJLIIJ() {
        if (LJ == null) {
            synchronized (PlayerFeedbackKmpService.class) {
                if (LJ == null) {
                    LJ = new PlayerFeedbackKmpService();
                }
            }
        }
        return LJ;
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void LIZLLL() {
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void LJJJZ() {
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void LJIL() {
        C664002bj.LIZIZ("video_feedback_scene");
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void closeDialog() {
        this.LIZ.invoke();
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final float getStatusBarHeight() {
        return StatusBarUtil.getStatusBarHeight();
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void back() {
        new C0FYF();
        C0F90.LIZ.back();
    }

    public PlayerFeedbackKmpService() {
        AFLambdaS304S0000000_8.get$arr$(152);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 135));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(154));
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final void LJIJJLI(IssueGroup issueGroup) {
        Intrinsics.checkNotNullParameter(issueGroup, "issueGroup");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://player_feedback");
        smartRouteBuildRoute.withParam("issueGroup", Json.INSTANCE.toJson(issueGroup));
        smartRouteBuildRoute.open();
    }

    @Override // com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService
    public final Object LJJIL(Continuation<? super UploadImageResponse> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new PlayerFeedbackKmpService$uploadScreenShot$2$1(this, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}

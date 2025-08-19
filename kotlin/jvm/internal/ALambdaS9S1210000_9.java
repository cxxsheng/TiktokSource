package kotlin.jvm.internal;

import X.C0GFS;
import X.C0GNG;
import X.C1G59;
import X.C2274291DtI;
import android.os.Parcelable;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.ugc.aweme.creative.ContextModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes2.dex */
public class ALambdaS9S1210000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1210000_9 aLambdaS9S1210000_9, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS9S1210000_9.z3) {
            C0GNG c0gng = (C0GNG) aLambdaS9S1210000_9.l2;
            if (c0gng != null) {
                c0gng.LJI(1);
            }
        } else {
            C0GNG c0gng2 = (C0GNG) aLambdaS9S1210000_9.l2;
            if (c0gng2 != null) {
                c0gng2.LIZ(1);
            }
        }
        Function1 function1 = (Function1) aLambdaS9S1210000_9.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcPrepare download file error isVideo:");
        sb.append(aLambdaS9S1210000_9.z3);
        sb.append(" uri:");
        sb.append(aLambdaS9S1210000_9.s0);
        function1.invoke(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1210000_9 aLambdaS9S1210000_9, Object obj) {
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C2274291DtI.LJFF((AICreationComponent) aLambdaS9S1210000_9.l2), "//tools/ai_creation/multi_lora/choose");
        smartRouteBuildRoute.withParam("short_video_context", ((AICreationComponent) aLambdaS9S1210000_9.l2).getShortVideoContext());
        Intrinsics.checkNotNull(aiPortraitModelListResponse, "null cannot be cast to non-null type android.os.Parcelable");
        smartRouteBuildRoute.withParam("model_list_response", (Parcelable) aiPortraitModelListResponse);
        AICreationModel aICreationModel = (AICreationModel) aLambdaS9S1210000_9.l1;
        Intrinsics.checkNotNull(aICreationModel, "null cannot be cast to non-null type android.os.Parcelable");
        smartRouteBuildRoute.withParam("ai_creation_model", (Parcelable) aICreationModel);
        smartRouteBuildRoute.withParam("is_dark_mode", aLambdaS9S1210000_9.z3);
        smartRouteBuildRoute.withParam("enter_from", aLambdaS9S1210000_9.s0);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1210000_9 aLambdaS9S1210000_9, Object obj) {
        String strLJJIJIIJI;
        Object objValueOf;
        ContextModel contextModelLJJIFFI;
        ContextModel contextModelLJJIFFI2;
        String createAppVersion;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS9S1210000_9.l1;
        Object longOrNull = null;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        creativeMobEvent.appendParam("creation_id", strLJJIJIIJI);
        AwemeDraft awemeDraft2 = (AwemeDraft) aLambdaS9S1210000_9.l1;
        if (awemeDraft2 != null) {
            objValueOf = Integer.valueOf(awemeDraft2.LJJIJIL());
        } else {
            objValueOf = null;
        }
        creativeMobEvent.appendParam("draft_type", objValueOf);
        AwemeDraft awemeDraft3 = (AwemeDraft) aLambdaS9S1210000_9.l1;
        if (awemeDraft3 != null && (contextModelLJJIFFI2 = awemeDraft3.LJJIFFI()) != null && (createAppVersion = contextModelLJJIFFI2.getCreateAppVersion()) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(createAppVersion);
        }
        creativeMobEvent.appendParam("create_app_version", longOrNull);
        AwemeDraft awemeDraft4 = (AwemeDraft) aLambdaS9S1210000_9.l1;
        int i = 0;
        if (awemeDraft4 != null && (contextModelLJJIFFI = awemeDraft4.LJJIFFI()) != null && contextModelLJJIFFI.isVideoComposerCreation()) {
            i = 1;
        }
        creativeMobEvent.appendParam("is_from_composer", i);
        creativeMobEvent.appendParam("is_load_end", aLambdaS9S1210000_9.z3 ? 1 : 0);
        creativeMobEvent.appendParam("tag", aLambdaS9S1210000_9.s0);
        Throwable th = (Throwable) aLambdaS9S1210000_9.l2;
        if (th != null) {
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            creativeMobEvent.appendParam("call_trace", stackTraceString);
            C1G59.LJI(C0GFS.LIZIZ, stackTraceString);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1210000_9(AwemeDraft awemeDraft, boolean z, String str, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.z3 = z;
        this.s0 = str;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S1210000_9(boolean z, boolean z2, C0GNG c0gng, Function1<? super String, Unit> function1, String str) {
        super(1);
        this.$t = str;
        this.z3 = z;
        this.l2 = z2;
        this.l1 = c0gng;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1210000_9(AICreationComponent aICreationComponent, AICreationModel aICreationModel, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = aICreationComponent;
        this.l1 = aICreationModel;
        this.z3 = z;
        this.s0 = str;
    }
}

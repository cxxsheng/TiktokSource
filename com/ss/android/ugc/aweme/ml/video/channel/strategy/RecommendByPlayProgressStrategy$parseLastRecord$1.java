package com.ss.android.ugc.aweme.ml.video.channel.strategy;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy$parseLastRecord$1", f = "RecommendByPlayProgressStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecommendByPlayProgressStrategy$parseLastRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public RecommendByPlayProgressStrategy$parseLastRecord$1(Continuation<? super RecommendByPlayProgressStrategy$parseLastRecord$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendByPlayProgressStrategy$parseLastRecord$1 recommendByPlayProgressStrategy$parseLastRecord$1 = new RecommendByPlayProgressStrategy$parseLastRecord$1(continuation);
        recommendByPlayProgressStrategy$parseLastRecord$1.L$0 = obj;
        return recommendByPlayProgressStrategy$parseLastRecord$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
                Keva repo = Keva.getRepo("ml_video_channel_play_progress");
                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                JSONObject jSONObject = new JSONObject(repo.getString("last_record", ""));
                String strOptString = jSONObject.optString("auto");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) strOptString, new char[]{','}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{':'}, false, 0, 6, (Object) null);
                    RecommendByPlayProgressStrategy.LIZIZ.LIZ(listSplit$default.get(0), listSplit$default.get(1));
                }
                String strOptString2 = jSONObject.optString("click");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new char[]{','}, false, 0, 6, (Object) null).iterator();
                while (it2.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new char[]{':'}, false, 0, 6, (Object) null);
                    RecommendByPlayProgressStrategy.LIZJ.LIZ(listSplit$default2.get(0), listSplit$default2.get(1));
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.str.RecommendByPlayProgressStrategy$parseLastRecord$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

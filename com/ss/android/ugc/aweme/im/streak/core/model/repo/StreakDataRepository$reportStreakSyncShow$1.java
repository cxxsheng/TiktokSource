package com.ss.android.ugc.aweme.im.streak.core.model.repo;

import X.C15N6;
import X.C15NH;
import X.C1730050v0q;
import X.C1737530vCu;
import X.C1748600vUl;
import X.C1866710yZG;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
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
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository$reportStreakSyncShow$1", f = "StreakDataRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class StreakDataRepository$reportStreakSyncShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C15N6 $cacheBizData;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ C15N6 $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakDataRepository$reportStreakSyncShow$1(C15N6 c15n6, C15N6 c15n62, String str, Continuation<? super StreakDataRepository$reportStreakSyncShow$1> continuation) {
        super(2, continuation);
        this.$cacheBizData = c15n6;
        this.$data = c15n62;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakDataRepository$reportStreakSyncShow$1(this.$cacheBizData, this.$data, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long jLIZ = C1737530vCu.LIZ();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            long jLJIILL = platformAbility.getApplication().LJIILL();
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportStreakSyncShow: ");
            sb.append(jLIZ);
            sb.append(',');
            sb.append(this.$cacheBizData.LJFF);
            sb.append(',');
            sb.append(this.$data.LIZ.r);
            sb.append(',');
            sb.append(jLJIILL);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), this.$conversationId, 4);
            long jMax = jLIZ - Math.max(this.$cacheBizData.LJFF, Math.max(this.$data.LIZ.r, jLJIILL));
            String conversationId = this.$conversationId;
            boolean z = this.$cacheBizData.LJI;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (C15NH.LIZ(false)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("conversation_id", conversationId);
                jSONObject.put("is_first_time", z ? 1 : 0);
                C1730050v0q.LIZ().getClass();
                jSONObject.put("im_init_cost", SDKManager.o.getInitTime() - platformAbility.getBootLog().LIZIZ());
                jSONObject.put("ws_bind_cost", platformAbility.getFrontier().LIZ() - platformAbility.getBootLog().LIZIZ());
                jSONObject.put("cost", jMax);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("im_streak_sync_show:");
                sb2.append(jSONObject);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), conversationId, 4);
                C1866710yZG.LJI("im_streak_sync_show", jSONObject);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

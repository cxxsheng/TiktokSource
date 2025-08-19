package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GFD;
import X.C0GHA;
import X.C0GPW;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C416740GFp;
import X.C416750GFq;
import X.C417290GHs;
import X.C418540GMn;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$createModel$2$1", f = "AIGCLoraServiceTaskBizImpl.kt", i = {}, l = {354, 380}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl$createModel$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<AiProfileTaskResponse> $cont;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ boolean $isASync;
    public final /* synthetic */ List<LoraAigcResource> $loraPortraitList;
    public final /* synthetic */ boolean $needGenerateLora;
    public final /* synthetic */ boolean $needGenerateSticker;
    public final /* synthetic */ String $stickerId;
    public int label;
    public final /* synthetic */ AIGCLoraServiceTaskBizImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIGCLoraServiceTaskBizImpl$createModel$2$1(AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl, List<LoraAigcResource> list, boolean z, String str, boolean z2, Continuation<? super AiProfileTaskResponse> continuation, String str2, boolean z3, Continuation<? super AIGCLoraServiceTaskBizImpl$createModel$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = aIGCLoraServiceTaskBizImpl;
        this.$loraPortraitList = list;
        this.$isASync = z;
        this.$stickerId = str;
        this.$needGenerateSticker = z2;
        this.$cont = continuation;
        this.$deviceScore = str2;
        this.$needGenerateLora = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraServiceTaskBizImpl$createModel$2$1(this.this$0, this.$loraPortraitList, this.$isASync, this.$stickerId, this.$needGenerateSticker, this.$cont, this.$deviceScore, this.$needGenerateLora, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
        C0GPW c0gpw;
        String strLJIIJ;
        C417290GHs c417290GHs;
        boolean z2;
        boolean z3;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(orThrow);
                    Continuation<AiProfileTaskResponse> continuation = this.$cont;
                    Result.m1866constructorimpl(orThrow);
                    continuation.resumeWith(orThrow);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(orThrow);
        } else {
            ResultKt.throwOnFailure(orThrow);
            AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = this.this$0;
            List<LoraAigcResource> list = this.$loraPortraitList;
            boolean z4 = this.$isASync;
            String str = this.$stickerId;
            boolean z5 = this.$needGenerateSticker;
            this.label = 1;
            aIGCLoraServiceTaskBizImpl.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            C0GHA c0ghaLIZIZ2 = C2268221DjV.LIZ().LJJJI().LIZIZ();
            Effect effect = aIGCLoraServiceTaskBizImpl.LIZJ().getEffect();
            if (effect != null && C418540GMn.LJJJJIZL(effect)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c0gpw = C416750GFq.LIZIZ;
            } else {
                c0gpw = C416740GFp.LIZIZ;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_async", Boxing.boxInt(z4 ? 1 : 0));
            linkedHashMap.put("need_generate_sticker", Boxing.boxBoolean(z5));
            Effect effect2 = aIGCLoraServiceTaskBizImpl.LIZJ().getEffect();
            if (effect2 == null || (strLJIIJ = C418540GMn.LJIIJ(effect2)) == null) {
                strLJIIJ = "";
            }
            linkedHashMap.put("aigc_type", strLJIIJ);
            C0GFD c0gfdLIZLLL = c0ghaLIZIZ2.LIZLLL(c0gpw, str, null, linkedHashMap);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LoraAigcResource) it.next()).getPath());
            }
            c0ghaLIZIZ.LJIILLIIL(c0gfdLIZLLL, arrayList, new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$uploadImages$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list2) {
                    List<? extends String> uploadRes = list2;
                    Intrinsics.checkNotNullParameter(uploadRes, "uploadRes");
                    C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "ai_creation_async", "create/model upload image success");
                    Continuation<List<String>> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(uploadRes);
                    continuation2.resumeWith(uploadRes);
                    return Unit.INSTANCE;
                }
            }, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$uploadImages$2$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    String it2 = str2;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "ai_creation_async", "create/model upload image error");
                    Continuation<List<String>> continuation2 = safeContinuation;
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    Result.m1866constructorimpl(listEmptyList);
                    continuation2.resumeWith(listEmptyList);
                    return Unit.INSTANCE;
                }
            });
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list2 = (List) orThrow;
        if (list2.size() != this.$loraPortraitList.size()) {
            Continuation<AiProfileTaskResponse> continuation2 = this.$cont;
            Result.m1866constructorimpl(null);
            continuation2.resumeWith(null);
            return Unit.INSTANCE;
        }
        List<LoraAigcResource> list3 = this.$loraPortraitList;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj2 : list3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            try {
                JSONObject jSONObject = new JSONObject(((LoraAigcResource) obj2).getExtra());
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bbox");
                boolean zOptBoolean = jSONObject.optBoolean("is_main", false);
                boolean zOptBoolean2 = jSONObject.optBoolean("from_camera", false);
                int iOptInt = jSONObject.optInt("gender");
                int iOptInt2 = jSONObject.optInt("predict_year_level");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bbox", jSONArrayOptJSONArray);
                if (zOptBoolean) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jSONObject2.put("is_main", z2);
                if (zOptBoolean2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jSONObject2.put("from_camera", z3);
                c417290GHs = new C417290GHs((String) list2.get(i2), iOptInt, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), iOptInt2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.ta.se.AIGCLoraServiceTaskBizImpl$createModel$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                c417290GHs = null;
            }
            if (c417290GHs != null) {
                arrayList2.add(c417290GHs);
            }
            i2 = i3;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "ai_creation_async", "start request create/model api");
        String str2 = this.$deviceScore;
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        boolean z6 = this.$needGenerateLora;
        this.label = 2;
        orThrow = AigcLoraBusinessServerImpl.LIZ(arrayList2, "", "", str2, boolBoxBoolean, Boolean.FALSE, null, Boolean.FALSE, null, null, z6, this);
        if (orThrow == coroutine_suspended) {
            return coroutine_suspended;
        }
        Continuation<AiProfileTaskResponse> continuation3 = this.$cont;
        Result.m1866constructorimpl(orThrow);
        continuation3.resumeWith(orThrow);
        return Unit.INSTANCE;
    }
}

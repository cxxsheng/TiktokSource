package com.ss.android.ugc.aweme.groot.legacy;

import X.AbstractC2204171B8i;
import X.C199964135r;
import X.C1B8J;
import X.C21620319cc;
import X.C374380EfJ;
import X.C383610EuC;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import com.ss.android.ugc.aweme.groot.questionnaire.ab.QuestionLargeFontAB;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnairePresenter;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class GrootFeedService implements IGrootFeedService {
    public static volatile GrootFeedService LIZIZ;

    public static GrootFeedService LJII() {
        if (LIZIZ == null) {
            synchronized (GrootFeedService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GrootFeedService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final Object getStatus() {
        return C374380EfJ.LIZIZ.get("is_in_compilation_album");
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final void LIZ(Object obj) {
        if (obj != null) {
            C374380EfJ.LIZIZ.put("is_in_compilation_album", obj);
        } else {
            C374380EfJ.LIZIZ.remove("is_in_compilation_album");
        }
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final void LIZIZ(Integer num) {
        C374380EfJ.LIZ.remove(LJIIIZ(2, num));
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final List<C1B8J> LIZLLL(C2Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C199964135r.LIZ(scene)) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C2FeedQuestionnaireComponent());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final List<AbstractC2204171B8i> LJI(C2Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C199964135r.LIZ(scene)) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C2FeedQuestionnairePresenter());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final String LIZJ(String str) {
        boolean z;
        FeedFontMode feedFontModeLIZIZ;
        Object objLIZ;
        C383610EuC.LIZ.getClass();
        if (((Boolean) QuestionLargeFontAB.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ()) == FeedFontMode.SCALE_115 || feedFontModeLIZIZ == FeedFontMode.SCALE_130)) {
            Object obj = null;
            if (str == null) {
                objLIZ = null;
            } else {
                try {
                    objLIZ = C383610EuC.LIZ(str, feedFontModeLIZIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gro1.que.com.que10", "safaplarfonpra", "java/lang/Throwable", ProfileManager.VERSION);
                    objLIZ = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objLIZ);
                }
            }
            Result.m1866constructorimpl(objLIZ);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZ);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "QuestionnaireLargeFontError");
            }
            if (!Result.m1872isFailureimpl(objLIZ)) {
                obj = objLIZ;
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return str2;
            }
        }
        return str;
    }

    public static String LJIIIZ(int i, Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(num);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final QuestionCache LJFF(int i, Integer num) {
        QuestionCache questionCache = C374380EfJ.LIZ.get(LJIIIZ(i, num));
        if (questionCache == null) {
            return new QuestionCache();
        }
        return questionCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(int r8, java.lang.Integer r9, kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.groot.model.QuestionCache>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$1
            if (r0 == 0) goto L20
            r6 = r10
            com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$1 r6 = (com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2e
            if (r0 != r4) goto L26
            goto L5c
        L20:
            com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$1 r6 = new com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$1
            r6.<init>(r7, r10)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.quota.BDNetworkTagManager r1 = com.ss.android.ugc.quota.BDNetworkTagManager.getInstance()     // Catch: java.lang.Exception -> L65
            com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$buildBDNetworkTag$1 r0 = new com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$executeApiCall$buildBDNetworkTag$1     // Catch: java.lang.Exception -> L65
            r0.<init>()     // Catch: java.lang.Exception -> L65
            android.util.Pair r3 = r1.buildBDNetworkTag(r0)     // Catch: java.lang.Exception -> L65
            com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi$Companion r0 = com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi.LIZ     // Catch: java.lang.Exception -> L65
            r0.getClass()     // Catch: java.lang.Exception -> L65
            kotlin.Lazy<com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi> r0 = com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L65
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Exception -> L65
            com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi r2 = (com.ss.android.ugc.aweme.groot.questionnaire.api.QuestionApi) r2     // Catch: java.lang.Exception -> L65
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)     // Catch: java.lang.Exception -> L65
            java.lang.Object r0 = r3.second     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L65
            r6.label = r4     // Catch: java.lang.Exception -> L65
            java.lang.Object r1 = r2.getCacheQuestionnaire(r1, r9, r0, r6)     // Catch: java.lang.Exception -> L65
            if (r1 != r5) goto L5f
            return r5
        L5c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L65
        L5f:
            com.ss.android.ugc.aweme.groot.model.QuestionCache r1 = (com.ss.android.ugc.aweme.groot.model.QuestionCache) r1     // Catch: java.lang.Exception -> L65
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Exception -> L65
            return r1
        L65:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.gro1.leg.gro24"
            java.lang.String r0 = "exeapical12e7rqce"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.groot.legacy.GrootFeedService.LJIIIIZZ(int, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIIJ(int i, int i2, Integer num, String str) {
        int iIntValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("quest_status", i2);
        eventMapBuilderNewBuilder.appendParam("task_id", str);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, i);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("sub_scene", iIntValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quest_survey", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.groot.legacy.GrootFeedService", "com.ss.android.ugc.aweme.groot.legacy.GrootFeedService", "mobQuestionSurvey", "(ILjava/lang/Integer;Ljava/lang/String;I)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.groot.service.IGrootFeedService
    public final void LJ(int i, Integer num, long j, Function0<Unit> success, Function0<Unit> failed) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failed, "failed");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new GrootFeedService$fetchQuestionnaireAsyncDelay$1(j, this, i, num, failed, success, null), 3, null);
    }
}

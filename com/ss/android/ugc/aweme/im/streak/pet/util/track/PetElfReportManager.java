package com.ss.android.ugc.aweme.im.streak.pet.util.track;

import X.C1748600vUl;
import X.C1866710yZG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMPetSLOReportSettings;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PetElfReportManager {
    public static final PetElfReportManager LIZ = new PetElfReportManager();
    public static final ConcurrentHashMap<String, Job> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Job> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Job> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();

    public static void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!IMPetSLOReportSettings.LIZ().LIZLLL()) {
            return;
        }
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZLLL;
        Job job = concurrentHashMap.get(conversationId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.put(conversationId, IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new PetElfReportManager$onOpenAchievePage$1(conversationId, null)));
    }

    public static void LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!IMPetSLOReportSettings.LIZ().LIZLLL()) {
            return;
        }
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZJ;
        Job job = concurrentHashMap.get(conversationId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.put(conversationId, IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new PetElfReportManager$onShowPetWidget$1(conversationId, null)));
    }

    public static void LJII(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!IMPetSLOReportSettings.LIZ().LIZLLL()) {
            return;
        }
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZIZ;
        Job job = concurrentHashMap.get(conversationId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.put(conversationId, IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new PetElfReportManager$tryReportConsistency$1(conversationId, null)));
    }

    public static void LIZIZ(String str) {
        if (!IMPetSLOReportSettings.LIZ().LIZLLL()) {
            return;
        }
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZJ;
        Job job = concurrentHashMap.get(str);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ConcurrentHashMap<String, Job> concurrentHashMap2 = LIZIZ;
        Job job2 = concurrentHashMap2.get(str);
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        ConcurrentHashMap<String, Job> concurrentHashMap3 = LIZLLL;
        Job job3 = concurrentHashMap3.get(str);
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.remove(str);
        concurrentHashMap2.remove(str);
        concurrentHashMap3.remove(str);
        LJ.remove(str);
        LJFF.remove(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0cOE] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0bIO, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(com.bytedance.im.core.model.Conversation r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJ(com.bytedance.im.core.model.Conversation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZ(String str, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        if (!IMPetSLOReportSettings.LIZ().LIZLLL()) {
            return;
        }
        Job job = (Job) concurrentHashMap2.get(str);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap2.remove(str);
        concurrentHashMap.remove(str);
    }

    public static void LJFF(String str, boolean z, boolean z2) {
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZLLL;
        if (!concurrentHashMap.containsKey(str)) {
            return;
        }
        if (RandomKt.Random(System.currentTimeMillis()).nextFloat() < IMPetSLOReportSettings.LIZ().LIZJ() || !z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("conversation_id", str);
            String strRelease = LJFF.get(str);
            if (strRelease == null) {
                strRelease = "default";
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("-timeout");
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("stage", strRelease);
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put(Scene.SCENE_SERVICE, "achievePage");
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("im_flame_pet_load:");
            sb2.append(jSONObject);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), str, 4);
            C1866710yZG.LJI("im_flame_pet_load", jSONObject);
        }
        LJFF.remove(str);
        Job job = concurrentHashMap.get(str);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.remove(str);
    }

    public static void LJI(String str, boolean z, boolean z2) {
        ConcurrentHashMap<String, Job> concurrentHashMap = LIZJ;
        if (!concurrentHashMap.containsKey(str)) {
            return;
        }
        if (RandomKt.Random(System.currentTimeMillis()).nextFloat() < IMPetSLOReportSettings.LIZ().LJI() || !z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("conversation_id", str);
            String strRelease = LJ.get(str);
            if (strRelease == null) {
                strRelease = "default";
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("-timeout");
                strRelease = StringBuilderCache.release(sb);
            }
            jSONObject.put("stage", strRelease);
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put(Scene.SCENE_SERVICE, "widget");
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("im_flame_pet_load:");
            sb2.append(jSONObject);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), str, 4);
            C1866710yZG.LJI("im_flame_pet_load", jSONObject);
        }
        LJ.remove(str);
        Job job = concurrentHashMap.get(str);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        concurrentHashMap.remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "stage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0vUl r2 = X.C1748600vUl.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PetElfReport enterFrom="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", stage="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", code="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            X.C1748600vUl.LJFF(r2, r1, r7, r0)
            X.0b3x r0 = com.ss.android.ugc.aweme.im.streak.pet.settings.IMPetSLOReportSettings.LIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L40
            return
        L40:
            java.lang.String r0 = "widget"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r4 = -1
            r3 = 2
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L67
            if (r5 != r3) goto L56
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJ
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r0 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LIZJ
            LIZ(r7, r1, r0)
            return
        L56:
            if (r5 == 0) goto L65
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJ
            r0.put(r7, r8)
            if (r5 == r4) goto L87
            if (r5 != r1) goto L65
        L61:
            LJI(r7, r1, r2)
            return
        L65:
            r1 = 0
            goto L61
        L67:
            java.lang.String r0 = "achievePage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L87
            if (r5 != r3) goto L79
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJFF
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r0 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LIZLLL
            LIZ(r7, r1, r0)
            return
        L79:
            if (r5 == 0) goto L88
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJFF
            r0.put(r7, r8)
            if (r5 == r4) goto L87
            if (r5 != r1) goto L88
        L84:
            LJFF(r7, r1, r2)
        L87:
            return
        L88:
            r1 = 0
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager.LJIIIIZZ(int, java.lang.String, java.lang.String, java.lang.String):void");
    }
}

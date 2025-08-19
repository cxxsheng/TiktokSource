package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import X.C0LSL;
import X.C0LST;
import X.C547560LSt;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class UploadRequest {
    public static final int LJIIIZ;
    public static final List<Integer> LJIIJ;
    public final C0LSL LIZ;
    public final Context LIZIZ;
    public final boolean LIZJ;
    public volatile int LIZLLL;
    public volatile List<UploadMsgData> LJ;
    public volatile Map<String, ? extends Object> LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public volatile boolean LJIIIIZZ;

    static {
        Integer numValueOf;
        List<Long> retryDelay = C0LST.LIZ.getRetryDelay();
        if (retryDelay != null) {
            numValueOf = Integer.valueOf(retryDelay.size());
        } else {
            numValueOf = null;
        }
        LJIIIZ = C547560LSt.LIZIZ(0, numValueOf) + 1;
        LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 8});
    }

    public static void LIZ(List list) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UploadRequest$offlineDebugLog$1(list, null), 2, null);
    }

    public final void LIZJ(List<UploadMsgData> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((UploadMsgData) it.next()).setFirstUpload(Boolean.valueOf(this.LJIIIIZZ));
        }
    }

    public UploadRequest(C0LSL c0lsl, Context mContext, boolean z) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = c0lsl;
        this.LIZIZ = mContext;
        this.LIZJ = z;
        this.LJIIIIZZ = true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(2:4|(1:6)(1:14))(0)|7|(1:(1:(6:173|174|(1:178)|179|180|181)(2:12|13))(1:15))(2:16|(4:18|(1:20)|21|22)(4:23|(4:27|(1:29)(7:33|(1:35)(1:48)|36|(3:38|(1:40)(1:47)|41)|42|(1:44)(1:46)|45)|30|(1:32)(1:49))|180|181))|182|50|(1:63)(1:56)|(4:58|(1:60)|61|62)(4:64|(14:70|(3:73|(2:196|75)(1:197)|71)|195|68|69|185|76|(1:78)(1:79)|184|82|(2:84|(2:137|(2:148|(1:155))(10:141|(1:143)|144|(2:147|145)|193|149|(1:151)|152|(0)|(0)))(13:88|(7:91|(1:93)(1:102)|94|(1:96)(1:101)|(2:98|188)(2:100|189)|99|89)|187|103|(1:105)|106|(3:108|(8:111|(1:113)(1:125)|114|(2:116|(1:118))(1:124)|119|(2:121|191)(2:123|192)|122|109)|190)|126|(1:128)|129|(1:131)|132|(3:134|(0)|(0))(0)))(2:156|(2:158|(8:160|(2:163|161)|194|164|(1:166)|167|(1:170)|(1:172))(0)))|174|(2:176|178)|179)(11:68|69|185|76|(0)(0)|184|82|(0)(0)|174|(0)|179)|180|181)) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e0, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r14, "c.b.lo.aw.groupon.bas2.byt3.msg4.str.upl43", "gjpar", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log("UploadRequest", O.O.C("parse to json fail: ", r14.getMessage()));
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0315 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159 A[Catch: Exception -> 0x0175, TryCatch #1 {Exception -> 0x0175, blocks: (B:76:0x014d, B:78:0x0159, B:79:0x0167), top: B:185:0x014d }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167 A[Catch: Exception -> 0x0175, TRY_LEAVE, TryCatch #1 {Exception -> 0x0175, blocks: (B:76:0x014d, B:78:0x0159, B:79:0x0167), top: B:185:0x014d }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0188  */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0LSO] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData> r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.UploadRequest.LIZIZ(java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

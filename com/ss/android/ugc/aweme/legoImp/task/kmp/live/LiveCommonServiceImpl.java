package com.ss.android.ugc.aweme.legoImp.task.kmp.live;

import android.net.Uri;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.kmp.live.service.ILiveCommonServiceApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveCommonServiceImpl implements ILiveCommonServiceApi {
    public static volatile LiveCommonServiceImpl LIZIZ;
    public final String LIZ = "ILiveCommonServiceApi";

    public static LiveCommonServiceImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (LiveCommonServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveCommonServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.kmp.live.service.ILiveCommonServiceApi
    public final void LJIJJ(String schema, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            if (z) {
                liveService.handleSchemaWithHostFallback(ActivityStack.getTopActivity(), schema);
            } else {
                liveService.handleSchema(ActivityStack.getTopActivity(), Uri.parse(schema));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[Catch: Exception -> 0x00b8, TryCatch #0 {Exception -> 0x00b8, blocks: (B:5:0x0011, B:7:0x001a, B:8:0x0028, B:10:0x003a, B:11:0x0049, B:13:0x004f, B:14:0x0061, B:17:0x006a, B:18:0x0077, B:20:0x007d, B:21:0x0091, B:23:0x00b4, B:16:0x0067), top: B:28:0x0011 }] */
    @Override // com.bytedance.kmp.live.service.ILiveCommonServiceApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C922640a0Z r7, java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "commonParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "bizParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.app.Activity r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r4 != 0) goto L11
            return
        L11:
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.Exception -> Lb8
            r3.<init>()     // Catch: java.lang.Exception -> Lb8
            X.0EwC r2 = r7.LJI     // Catch: java.lang.Exception -> Lb8
            if (r2 == 0) goto L28
            java.lang.String r1 = "live.intent.extra.PULL_STREAM_DATA"
            java.lang.String r0 = r2.LIZ     // Catch: java.lang.Exception -> Lb8
            r3.putString(r1, r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r1 = "live.intent.extra.PULL_DEFAULT_RESOLUTION"
            java.lang.String r0 = r2.LIZIZ     // Catch: java.lang.Exception -> Lb8
            r3.putString(r1, r0)     // Catch: java.lang.Exception -> Lb8
        L28:
            java.lang.String r1 = "live.intent.extra.REQUEST_ID"
            java.lang.String r0 = r7.LJFF     // Catch: java.lang.Exception -> Lb8
            r3.putString(r1, r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r7.LIZLLL     // Catch: java.lang.Exception -> Lb8
            r3.putString(r1, r0)     // Catch: java.lang.Exception -> Lb8
            java.util.List<java.lang.String> r1 = r7.LJ     // Catch: java.lang.Exception -> Lb8
            if (r1 == 0) goto L67
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb8
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Exception -> Lb8
            r5.<init>(r0)     // Catch: java.lang.Exception -> Lb8
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Exception -> Lb8
        L49:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> Lb8
            if (r0 == 0) goto L61
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lb8
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Lb8
            r5.add(r0)     // Catch: java.lang.Exception -> Lb8
            goto L49
        L61:
            long[] r1 = kotlin.collections.CollectionsKt.toLongArray(r5)     // Catch: java.lang.Exception -> Lb8
            if (r1 != 0) goto L6a
        L67:
            r0 = 0
            long[] r1 = new long[r0]     // Catch: java.lang.Exception -> Lb8
        L6a:
            java.lang.String r0 = "live.intent.extra.ENTER_ROOM_IDS"
            r3.putLongArray(r0, r1)     // Catch: java.lang.Exception -> Lb8
            java.util.Set r0 = r8.entrySet()     // Catch: java.lang.Exception -> Lb8
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> Lb8
        L77:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> Lb8
            if (r0 == 0) goto L91
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> Lb8
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> Lb8
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Exception -> Lb8
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb8
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lb8
            com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt.put(r3, r1, r0)     // Catch: java.lang.Exception -> Lb8
            goto L77
        L91:
            X.0a1P r2 = new X.0a1P     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = r7.LIZJ     // Catch: java.lang.Exception -> Lb8
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> Lb8
            r2.<init>(r4, r0)     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = r7.LIZ     // Catch: java.lang.Exception -> Lb8
            X.0a0d r1 = r2.LIZIZ     // Catch: java.lang.Exception -> Lb8
            r1.LJ = r0     // Catch: java.lang.Exception -> Lb8
            java.lang.String r0 = r7.LIZIZ     // Catch: java.lang.Exception -> Lb8
            r1.LJFF = r0     // Catch: java.lang.Exception -> Lb8
            r0 = 1
            r2.LJ = r0     // Catch: java.lang.Exception -> Lb8
            r1.LJII = r3     // Catch: java.lang.Exception -> Lb8
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Exception -> Lb8
            r0.LJJLIL()     // Catch: java.lang.Exception -> Lb8
            X.0aOU r0 = X.C620150ODy.LIZ
            r0.LIZJ(r2)     // Catch: java.lang.Exception -> Lb8
            return
        Lb8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.le.ta.km.l.LiveCommonServiceImpl"
            java.lang.String r2 = "enro"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = r6.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "kmp enter room error: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.e(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.kmp.live.LiveCommonServiceImpl.LJIIL(X.0a0Z, java.util.Map):void");
    }
}

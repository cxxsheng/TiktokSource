package com.bytedance.bdlocation_monitor;

import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class LocationApiActionInvoker implements ActionInvoker {
    public final int STRATEGY_INTERCEPT = 1;
    public final int STRATEGY_FREQUENCY = 2;
    public ConcurrentHashMap<String, Long> apiCallTimestampMap = new ConcurrentHashMap<>();
    public WeakHashMap<Object, Object> apiCallInstanceMap = new WeakHashMap<>();

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
    }

    private final void debugLog(String str) {
        if (Intrinsics.areEqual("local_test", BDLocationConfig.getChannel()) || Intrinsics.areEqual("debug", BDLocationConfig.getChannel())) {
            Logger.d("location_api_monitor", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8 A[PHI: r3
      0x00c8: PHI (r3v3 boolean) = (r3v2 boolean), (r3v6 boolean), (r3v6 boolean), (r3v6 boolean) binds: [B:39:0x0091, B:41:0x0099, B:43:0x00a3, B:48:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1 A[Catch: all -> 0x01e4, TryCatch #0 {all -> 0x01e4, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0011, B:17:0x004c, B:18:0x0054, B:30:0x0075, B:31:0x0076, B:33:0x007c, B:35:0x0084, B:40:0x0093, B:42:0x009b, B:44:0x00a5, B:46:0x00b3, B:47:0x00b9, B:52:0x00cc, B:53:0x00d0, B:56:0x00d9, B:58:0x00e1, B:60:0x00ee, B:63:0x0116, B:64:0x0123, B:70:0x01b9, B:73:0x01bc, B:74:0x01bd, B:11:0x003d, B:75:0x01be, B:77:0x01ca, B:80:0x01dd, B:79:0x01d6, B:20:0x0057, B:23:0x0064, B:66:0x0181, B:68:0x01b0, B:69:0x01b3, B:22:0x005f), top: B:85:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116 A[Catch: all -> 0x01e4, TryCatch #0 {all -> 0x01e4, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0011, B:17:0x004c, B:18:0x0054, B:30:0x0075, B:31:0x0076, B:33:0x007c, B:35:0x0084, B:40:0x0093, B:42:0x009b, B:44:0x00a5, B:46:0x00b3, B:47:0x00b9, B:52:0x00cc, B:53:0x00d0, B:56:0x00d9, B:58:0x00e1, B:60:0x00ee, B:63:0x0116, B:64:0x0123, B:70:0x01b9, B:73:0x01bc, B:74:0x01bd, B:11:0x003d, B:75:0x01be, B:77:0x01ca, B:80:0x01dd, B:79:0x01d6, B:20:0x0057, B:23:0x0064, B:66:0x0181, B:68:0x01b0, B:69:0x01b3, B:22:0x005f), top: B:85:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.helios.statichook.api.Result preInvoke(int r21, java.lang.String r22, java.lang.String r23, java.lang.Object r24, java.lang.Object[] r25, java.lang.String r26, com.bytedance.helios.statichook.api.ExtraInfo r27) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation_monitor.LocationApiActionInvoker.preInvoke(int, java.lang.String, java.lang.String, java.lang.Object, java.lang.Object[], java.lang.String, com.bytedance.helios.statichook.api.ExtraInfo):com.bytedance.helios.statichook.api.Result");
    }
}

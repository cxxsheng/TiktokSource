package com.bytedance.applog.priority.original;

import X.C21681219mR;
import X.C21682519me;
import X.C414030G5e;
import X.InterfaceC21679819mD;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class Engine {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZ;
    public final PriorityCallback LIZIZ;
    public final InterfaceC21679819mD LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public C21681219mR LJI;
    public final C414030G5e LJII;
    public final DatabasePool LJIIIIZZ;
    public C21682519me LJIIIZ;
    public C21682519me LJIIJ;
    public C21682519me LJIIJJI;

    public final ConcurrentHashMap<Model$PriorityName, Worker> LIZIZ() {
        return (ConcurrentHashMap) this.LJFF.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Engine-");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() throws JSONException {
        if (this.LJIIIZ == null && this.LJIIJ == null && this.LJIIJJI == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        C21682519me c21682519me = this.LJIIIZ;
        if (c21682519me != null) {
            jSONObject.put("backoff_priority", c21682519me.LIZ());
        }
        C21682519me c21682519me2 = this.LJIIJ;
        if (c21682519me2 != null) {
            jSONObject.put("event_priority_config", c21682519me2.LIZ());
        }
        C21682519me c21682519me3 = this.LJIIJJI;
        if (c21682519me3 != null) {
            jSONObject.put("group_priority", c21682519me3.LIZ());
        }
        return jSONObject;
    }

    public final void LJ(JSONObject json) {
        boolean z;
        Intrinsics.checkNotNullParameter(json, "json");
        if (!json.has("backoff_priority_list") && !json.has("event_priority_config") && !json.has("group_priority_list")) {
            return;
        }
        JSONObject jSONObjectLIZ = this.LJII.LIZ();
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        boolean zLJFF = LJFF(json, jSONObjectLIZ, "backoff_priority_list");
        if (!LJFF(json, jSONObjectLIZ, "event_priority_config") && !zLJFF) {
            z = false;
        } else {
            z = true;
        }
        if (!LJFF(json, jSONObjectLIZ, "group_priority_list") && !z) {
            this.LIZJ.LIZIZ("{} upgrade broken for same config!", this);
            return;
        }
        C414030G5e c414030G5e = this.LJII;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "finalJson.toString()");
        c414030G5e.getClass();
        c414030G5e.LIZIZ.storeStringJustDisk(c414030G5e.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        LIZJ(jSONObjectLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0252 A[Catch: all -> 0x02ce, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0024, B:7:0x0029, B:9:0x003a, B:13:0x0046, B:15:0x0054, B:16:0x0059, B:18:0x006a, B:19:0x006f, B:20:0x00ff, B:22:0x0105, B:24:0x011b, B:28:0x0126, B:34:0x0172, B:36:0x018a, B:37:0x01b8, B:39:0x01c4, B:40:0x01f8, B:29:0x0147, B:33:0x0152, B:41:0x022c, B:43:0x024b, B:48:0x0266, B:50:0x0274, B:55:0x028f, B:57:0x029d, B:62:0x02b8, B:59:0x02a4, B:61:0x02ac, B:52:0x027b, B:54:0x0283, B:45:0x0252, B:47:0x025a), top: B:68:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x027b A[Catch: all -> 0x02ce, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0024, B:7:0x0029, B:9:0x003a, B:13:0x0046, B:15:0x0054, B:16:0x0059, B:18:0x006a, B:19:0x006f, B:20:0x00ff, B:22:0x0105, B:24:0x011b, B:28:0x0126, B:34:0x0172, B:36:0x018a, B:37:0x01b8, B:39:0x01c4, B:40:0x01f8, B:29:0x0147, B:33:0x0152, B:41:0x022c, B:43:0x024b, B:48:0x0266, B:50:0x0274, B:55:0x028f, B:57:0x029d, B:62:0x02b8, B:59:0x02a4, B:61:0x02ac, B:52:0x027b, B:54:0x0283, B:45:0x0252, B:47:0x025a), top: B:68:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02a4 A[Catch: all -> 0x02ce, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0024, B:7:0x0029, B:9:0x003a, B:13:0x0046, B:15:0x0054, B:16:0x0059, B:18:0x006a, B:19:0x006f, B:20:0x00ff, B:22:0x0105, B:24:0x011b, B:28:0x0126, B:34:0x0172, B:36:0x018a, B:37:0x01b8, B:39:0x01c4, B:40:0x01f8, B:29:0x0147, B:33:0x0152, B:41:0x022c, B:43:0x024b, B:48:0x0266, B:50:0x0274, B:55:0x028f, B:57:0x029d, B:62:0x02b8, B:59:0x02a4, B:61:0x02ac, B:52:0x027b, B:54:0x0283, B:45:0x0252, B:47:0x025a), top: B:68:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(org.json.JSONObject r34) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.priority.original.Engine.LIZJ(org.json.JSONObject):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r6) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJFF(org.json.JSONObject r9, org.json.JSONObject r10, java.lang.String r11) throws org.json.JSONException {
        /*
            org.json.JSONObject r8 = r9.optJSONObject(r11)
            r7 = 0
            if (r8 == 0) goto L4c
            org.json.JSONObject r9 = r10.optJSONObject(r11)
            r6 = 0
            r5 = 1
            if (r9 == 0) goto L48
            java.lang.String r0 = "version"
            int r4 = r8.optInt(r0, r7)
            java.lang.String r1 = "config_ids"
            org.json.JSONArray r3 = r8.optJSONArray(r1)
            X.19me r2 = new X.19me
            int r0 = r9.optInt(r0, r7)
            org.json.JSONArray r1 = r9.optJSONArray(r1)
            r2.<init>(r1, r0)
            if (r4 > r0) goto L3e
            if (r4 < r0) goto L44
            if (r3 == 0) goto L42
            java.lang.String r0 = r3.toString()
        L32:
            if (r1 == 0) goto L38
            java.lang.String r6 = r1.toString()
        L38:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto L44
        L3e:
            r10.put(r11, r8)
            return r5
        L42:
            r0 = r6
            goto L32
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L4c
        L48:
            r10.put(r11, r8)
            return r5
        L4c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.priority.original.Engine.LJFF(org.json.JSONObject, org.json.JSONObject, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.String r31, int r32, X.C21679319m8 r33) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.priority.original.Engine.LIZLLL(java.lang.String, int, X.19m8):boolean");
    }

    public Engine(Context context, String appId, PriorityCallback callback, InterfaceC21679819mD logger, String defaultReportHost, String defaultReportPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(defaultReportHost, "defaultReportHost");
        Intrinsics.checkNotNullParameter(defaultReportPath, "defaultReportPath");
        this.LIZ = appId;
        this.LIZIZ = callback;
        this.LIZJ = logger;
        this.LIZLLL = defaultReportHost;
        this.LJ = defaultReportPath;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(3));
        this.LJI = new C21681219mR(new CopyOnWriteArrayList());
        this.LJII = new C414030G5e(context, appId);
        this.LJIIIIZZ = new DatabasePool(context, appId);
    }
}

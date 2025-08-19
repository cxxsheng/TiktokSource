package com.ss.android.ugc.aweme.discover.metrics;

import X.C01K3;
import X.C0Z71;
import X.C1178380gf3;
import X.C1178640gfT;
import X.C1182980gmT;
import X.C1183010gmW;
import X.C1183050gma;
import X.C164900dQ;
import X.C211100ks;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1182810gmC;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataException;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.PrematureEOFException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchResultShowEvent {
    public C1183050gma LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public int LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public boolean LJIL;
    public long LJJ;
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public long LJJIJ;
    public long LJJIJIIJI;
    public long LJJIJIIJIL;
    public long LJJIJIL;
    public long LJJIJL;
    public long LJJIJLIJ;
    public long LJJIL;
    public long LJJIZ;
    public long LJJJ;
    public long LJJJI;
    public long LJJJIL;
    public long LJJJJ;
    public int LJJJJI;
    public long LJJJJIZL;
    public long LJJJJJ;
    public long LJJJJJL;
    public long LJJJJL;
    public long LJJJJLI;
    public long LJJJJLL;
    public long LJJJJZ;
    public long LJJJJZI;
    public InterfaceC1167540gNZ LJJJLIIL;
    public int LJJJLL;
    public int LJJJLZIJ;
    public int LJJJZ;
    public int LJJL;
    public int LJJLI;
    public int LJJLIIIIJ;
    public JsonObject LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public int LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public final int LJJLIIJ;
    public final int LJJLIL;
    public int LJJLJ;
    public int LJJLJLI;
    public int LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public final String LJJZZIII;
    public ChunkReadingReport LJL;
    public long LJLI;
    public long LJLIIIL;
    public int LJLIIL;
    public long LJLIL;
    public C1183010gmW LJLILLLLZI;
    public InterfaceC1182810gmC LJLJI;
    public Integer LJLJJI;
    public final List<ChunkMetrics> LJLJJL;
    public final Collection<String> LJLJJLL;
    public long LJLJL;
    public long LJLJLJ;
    public boolean LJLJLLL;
    public String LJLL;
    public long LJLLI;
    public NetworkUtils.NetworkType LJLLILLLL;
    public ConnectionQuality LJLLJ;
    public final String LJLLL;
    public final List<Runnable> LJLLLL;
    public final Map<String, Object> LJLLLLLL;
    public long LJLZ;

    /* JADX WARN: Removed duplicated region for block: B:234:0x0967 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(long r26, boolean r28) {
        /*
            Method dump skipped, instructions count: 2475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent.LJJII(long, boolean):void");
    }

    public final void LJIIL() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLJ = 1;
    }

    public final void LJIJJ() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJI = System.currentTimeMillis();
    }

    public final boolean LJIL() {
        if (this.LJI > 0) {
            return true;
        }
        return false;
    }

    public final void LJJIL() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJLIIL = 1;
    }

    public final void LJ() {
        if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ) && this.LJIIJJI > 0) {
            this.LJIILJJIL = System.currentTimeMillis();
        }
    }

    public final void LJI() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZIZ(this.LIZ);
    }

    public final void LJIIIIZZ() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLI = 1;
        if (this.LJJLIIIIJ == -1) {
            this.LJJLIIIIJ = 1;
        }
        C0Z71.LIZ("predict success");
    }

    public final void LJIIZILJ() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLI = 0;
        if (this.LJJLIIIIJ == -1) {
            this.LJJLIIIIJ = 0;
        }
        C0Z71.LIZ("predict fail");
    }

    public final void LJIJ() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        long j = this.LJI;
        if (j == 0) {
            j = this.LIZIZ;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJJJJZI = jCurrentTimeMillis;
        this.LJJL = (int) (jCurrentTimeMillis - j);
    }

    public final void LJJIIJ() {
        if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            this.LJIIL = System.currentTimeMillis();
            C0Z71.LIZIZ("predict reload");
            C0Z71.LIZ("predict reload start");
        }
    }

    public final void LJJJ() {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLIIIJJI = 0;
        this.LJJLIIIJJIZ = null;
        this.LJJLIIIJL = 0;
    }

    public final void LJJJI() {
        if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ) && this.LJIIJJI == 0) {
            C0Z71.LIZIZ("SearchResultShowEventTrackerNew.viewDraw");
            this.LJIIJJI = System.currentTimeMillis();
            C1178640gfT.c = true;
        }
    }

    public static void LJJIJLIJ(SearchResultShowEvent searchResultShowEvent) {
        searchResultShowEvent.getClass();
        searchResultShowEvent.LJLZ = System.currentTimeMillis();
    }

    public final void LIZIZ(ChunkMetrics chunkMetrics) {
        Intrinsics.checkNotNullParameter(chunkMetrics, "chunkMetrics");
        ((ArrayList) this.LJLJJL).add(chunkMetrics);
    }

    public final void LIZLLL(int i) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJJLZIJ = i;
    }

    public final void LJII(boolean z) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJ = z;
    }

    public final void LJIIJJI(String str) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLIIIJILLIZJL = str;
    }

    public final void LJIJJLI(long j) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJI = j;
    }

    public final void LJJIIZ(int i) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLL = i;
    }

    public final void LJJIJIL(InterfaceC1167540gNZ interfaceC1167540gNZ) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJJLIIL = interfaceC1167540gNZ;
    }

    public static void LJJIII(final SearchResultShowEvent searchResultShowEvent) {
        searchResultShowEvent.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final boolean z = true;
        if (C01K3.LIZ == 2) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0gme
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJII(jCurrentTimeMillis, z);
                }
            });
        } else {
            searchResultShowEvent.LJJII(jCurrentTimeMillis, true);
        }
    }

    public final void LIZ(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        boolean z = C211100ks.LIZ;
        if (!C1182980gmT.LJ && !C211100ks.LIZ) {
            return;
        }
        ((ConcurrentLinkedQueue) this.LJLJJLL).add(log);
    }

    public final void LIZJ(ChunkReadingReport chunkReadingReport) {
        ChunkReadingReport chunkReadingReportCopy;
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        if (chunkReadingReport != null) {
            chunkReadingReportCopy = chunkReadingReport.copy();
        } else {
            chunkReadingReportCopy = null;
        }
        this.LJL = chunkReadingReportCopy;
    }

    public final void LJFF(long j) {
        if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ) && j != 0) {
            this.LJFF = j;
        }
    }

    public final void LJIILJJIL(Long l) {
        long jCurrentTimeMillis;
        if (this.LJLJJI == null) {
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            this.LJLJJI = Integer.valueOf((int) (jCurrentTimeMillis - this.LIZIZ));
        }
    }

    public final void LJIILLIIL(Throwable th) {
        if (C164900dQ.LIZ && (th instanceof ChunkDataException)) {
            ChunkDataException chunkDataException = (ChunkDataException) th;
            this.LJJLIIIJLLLLLLLZ = FormatExtensionKtKt.toJSONString(chunkDataException.extraInfo);
            LJJ(this, chunkDataException.getCause(), th);
            return;
        }
        LJJ(this, th, null);
    }

    public final void LJIJI(long j) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        long j2 = this.LJI;
        if (j2 == 0) {
            j2 = this.LIZIZ;
        }
        this.LJJJJZI = j;
        this.LJJL = (int) (j - j2);
    }

    public final void LJJIFFI(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJLLLLLL.putAll(map);
    }

    public final void LJJIIJZLJL(String missType) {
        Intrinsics.checkNotNullParameter(missType, "missType");
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJZZI = missType;
    }

    public final void LJJIJL(Long l) {
        long jCurrentTimeMillis;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = this.LJLZ;
        if (j > 0) {
            this.LIZJ = jCurrentTimeMillis - j;
        }
    }

    public final void LJJIZ(long j) {
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        if (this.LJIIJJI != 0) {
            this.LJLI += j;
        } else {
            this.LJLIIIL += j;
        }
    }

    public final void LJIILIIL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJJLIIIJJI = 1;
        this.LJJLIIIJL = 2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务逻辑取消请求，from: ");
        sb.append(from);
        this.LJJLIIIJJIZ = StringBuilderCache.release(sb);
    }

    public SearchResultShowEvent(C1183050gma sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        this.LIZ = sceneKey;
        this.LJIJI = -1;
        this.LJJJJI = -1;
        this.LJJJLL = 999;
        this.LJJLI = -1;
        this.LJJLIIIIJ = -1;
        this.LJJLIIIJJI = -1;
        this.LJJLIIJ = -1;
        this.LJJLIL = -1;
        this.LJJZ = "";
        this.LJJZZI = "";
        this.LJJZZIII = "";
        this.LJLJJL = new ArrayList();
        this.LJLJJLL = new ConcurrentLinkedQueue();
        this.LJLJLLL = true;
        this.LJLL = "";
        this.LJLLL = "";
        this.LJLLLL = new ArrayList();
        this.LJLLLLLL = new LinkedHashMap();
    }

    public static void LJJIJIIJIL(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (((obj instanceof Integer) && ((Number) obj).intValue() < 0) || ((obj instanceof Long) && ((Number) obj).longValue() < 0)) {
                Intrinsics.checkNotNull(next);
                if (!StringsKt__StringsJVMKt.endsWith$default(next, "_v2", false, 2, null)) {
                    itKeys.remove();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove minus key: ");
                    sb.append(next);
                    sb.append(", value: ");
                    sb.append(obj);
                    CachalotALog.LIZJ("SearchResultShowEvent", StringBuilderCache.release(sb), null);
                }
            }
        }
    }

    public final void LJIILL(Object obj) {
        String str = "数据返回异常";
        if (obj instanceof ISearchBusinessModel) {
            ISearchBusinessModel iSearchBusinessModel = (ISearchBusinessModel) obj;
            if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
                if (iSearchBusinessModel == null) {
                    this.LJJLIIIJJI = 4;
                } else if (iSearchBusinessModel.getErrorCode() > 0) {
                    this.LJJLIIIJJI = 5;
                    this.LJJLIIIJL = iSearchBusinessModel.getErrorCode();
                    String message = iSearchBusinessModel.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    this.LJJLIIIJJIZ = str;
                } else {
                    this.LJJLIIIJJI = 0;
                    this.LJJLIIIJJIZ = iSearchBusinessModel.getMessage();
                }
            }
        } else if (obj instanceof FeedModel) {
            FeedModel feedModel = (FeedModel) obj;
            if (!Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
                if (feedModel == null) {
                    this.LJJLIIIJJI = 4;
                } else if (feedModel.getErrorCode() > 0) {
                    this.LJJLIIIJJI = 5;
                    this.LJJLIIIJL = feedModel.getErrorCode();
                    String message2 = feedModel.getMessage();
                    if (message2 != null) {
                        str = message2;
                    }
                    this.LJJLIIIJJIZ = str;
                } else {
                    this.LJJLIIIJJI = 0;
                    this.LJJLIIIJJIZ = feedModel.getMessage();
                }
            }
        } else if (obj != null) {
            this.LJJLIIIJJI = 0;
        }
        if (obj instanceof InterfaceC1167540gNZ) {
            LJJIJIL((InterfaceC1167540gNZ) obj);
        }
    }

    public final void LJJIJ(JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("timing_total", 0);
        int iOptInt2 = jSONObject.optInt("timing_total_v2", 0);
        JsonObject jsonObject = this.LJJLIIIJ;
        if (jsonObject != null) {
            try {
                Set<String> setKeySet = jsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str : setKeySet) {
                    JsonElement jsonElement = jsonObject.get(str);
                    if (jsonElement.isJsonPrimitive()) {
                        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                        if (asJsonPrimitive.isNumber()) {
                            jSONObject.put(str, asJsonPrimitive.getAsNumber());
                        } else if (asJsonPrimitive.isBoolean()) {
                            jSONObject.put(str, asJsonPrimitive.getAsBoolean());
                        } else if (asJsonPrimitive.isString()) {
                            if ("new_chunk_state".equals(str)) {
                                jSONObject.put("operation_name", asJsonPrimitive.getAsString());
                            }
                            jSONObject.put(str, asJsonPrimitive.getAsString());
                        }
                    }
                }
                JsonPrimitive asJsonPrimitive2 = jsonObject.getAsJsonPrimitive("stream_inner");
                if (asJsonPrimitive2.isNumber()) {
                    if (iOptInt > 0) {
                        jSONObject.put("request_timing_network", iOptInt - asJsonPrimitive2.getAsNumber().intValue());
                    }
                    if (iOptInt2 > 0) {
                        jSONObject.put("request_timing_network_v2", iOptInt2 - asJsonPrimitive2.getAsNumber().intValue());
                    }
                }
                jSONObject.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.sea82", "puser1ticos", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        jSONObject.put("chunk_count", ((ArrayList) this.LJLJJL).size());
        jSONObject.put("chunk_state_seq", CollectionsKt___CollectionsKt.joinToString$default(this.LJLJJL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS384S0000000_26.get$arr$(22), 30, null));
        Iterator it = ((ArrayList) this.LJLJJL).iterator();
        int i = 0;
        while (it.hasNext()) {
            ChunkMetrics chunkMetrics = (ChunkMetrics) it.next();
            int i2 = chunkMetrics.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chunk_ack_");
            sb.append(i2);
            jSONObject.put(StringBuilderCache.release(sb), chunkMetrics.LIZJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("chunk_rs_");
            sb2.append(i2);
            jSONObject.put(StringBuilderCache.release(sb2), chunkMetrics.LIZIZ);
            if (chunkMetrics.LIZLLL > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("chunk_receive_ts_");
                sb3.append(i2);
                jSONObject.put(StringBuilderCache.release(sb3), chunkMetrics.LIZLLL - this.LIZIZ);
            }
            if (chunkMetrics.LJ > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("chunk_post_ts_");
                sb4.append(i2);
                jSONObject.put(StringBuilderCache.release(sb4), chunkMetrics.LJ - this.LIZIZ);
            }
            if (chunkMetrics.LJFF > 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("chunk_handle_start_ts_");
                sb5.append(i2);
                jSONObject.put(StringBuilderCache.release(sb5), chunkMetrics.LJFF - this.LIZIZ);
            }
            if (chunkMetrics.LJI > 0) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("chunk_handle_data_end_ts_");
                sb6.append(i2);
                jSONObject.put(StringBuilderCache.release(sb6), chunkMetrics.LJI - this.LIZIZ);
            }
            if (chunkMetrics.LJII > 0) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("chunk_handle_end_ts_");
                sb7.append(i2);
                jSONObject.put(StringBuilderCache.release(sb7), chunkMetrics.LJII - this.LIZIZ);
            }
            if (chunkMetrics.LJIIIIZZ > 0) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("chunk_handle_all_end_cost_");
                sb8.append(i2);
                jSONObject.put(StringBuilderCache.release(sb8), chunkMetrics.LJIIIIZZ - chunkMetrics.LJFF);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("chunk_handle_all_end_ts_");
                sb9.append(i2);
                jSONObject.put(StringBuilderCache.release(sb9), chunkMetrics.LJIIIIZZ - this.LIZIZ);
            }
            if (chunkMetrics.LJIL > 0) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("handle_append_cost_");
                sb10.append(i2);
                jSONObject.put(StringBuilderCache.release(sb10), chunkMetrics.LJIL);
            }
            if (chunkMetrics.LJJ > 0) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("handle_delete_cost_");
                sb11.append(i2);
                jSONObject.put(StringBuilderCache.release(sb11), chunkMetrics.LJJ);
            }
            if (chunkMetrics.LJJI > 0) {
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("handle_reorder_cost_");
                sb12.append(i2);
                jSONObject.put(StringBuilderCache.release(sb12), chunkMetrics.LJJI);
            }
            if (chunkMetrics.LJJIFFI > 0) {
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append("handle_patch_cost_");
                sb13.append(i2);
                jSONObject.put(StringBuilderCache.release(sb13), chunkMetrics.LJJIFFI);
            }
            if (Intrinsics.areEqual(chunkMetrics.LJIJJ, "type_forecast")) {
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("handle_predict_cost_");
                sb14.append(i2);
                jSONObject.put(StringBuilderCache.release(sb14), chunkMetrics.LJII - this.LIZIZ);
            }
            if (Intrinsics.areEqual(chunkMetrics.LJIJJ, "type_patch")) {
                i += chunkMetrics.LJIJJLI;
            }
            if (Intrinsics.areEqual(chunkMetrics.LJIJJ, "type_hit_ack")) {
                jSONObject.put("chunk_ack_hit_receive", chunkMetrics.LIZLLL - this.LIZIZ);
                jSONObject.put("chunk_ack_hit_post", chunkMetrics.LJ - this.LIZIZ);
                jSONObject.put("chunk_ack_hit_handle_start", chunkMetrics.LJFF - this.LIZIZ);
                jSONObject.put("chunk_ack_hit_handle_end", chunkMetrics.LJII - this.LIZIZ);
                jSONObject.put("hit_chunk_received_to_handled", chunkMetrics.LJFF - chunkMetrics.LIZLLL);
                jSONObject.put("show_delay_cost", chunkMetrics.LJII - chunkMetrics.LIZLLL);
            }
            if (Intrinsics.areEqual(chunkMetrics.LJIJJ, "type_miss_ack")) {
                jSONObject.put("chunk_ack_miss_receive", chunkMetrics.LIZLLL - this.LIZIZ);
                jSONObject.put("chunk_ack_miss_post", chunkMetrics.LJ - this.LIZIZ);
                jSONObject.put("chunk_ack_miss_handle_start", chunkMetrics.LJFF - this.LIZIZ);
                jSONObject.put("chunk_ack_miss_handle_end", chunkMetrics.LJII - this.LIZIZ);
                jSONObject.put("miss_chunk_received_to_handled", chunkMetrics.LJII - chunkMetrics.LIZLLL);
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append("clear_delay_cost_");
                sb15.append(i2);
                jSONObject.put(StringBuilderCache.release(sb15), chunkMetrics.LJFF - chunkMetrics.LIZLLL);
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("handle_clear_cost_");
                sb16.append(i2);
                jSONObject.put(StringBuilderCache.release(sb16), chunkMetrics.LJII - chunkMetrics.LJFF);
            }
            if (chunkMetrics.LJIIJ > 0) {
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append("chunk_layout_start_ts_");
                sb17.append(i2);
                jSONObject.put(StringBuilderCache.release(sb17), chunkMetrics.LJIIJ - this.LIZIZ);
            }
            if (chunkMetrics.LJIIJJI > 0) {
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append("chunk_layout_end_ts_");
                sb18.append(i2);
                jSONObject.put(StringBuilderCache.release(sb18), chunkMetrics.LJIIJJI - this.LIZIZ);
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append("chunk_on_layout_children_");
                sb19.append(i2);
                jSONObject.put(StringBuilderCache.release(sb19), chunkMetrics.LJIJI);
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append("chunk_card_bind_");
                sb20.append(i2);
                jSONObject.put(StringBuilderCache.release(sb20), chunkMetrics.LJIILIIL);
                StringBuilder sb21 = StringBuilderCache.get();
                sb21.append("chunk_card_create_");
                sb21.append(i2);
                jSONObject.put(StringBuilderCache.release(sb21), chunkMetrics.LJIIL);
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("chunk_card_attach_");
                sb22.append(i2);
                jSONObject.put(StringBuilderCache.release(sb22), chunkMetrics.LJIILJJIL);
                StringBuilder sb23 = StringBuilderCache.get();
                sb23.append("chunk_card_detach_");
                sb23.append(i2);
                jSONObject.put(StringBuilderCache.release(sb23), chunkMetrics.LJIILL);
                StringBuilder sb24 = StringBuilderCache.get();
                sb24.append("chunk_card_measure_");
                sb24.append(i2);
                jSONObject.put(StringBuilderCache.release(sb24), chunkMetrics.LJIILLIIL);
                StringBuilder sb25 = StringBuilderCache.get();
                sb25.append("chunk_card_layout_");
                sb25.append(i2);
                jSONObject.put(StringBuilderCache.release(sb25), chunkMetrics.LJIIZILJ);
                StringBuilder sb26 = StringBuilderCache.get();
                sb26.append("chunk_draw_");
                sb26.append(i2);
                jSONObject.put(StringBuilderCache.release(sb26), chunkMetrics.LJIJ);
            }
            StringBuilder sb27 = StringBuilderCache.get();
            sb27.append("chunk_card_count_");
            sb27.append(i2);
            jSONObject.put(StringBuilderCache.release(sb27), chunkMetrics.LJIIIZ);
        }
        jSONObject.put("operation_count", i);
    }

    public final void LJJI(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this, C1178380gf3.LIZIZ)) {
            return;
        }
        this.LJLLLLLL.put(key, value);
    }

    public static void LJJIIZI(BaseHttpRequestInfo baseHttpRequestInfo, JSONObject jSONObject) throws JSONException {
        jSONObject.put("requestStart_ts", baseHttpRequestInfo.requestStart);
        jSONObject.put("responseBack", baseHttpRequestInfo.responseBack);
        jSONObject.put("completeReadResponse", baseHttpRequestInfo.completeReadResponse);
        jSONObject.put("requestEnd", baseHttpRequestInfo.requestEnd);
        jSONObject.put("httpClientType", baseHttpRequestInfo.httpClientType);
        if (baseHttpRequestInfo.httpClientType == 0) {
            jSONObject.put("timing_dns", baseHttpRequestInfo.dnsTime);
            jSONObject.put("timing_connect", baseHttpRequestInfo.connectTime);
            jSONObject.put("timing_ssl", baseHttpRequestInfo.sslTime);
            jSONObject.put("timing_send", baseHttpRequestInfo.sendTime);
            jSONObject.put("timing_waiting", baseHttpRequestInfo.ttfbMs);
            jSONObject.put("timing_receive", baseHttpRequestInfo.receiveTime);
            jSONObject.put("timing_total_ttnet", baseHttpRequestInfo.totalTime);
            jSONObject.put("timing_isSocketReused", baseHttpRequestInfo.isSocketReused);
            jSONObject.put("timing_totalSendBytes", baseHttpRequestInfo.sentByteCount);
            jSONObject.put("timing_totalReceivedBytes", baseHttpRequestInfo.receivedByteCount);
            jSONObject.put("timing_remoteIP", baseHttpRequestInfo.remoteIp);
            jSONObject.put("request_log", baseHttpRequestInfo.requestLog);
        }
    }

    public final void LJJIJIIJI(long j, JSONObject jSONObject) throws JSONException {
        long j2 = this.LJIIJJI;
        jSONObject.put("view_draw_start_ts", j2);
        jSONObject.put("view_draw_cost", j - j2);
        jSONObject.put("pre_render_cost", this.LJIILIIL);
        C1183010gmW c1183010gmW = this.LJLILLLLZI;
        if (c1183010gmW != null) {
            jSONObject.put("is_layout_cost_record_has_value", true);
            jSONObject.put("recycler_view_draw_ts", c1183010gmW.LJIIIZ);
            jSONObject.put("recycler_view_draw_end", c1183010gmW.LJIIIZ - this.LIZIZ);
            jSONObject.put("view_draw_cost_precise", c1183010gmW.LJIIIZ - this.LJIIJJI);
            jSONObject.put("measure", c1183010gmW.LIZIZ);
            jSONObject.put("layout", c1183010gmW.LIZJ);
            jSONObject.put("detachAndScrapAttachedViews", c1183010gmW.LJFF);
            jSONObject.put("addView", c1183010gmW.LJ);
            jSONObject.put("measureChildWithMargins", c1183010gmW.LJI);
            jSONObject.put("layoutDecoratedWithMargins", c1183010gmW.LJII);
            jSONObject.put("dispatchLayoutStep3", c1183010gmW.LJIIJ);
            jSONObject.put("draw", c1183010gmW.LJIIIIZZ);
            jSONObject.put("onLayout", c1183010gmW.LJIIJJI);
            jSONObject.put("onLayoutChildren", c1183010gmW.LIZLLL);
            jSONObject.put("set_data_do_frame_gap", c1183010gmW.LIZ - this.LJJJJZ);
        }
        jSONObject.put("bind_total_cost", C1178640gfT.d);
        jSONObject.put("create_total_cost", C1178640gfT.e);
        long jMax = Math.max(this.LJIILJJIL - this.LJIIJJI, 0L);
        jSONObject.put("data_process", jMax);
        jSONObject.put("lynx_sub_card_cost", this.LJLIL);
        jSONObject.put("pre_render_filter_to_view_draw", this.LJIIJJI - this.LJJJJLL);
        jSONObject.put("view_draw_others_cost", (((((((((jSONObject.optLong("view_draw_cost_precise", 0L) - C1178640gfT.d) - C1178640gfT.e) - jMax) - jSONObject.optLong("measure", 0L)) - jSONObject.optLong("detachAndScrapAttachedViews", 0L)) - jSONObject.optLong("addView", 0L)) - jSONObject.optLong("measureChildWithMargins", 0L)) - jSONObject.optLong("layoutDecoratedWithMargins", 0L)) - jSONObject.optLong("dispatchLayoutStep3", 0L)) - jSONObject.optLong("draw", 0L));
        jSONObject.put("view_draw_gap", this.LJIIJJI - this.LJJJJZI);
        jSONObject.put("switch_thread_cost", this.LJIIJJI - this.LJJJJZI);
        long j3 = this.LJIIL;
        long j4 = this.LJIILIIL + j3;
        long j5 = this.LJJJJZI;
        if (j3 <= j5 && j5 <= j4) {
            jSONObject.put("is_switch_thread_block_by_forecast_render", true);
        }
        jSONObject.put("bullet_resources_detect_duration", this.LJLJL);
        jSONObject.put("bullet_resources_download_duration", this.LJLJLJ);
        jSONObject.put("bullet_resources_detect_res", this.LJLJLLL);
    }

    public static void LJJ(SearchResultShowEvent event, Throwable th, Throwable th2) {
        Class<?> cls;
        String message;
        Throwable cause;
        Intrinsics.checkNotNullParameter(event, "event");
        while (th != null && th.getCause() != null) {
            if (th != null) {
                cause = th.getCause();
            } else {
                cause = null;
            }
            if (cause instanceof IllegalStateException) {
                break;
            } else if (th != null) {
                th = th.getCause();
            } else {
                th = null;
            }
        }
        if (th instanceof NetworkNotAvailabeException) {
            event.LJJLIIIJJI = 2;
            event.LJJLIIIJL = 1;
            event.LJJLIIIJJIZ = th.getMessage();
            String message2 = th.getMessage();
            if (message2 != null && StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "from search self check", false, 2, (Object) null)) {
                event.LJJLIIIJLJLI = -10001;
                return;
            } else {
                event.LJJLIIIJLJLI = -10002;
                return;
            }
        }
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            int statusCode = cronetIOException.getStatusCode();
            if (statusCode > 0) {
                event.LJJLIIIJJI = 3;
                event.LJJLIIIJL = statusCode;
            } else {
                event.LJJLIIIJJI = 2;
                event.LJJLIIIJL = 100;
            }
            String message3 = cronetIOException.getMessage();
            if (message3 == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(statusCode);
            sb.append(')');
            String strSubstring = message3.substring(0, RangesKt___RangesKt.coerceAtMost(message3.length(), 100));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            event.LJJLIIIJJIZ = StringBuilderCache.release(sb);
            if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "PROXY_CONNECTION_FAILED", false, 2, (Object) null)) {
                event.LJJLIIIJL = 2;
                event.LJJLIIIJLJLI = -10003;
                return;
            } else if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "HTTP2_PROTOCOL_ERROR", false, 2, (Object) null)) {
                event.LJJLIIIJL = 3;
                event.LJJLIIIJLJLI = -10004;
                return;
            } else {
                if (!StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                    return;
                }
                event.LJJLIIIJL = 4;
                event.LJJLIIIJLJLI = -10005;
                return;
            }
        }
        if (th != null) {
            cls = th.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls, IOException.class)) {
            String message4 = th.getMessage();
            if (message4 != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) message4, (CharSequence) "missing CR", false, 2, (Object) null)) {
                    event.LJJLIIIJJI = 4;
                    event.LJJLIIIJL = 3;
                    event.LJJLIIIJLJLI = -20004;
                } else if (StringsKt__StringsKt.contains$default((CharSequence) message4, (CharSequence) "Premature EOF", false, 2, (Object) null)) {
                    event.LJJLIIIJJI = 4;
                    event.LJJLIIIJL = 2;
                    event.LJJLIIIJLJLI = -20005;
                } else {
                    event.LJJLIIIJJI = 2;
                    event.LJJLIIIJL = 101;
                    event.LJJLIIIJLJLI = -20012;
                }
            }
            event.LJJLIIIJJIZ = th.getMessage();
            return;
        }
        if (th instanceof JsonSyntaxException) {
            event.LJJLIIIJJI = 4;
            event.LJJLIIIJLJLI = -20001;
            return;
        }
        if (th instanceof PrematureEOFException) {
            event.LJJLIIIJJI = 4;
            event.LJJLIIIJL = 2;
            event.LJJLIIIJJIZ = th.getMessage();
            event.LJJLIIIJLJLI = -20002;
            return;
        }
        if (th instanceof MalformedJsonException) {
            event.LJJLIIIJJI = 4;
            event.LJJLIIIJL = 1;
            event.LJJLIIIJJIZ = th.getMessage();
            event.LJJLIIIJLJLI = -20003;
            return;
        }
        if (th instanceof ApiServerException) {
            event.LJJLIIIJJI = 5;
            ApiException apiException = (ApiException) th;
            event.LJJLIIIJL = apiException.getErrorCode();
            event.LJJLIIIJJIZ = apiException.getMessage();
            event.LJJLIIIJLJLI = -10007;
            return;
        }
        event.LJJLIIIJJI = 2;
        event.LJJLIIIJL = 0;
        event.LJJLIIIJLJLI = 10000;
        if (th2 instanceof ChunkDataException) {
            event.LJJLIIIJLJLI = -20000;
        }
        if (th == null || (message = th.getMessage()) == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(th.getClass().getName());
        sb2.append('(');
        String strSubstring2 = message.substring(0, RangesKt___RangesKt.coerceAtMost(message.length(), 100));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        sb2.append(')');
        String strRelease = StringBuilderCache.release(sb2);
        event.LJJLIIIJJIZ = strRelease;
        if (!StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
            return;
        }
        event.LJJLIIIJJI = 4;
        event.LJJLIIIJLJLI = -10005;
    }

    public final void LJIIJ(ChunkReadingReport chunkReadingReport, JSONObject jSONObject, long j) throws JSONException {
        long j2;
        if (j <= 0) {
            return;
        }
        List<ChunkReadingReport.Snapshot> listLIZ = chunkReadingReport.LIZ();
        jSONObject.put("snapshot_count", listLIZ.size());
        Intrinsics.checkNotNull(listLIZ);
        ChunkReadingReport.Snapshot snapshot = (ChunkReadingReport.Snapshot) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZ);
        if (snapshot == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastSnapshot: ");
        sb.append(snapshot);
        CachalotALog.LJ("SearchResultShowEvent", StringBuilderCache.release(sb));
        long j3 = chunkReadingReport.LIZIZ;
        long jMax = j3 - Math.max(this.LIZIZ, j);
        long j4 = j3 - j;
        long j5 = snapshot.LJFF - j3;
        long jMax2 = Math.max(jMax + j5, 0L);
        long j6 = j4 + j5;
        long j7 = 0;
        for (ChunkReadingReport.Snapshot snapshot2 : listLIZ) {
            j7 += snapshot2.LIZJ - snapshot2.LIZIZ;
        }
        long j8 = 0;
        for (ChunkReadingReport.Snapshot snapshot3 : listLIZ) {
            j8 += snapshot3.LIZIZ - snapshot3.LIZ;
        }
        long j9 = 0;
        for (ChunkReadingReport.Snapshot snapshot4 : listLIZ) {
            j9 += snapshot4.LJ - snapshot4.LIZLLL;
        }
        long j10 = 0;
        for (ChunkReadingReport.Snapshot snapshot5 : listLIZ) {
            j10 += snapshot5.LIZLLL - snapshot5.LIZJ;
        }
        Iterator<T> it = listLIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((ChunkReadingReport.Snapshot) it.next()).byteCount;
        }
        int i2 = snapshot.byteCount;
        int i3 = (int) (snapshot.LIZLLL - snapshot.LIZJ);
        jSONObject.put("header_reading_cost", jMax);
        jSONObject.put("header_reading_cost_v2", j4);
        jSONObject.put("response_reading_start", j3);
        jSONObject.put("response_reading_cost", j5);
        jSONObject.put("response_reading_cost_v2", j5);
        jSONObject.put("last_chunk_byte_count", i2);
        jSONObject.put("timing_gap_end", i3);
        jSONObject.put("after_response_end", i3);
        jSONObject.put("total_response_parsing_cost", j10);
        jSONObject.put("total_raw_response_body_reading_cost", j7);
        jSONObject.put("total_raw_response_header_reading_cost", j8);
        jSONObject.put("total_response_distribute_cost", j9);
        jSONObject.put("total_received_byte_count", i);
        jSONObject.put("timing_total", jMax2);
        jSONObject.put("timing_total_v2", j6);
        jSONObject.put("request_timing_total", jMax2);
        long j11 = this.LJJJZ - jMax2;
        jSONObject.put("client_cost", j11);
        if (j11 > 0) {
            if (this.LJJLI == 1) {
                j2 = 0;
            } else {
                j2 = (this.LJLI * 100) / j11;
            }
        } else {
            j2 = -1;
        }
        jSONObject.put("client_cost_lynx_percentage", j2);
        int i4 = 0;
        for (Object obj : listLIZ) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ChunkReadingReport.Snapshot snapshot6 = (ChunkReadingReport.Snapshot) obj;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("chunk_rawdata_header_ts_");
            sb2.append(i4);
            jSONObject.put(StringBuilderCache.release(sb2), snapshot6.LIZIZ - this.LIZIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("chunk_rawdata_received_ts_");
            sb3.append(i4);
            jSONObject.put(StringBuilderCache.release(sb3), snapshot6.LIZJ - this.LIZIZ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("chunk_rawdata_deserialized_ts_");
            sb4.append(i4);
            jSONObject.put(StringBuilderCache.release(sb4), snapshot6.LIZLLL - this.LIZIZ);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("chunk_rawdata_distributed_ts_");
            sb5.append(i4);
            jSONObject.put(StringBuilderCache.release(sb5), snapshot6.LJ - this.LIZIZ);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("chunk_rawdata_end_ts_");
            sb6.append(i4);
            jSONObject.put(StringBuilderCache.release(sb6), snapshot6.LJFF - this.LIZIZ);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("chunk_data_byte_count_");
            sb7.append(i4);
            jSONObject.put(StringBuilderCache.release(sb7), snapshot6.byteCount);
            i4 = i5;
        }
    }
}

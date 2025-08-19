package kotlin.jvm.internal;

import X.C0IX7;
import android.app.Application;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgLoadProcessCallback;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsFileExeTs;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS73S0100100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_container_create_end");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_line_up_end");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_line_up_start");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_meta_load_begin");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_pkg_load_begin");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_bullet_show");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS73S0100100_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_container_create_begin");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS73S0100100_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_container_create_end");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS73S0100100_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_meta_load_begin");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS73S0100100_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_send_meta_ready");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS73S0100100_11.l0).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_bullet_show");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_container_create_begin");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0100100_11 aLambdaS73S0100100_11) {
        ArrayList arrayList;
        PkgReader pkgReader = (PkgReader) aLambdaS73S0100100_11.l0;
        synchronized (pkgReader.LJIJJLI) {
            arrayList = new ArrayList(pkgReader.LJIJJLI);
        }
        long j = aLambdaS73S0100100_11.j1;
        PkgReader pkgReader2 = (PkgReader) aLambdaS73S0100100_11.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PkgLoadProcessCallback) it.next()).progress(j, pkgReader2.LJJ, new PkgInfo(pkgReader2.pkgRoot(), pkgReader2.pkgMd5()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_webview_component");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("common", jSONObject2);
        jSONObject2.put("na_webview_component", true);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS73S0100100_11 aLambdaS73S0100100_11) {
        Application applicationContext = ((BdpAppContext) aLambdaS73S0100100_11.l0).getApplicationContext();
        String appId = ((BdpAppContext) aLambdaS73S0100100_11.l0).getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        PreloadInfoRecorder preloadInfoRecorder = PreloadInfoRecorder.INSTANCE;
        PreloadInfoRecorder.PreloadRecord preloadRecord = preloadInfoRecorder.getPreloadRecord(applicationContext, appId);
        if (preloadRecord != null) {
            preloadInfoRecorder.reportPreloadRecordEvent((BdpAppContext) aLambdaS73S0100100_11.l0, aLambdaS73S0100100_11.j1, preloadRecord, true);
            preloadInfoRecorder.removePreloadRecord(applicationContext, appId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0100100_11 aLambdaS73S0100100_11) {
        ArrayList arrayList;
        PkgReader pkgReader = (PkgReader) aLambdaS73S0100100_11.l0;
        synchronized (pkgReader.LJIJJLI) {
            arrayList = new ArrayList(pkgReader.LJIJJLI);
            if (pkgReader.LJJI) {
                pkgReader.LJIJJLI.clear();
            }
        }
        long j = aLambdaS73S0100100_11.j1;
        PkgReader pkgReader2 = (PkgReader) aLambdaS73S0100100_11.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PkgLoadProcessCallback) it.next()).progress(j, pkgReader2.LJJ, new PkgInfo(pkgReader2.pkgRoot(), pkgReader2.pkgMd5()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS73S0100100_11 aLambdaS73S0100100_11) throws JSONException {
        Throwable v;
        String stackTraceString;
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_xplugin_load_result");
        jSONObject.put("timestamp", aLambdaS73S0100100_11.j1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("common", jSONObject2);
        int size = ((RouteIdData) aLambdaS73S0100100_11.l0).firstReadXPlugin.size();
        JSONArray jSONArray = new JSONArray();
        Iterator<C0IX7> it = ((RouteIdData) aLambdaS73S0100100_11.l0).firstReadXPlugin.iterator();
        long j = 0;
        long j2 = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            C0IX7 next = it.next();
            if (next.LJ) {
                i++;
            }
            if (Intrinsics.areEqual(next.LIZJ, "jsc")) {
                i3++;
            }
            String str2 = next.LJII;
            if (str2 == null) {
                long j3 = next.LJI;
                if (j3 > j) {
                    i2++;
                    j2 += j3 - next.LJFF;
                    j = 0;
                }
            } else {
                if (str2.length() != 0) {
                    str = next.LJII;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next.LIZLLL);
                sb.append(':');
                sb.append(str);
                sb.append('\n');
                jSONArray.put(StringBuilderCache.release(sb));
                j = 0;
            }
            str = "loadFinishTs==0";
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(next.LIZLLL);
            sb2.append(':');
            sb2.append(str);
            sb2.append('\n');
            jSONArray.put(StringBuilderCache.release(sb2));
            j = 0;
        }
        jSONObject2.put("na_first_read_xplugin_exist_count", i);
        jSONObject2.put("na_first_read_xplugin_pkg_count", size);
        jSONObject2.put("na_first_read_xplugin_file_avg_duration", Math.round(j2 / i2));
        jSONObject2.put("na_first_read_xplugin_suc_count", i2);
        jSONObject2.put("na_first_read_xplugin_from_jsc_count", i3);
        if (jSONArray.length() > 0) {
            jSONObject2.put("na_first_read_xplugin_error_list", jSONArray);
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject2.put("na_first_read_xplugin_detail", jSONObject3);
        Iterator<C0IX7> it2 = ((RouteIdData) aLambdaS73S0100100_11.l0).firstReadXPlugin.iterator();
        while (it2.hasNext()) {
            C0IX7 next2 = it2.next();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject3.put(next2.LIZ.id, jSONObject4);
            jSONObject4.put("is_pkg_exist", next2.LJ);
            long j4 = next2.LJI;
            long j5 = next2.LJFF;
            long j6 = j4 - j5;
            if (next2.LJII == null && j6 >= 0) {
                jSONObject4.put("first_read_duration", j4 - j5);
            }
            String str3 = next2.LJII;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject4.put("read_error_msg", str3);
            jSONObject4.put("file_name", next2.LIZIZ);
            jSONObject4.put("read_from", next2.LIZJ);
            jSONObject4.put("is_async", next2.LJIIIIZZ);
        }
        int size2 = ((RouteIdData) aLambdaS73S0100100_11.l0).firstExecuteXPluginService.size();
        JSONObject jSONObject5 = new JSONObject();
        Iterator<JsRuntime.JsFileResult> it3 = ((RouteIdData) aLambdaS73S0100100_11.l0).firstExecuteXPluginService.iterator();
        int i4 = 0;
        int i5 = 0;
        long j7 = 0;
        while (it3.hasNext()) {
            JsRuntime.JsFileResult next3 = it3.next();
            JSONObject jSONObject6 = new JSONObject();
            jSONObject5.put(next3.xPluginId, jSONObject6);
            jSONObject6.put("is_preload", next3.isInPreload);
            jSONObject6.put("execute_from", next3.from);
            if (next3.isInPreload) {
                i4++;
            }
            AbsentValue<Throwable>.Value<Throwable> value = next3.exeResult.getValue();
            if (value != null && (v = value.getV()) != null && (stackTraceString = Log.getStackTraceString(v)) != null) {
                jSONObject6.put("execute_error_msg", stackTraceString);
            } else {
                JsFileExeTs jsFileExeTs = next3.jsExeTs;
                long j8 = jsFileExeTs.finishTs - jsFileExeTs.runTs;
                if (j8 >= 0) {
                    jSONObject6.put("execute_duration", j8);
                }
                j7 += j8;
                i5++;
            }
            jSONObject6.put("is_async", next3.isAsyncRead);
        }
        jSONObject2.put("na_jsc_first_depend_service_count", size2);
        jSONObject2.put("na_jsc_first_depend_service_preload_count", i4);
        jSONObject2.put("na_jsc_first_depend_service_execute_suc_count", i5);
        jSONObject2.put("na_jsc_first_depend_service_execute_avg_duration", Math.round(j7 / i5));
        jSONObject2.put("na_jsc_first_depend_service_detail", jSONObject5);
        ((RouteIdData) aLambdaS73S0100100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0100100_11(long j, com.minigame.merge.miniapp.report.gametimeline.RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.l0 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0100100_11(long j, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j1 = j;
        this.l0 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0100100_11(BdpAppContext bdpAppContext, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS73S0100100_11(PkgReader pkgReader, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = pkgReader;
        this.j1 = j;
    }
}

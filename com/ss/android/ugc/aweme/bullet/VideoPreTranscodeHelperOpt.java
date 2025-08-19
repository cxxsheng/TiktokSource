package com.ss.android.ugc.aweme.bullet;

import X.C19840112dA;
import X.C2217731BkG;
import X.C2218121Bkt;
import X.C2218291BlA;
import X.RunnableC2217801BkN;
import android.app.Activity;
import android.net.Uri;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoPreTranscodeHelperOpt {
    public static final /* synthetic */ int LIZ = 0;

    public static final class JsExecutionTask implements Runnable {
        public CallbackRunnable _d_p;
        public final String a;
        public final long b;
        public final String c;
        public final C2217731BkG d;
        public final String e;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            String str = this.a;
            c2218291BlA.getClass();
            C2218291BlA.LJJ(1, str, "fe_script_transcode", true);
            WebView webViewLIZ = C2218121Bkt.LIZ();
            String host = null;
            if (webViewLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("window.__douyinSearchParams=");
                sb.append(this.c);
                webViewLIZ.evaluateJavascript(StringBuilderCache.release(sb), null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("window.__douyinSearchVideoTranscodeMark='");
                sb2.append(this.d.LIZLLL);
                sb2.append('\'');
                webViewLIZ.evaluateJavascript(StringBuilderCache.release(sb2), null);
                webViewLIZ.evaluateJavascript(this.e, null);
                webViewLIZ.evaluateJavascript("window.__sj_async_content_parse({type:'video'})", null);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", this.a);
            Uri uri = Uri.parse(this.a);
            if (uri != null) {
                host = uri.getHost();
            }
            jSONObject.put("host", host);
            jSONObject.put("is_pre_transcode", 1);
            C2217731BkG c2217731BkG = this.d;
            c2217731BkG.LIZIZ(c2217731BkG.LIZLLL, new ALambdaS878S0100000_47(this, 168), new ALambdaS878S0100000_47(this, 169), new ALambdaS572S0200000_47(this, jSONObject, 36));
        }

        public JsExecutionTask(String originUrl, long j, String mobParamsString, C2217731BkG latch, String transcodeScript) {
            Intrinsics.checkNotNullParameter(originUrl, "originUrl");
            Intrinsics.checkNotNullParameter(mobParamsString, "mobParamsString");
            Intrinsics.checkNotNullParameter(latch, "latch");
            Intrinsics.checkNotNullParameter(transcodeScript, "transcodeScript");
            this.a = originUrl;
            this.b = j;
            this.c = mobParamsString;
            this.d = latch;
            this.e = transcodeScript;
        }
    }

    public static void LIZ(C2217731BkG c2217731BkG) {
        FragmentActivity fragmentActivity;
        String str;
        C2218121Bkt.LJFF = false;
        Lazy lazy = TranscodeLog.LIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预转码链路");
        if (c2217731BkG != null && c2217731BkG.LJFF) {
            str = "成功";
        } else {
            str = "失败";
        }
        sb.append(str);
        TranscodeLog.LIZIZ(fragmentActivity, StringBuilderCache.release(sb), new C19840112dA());
    }

    public static void LIZIZ(long j, String str, String str2) {
        C2218121Bkt.LIZIZ.add(new RunnableC2217801BkN(str, j, str2));
    }
}

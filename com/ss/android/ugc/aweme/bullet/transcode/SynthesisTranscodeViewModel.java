package com.ss.android.ugc.aweme.bullet.transcode;

import X.C1532150pre;
import X.C2218071Bko;
import X.C2218321BlD;
import X.C2218351BlG;
import X.RunnableC2217861BkT;
import android.webkit.WebView;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeTypeSignalSupport;
import com.ss.android.ugc.aweme.bullet.transcode.model.SearchTranscodeParams;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWebTranscodingOptimizeEnableAB;
import com.ss.android.ugc.aweme.search.model.TranscodeExtra;
import com.ss.android.ugc.aweme.search.model.TranscodeInfo;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS127S1200000_47;
import kotlin.jvm.internal.ALambdaS20S1200100_47;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SynthesisTranscodeViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final C2218321BlD f8785m = C2218321BlD.LIZ;
    public static final String n = "https://lf-dy-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/search/fe/douyin/search_web_optimization_movie/html/render.js";
    public static final String o = "https://tosv.byted.org/obj/gecko-internal/search/fe/douyin/search_web_optimization_movie/html/render.js";
    public static final String p = "https://lf-dy-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/search/fe/douyin/search_web_optimization_movie/video_parse.js";
    public static final String q = "https://tosv.byted.org/obj/gecko-internal/search/fe/douyin/search_web_optimization_movie/video_parse.js";
    public final String a;
    public final Lazy b;
    public final Lazy c;
    public final NextLiveData<Boolean> d;
    public final NextLiveData<Boolean> e;
    public TranscodeExtra f;
    public final NextLiveData<Boolean> g;
    public final NextLiveData<Boolean> h;
    public String i;
    public String j;
    public final TransmitHandler k;
    public final RunnableC2217861BkT l;

    public final void bl1() {
        this.d.postValue(Boolean.FALSE);
    }

    public final void Yk1() {
        if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.k, this.l);
        this.h.postValue(Boolean.FALSE);
    }

    public final boolean el1() {
        if (SearchWebTranscodingOptimizeEnableAB.LIZ()) {
            return Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1BkT] */
    public SynthesisTranscodeViewModel() {
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        this.a = strLIZ;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 305));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(390));
        this.d = new NextLiveData<>();
        this.e = new NextLiveData<>();
        this.g = new NextLiveData<>();
        this.h = new NextLiveData<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SynthesisTranscodeViewModel_<init>_handler");
        this.k = transmitHandler;
        this.l = new Runnable() { // from class: X.1BkT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!SearchWebTranscodingOptimizeEnableAB.LIZ()) {
                    return;
                }
                this.a.h.postValue(Boolean.TRUE);
            }
        };
    }

    public final void cl1(WebView webView, String str) {
        GeckoFetcher.Normal.LIZ(new ALambdaS20S1200100_47(this, System.currentTimeMillis(), str, webView, 0));
    }

    public final void dl1(WebView webView, String str) {
        GeckoFetcher.Novel.LIZ(new ALambdaS20S1200100_47(this, System.currentTimeMillis(), str, webView, 1));
    }

    public final void Zk1(String geckoUrl, RequestParams params, Function1 callback) {
        RequestOperation requestOperationFetchResourceAsync;
        Intrinsics.checkNotNullParameter(geckoUrl, "geckoUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Forest forest = (Forest) this.b.getValue();
        if (forest != null && (requestOperationFetchResourceAsync = forest.fetchResourceAsync(geckoUrl, params, callback)) != null) {
            requestOperationFetchResourceAsync.execute();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1(Task<TranscodingResponse> response, WebView webView, JSONObject jSONObject, C2218351BlG typeHolder) {
        String xpath;
        String string;
        String string2;
        String string3;
        TranscodeExtra extra;
        String strOptString;
        String strOptString2;
        Object tag;
        String str;
        String strOptString3;
        TranscodeInfo data;
        Object tag2;
        String str2;
        String strOptString4;
        String strOptString5;
        String xpath2;
        TranscodeInfo data2;
        String strOptString6;
        String string4;
        TranscodeExtra extra2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(typeHolder, "typeHolder");
        String str3 = "";
        if (NovelTranscodeFromServer.LIZ()) {
            if (webView != null) {
                tag2 = webView.getTag();
            } else {
                tag2 = null;
            }
            if (tag2 instanceof String) {
                str2 = (String) tag2;
            } else {
                str2 = null;
            }
            f8785m.getClass();
            C2218321BlD.LIZ("SynthesisTranscodeViewModel.kt SynthesisTranscodeViewModel handleRequestResponseServer: start", str2);
            try {
                Gson gsonCreate = new GsonBuilder().create();
                TranscodingResponse result = response.getResult();
                if (result != null && (extra2 = result.getExtra()) != null) {
                    string4 = extra2.toString();
                } else {
                    string4 = null;
                }
                this.f = (TranscodeExtra) gsonCreate.fromJson(string4, TranscodeExtra.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.syn20", "handleRequestResponseServer", "java/lang/Exception", ProfileManager.VERSION);
                C2218321BlD c2218321BlD = f8785m;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchSynthesisBulletActivity.kt SearchSynthesisBulletActivity handleNovelAndNormalTranscode: exception ");
                sb.append(e.getMessage());
                C2218321BlD.LIZJ(c2218321BlD, StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            SearchTranscodeParams searchTranscodeParams = new SearchTranscodeParams();
            if (jSONObject == null || (strOptString4 = jSONObject.optString("search_id")) == null) {
                strOptString4 = "";
            }
            searchTranscodeParams.setSearchId(strOptString4);
            if (jSONObject == null || (strOptString5 = jSONObject.optString("search_result_id")) == null) {
                strOptString5 = "";
            }
            searchTranscodeParams.setSearchResultId(strOptString5);
            if (jSONObject != null && (strOptString6 = jSONObject.optString("search_subtab_name")) != null) {
                str3 = strOptString6;
            }
            searchTranscodeParams.setPd(str3);
            TranscodingResponse result2 = response.getResult();
            if (result2 != null && (data2 = result2.getData()) != null) {
                xpath2 = data2.getXpath();
            } else {
                xpath2 = null;
            }
            if (webView != null) {
                C2218071Bko.LIZIZ(webView, new ALambdaS127S1200000_47(searchTranscodeParams, xpath2, this, 2));
                C2218071Bko.LIZIZ(webView, new ALambdaS931S0100000_47(typeHolder, 75));
            }
            if (TranscodeTypeSignalSupport.LIZ()) {
                if (typeHolder.LIZ.isNovel()) {
                    dl1(webView, str2);
                    return;
                } else {
                    if (!typeHolder.LIZ.isNormal() && !typeHolder.LIZ.isOther()) {
                        return;
                    }
                    cl1(webView, str2);
                    return;
                }
            }
            dl1(webView, str2);
            f8785m.getClass();
            C2218321BlD.LIZ("SynthesisTranscodeViewModel.kt SynthesisTranscodeViewModel handleRequestResponseServer: end", str2);
            return;
        }
        TranscodingResponse result3 = response.getResult();
        if (result3 != null && (data = result3.getData()) != null) {
            xpath = data.getXpath();
        } else {
            xpath = null;
        }
        int i = 1;
        if (xpath != null && xpath.length() != 0) {
            string2 = "window.douyinSearchLabel=" + xpath;
        } else {
            try {
                Gson gsonCreate2 = new GsonBuilder().create();
                TranscodingResponse result4 = response.getResult();
                if (result4 != null && (extra = result4.getExtra()) != null) {
                    string3 = extra.toString();
                } else {
                    string3 = null;
                }
                this.f = (TranscodeExtra) gsonCreate2.fromJson(string3, TranscodeExtra.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.tra3.syn20", "injlabtwev", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            StringBuilder sb2 = new StringBuilder("window.transcodingExtra=");
            TranscodeExtra transcodeExtra = this.f;
            if (transcodeExtra != null) {
                string = transcodeExtra.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            string2 = sb2.toString();
        }
        if (webView != null) {
            webView.evaluateJavascript(string2, null);
        }
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ() && webView != null) {
            webView.evaluateJavascript("console.log('transcodingExtra:');console.log(window.transcodingExtra)", null);
        }
        SearchTranscodeParams searchTranscodeParams2 = new SearchTranscodeParams();
        if (jSONObject == null || (strOptString = jSONObject.optString("search_id")) == null) {
            strOptString = "";
        }
        searchTranscodeParams2.setSearchId(strOptString);
        if (jSONObject == null || (strOptString2 = jSONObject.optString("search_result_id")) == null) {
            strOptString2 = "";
        }
        searchTranscodeParams2.setSearchResultId(strOptString2);
        if (jSONObject != null && (strOptString3 = jSONObject.optString("search_subtab_name")) != null) {
            str3 = strOptString3;
        }
        searchTranscodeParams2.setPd(str3);
        if (webView != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("window.searchParams=");
            sb3.append(searchTranscodeParams2);
            webView.evaluateJavascript(StringBuilderCache.release(sb3), null);
            webView.evaluateJavascript("window.webviewType=1", null);
            tag = webView.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        if (TranscodeTypeSignalSupport.LIZ()) {
            if (webView != null) {
                C2218071Bko.LIZIZ(webView, new ALambdaS931S0100000_47(typeHolder, 74));
            }
            if (typeHolder.LIZ.isNovel()) {
                dl1(webView, str);
                return;
            } else {
                if (!typeHolder.LIZ.isNormal() && !typeHolder.LIZ.isOther()) {
                    return;
                }
                cl1(webView, str);
                return;
            }
        }
        String strLIZIZ = GeckoFetcher.Novel.LIZIZ();
        RequestParams requestParams = new RequestParams(null, i, 0 == true ? 1 : 0);
        requestParams.setChannel("search_web_optimization_novel");
        requestParams.setBundle("index.js");
        Zk1(strLIZIZ, requestParams, new ALambdaS519S0200000_47(this, webView, 26));
    }
}

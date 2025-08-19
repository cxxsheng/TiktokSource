package kotlin.jvm.internal;

import X.AbstractC2222941Bsf;
import X.C2217561Bjz;
import X.C2218071Bko;
import X.C2218291BlA;
import X.C2218321BlD;
import X.C2222931Bse;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.model.SearchTranscodeParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS127S1200000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S1200000_47 aLambdaS127S1200000_47, Object obj) {
        final String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "str");
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS127S1200000_47.l2;
        TransmitHandler transmitHandler = searchSynthesisBulletActivity.r;
        final NovelTranscodeResult novelTranscodeResult = (NovelTranscodeResult) aLambdaS127S1200000_47.l1;
        final String str2 = aLambdaS127S1200000_47.s0;
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity$loadShowPageOrUpdateData$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StringBuilder sb;
                String str3;
                WebView webViewLJI;
                if (!Intrinsics.areEqual(novelTranscodeResult.LJIIIIZZ.getValue(), "getCatalog")) {
                    return;
                }
                C2218291BlA.LIZ.getClass();
                ((ConcurrentHashMap) C2218291BlA.LIZJ).put("update_page_time", String.valueOf(System.currentTimeMillis() - C2218291BlA.LIZIZ));
                boolean z = novelTranscodeResult.LIZIZ;
                long j = searchSynthesisBulletActivity.d.LJJIJ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data_type", z ? 1 : 0);
                jSONObject.put("page_type", "getCatalog");
                jSONObject.put("update_time", System.currentTimeMillis() - j);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_update_data", jSONObject, "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobNovelUpdateData", "(ILjava/lang/String;J)V", "0");
                Lazy lazy = TranscodeLog.LIZ;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                if (novelTranscodeResult.LIZIZ) {
                    sb = StringBuilderCache.get();
                    str3 = "服务端存储更新";
                } else {
                    sb = StringBuilderCache.get();
                    str3 = "实时转码更新";
                }
                sb.append(str3);
                sb.append(str2);
                TranscodeLog.LIZIZ(searchSynthesisBulletActivity2, StringBuilderCache.release(sb), new DuxToastCenterLocation(0, 0));
                C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SearchSynthesisBulletActivity ");
                sb2.append(str);
                sb2.append(": updatePageRunnable");
                String strRelease = StringBuilderCache.release(sb2);
                String str4 = str2;
                c2218321BlD.getClass();
                C2218321BlD.LIZ(strRelease, str4);
                BulletContainerView bulletContainerViewQ4 = searchSynthesisBulletActivity.q4();
                if (bulletContainerViewQ4 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerViewQ4)) != null) {
                    C2218071Bko.LIZIZ(webViewLJI, new ALambdaS931S0100000_47(novelTranscodeResult, 68));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S1200000_47 aLambdaS127S1200000_47, Object obj) {
        AbsFlowAdResult it = (AbsFlowAdResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flowAd view for adUnitId=");
        sb.append(aLambdaS127S1200000_47.s0);
        sb.append(" generated, wait for insert");
        BdpLogger.i("PageFactory", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, AbstractC2222941Bsf<AbsFlowAdResult>> concurrentHashMap = ((PageFactory) aLambdaS127S1200000_47.l2).LJIILJJIL;
        String str = aLambdaS127S1200000_47.s0;
        UUID uuid = (UUID) aLambdaS127S1200000_47.l1;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        concurrentHashMap.put(str, new C2222931Bse(uuid, it));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S1200000_47 aLambdaS127S1200000_47, Object obj) {
        C2217561Bjz novelJS = (C2217561Bjz) obj;
        Intrinsics.checkNotNullParameter(novelJS, "$this$novelJS");
        SearchTranscodeParams params = (SearchTranscodeParams) aLambdaS127S1200000_47.l1;
        novelJS.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        WebView webView = novelJS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.searchParams=");
        sb.append(params);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        String str = aLambdaS127S1200000_47.s0;
        if (str != null && str.length() != 0) {
            String xpath = aLambdaS127S1200000_47.s0;
            Intrinsics.checkNotNullParameter(xpath, "xpath");
            WebView webView2 = novelJS.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("window.douyinSearchLabel=");
            sb2.append(xpath);
            C2218071Bko.LIZ(webView2, StringBuilderCache.release(sb2));
        } else {
            novelJS.LIZJ(((SynthesisTranscodeViewModel) aLambdaS127S1200000_47.l2).f);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1200000_47(String str, PageFactory pageFactory, UUID uuid, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = pageFactory;
        this.l1 = uuid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1200000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, NovelTranscodeResult novelTranscodeResult, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = searchSynthesisBulletActivity;
        this.l1 = novelTranscodeResult;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1200000_47(SearchTranscodeParams searchTranscodeParams, String str, SynthesisTranscodeViewModel synthesisTranscodeViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = searchTranscodeParams;
        this.s0 = str;
        this.l2 = synthesisTranscodeViewModel;
    }
}

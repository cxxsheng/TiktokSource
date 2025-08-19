package kotlin.jvm.internal;

import X.C1217340hft;
import X.C2217941Bkb;
import X.C2218291BlA;
import X.C2218321BlD;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.tt.miniapp.component.awemeuser.AwemeUserCardController;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public class ALambdaS31S2200000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S2200000_47 aLambdaS31S2200000_47, Object obj) {
        String strLIZ;
        String str;
        int i;
        WebView webView;
        Response transcodeResp = (Response) obj;
        Intrinsics.checkNotNullParameter(transcodeResp, "transcodeResp");
        InputStream inputStreamProvideInputStream = transcodeResp.provideInputStream();
        if (inputStreamProvideInputStream != null) {
            strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
        } else {
            strLIZ = null;
        }
        String str2 = ((SearchSynthesisBulletActivity) aLambdaS31S2200000_47.l3).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bullet activity onLoadUriSuccess: transcodeResultIS, webviewType: ");
        sb.append(aLambdaS31S2200000_47.s1);
        ALog.d(str2, StringBuilderCache.release(sb));
        if (transcodeResp.isSucceed() && inputStreamProvideInputStream != null) {
            if (strLIZ != null && (webView = (WebView) aLambdaS31S2200000_47.l2) != null) {
                webView.evaluateJavascript(strLIZ, null);
            }
        } else if (!transcodeResp.isSucceed()) {
            C2218291BlA c2218291BlA = ((SearchSynthesisBulletActivity) aLambdaS31S2200000_47.l3).e;
            if (Intrinsics.areEqual(aLambdaS31S2200000_47.s1, "4")) {
                str = ((SearchSynthesisBulletActivity) aLambdaS31S2200000_47.l3).d.LJ;
                if (str == null) {
                    str = "";
                }
            } else {
                str = aLambdaS31S2200000_47.s0;
            }
            if (Intrinsics.areEqual(aLambdaS31S2200000_47.s1, "4")) {
                i = 0;
            } else {
                i = 2;
            }
            c2218291BlA.getClass();
            C2218291BlA.LJIJJ(i, 6, str, "转码脚本下载失败，转码失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S2200000_47 aLambdaS31S2200000_47, Object obj) {
        AwemeUserInfoModel it = (AwemeUserInfoModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowState hasFollowed = ");
        sb.append(it.getHasFollowed());
        BdpLogger.i("AwemeUserCardController", StringBuilderCache.release(sb));
        AwemeUserCardController awemeUserCardController = (AwemeUserCardController) aLambdaS31S2200000_47.l3;
        awemeUserCardController.uid = aLambdaS31S2200000_47.s1;
        awemeUserCardController.secUid = aLambdaS31S2200000_47.s0;
        awemeUserCardController.followState = it.getHasFollowed();
        ((AwemeUserCardController) aLambdaS31S2200000_47.l3).awemeUserCardView.setUpUserData(it);
        ((Function1) aLambdaS31S2200000_47.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S2200000_47 aLambdaS31S2200000_47, Object obj) {
        Response novelResp = (Response) obj;
        Intrinsics.checkNotNullParameter(novelResp, "novelResp");
        InputStream inputStreamProvideInputStream = novelResp.provideInputStream();
        if (novelResp.isSucceed() && inputStreamProvideInputStream != null) {
            String strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
            if (strLIZ != null) {
                ALog.d("search_bullet", "bullet activity onLoadUriSuccess, webviewType: 5");
                C2218321BlD c2218321BlD = C2217941Bkb.LIZIZ;
                String str = aLambdaS31S2200000_47.s1;
                c2218321BlD.getClass();
                C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper handleCatalogTranscode: novel response inject", str);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str2 = aLambdaS31S2200000_47.s0;
                c2218291BlA.getClass();
                C2218291BlA.LJJ(2, str2, "fe_script_transcode", true);
                WebView webView = (WebView) aLambdaS31S2200000_47.l3;
                if (webView != null) {
                    webView.evaluateJavascript(strLIZ, null);
                }
                SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) aLambdaS31S2200000_47.l2;
                String strLIZIZ = GeckoFetcher.Normal.LIZIZ();
                RequestParams requestParams = new RequestParams(null, 1, null);
                requestParams.setChannel("search_web_optimization_common");
                requestParams.setBundle("common_script/dist/index.js");
                synthesisTranscodeViewModel.Zk1(strLIZIZ, requestParams, new ALambdaS56S2100000_47(aLambdaS31S2200000_47.s1, (WebView) aLambdaS31S2200000_47.l3, aLambdaS31S2200000_47.s0, 1));
            }
        } else if (!novelResp.isSucceed()) {
            C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
            String str3 = aLambdaS31S2200000_47.s0;
            c2218291BlA2.getClass();
            C2218291BlA.LJIJJ(2, 6, str3, "转码脚本下载失败，转码失败");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S2200000_47(AwemeUserCardController awemeUserCardController, AwemeUserCardController awemeUserCardController2, String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = awemeUserCardController;
        this.s1 = awemeUserCardController2;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2200000_47(String str, String str2, WebView webView, SynthesisTranscodeViewModel synthesisTranscodeViewModel, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = webView;
        this.l2 = synthesisTranscodeViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S2200000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, String str, WebView webView, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = searchSynthesisBulletActivity;
        this.s1 = str;
        this.l2 = webView;
        this.s0 = str2;
    }
}

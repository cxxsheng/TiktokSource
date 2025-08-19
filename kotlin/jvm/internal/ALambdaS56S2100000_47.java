package kotlin.jvm.internal;

import X.C1217340hft;
import X.C2217941Bkb;
import X.C2218291BlA;
import X.C2218321BlD;
import android.webkit.WebView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.castscreen.api.CastScreenEpisodeApi;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.forest.model.Response;
import com.ss.android.agilelogger.ALog;
import io.reactivex.Observable;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public class ALambdaS56S2100000_47 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S2100000_47 aLambdaS56S2100000_47, Object obj) {
        boolean z;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            CastScreenEpisodeApi castScreenEpisodeApi = (CastScreenEpisodeApi) LiveClient.get().getService(CastScreenEpisodeApi.class);
            String str = aLambdaS56S2100000_47.s0;
            if (((PlayType) aLambdaS56S2100000_47.l2) == PlayType.PC) {
                z = true;
            } else {
                z = false;
            }
            String str2 = aLambdaS56S2100000_47.s1;
            if (str2 == null) {
                str2 = "";
            }
            return castScreenEpisodeApi.getPcDevices(str, z, str2);
        }
        return Observable.empty();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S2100000_47 aLambdaS56S2100000_47, Object obj) {
        String strLIZ;
        Response transcodeResp = (Response) obj;
        Intrinsics.checkNotNullParameter(transcodeResp, "transcodeResp");
        InputStream inputStreamProvideInputStream = transcodeResp.provideInputStream();
        if (inputStreamProvideInputStream != null) {
            strLIZ = C1217340hft.LIZ(inputStreamProvideInputStream);
        } else {
            strLIZ = null;
        }
        ALog.d("search_bullet", "bullet activity onLoadUriSuccess: transcodeResultIS, webviewType: 5");
        if (transcodeResp.isSucceed() && inputStreamProvideInputStream != null) {
            if (strLIZ != null) {
                C2218321BlD c2218321BlD = C2217941Bkb.LIZIZ;
                String str = aLambdaS56S2100000_47.s1;
                c2218321BlD.getClass();
                C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper handleCatalogTranscode: normal response inject", str);
                WebView webView = (WebView) aLambdaS56S2100000_47.l2;
                if (webView != null) {
                    webView.evaluateJavascript(strLIZ, null);
                }
            }
        } else if (!transcodeResp.isSucceed()) {
            C2218291BlA c2218291BlA = C2218291BlA.LIZ;
            String str2 = aLambdaS56S2100000_47.s0;
            c2218291BlA.getClass();
            C2218291BlA.LJIJJ(2, 6, str2, "转码脚本下载失败，转码失败");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S2100000_47(String str, WebView webView, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = webView;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S2100000_47(String str, PlayType playType, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = playType;
        this.s1 = str2;
    }
}

package kotlin.jvm.internal;

import X.C2217871BkU;
import X.C2218071Bko;
import X.C2218291BlA;
import X.C2218321BlD;
import android.webkit.WebView;
import com.bytedance.forest.model.Response;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeFromServer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ALambdaS20S1200100_47 extends Lambda implements Function2 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1200100_47 aLambdaS20S1200100_47, Object obj, Object obj2) throws JSONException {
        boolean z;
        Response resp2 = (Response) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(resp2, "resp2");
        String str2 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).i;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        boolean zIsSucceed = resp2.isSucceed();
        String str4 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).j;
        if (str4 != null) {
            str3 = str4;
        }
        C2217871BkU.LIZ("common", str2, str3, zIsSucceed);
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (NovelTranscodeFromServer.LIZ()) {
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                long j = aLambdaS20S1200100_47.j3;
                c2218291BlA.getClass();
                C2218291BlA.LJIIIZ(resp2, null, j, 2);
            }
            String str5 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).i;
            if (str5 != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJIJJ(0, 6, str5, "转码脚本下载失败，转码失败");
            }
        } else {
            C2218321BlD c2218321BlD = SynthesisTranscodeViewModel.f8785m;
            String str6 = aLambdaS20S1200100_47.s0;
            c2218321BlD.getClass();
            C2218321BlD.LIZ("SynthesisTranscodeViewModel.kt SynthesisTranscodeViewModel handleRequestResponseServer: normal response inject", str6);
            ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).Yk1();
            WebView webView = (WebView) aLambdaS20S1200100_47.l1;
            if (webView != null) {
                C2218071Bko.LIZ(webView, str);
            }
            if (NovelTranscodeFromServer.LIZ()) {
                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                long j2 = aLambdaS20S1200100_47.j3;
                c2218291BlA2.getClass();
                C2218291BlA.LJIIIZ(resp2, str, j2, 2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1200100_47 aLambdaS20S1200100_47, Object obj, Object obj2) throws JSONException {
        Response resp1 = (Response) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(resp1, "resp1");
        String str2 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).i;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        boolean zIsSucceed = resp1.isSucceed();
        String str4 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).j;
        if (str4 != null) {
            str3 = str4;
        }
        C2217871BkU.LIZ("novel", str2, str3, zIsSucceed);
        if (str != null && str.length() != 0) {
            C2218321BlD c2218321BlD = SynthesisTranscodeViewModel.f8785m;
            String str5 = aLambdaS20S1200100_47.s0;
            c2218321BlD.getClass();
            C2218321BlD.LIZ("SynthesisTranscodeViewModel.kt SynthesisTranscodeViewModel handleRequestResponseServer: novel response inject", str5);
            String str6 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).i;
            if (str6 != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJJ(0, str6, "fe_script_transcode", true);
            }
            WebView webView = (WebView) aLambdaS20S1200100_47.l1;
            if (webView != null) {
                C2218071Bko.LIZ(webView, str);
            }
            if (NovelTranscodeFromServer.LIZ()) {
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                long j = aLambdaS20S1200100_47.j3;
                c2218291BlA.getClass();
                C2218291BlA.LJIIIZ(resp1, str, j, 1);
            }
            ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).cl1((WebView) aLambdaS20S1200100_47.l1, aLambdaS20S1200100_47.s0);
        } else {
            ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).bl1();
            if (NovelTranscodeFromServer.LIZ()) {
                C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                long j2 = aLambdaS20S1200100_47.j3;
                c2218291BlA2.getClass();
                C2218291BlA.LJIIIZ(resp1, null, j2, 1);
            }
            String str7 = ((SynthesisTranscodeViewModel) aLambdaS20S1200100_47.l2).i;
            if (str7 != null) {
                C2218291BlA.LIZ.getClass();
                C2218291BlA.LJIJJ(0, 6, str7, "转码脚本下载失败，转码失败");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1200100_47(SynthesisTranscodeViewModel synthesisTranscodeViewModel, long j, String str, WebView webView, int i) {
        super(2);
        this.$t = i;
        this.l2 = synthesisTranscodeViewModel;
        this.j3 = j;
        this.s0 = str;
        this.l1 = webView;
    }
}

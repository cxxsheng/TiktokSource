package kotlin.jvm.internal;

import X.C518020KDd;
import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl;
import com.ss.android.ugc.aweme.im.document.api.IDocumentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS10S0101100_12 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0101100_12 aLambdaS10S0101100_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            long j = aLambdaS10S0101100_12.j2;
            Activity activity = (Activity) aLambdaS10S0101100_12.l0;
            int i = aLambdaS10S0101100_12.i1;
            IVideoComposerService iVideoComposerServiceVideoComposerService = orNull.videoComposerService();
            if (!ShareCommodityServiceImpl.LIZJ.LIZIZ()) {
                C518020KDd c518020KDd = C518020KDd.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preview duration : ");
                sb.append((System.currentTimeMillis() - j) / 1000);
                ToolsLogUtil.d(c518020KDd, StringBuilderCache.release(sb));
                videoComposer.setFrom(ComposerFrom.COMMODITY_SHARE);
                IVideoComposerService.DefaultImpls.preview$default(iVideoComposerServiceVideoComposerService, activity, videoComposer, new ALambdaS116S0101000_12(i, activity, 6), null, 8, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0101100_12 aLambdaS10S0101100_12, Object obj) throws JSONException {
        IDocumentService execute = (IDocumentService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IMLog.i("mode=" + aLambdaS10S0101100_12.i1 + " execute onSuccess " + execute);
        if (aLambdaS10S0101100_12.i1 == 3) {
            JSONObject jSONObject = new JSONObject();
            long j = aLambdaS10S0101100_12.j2;
            jSONObject.put("status", 1);
            jSONObject.put("cost", SystemClock.elapsedRealtime() - j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("document_plugin_load_end", jSONObject, "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy", "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy$ensurePluginService$4", "invoke", "(Lcom/ss/android/ugc/aweme/im/document/api/IDocumentService;)V", "0");
        }
        ((Function0) aLambdaS10S0101100_12.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0101100_12 aLambdaS10S0101100_12, Object obj) throws JSONException {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog.e("mode=" + aLambdaS10S0101100_12.i1 + " onFailure", it);
        if (aLambdaS10S0101100_12.i1 == 3) {
            JSONObject jSONObject = new JSONObject();
            long j = aLambdaS10S0101100_12.j2;
            jSONObject.put("status", 0);
            jSONObject.put("cost", SystemClock.elapsedRealtime() - j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("document_plugin_load_end", jSONObject, "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy", "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy$ensurePluginService$5", "invoke", "(Ljava/lang/Throwable;)V", "0");
        }
        Function0 function0 = (Function0) aLambdaS10S0101100_12.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0101100_12(long j, Activity activity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = activity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS10S0101100_12) (LINE:67305472) kotlin.jvm.internal.ALambdaS10S0101100_12.$t int, block:B:2:0x0000 */
    public ALambdaS10S0101100_12(int i, int i2, Function0<Unit> function0, long j) {
        int i3;
        super(1);
        this.$t = i3;
        this.i1 = i;
        this.l0 = i2;
        this.j2 = function0;
    }
}

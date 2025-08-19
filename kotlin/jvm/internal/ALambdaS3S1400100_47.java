package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS3S1400100_47 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1400100_47 aLambdaS3S1400100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S1400100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S1400100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#xPluginPkgDownloadFailed no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#xPluginPkgDownloadFailed preloadId:");
            sb2.append(aLambdaS3S1400100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            PreloadLineItem preloadLineItem = new PreloadLineItem("ev_xplugin_pkg_failed", PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S1400100_47.j5;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            JSONObject jSONObject = new JSONObject();
            orCreateParams.put("xplugin_list", jSONObject);
            int length = ((String[]) aLambdaS3S1400100_47.l3).length;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("fail_msg", ((String[]) aLambdaS3S1400100_47.l1)[i]);
                jSONObject2.put("version", ((String[]) aLambdaS3S1400100_47.l2)[i]);
                jSONObject.put(((String[]) aLambdaS3S1400100_47.l3)[i], jSONObject2);
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S1400100_47.l4, aLambdaS3S1400100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1400100_47 aLambdaS3S1400100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S1400100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S1400100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#xPluginPkgDownloadSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#xPluginPkgDownloadSuc preloadId:");
            sb2.append(aLambdaS3S1400100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            PreloadLineItem preloadLineItem = new PreloadLineItem("res_xplugin_pkg_download", PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S1400100_47.j5;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            JSONObject jSONObject = new JSONObject();
            orCreateParams.put("xplugin_list", jSONObject);
            int length = ((String[]) aLambdaS3S1400100_47.l3).length;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("download_dur", ((Long[]) aLambdaS3S1400100_47.l1)[i].longValue());
                jSONObject2.put("version", ((String[]) aLambdaS3S1400100_47.l2)[i]);
                jSONObject.put(((String[]) aLambdaS3S1400100_47.l3)[i], jSONObject2);
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S1400100_47.l4, aLambdaS3S1400100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1400100_47(String str, long j, String[] strArr, Long[] lArr, String[] strArr2, PreloadTimelineProviderImpl preloadTimelineProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j5 = j;
        this.l3 = strArr;
        this.l1 = lArr;
        this.l2 = strArr2;
        this.l4 = preloadTimelineProviderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1400100_47(String str, long j, String[] strArr, String[] strArr2, String[] strArr3, PreloadTimelineProviderImpl preloadTimelineProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j5 = j;
        this.l3 = strArr;
        this.l1 = strArr2;
        this.l2 = strArr3;
        this.l4 = preloadTimelineProviderImpl;
    }
}

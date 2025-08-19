package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ALambdaS135S1000000_47 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S1000000_47 aLambdaS135S1000000_47) {
        BulletSdk.INSTANCE.close(aLambdaS135S1000000_47.s0, "default_bid");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S1000000_47 aLambdaS135S1000000_47) {
        ((MiniAppBulletPopup) OneBullet.LIZJ.getValue()).ie(aLambdaS135S1000000_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S1000000_47 aLambdaS135S1000000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register ");
        sb.append(aLambdaS135S1000000_47.s0);
        sb.append(" duplicate");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S1000000_47 aLambdaS135S1000000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register ");
        sb.append(aLambdaS135S1000000_47.s0);
        sb.append(" duplicate");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S1000000_47 aLambdaS135S1000000_47) throws JSONException {
        String str;
        ConcurrentHashMap<String, PreloadLineData> concurrentHashMap = PreloadTimelineProviderImpl.mPointsMap;
        PreloadLineData preloadLineData = concurrentHashMap.get(aLambdaS135S1000000_47.s0);
        if (preloadLineData == null) {
            String str2 = aLambdaS135S1000000_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#flushEvent no preloadId:");
            sb.append(str2);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            concurrentHashMap.remove(aLambdaS135S1000000_47.s0);
            if (Intrinsics.areEqual(preloadLineData.specialType, "micro_app")) {
                JSONArray reportJsonArray = preloadLineData.getReportJsonArray(PreloadTimelineProviderImpl.Companion.disableLowValueDataReport(preloadLineData.entryType));
                Object[] objArr = new Object[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#flushEvent preloadId:");
                sb2.append(aLambdaS135S1000000_47.s0);
                sb2.append(" start ");
                if (reportJsonArray == null) {
                    str = "reject";
                } else {
                    str = "";
                }
                sb2.append(str);
                objArr[0] = StringBuilderCache.release(sb2);
                BdpLogger.i("PreloadTimeLine", objArr);
                if (reportJsonArray != null) {
                    Event.Builder builder = Event.builder("mp_preload_timeline", null, null, null);
                    builder.kv("_param_for_special", preloadLineData.specialType);
                    builder.kv("preload_id", aLambdaS135S1000000_47.s0);
                    builder.kv("points", reportJsonArray.toString());
                    builder.flush();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1000000_47(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}

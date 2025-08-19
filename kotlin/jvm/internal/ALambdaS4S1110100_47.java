package kotlin.jvm.internal;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ALambdaS4S1110100_47 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1110100_47 aLambdaS4S1110100_47) {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS4S1110100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS4S1110100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#delayFinish no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime() + aLambdaS4S1110100_47.j3;
            if (preloadLineData.finishRt <= jElapsedRealtime || aLambdaS4S1110100_47.z2) {
                Integer num = preloadLineData.finishTaskId;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
                preloadLineData.finishRt = jElapsedRealtime;
                PreloadTimelineProviderImpl preloadTimelineProviderImpl = (PreloadTimelineProviderImpl) aLambdaS4S1110100_47.l1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = aLambdaS4S1110100_47.s0;
                PreloadFinishType.DelayFinish delayFinish = PreloadFinishType.DelayFinish.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("delayMs:");
                sb2.append(aLambdaS4S1110100_47.j3);
                preloadLineData.finishTaskId = Integer.valueOf(preloadTimelineProviderImpl.doFinish(jCurrentTimeMillis, str2, delayFinish, StringBuilderCache.release(sb2), aLambdaS4S1110100_47.j3));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1110100_47 aLambdaS4S1110100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS4S1110100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS4S1110100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#pitayaReady no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#pitayaReady preloadId:");
            sb2.append(aLambdaS4S1110100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            PreloadLineItem preloadLineItem = new PreloadLineItem("ev_pitaya_ready", PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS4S1110100_47.j3;
            preloadLineItem.isLowValue = true;
            preloadLineItem.getOrCreateParams().put("isReady", aLambdaS4S1110100_47.z2);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS4S1110100_47.l1, aLambdaS4S1110100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1110100_47(String str, long j, boolean z, PreloadTimelineProviderImpl preloadTimelineProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.z2 = z;
        this.l1 = preloadTimelineProviderImpl;
    }
}

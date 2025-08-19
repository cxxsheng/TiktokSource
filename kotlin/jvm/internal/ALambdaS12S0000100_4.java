package kotlin.jvm.internal;

import X.AnonymousClass0905;
import X.C21032085r;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes45.dex */
public class ALambdaS12S0000100_4 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0000100_4(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        Long t2 = (Long) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Long.valueOf(aLambdaS12S0000100_4.j0 - t2.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) throws JSONException {
        AnonymousClass0905 commonMobAsync = (AnonymousClass0905) obj;
        Intrinsics.checkNotNullParameter(commonMobAsync, "$this$commonMobAsync");
        commonMobAsync.LIZ(Long.valueOf(aLambdaS12S0000100_4.j0), "clear_screen_duration");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        long j;
        MixStatisStruct mixStatisStruct;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MixStruct mixInfo = it.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            j = mixStatisStruct.currentEpisode;
        } else {
            j = 0;
        }
        return Integer.valueOf((int) (j - aLambdaS12S0000100_4.j0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        long j;
        MixStatisStruct mixStatisStruct;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MixStruct mixInfo = it.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            j = mixStatisStruct.currentEpisode;
        } else {
            j = 0;
        }
        return Integer.valueOf((int) (j - aLambdaS12S0000100_4.j0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        long j;
        SeriesStatsStruct seriesStatsStruct;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SeriesStructV2 seriesStructV2 = it.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j = seriesStatsStruct.currentEpisode;
        } else {
            j = 0;
        }
        return Integer.valueOf((int) (j - aLambdaS12S0000100_4.j0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        long j;
        SeriesStatsStruct seriesStatsStruct;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SeriesStructV2 seriesStructV2 = it.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            j = seriesStatsStruct.currentEpisode;
        } else {
            j = 0;
        }
        return Integer.valueOf((int) (j - aLambdaS12S0000100_4.j0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS12S0000100_4.j0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveListValue duration:");
        sb.append(jElapsedRealtime);
        IMLog.i("NoticeCache", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS12S0000100_4 aLambdaS12S0000100_4, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reflowDone fail, t=");
        sb.append(th);
        ALog.e("ShareFissionFeedService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS12S0000100_4.j0, "/luckycat/activity/i/api/v1/i/invite/ack_invite/", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }
}

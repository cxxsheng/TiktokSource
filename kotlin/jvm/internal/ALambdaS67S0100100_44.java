package kotlin.jvm.internal;

import X.C1139710feg;
import X.C21379918ew;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.base.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendantManager;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS67S0100100_44 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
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
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C21379918ew.LIZLLL(-1, "detail", message, jCurrentTimeMillis, false);
        ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).e = false;
        ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).b.getValue()).setValue("网络不给力，请稍后再试");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client request error, error msg = ");
        sb.append(th.getMessage());
        ALog.i("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        Throwable th = (Throwable) obj;
        ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).f = false;
        ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).d.getValue()).setValue("网络有些卡，再试试吧～");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C21379918ew.LIZLLL(-1, "detail_refresh", message, jCurrentTimeMillis, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client refresh detail request error, error msg = ");
        sb.append(th.getMessage());
        ALog.i("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        Throwable th = (Throwable) obj;
        ((RedPacketOpenViewModel) aLambdaS67S0100100_44.l0).c = false;
        ((LiveData) ((RedPacketOpenViewModel) aLambdaS67S0100100_44.l0).b.getValue()).setValue(new Pair(-1, "网络不给力，请稍后再试"));
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C21379918ew.LIZLLL(-1, "open", message, jCurrentTimeMillis, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client request open error, error msg = ");
        sb.append(th.getMessage());
        ALog.i("RedPacketOpenViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) throws JSONException {
        String aid;
        String aid2;
        FeedAdRewardLynxPendant it = (FeedAdRewardLynxPendant) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedAdRewardLynxPendantManager) aLambdaS67S0100100_44.l0).a;
        int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(aLambdaS67S0100100_44.j1);
        int inspireTime = ((FeedAdRewardLynxPendantManager) aLambdaS67S0100100_44.l0).b.getInspireTime();
        it.getClass();
        JSONObject jSONObject = new JSONObject();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.putOpt("awemeId", aid);
        jSONObject.putOpt("watchedTime", Integer.valueOf(seconds));
        jSONObject.putOpt("inspireTime", Integer.valueOf(inspireTime));
        it.LIZLLL("inspire.feedAdRewardPendantOnProgressUpdate", jSONObject);
        FeedAdRewardLynxPendant.State state = FeedAdRewardLynxPendant.State.COUNTING;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        it.LJFF(state, aid2, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).e = false;
        Object objLIZ = c1139710feg.LIZ();
        if (c1139710feg.LIZLLL() && objLIZ != null) {
            ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).a.getValue()).setValue(objLIZ);
            C21379918ew.LIZLLL(0, "detail", "", System.currentTimeMillis() - aLambdaS67S0100100_44.j1, true);
            ALog.i("RedPacketDetailViewModel", "request detail success");
        } else {
            ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).b.getValue()).setValue(c1139710feg.LIZJ());
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            C21379918ew.LIZLLL(iLIZIZ, "detail", strLIZJ, jCurrentTimeMillis, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request detail error, error code = ");
            sb.append(c1139710feg.LIZIZ());
            sb.append(", error msg = ");
            sb.append(c1139710feg.LIZJ());
            ALog.i("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).f = false;
        Object objLIZ = c1139710feg.LIZ();
        if (c1139710feg.LIZLLL() && objLIZ != null) {
            ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).c.getValue()).setValue(objLIZ);
            C21379918ew.LIZLLL(0, "detail_refresh", "", System.currentTimeMillis() - aLambdaS67S0100100_44.j1, true);
            ALog.i("RedPacketDetailViewModel", "refresh detail request detail success");
        } else {
            ((LiveData) ((RedPacketDetailViewModel) aLambdaS67S0100100_44.l0).d.getValue()).setValue("网络有些卡，再试试吧～");
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            C21379918ew.LIZLLL(iLIZIZ, "detail_refresh", strLIZJ, jCurrentTimeMillis, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh detail request detail error, error code = ");
            sb.append(c1139710feg.LIZIZ());
            sb.append(", error msg = ");
            sb.append(c1139710feg.LIZJ());
            ALog.i("RedPacketDetailViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS67S0100100_44 aLambdaS67S0100100_44, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        ((RedPacketOpenViewModel) aLambdaS67S0100100_44.l0).c = false;
        Object objLIZ = c1139710feg.LIZ();
        if (c1139710feg.LIZLLL() && objLIZ != null) {
            ((LiveData) ((RedPacketOpenViewModel) aLambdaS67S0100100_44.l0).a.getValue()).setValue(objLIZ);
            C21379918ew.LIZLLL(0, "open", "", System.currentTimeMillis() - aLambdaS67S0100100_44.j1, true);
            ALog.i("RedPacketOpenViewModel", "request open success");
        } else {
            ((LiveData) ((RedPacketOpenViewModel) aLambdaS67S0100100_44.l0).b.getValue()).setValue(new Pair(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ()));
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS67S0100100_44.j1;
            int iLIZIZ = c1139710feg.LIZIZ();
            String strLIZJ = c1139710feg.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            C21379918ew.LIZLLL(iLIZIZ, "open", strLIZJ, jCurrentTimeMillis, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request open error, error code = ");
            sb.append(c1139710feg.LIZIZ());
            sb.append(", error msg = ");
            sb.append(c1139710feg.LIZJ());
            ALog.i("RedPacketOpenViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0100100_44(FeedAdRewardLynxPendantManager feedAdRewardLynxPendantManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedAdRewardLynxPendantManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0100100_44(RedPacketDetailViewModel redPacketDetailViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = redPacketDetailViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0100100_44(RedPacketOpenViewModel redPacketOpenViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = redPacketOpenViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0100100_44(long j, RedPacketDetailViewModel redPacketDetailViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = redPacketDetailViewModel;
    }
}

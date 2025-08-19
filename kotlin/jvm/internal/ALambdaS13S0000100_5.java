package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0PRG;
import X.C269830Ab4;
import X.C271010Acy;
import X.C652520Pbr;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS13S0000100_5 extends Lambda implements Function1 {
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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0000100_5(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("project_id", String.valueOf(aLambdaS13S0000100_5.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("frequency", String.valueOf(aLambdaS13S0000100_5.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetSingingChallengeOption, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetSingingChallengeOption, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiStartSingingChallengeNotice, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, ((AbstractC19783912Ly) obj).logId, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiStartSingingChallengeNotice, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetSingingChallengeStatus, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetAudienceSettings, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiAddSongStatusForRebroadcast, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, ((AbstractC19783912Ly) obj).logId, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiAddSongStatusForRebroadcast, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update success,roomId=");
        sb.append(aLambdaS13S0000100_5.j0);
        ALogger.i("MultiAnchorEffectHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("project_id", String.valueOf(aLambdaS13S0000100_5.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("frequency", String.valueOf(aLambdaS13S0000100_5.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("project_id", String.valueOf(aLambdaS13S0000100_5.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C271010Acy.LIZ(setState, null, null, null, null, null, Long.valueOf(aLambdaS13S0000100_5.j0), null, null, null, false, 991);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAudienceSingEnableSetting fail, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.e("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.i("ttlive_ktv", String.valueOf(th.getMessage()));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetUserWeeklyHotRankPos, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetUserSongContributorRank, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, th, new JSONObject());
        ALogger.i("ttlive_ktv", String.valueOf(th.getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvPersonalKaraokeEnd, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, ((AbstractC19783912Ly) obj).logId, new JSONObject());
        ALogger.e("PracticeSongModel", "requestEndSing success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvPersonalKaraokeEnd, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, th, new JSONObject());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestEndSing error,");
        sb.append(th.getMessage());
        ALogger.e("PracticeSongModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS13S0000100_5 aLambdaS13S0000100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAnchorLogicWidget: fetchKtvComponentSetting, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIGetKtvComponentSetting, System.currentTimeMillis() - aLambdaS13S0000100_5.j0, th, new JSONObject());
        return Unit.INSTANCE;
    }
}

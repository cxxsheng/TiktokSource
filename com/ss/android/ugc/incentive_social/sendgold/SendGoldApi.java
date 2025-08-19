package com.ss.android.ugc.incentive_social.sendgold;

import O.O;
import X.C1139170fdo;
import X.C1139710feg;
import X.C1AWQ;
import X.C1AWT;
import X.C1AWU;
import X.C1AWW;
import X.C1AWX;
import X.C2184791AVu;
import X.C2184901AWf;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import Y.AConsumerS133S0100000_46;
import android.app.Activity;
import android.util.LruCache;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SendGoldApi {
    public static final SendGoldRequest LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (SendGoldRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(SendGoldRequest.class);
    }

    public static long LJFF(String s) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            Long lValueOf = Long.valueOf(s);
            Intrinsics.checkNotNullExpressionValue(lValueOf, "valueOf(...)");
            return lValueOf.longValue();
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.sen28", "palon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static String LJ(String token, String awemeId) {
        String str;
        AwemeLiteStruct liteInfoV2;
        String str2;
        AwemeLiteStruct liteInfoV22;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (token.length() == 0) {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(awemeId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTokenFromCache, awemeId:");
            sb.append(awemeId);
            sb.append(", cacheToken:");
            if (awemeById == null || (liteInfoV22 = awemeById.getLiteInfoV2()) == null || (str = liteInfoV22.taskToken) == null) {
                str = "";
            }
            sb.append(str);
            ALog.i("SendGoldApi", StringBuilderCache.release(sb));
            if (awemeById == null || (liteInfoV2 = awemeById.getLiteInfoV2()) == null || (str2 = liteInfoV2.taskToken) == null) {
                return "";
            }
            return str2;
        }
        return token;
    }

    public static void LIZ(String token, String awemeId, String scene) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (token.length() == 0) {
            ALog.i("SendGoldApi", O.C("token is empty, awemeId:", awemeId));
            TrackerAttributionWrapper.LIZJ("rd_gold_booster_event", "com.ss.android.ugc.incentive_social.sendgold.SendGoldApi", "com.ss.android.ugc.incentive_social.sendgold.SendGoldApi", "checkToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "sendGoldTokenEmpty"), TuplesKt.to("aid", awemeId), TuplesKt.to(MiPushMessage.KEY_EXTRA, scene)));
        }
    }

    public static Single LIZIZ(String token, String authorId, String socialLibraInfo, boolean z) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        Single<C1139710feg<C2184901AWf>> singleDoOnError = LIZ.getGiftPanel(socialLibraInfo, token, z).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(315), 129)).doOnError(new AConsumerS133S0100000_46((Function1) new ALambdaS96S1000000_46(authorId, 29), 129));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public static Single LJI(String awemeId, String authorId, String sendUserId, String toUserId, String token, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(token, "token");
        String strLJ = LJ(token, awemeId);
        LIZ(strLJ, awemeId, "receiveGold");
        Single<C1139710feg<C1AWQ>> singleDoOnError = LIZ.receiveGold(LJFF(awemeId), LJFF(authorId), LJFF(sendUserId), LJFF(toUserId), strLJ, z).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(316), 129)).doOnError(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(317), 129));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public static Single LIZLLL(String awemeId, String authorId, String cursor, String token, String str, List topIds, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(topIds, "topIds");
        Intrinsics.checkNotNullParameter(token, "token");
        String strLJ = LJ(token, awemeId);
        LIZ(strLJ, awemeId, "getSendGoldList1");
        String strSubstring = "";
        if (!topIds.isEmpty()) {
            Iterator it = topIds.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(str2);
                sb.append(',');
                strSubstring = StringBuilderCache.release(sb);
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return LIZJ(awemeId, authorId, cursor, strLJ, strSubstring, str, "", z);
    }

    public static Single LJIIIZ(String awemeId, String authorId, String sendUserId, String toUserId, String token, String socialLibraInfo, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        Single<C1139710feg<Object>> singleDoOnError = LIZ.sendGoldInteractionMsg(awemeId, authorId, sendUserId, toUserId, z, token, socialLibraInfo).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(318), 129)).doOnError(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(319), 129));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public static Single LIZJ(String awemeId, String authorId, String cursor, String token, String topReqIDs, String str, String socialLibraInfo, boolean z) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(topReqIDs, "topReqIDs");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        String strLJ = LJ(token, awemeId);
        LIZ(strLJ, awemeId, "getSendGoldList");
        Single<C1139710feg<C2184791AVu>> singleSubscribeOn = LIZ.getSendGoldList(LJFF(awemeId), LJFF(authorId), cursor, topReqIDs, strLJ, z, str, socialLibraInfo, 10).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static Single LJII(String awemeId, final String authorId, String sendUserId, String toUserId, final String enterFrom, String token, String socialLibraInfo, int i, int i2, final int i3, final boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(socialLibraInfo, "socialLibraInfo");
        String strLJ = LJ(token, awemeId);
        if (Intrinsics.areEqual(sendUserId, authorId)) {
            str = "sendBack";
        } else {
            str = "sendGold";
        }
        LIZ(strLJ, awemeId, str);
        Single<C1139710feg<C1AWT>> singleDoOnError = LIZ.sendGold(LJFF(awemeId), LJFF(authorId), LJFF(sendUserId), LJFF(toUserId), enterFrom, strLJ, GoldInteractionDowngradeImpl.LIZ().getSendGoldCampaignTaskToken(), socialLibraInfo, i, i2, i3).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS133S0100000_46((Function1) new Function1<C1139710feg<C1AWT>, Unit>() { // from class: com.ss.android.ugc.incentive_social.sendgold.SendGoldApi$sendGold$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<C1AWT> c1139710feg) throws LuckyCatRequestException {
                C1AWT c1awtLIZ;
                String strLJFF;
                Activity currentActivity;
                ComponentActivity componentActivity;
                C1AWU c1awuLJ;
                C1AWU c1awuLJ2;
                int iLIZJ;
                String strLIZIZ;
                C1139710feg<C1AWT> c1139710feg2 = c1139710feg;
                String str2 = "";
                boolean zLIZLLL = false;
                if (!c1139710feg2.LIZLLL()) {
                    int iLIZIZ = c1139710feg2.LIZIZ();
                    String strLIZJ = c1139710feg2.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    C1AWT c1awtLIZ2 = c1139710feg2.LIZ();
                    if (c1awtLIZ2 != null) {
                        iLIZJ = c1awtLIZ2.LIZJ();
                    } else {
                        iLIZJ = 0;
                    }
                    C1AWT c1awtLIZ3 = c1139710feg2.LIZ();
                    if (c1awtLIZ3 != null && (strLIZIZ = c1awtLIZ3.LIZIZ()) != null) {
                        str2 = strLIZIZ;
                    }
                    C1AWT c1awtLIZ4 = c1139710feg2.LIZ();
                    if (c1awtLIZ4 != null) {
                        zLIZLLL = c1awtLIZ4.LIZLLL();
                    }
                    throw new LuckyCatRequestException(iLIZIZ, strLIZJ, iLIZJ, str2, zLIZLLL);
                }
                if ((z || i3 == 0) && (c1awtLIZ = c1139710feg2.LIZ()) != null && (strLJFF = c1awtLIZ.LJFF()) != null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
                    C1139170fdo c1139170fdo = new C1139170fdo();
                    c1139170fdo.LIZIZ(ToastStyle.ToastNormal);
                    c1139170fdo.LIZLLL = 0;
                    c1139170fdo.LIZIZ = strLJFF;
                    c1139170fdo.LIZJ(currentActivity);
                }
                C1AWT c1awtLIZ5 = c1139710feg2.LIZ();
                if (c1awtLIZ5 != null && (c1awuLJ2 = c1awtLIZ5.LJ()) != null && c1awuLJ2.LIZ()) {
                    GoldInteractionDowngradeImpl.LIZ().clearCanGoldInteraction();
                }
                C1AWT c1awtLIZ6 = c1139710feg2.LIZ();
                if (c1awtLIZ6 != null && (c1awuLJ = c1awtLIZ6.LJ()) != null && c1awuLJ.LIZIZ()) {
                    LruCache<String, C1AWX> lruCache = C1AWW.LIZ;
                    C1AWW.LIZIZ(authorId);
                }
                Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                if ((currentActivity2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity2) != null) {
                    String str3 = enterFrom;
                    C788130Up6.LIZ.getClass();
                    InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, componentActivity);
                    if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(componentActivity) && !Intrinsics.areEqual(str3, "")) {
                        GoldInteractionDowngradeImpl.LIZ().setSendGoldTaskBizFrom("");
                    }
                }
                return Unit.INSTANCE;
            }
        }, 129)).doOnError(new AConsumerS133S0100000_46((Function1) new ALambdaS96S1000000_46(authorId, 30), 129));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }
}

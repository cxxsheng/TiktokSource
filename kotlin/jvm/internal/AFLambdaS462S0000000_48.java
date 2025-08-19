package kotlin.jvm.internal;

import X.C02MG;
import X.C0OXD;
import X.C1D9S;
import X.C2262481DaF;
import X.C513001sT;
import X.InterfaceC1912620zlJ;
import android.content.DialogInterface;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.frontier.WsConnectionManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSourceUIGlobalDependImpl;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class AFLambdaS462S0000000_48 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(12);
    public final int $t;

    public static AFLambdaS462S0000000_48 get$arr$(int i) {
        AFLambdaS462S0000000_48 aFLambdaS462S0000000_48 = (AFLambdaS462S0000000_48) arr$.get(i);
        if (aFLambdaS462S0000000_48 != null) {
            return aFLambdaS462S0000000_48;
        }
        arr$.compareAndSet(i, null, new AFLambdaS462S0000000_48(i));
        return (AFLambdaS462S0000000_48) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS462S0000000_48(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        C0OXD listener = (C0OXD) obj;
        SceneInfo sceneInfo = (SceneInfo) obj2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        WsConnectionManager.INSTANCE.register(sceneInfo, listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        DataSource t1 = (DataSource) obj;
        DataSource t2 = (DataSource) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        return new Pair(t1, t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        ICoverChooseService loadServiceByUser = (ICoverChooseService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(loadServiceByUser, new ALambdaS849S0100000_18(loadServiceByUser, 884));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        C1D9S videoRecordAweme = (C1D9S) obj;
        Intrinsics.checkNotNullParameter(videoRecordAweme, "videoRecordAweme");
        return Boolean.valueOf(Intrinsics.areEqual(videoRecordAweme.LIZ, (String) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        PushSettings settings = (PushSettings) obj;
        FollowBellPushResp bellPushResp = (FollowBellPushResp) obj2;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(bellPushResp, "bellPushResp");
        return new Pair(settings, bellPushResp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        boolean z;
        FeedItemList res = (FeedItemList) obj2;
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        boolean z;
        FeedItemList res = (FeedItemList) obj2;
        Intrinsics.checkNotNullParameter((C2262481DaF) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStatusCode() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        String track = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(track, "track");
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("插件加载失败 ");
        sb.append(iIntValue);
        sb.append("  ");
        sb.append(track);
        interfaceC1912620zlJLJ.i("DslContainerPluginChecker", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        Map cardInfo = (Map) obj;
        Map originCardInfo = (Map) obj2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(originCardInfo, "originCardInfo");
        Object obj3 = cardInfo.get("card_id");
        String strLJFF = C02MG.LJFF(originCardInfo, "card_id");
        if (strLJFF == null) {
            strLJFF = "";
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj3, strLJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        List filterResult = (List) obj;
        CheckResult checkResult = (CheckResult) obj2;
        Intrinsics.checkNotNullParameter(filterResult, "filterResult");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        if (filterResult.isEmpty()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "STFinishNoticeHelper_showAggregatedNotificationV2 show aggregated failed for: filter need hide messages", null);
        } else {
            Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(filterResult);
            if (message != null) {
                STFinishNoticeHelper.LJIILJJIL(message);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) {
        Map cardInfo = (Map) obj;
        Map originCardInfo = (Map) obj2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(originCardInfo, "originCardInfo");
        Object obj3 = cardInfo.get("card_id");
        String strLJFF = C513001sT.LJFF(originCardInfo, "card_id");
        if (strLJFF == null) {
            strLJFF = "";
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj3, strLJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS462S0000000_48 aFLambdaS462S0000000_48, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "cancel");
        jSONObject.put("show_num", CastSourceUIGlobalDependImpl.LIZJ);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_connect_fail_alert_action", jSONObject);
        return Unit.INSTANCE;
    }
}

package kotlin.jvm.internal;

import X.C274780Aj3;
import X.C947320aeN;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.Promise;
import com.relax.relaxframework.RxAttributedElementImpl;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS90S1300000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S1300000_22 aLambdaS90S1300000_22) {
        return new Promise(new ALambdaS113S1300000_22((RxAttributedElementImpl) aLambdaS90S1300000_22.l3, aLambdaS90S1300000_22.l1, aLambdaS90S1300000_22.s0, aLambdaS90S1300000_22.l2, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S1300000_22 aLambdaS90S1300000_22) {
        String nickName;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        String second;
        String nickName2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Pair<Integer, String> livePushOpenType;
        LiveEndTitleWidget liveEndTitleWidget = (LiveEndTitleWidget) aLambdaS90S1300000_22.l3;
        boolean z = !liveEndTitleWidget.s;
        liveEndTitleWidget.s = z;
        liveEndTitleWidget.Hh(z);
        LiveEndTitleWidget liveEndTitleWidget2 = (LiveEndTitleWidget) aLambdaS90S1300000_22.l3;
        if (liveEndTitleWidget2.s) {
            Room room2 = (Room) aLambdaS90S1300000_22.l2;
            LiveEndInfo liveEndInfo = liveEndTitleWidget2.V;
            String str = "";
            if (liveEndInfo != null && (anchorInfo = liveEndInfo.getAnchorInfo()) != null && (room = anchorInfo.getRoom()) != null) {
                Map<String, String> mapUh = liveEndTitleWidget2.uh(room);
                IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                if (iMiddlewareHostBusiness == null || (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
                    second = "";
                }
                mapUh.put("push_open_type", second);
                IUser iUserAuthor = room2.author();
                if (iUserAuthor == null || (nickName2 = iUserAuthor.getNickName()) == null) {
                    nickName2 = "";
                }
                mapUh.put("event_author_name", nickName2);
                String anchorId = room2.getAnchorId();
                Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
                mapUh.put("event_author_id", anchorId);
                String anchorId2 = room2.getAnchorId();
                Intrinsics.checkNotNullExpressionValue(anchorId2, "getAnchorId(...)");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", Long.parseLong(anchorId2))));
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.end.liv134", "getOtherFields", "java/lang/Throwable", ProfileManager.VERSION);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                }
                mapUh.put("__need_pass_other_fields__", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_click_success", mapUh, Room.class, C274780Aj3.class);
            }
            ToastUtil.centerToast(R.string.__res_0x7f1151b0);
            IMiddlewareAnnouncementService iMiddlewareAnnouncementService = (IMiddlewareAnnouncementService) ServiceManager.LJIIJ(IMiddlewareAnnouncementService.class);
            Context context = ((LiveEndTitleWidget) aLambdaS90S1300000_22.l3).context;
            long jLIZIZ = ((C947320aeN) aLambdaS90S1300000_22.l1).LIZIZ();
            String anchorId3 = ((Room) aLambdaS90S1300000_22.l2).getAnchorId();
            if (anchorId3 == null) {
                anchorId3 = "";
            }
            User owner = ((Room) aLambdaS90S1300000_22.l2).getOwner();
            if (owner != null && (nickName = owner.getNickName()) != null) {
                str = nickName;
            }
            iMiddlewareAnnouncementService.addAudienceAnnounceCalendar(context, jLIZIZ, anchorId3, str, ((LiveEndTitleWidget) aLambdaS90S1300000_22.l3).r, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", aLambdaS90S1300000_22.s0), TuplesKt.to("enter_method", "live_end"), TuplesKt.to("appointment_id", String.valueOf(((C947320aeN) aLambdaS90S1300000_22.l1).LIZ()))), ((C947320aeN) aLambdaS90S1300000_22.l1).LIZJ());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f111bf8);
            ((IMiddlewareAnnouncementService) ServiceManager.LJIIJ(IMiddlewareAnnouncementService.class)).removeAudienceAnnounceCalendar(((LiveEndTitleWidget) aLambdaS90S1300000_22.l3).context, String.valueOf(((C947320aeN) aLambdaS90S1300000_22.l1).LIZ()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1300000_22(LiveEndTitleWidget liveEndTitleWidget, Room room, C947320aeN c947320aeN, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = liveEndTitleWidget;
        this.l2 = room;
        this.l1 = c947320aeN;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1300000_22(RxAttributedElementImpl rxAttributedElementImpl, Object obj, String str, Object obj2, int i) {
        super(0);
        this.$t = i;
        this.l3 = rxAttributedElementImpl;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}

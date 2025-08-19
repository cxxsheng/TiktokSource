package kotlin.jvm.internal;

import X.C945940ac9;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS61S0200100_22 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S0200100_22 aLambdaS61S0200100_22) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS61S0200100_22((C945940ac9) aLambdaS61S0200100_22.l1, (NewProfileUser) aLambdaS61S0200100_22.l0, aLambdaS61S0200100_22.j2, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S0200100_22 aLambdaS61S0200100_22) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Boolean boolValueOf;
        long jLongValue;
        String idStr;
        String str;
        if (((C945940ac9) aLambdaS61S0200100_22.l1).getCurSubscribeStatus()) {
            ((C945940ac9) aLambdaS61S0200100_22.l1).setCurSubscribeStatus(false);
            ((C945940ac9) aLambdaS61S0200100_22.l1).getAnnounceActionView().setText("预约");
            ((C945940ac9) aLambdaS61S0200100_22.l1).getAnnounceActionView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((C945940ac9) aLambdaS61S0200100_22.l1).getResources(), R.color.__res_0x7f0620b5));
            ((C945940ac9) aLambdaS61S0200100_22.l1).LJII((NewProfileUser) aLambdaS61S0200100_22.l0, false);
            IMiddlewareAnnouncementService iMiddlewareAnnouncementService = (IMiddlewareAnnouncementService) ServiceManager.getService(IMiddlewareAnnouncementService.class);
            if (iMiddlewareAnnouncementService != null) {
                iMiddlewareAnnouncementService.removeAudienceAnnounceCalendar(((C945940ac9) aLambdaS61S0200100_22.l1).getContext(), String.valueOf(aLambdaS61S0200100_22.j2));
            }
        } else {
            C945940ac9 c945940ac9 = (C945940ac9) aLambdaS61S0200100_22.l1;
            NewProfileUser newProfileUser = (NewProfileUser) aLambdaS61S0200100_22.l0;
            Map<String, String> mapLIZLLL = c945940ac9.LIZLLL(newProfileUser);
            String displayName = newProfileUser.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            mapLIZLLL.put("event_author_name", displayName);
            String idStr2 = newProfileUser.baseProfileInfo.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
            mapLIZLLL.put("event_author_id", idStr2);
            String idStr3 = newProfileUser.baseProfileInfo.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr3, "<get-idStr>(...)");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", Long.parseLong(idStr3))));
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pr.ui.com3.v.ProfileAnnounceView", "getOtherFields", "java/lang/Throwable", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
            }
            mapLIZLLL.put("__need_pass_other_fields__", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_click_success", mapLIZLLL, new Object[0]);
            ((C945940ac9) aLambdaS61S0200100_22.l1).LJII((NewProfileUser) aLambdaS61S0200100_22.l0, true);
            IMiddlewareAnnouncementService iMiddlewareAnnouncementService2 = (IMiddlewareAnnouncementService) ServiceManager.getService(IMiddlewareAnnouncementService.class);
            if (iMiddlewareAnnouncementService2 != null) {
                Context context = ((C945940ac9) aLambdaS61S0200100_22.l1).getContext();
                Long nextScheduledTime = ((NewProfileUser) aLambdaS61S0200100_22.l0).anchorLiveConfig.getNextScheduledTime();
                if (nextScheduledTime != null) {
                    jLongValue = nextScheduledTime.longValue();
                } else {
                    jLongValue = 0;
                }
                BaseProfileInfo baseProfileInfo = ((NewProfileUser) aLambdaS61S0200100_22.l0).baseProfileInfo;
                String str2 = "";
                if (baseProfileInfo == null || (idStr = baseProfileInfo.getIdStr()) == null) {
                    idStr = "";
                }
                BaseProfileInfo baseProfileInfo2 = ((NewProfileUser) aLambdaS61S0200100_22.l0).baseProfileInfo;
                if (baseProfileInfo2 != null && (str = baseProfileInfo2.nickName) != null) {
                    str2 = str;
                }
                boolValueOf = Boolean.valueOf(iMiddlewareAnnouncementService2.addAudienceAnnounceCalendar(context, jLongValue, idStr, str2, 17, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", ((C945940ac9) aLambdaS61S0200100_22.l1).getEnterFromMerge()), TuplesKt.to("enter_method", "appoint_anchor_point_profile"), TuplesKt.to("appointment_id", String.valueOf(aLambdaS61S0200100_22.j2))), ((NewProfileUser) aLambdaS61S0200100_22.l0).anchorLiveConfig.getScheduledWeekDays()));
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ToastUtil.centerToast("预约成功，开播时将通知你");
            }
            ((C945940ac9) aLambdaS61S0200100_22.l1).setCurSubscribeStatus(true);
            ((C945940ac9) aLambdaS61S0200100_22.l1).getAnnounceActionView().setText("已预约");
            ((C945940ac9) aLambdaS61S0200100_22.l1).getAnnounceActionView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((C945940ac9) aLambdaS61S0200100_22.l1).getResources(), R.color.__res_0x7f061ecc));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS61S0200100_22(C945940ac9 c945940ac9, NewProfileUser newProfileUser, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = c945940ac9;
        this.l0 = newProfileUser;
        this.j2 = j;
    }
}

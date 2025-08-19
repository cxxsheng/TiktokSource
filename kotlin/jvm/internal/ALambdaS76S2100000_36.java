package kotlin.jvm.internal;

import X.C1812290x9U;
import X.C1812300x9V;
import android.os.SystemClock;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.FlowerTaskHandler;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class ALambdaS76S2100000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S2100000_36 aLambdaS76S2100000_36) {
        ((ChatSettingManager) aLambdaS76S2100000_36.l2).LJIIIIZZ(aLambdaS76S2100000_36.s1, aLambdaS76S2100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S2100000_36 aLambdaS76S2100000_36) throws UnsupportedEncodingException {
        String strLIZ;
        C1812300x9V c1812300x9VLIZLLL;
        XrAvCallActivity context = ((AvCallViewDelegate) aLambdaS76S2100000_36.l2).a;
        String enterFrom = aLambdaS76S2100000_36.s0;
        String taskName = aLambdaS76S2100000_36.s1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (SystemClock.elapsedRealtime() - FlowerTaskHandler.LIZ >= 1000) {
            FlowerTaskHandler.LIZ = SystemClock.elapsedRealtime();
            C1812290x9U c1812290x9ULJ = XrCallingTaskSettings.LJ();
            if (c1812290x9ULJ != null && (c1812300x9VLIZLLL = c1812290x9ULJ.LIZLLL()) != null) {
                strLIZ = c1812300x9VLIZLLL.LIZ();
            } else {
                strLIZ = null;
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCallWindowUrl，ret=");
            sb.append(strLIZ);
            xrRtcLogger.LJI("XrCallingTaskSettings", StringBuilderCache.release(sb));
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = "sslocal://flower/lynxview_popup?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_ug_popups%2Fpages%2FtaskCompletePopup%2Ftemplate.js&channel=aweme_ug_popups&bundle=pages%2FtaskCompletePopup%2Ftemplate.js&dynamic=1&hide_nav_bar=true&prefix=1325%2Fgecko%2Fresource&use_bdx=1&use_gecko_first=1&title=%E4%BB%BB%E5%8A%A1%E5%B7%B2%E5%AE%8C%E6%88%90&mainBtnText=%E8%BF%94%E5%9B%9E%E6%B4%BB%E5%8A%A8&buriedInfo=%7B%22activity_name%22%3A%22u_actname%22%2C%22task_group%22%3A%22u_tgp%22%2C%22task_name%22%3A%22u_tnm%22%2C%22task_id%22%3A%22u_tid%22%2C%22previous_page%22%3A%22u_from%22%2C%22page_type%22%3A%22u_pt%22%7D&subTitle=%E5%92%8C%E6%9C%8B%E5%8F%8B%E5%88%86%E4%BA%AB%E5%BF%AB%E4%B9%90&mainBtnMethod=campaign.open&subBtnText=%E7%BB%A7%E7%BB%AD%E9%80%9A%E8%AF%9D&mainBtnParams=%7B%22schema%22%3A%22aweme%3A%2F%2Fav_call_end%3Fenter_from%3Dsummer%22%7D&textColor=%23FFD179";
            }
            String strEncode = "{\"enter_from\":\"" + enterFrom + "\",\"task_name\":\"" + taskName + "\"}";
            try {
                strEncode = URLEncoder.encode(strEncode, "UTF-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.flo22", "hbacwi", "java/lang/Exception", ProfileManager.VERSION);
            }
            SmartRouter.buildRoute(context, strLIZ + "&buriedInfo=" + strEncode).open();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S2100000_36(ChatSettingManager chatSettingManager, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = chatSettingManager;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S2100000_36(AvCallViewDelegate avCallViewDelegate, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = avCallViewDelegate;
        this.s0 = str;
        this.s1 = str2;
    }
}

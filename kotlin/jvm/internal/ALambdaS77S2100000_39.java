package kotlin.jvm.internal;

import X.C19713711xs;
import X.C826900WPd;
import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitorConstants$EventScene;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.view.AntiAddictionDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS77S2100000_39 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS77S2100000_39 aLambdaS77S2100000_39) throws JSONException {
        PageShowLog pageShowLog = PageShowLog.LIZLLL;
        PageInfo pageInfo = (PageInfo) aLambdaS77S2100000_39.l2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("preBtm", aLambdaS77S2100000_39.s1);
        jSONObject.put("ppreBtm", aLambdaS77S2100000_39.s0);
        return PageShowLog.LJ(pageShowLog, pageInfo, jSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS77S2100000_39 aLambdaS77S2100000_39) {
        C19713711xs c19713711xsLIZLLL = StrategyMonitor.LIZLLL(aLambdaS77S2100000_39.s0, ((StrategyMonitorConstants$EventScene) aLambdaS77S2100000_39.l2).getScene(), aLambdaS77S2100000_39.s1);
        if (c19713711xsLIZLLL != null) {
            c19713711xsLIZLLL.LJ = SystemClock.uptimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S2100000_39 aLambdaS77S2100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS77S2100000_39.s1);
        sb.append(',');
        sb.append(aLambdaS77S2100000_39.s0);
        sb.append(" register\n");
        sb.append("reason: ");
        sb.append((ResumeFilterReason) aLambdaS77S2100000_39.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S2100000_39 aLambdaS77S2100000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS77S2100000_39.s1);
        sb.append(',');
        sb.append(aLambdaS77S2100000_39.s0);
        sb.append(" register\n");
        sb.append("reason: ");
        sb.append((ResumeFilterReason) aLambdaS77S2100000_39.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS77S2100000_39 aLambdaS77S2100000_39) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        CloudGamePayHelper cloudGamePayHelper = (CloudGamePayHelper) aLambdaS77S2100000_39.l2;
        String str = aLambdaS77S2100000_39.s0;
        Context context = cloudGamePayHelper.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            AntiAddictionDialog antiAddictionDialog = new AntiAddictionDialog(C826900WPd.LJIIJ(R.string.__res_0x7f1134c0));
            antiAddictionDialog.setContent(str);
            antiAddictionDialog.setTitle("防沉迷提醒");
            antiAddictionDialog.show(supportFragmentManager, "");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(cloudGamePayHelper.LIZ, str, 0));
        }
        ((CloudGamePayHelper) aLambdaS77S2100000_39.l2).LJFF(aLambdaS77S2100000_39.s1, CloudGamePayHelper.PayErrorCode.ERROR_LIMIT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS77S2100000_39 aLambdaS77S2100000_39) {
        Map<String, C19713711xs> mapLIZIZ;
        C19713711xs c19713711xsLIZLLL = StrategyMonitor.LIZLLL(aLambdaS77S2100000_39.s0, ((StrategyMonitorConstants$EventScene) aLambdaS77S2100000_39.l2).getScene(), aLambdaS77S2100000_39.s1);
        if (c19713711xsLIZLLL != null) {
            String str = aLambdaS77S2100000_39.s0;
            StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene = (StrategyMonitorConstants$EventScene) aLambdaS77S2100000_39.l2;
            String str2 = aLambdaS77S2100000_39.s1;
            c19713711xsLIZLLL.LJFF = SystemClock.uptimeMillis();
            IHostLogService logService = HostProxy.getHostService().getLogService();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> map = c19713711xsLIZLLL.LJI;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            linkedHashMap.put("start", String.valueOf(c19713711xsLIZLLL.LIZ));
            linkedHashMap.put("end_v1", String.valueOf(c19713711xsLIZLLL.LJ));
            linkedHashMap.put("end_v3", String.valueOf(c19713711xsLIZLLL.LJFF));
            linkedHashMap.put("network_start", String.valueOf(c19713711xsLIZLLL.LIZIZ));
            linkedHashMap.put("network_end", String.valueOf(c19713711xsLIZLLL.LIZJ));
            linkedHashMap.put("data_prepared", String.valueOf(c19713711xsLIZLLL.LIZLLL));
            logService.logV3("dygame_tech_strategylist_wholepage_duration", linkedHashMap);
            String scene = strategyMonitorConstants$EventScene.getScene();
            if (StrategyMonitor.LIZLLL(str, scene, str2) != null && (mapLIZIZ = StrategyMonitor.LIZ.LIZIZ(str)) != null) {
                mapLIZIZ.remove(StrategyMonitor.LIZJ(scene, str2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S2100000_39(String str, StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = strategyMonitorConstants$EventScene;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S2100000_39(String str, String str2, ResumeFilterReason resumeFilterReason, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = resumeFilterReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S2100000_39(CloudGamePayHelper cloudGamePayHelper, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudGamePayHelper;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S2100000_39(PageInfo pageInfo, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageInfo;
        this.s1 = str;
        this.s0 = str2;
    }
}

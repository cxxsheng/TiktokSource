package kotlin.jvm.internal;

import X.C482950Iq2;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusAbTestServiceImpl;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.base.file.localcache.AppLeastUsedRecordDao;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS33S1100100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S1100100_11 aLambdaS33S1100100_11) {
        AppLeastUsedRecordDao.INSTANCE.updateAppLastUsedRecord((Context) aLambdaS33S1100100_11.l1, aLambdaS33S1100100_11.s0, aLambdaS33S1100100_11.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S1100100_11 aLambdaS33S1100100_11) {
        ((UnisusAbTestServiceImpl) aLambdaS33S1100100_11.l1).getMainProvider().exposeVid(aLambdaS33S1100100_11.s0, aLambdaS33S1100100_11.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S1100100_11 aLambdaS33S1100100_11) {
        String hostTopActivityName = HostProcessBridge.getHostTopActivityName();
        if (hostTopActivityName == null) {
            hostTopActivityName = ExitReason.OTHERS.getValue();
        }
        ((PageTimeline) aLambdaS33S1100100_11.l1).firstExit(hostTopActivityName, aLambdaS33S1100100_11.j2, aLambdaS33S1100100_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S1100100_11 aLambdaS33S1100100_11) throws JSONException {
        SchemaInfo schemeInfo;
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS33S1100100_11.l1;
        JSONObject jSONObjectPut = new JSONObject().put(aLambdaS33S1100100_11.s0, aLambdaS33S1100100_11.j2);
        JSONObject jSONObject = new JSONObject();
        MetaInfo metaInfo = null;
        if (bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        } else {
            schemeInfo = null;
        }
        BdpAppMonitor.duration(schemeInfo, metaInfo, "mp_live_cost_time", jSONObjectPut, C482950Iq2.LIZIZ(bdpAppContext, schemeInfo, metaInfo, jSONObject));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S1100100_11 aLambdaS33S1100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_first_exit");
        jSONObject.put("timestamp", aLambdaS33S1100100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("exit_reason", aLambdaS33S1100100_11.s0);
        ((RouteIdData) aLambdaS33S1100100_11.l1).data.put(jSONObject);
        if (BlockALog.getExistUnblock()) {
            BlockALog.unblock();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S1100100_11 aLambdaS33S1100100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_page_result");
        jSONObject.put("timestamp", aLambdaS33S1100100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        String str = aLambdaS33S1100100_11.s0;
        if (str != null) {
            jSONObject2.put("error_msg", str);
        }
        ((RouteIdData) aLambdaS33S1100100_11.l1).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1100100_11(UnisusAbTestServiceImpl unisusAbTestServiceImpl, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = unisusAbTestServiceImpl;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1100100_11(BdpAppContext bdpAppContext, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1100100_11(PageTimeline pageTimeline, long j, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageTimeline;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1100100_11(Context context, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1100100_11(long j, String str, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = routeIdData;
    }
}

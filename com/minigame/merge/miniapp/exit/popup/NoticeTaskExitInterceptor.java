package com.minigame.merge.miniapp.exit.popup;

import X.C0JBX;
import X.C472780IZd;
import X.InterfaceC492010JBc;
import android.app.Activity;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.experiment.MiniGameHLGConfig;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class NoticeTaskExitInterceptor implements InterfaceC492010JBc {
    public final BdpAppContext LIZ;

    public final String LIZIZ() {
        JSONObject bdpLog;
        JSONObject bdpLog2;
        String strOptString;
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog2 = schemeInfo.getBdpLog()) != null && (strOptString = bdpLog2.optString("card_conversation_id", null)) != null) {
            return strOptString;
        }
        SchemaInfo schemeInfo2 = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (bdpLog = schemeInfo2.getBdpLog()) == null) {
            return null;
        }
        return bdpLog.optString("conversation_id", null);
    }

    public final String LIZJ() {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(LIZLLL());
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        JSONObject bdpLog;
        JSONObject bdpLog2;
        String strOptString;
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog2 = schemeInfo.getBdpLog()) != null && (strOptString = bdpLog2.optString("card_activity_task_id", null)) != null) {
            return strOptString;
        }
        SchemaInfo schemeInfo2 = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (bdpLog = schemeInfo2.getBdpLog()) == null) {
            return null;
        }
        return bdpLog.optString("activity_task_id", null);
    }

    public final String LJ() {
        JSONObject bdpLog;
        JSONObject bdpLog2;
        String strOptString;
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog2 = schemeInfo.getBdpLog()) != null && (strOptString = bdpLog2.optString("card_activity_task_type", null)) != null) {
            return strOptString;
        }
        SchemaInfo schemeInfo2 = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (bdpLog = schemeInfo2.getBdpLog()) == null) {
            return null;
        }
        return bdpLog.optString("activity_task_type", null);
    }

    public final boolean LJFF() throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.map(new ALambdaS948S0100000_11(this, 359)).map(new Function2<Flow, Boolean, Unit>() { // from class: com.minigame.merge.miniapp.exit.popup.NoticeTaskExitInterceptor$requestExitTaskNoticeSync$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Boolean bool) {
                Flow map = flow;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(map, "$this$map");
                booleanRef.element = zBooleanValue;
                countDownLatch.countDown();
                return Unit.INSTANCE;
            }
        }).start();
        try {
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.exi1.po.not31", "reexitanotsy", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return booleanRef.element;
    }

    public NoticeTaskExitInterceptor(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    @Override // X.InterfaceC492010JBc
    public final boolean LIZ(C0JBX dispatcher) throws InterruptedException {
        boolean z;
        String strLIZLLL;
        String strLJ;
        boolean zLJFF;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (((JSONObject) MiniGameHLGConfig.LIZ.getValue()).optBoolean("enable_task_exit_pop", true)) {
            String strLIZIZ = LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && !Intrinsics.areEqual(strLIZIZ, "0") && (strLIZLLL = LIZLLL()) != null && strLIZLLL.length() != 0 && !Intrinsics.areEqual(strLIZLLL, "0") && (strLJ = LJ()) != null && strLJ.length() != 0 && !Intrinsics.areEqual(strLJ, "0")) {
                JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_HLG_CONFIG.toString());
                if (jSONObjectLIZLLL != null && !jSONObjectLIZLLL.optBoolean("disable_task_notice_use_cache", false)) {
                    SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(this.LIZ.getApplicationContext(), "mg_hlg_task_complete");
                    Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance()\n          …, \"mg_hlg_task_complete\")");
                    if (sharedPreferences.getInt(LIZJ(), 0) == 0) {
                        zLJFF = LJFF();
                    }
                } else {
                    zLJFF = LJFF();
                }
                if (zLJFF) {
                    Activity currentActivity = this.LIZ.getCurrentActivity();
                    if (currentActivity == null) {
                        return false;
                    }
                    BdpPool.runOnMain(new ALambdaS285S0300000_11(this, dispatcher, currentActivity, 31));
                    return true;
                }
            }
        }
        return dispatcher.process();
    }
}

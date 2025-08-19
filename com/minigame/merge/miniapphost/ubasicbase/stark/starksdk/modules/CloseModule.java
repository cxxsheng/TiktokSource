package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C472370IXo;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloseModule;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class CloseModule implements IBridgeModule {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final BdpAppContext getBdpAppContext() {
        return this.LIZ;
    }

    public final boolean getGameInitFlag() {
        return this.LIZJ;
    }

    public final void setGameInitFlag(boolean z) {
        this.LIZJ = z;
    }

    public CloseModule(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.LIZ = bdpAppContext;
        this.LIZIZ = "CloseModule";
        this.LJII = 3600000;
        Object objLIZ = C472370IXo.LIZ("daily_close_ad_count", 3);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "get(\n            UCDefau….DAILY_CLOSE_AD_COUNT, 3)");
        this.LJFF = ((Number) objLIZ).intValue();
        Object objLIZ2 = C472370IXo.LIZ("close_delay", 5000L);
        Intrinsics.checkNotNullExpressionValue(objLIZ2, "get(\n            UCDefau…onfig.CLOSE_DELAY, 5000L)");
        this.LJ = ((Number) objLIZ2).longValue();
        Object objLIZ3 = C472370IXo.LIZ("allow_close_ad", Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(objLIZ3, "get(\n            UCDefau…fig.ALLOW_CLOSE_AD, true)");
        this.LJI = ((Boolean) objLIZ3).booleanValue();
        Object objLIZ4 = C472370IXo.LIZ("close_refresh_hours", 18);
        Intrinsics.checkNotNullExpressionValue(objLIZ4, "get(\n            UCDefau….CLOSE_REFRESH_HOURS, 18)");
        this.LJIIIIZZ = ((Number) objLIZ4).intValue();
    }

    public final void onCapsuleCloseEvent(boolean z) {
        BdpLogger.i(this.LIZIZ, "onCapsuleCloseEvent being called");
        if (z) {
            Activity currentActivity = this.LIZ.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.finishAndRemoveTask();
                return;
            }
            return;
        }
        Application applicationContext = this.LIZ.getApplicationContext();
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.cancelable(true);
        builder.showCancel(true);
        builder.setCancelText(applicationContext.getString(R.string.__res_0x7f115cf9));
        builder.setConfirmText(applicationContext.getString(R.string.__res_0x7f115cfa));
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\n');
        sb.append(applicationContext.getString(R.string.__res_0x7f115cfb));
        builder.setContent(StringBuilderCache.release(sb));
        builder.setTitle("");
        BdpModalConfig bdpModalConfigBuild = builder.build();
        if (this.LIZ.getCurrentActivity() == null) {
            return;
        }
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        Activity currentActivity2 = this.LIZ.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity2);
        bdpHostBaseUIService.showModal(currentActivity2, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0Ipf
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onCancelClick() {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onConfirmClick() {
                CloseModule closeModule = this.LIZ;
                closeModule.closeNowOrLate(closeModule.getBdpAppContext(), null);
            }
        });
    }

    public final void finishGame(BdpAppContext bdpAppContext, View view) {
        Activity currentActivity;
        if (!((ReenterGuideHelper) bdpAppContext.getService(ReenterGuideHelper.class)).onBackPressed(2) && (currentActivity = bdpAppContext.getCurrentActivity()) != null) {
            currentActivity.finishAndRemoveTask();
        }
    }

    @UNBridgeMethod
    public final void exitApp(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("exitDirectly") Boolean bool) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ == null) {
            context.callBackFailed(-1, "app context is null");
        } else {
            onCapsuleCloseEvent(Intrinsics.areEqual(bool, Boolean.TRUE));
            context.callBackResult(MapsKt__MapsKt.emptyMap());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        if (r3.getInt("TodayAdCount", 0) < r8.LJFF) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void closeNowOrLate(final com.bytedance.bdp.appbase.context.BdpAppContext r9, final android.view.View r10) {
        /*
            r8 = this;
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L84
            boolean r0 = r8.LJI
            if (r0 == 0) goto L84
            java.lang.String r1 = "isDebugBuild"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = X.C472370IXo.LIZ(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 0
            java.lang.String r5 = "TodayAdCount"
            r4 = 1
            if (r0 != 0) goto L4d
            boolean r0 = X.C472370IXo.LIZIZ()
            if (r0 != 0) goto L4d
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = r8.LJII
            long r0 = (long) r0
            long r2 = r2 / r0
            int r7 = (int) r2
            android.content.SharedPreferences r3 = X.C473210IaK.LIZ
            java.lang.String r2 = "GamingTime"
            int r0 = r3.getInt(r2, r6)
            int r1 = r7 - r0
            int r0 = r8.LJIIIIZZ
            if (r1 < r0) goto L45
            android.content.SharedPreferences$Editor r1 = X.C473210IaK.LIZIZ
            android.content.SharedPreferences$Editor r0 = r1.putInt(r5, r6)
            r0.apply()
            r1.putInt(r2, r7)
        L45:
            int r1 = r3.getInt(r5, r6)
            int r0 = r8.LJFF
            if (r1 >= r0) goto L84
        L4d:
            boolean r0 = r8.LIZLLL
            if (r0 != 0) goto L83
            android.content.SharedPreferences r0 = X.C473210IaK.LIZ
            int r0 = r0.getInt(r5, r6)
            int r1 = r0 + 1
            android.content.SharedPreferences$Editor r0 = X.C473210IaK.LIZIZ
            android.content.SharedPreferences$Editor r0 = r0.putInt(r5, r1)
            r0.apply()
            r8.LIZLLL = r4
            long r0 = r8.LJ
            com.bytedance.unbridge.UNBridge.setCallbackTimeout(r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            long r0 = r8.LJ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "close_delay"
            r2.put(r0, r1)
            X.0Ipe r1 = new X.0Ipe
            r1.<init>()
            java.lang.String r0 = "TitleBarCapsuleClose"
            com.bytedance.unbridge.UNBridge.call(r0, r2, r1)
        L83:
            return
        L84:
            r8.finishGame(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloseModule.closeNowOrLate(com.bytedance.bdp.appbase.context.BdpAppContext, android.view.View):void");
    }
}

package com.tt.miniapp.guide.requester;

import X.C2227351Bzm;
import X.C2227361Bzn;
import X.C2227441Bzv;
import X.C2227841C1j;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester;
import com.tt.miniapp.guide.entity.GuideConditionStore;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RevisitGuideRequester extends AbsRevisitGuideRequester {
    public static final Companion Companion = new Companion();
    public final GuideConditionStore conditionStore;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester
    public long getShowAdTimesParam() {
        return this.conditionStore.getShowedAdTimes().get();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester
    public long getTimestampParam() {
        return this.conditionStore.getLaunchTimestamp().get() / 1000;
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester
    public long getUseDurationParam() {
        return this.conditionStore.getUseDuration().get();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester
    public String getPagePathParam() {
        String currentPagePath = ((MiniAppViewService) ((AbsRevisitGuideRequester) this).appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath == null) {
            return "";
        }
        return currentPagePath;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0074  */
    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsRevisitGuideRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getInfoBizExtraParam() throws org.json.JSONException {
        /*
            r4 = this;
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getLaunchFrom()
            java.lang.String r0 = "launch_from"
            r3.put(r0, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getScene()
            java.lang.String r0 = "scene"
            r3.put(r0, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getEntranceForm()
            java.lang.String r0 = "entrance_from"
            r3.put(r0, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.appContext
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getLocation()
            java.lang.String r0 = "location"
            r3.put(r0, r1)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.appContext
            java.lang.Class<com.tt.miniapp.page.MiniAppViewService> r0 = com.tt.miniapp.page.MiniAppViewService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.page.MiniAppViewService r0 = (com.tt.miniapp.page.MiniAppViewService) r0
            com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r0.getViewWindowRoot()
            com.tt.miniapp.base.ui.viewwindow.ViewWindow r0 = r0.getTopNormalViewWindow()
            com.tt.miniapp.page.AppbrandViewWindowBase r0 = (com.tt.miniapp.page.AppbrandViewWindowBase) r0
            if (r0 == 0) goto L74
            com.tt.miniapp.page.AppbrandSinglePage r0 = r0.getCurrentPage()
            r2 = 1
            if (r0 == 0) goto L74
            int r1 = r0.getState()
            r0 = -4
            if (r1 != r0) goto L74
        L65:
            java.lang.String r0 = "x_screen_launch"
            r3.put(r0, r2)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            java.lang.String r0 = "jsonObject.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L74:
            r2 = -1
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.guide.requester.RevisitGuideRequester.getInfoBizExtraParam():java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevisitGuideRequester(BdpAppContext appContext, GuideConditionStore conditionStore) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conditionStore, "conditionStore");
        this.conditionStore = conditionStore;
    }

    public final Chain<NetResult<C2227841C1j>> uploadUseInfo(int i, C2227361Bzn c2227361Bzn) {
        C2227351Bzm c2227351Bzm = new C2227351Bzm(i);
        c2227351Bzm.LIZIZ = c2227361Bzn;
        return requestUploadUsingInfo(new C2227441Bzv(c2227351Bzm));
    }
}

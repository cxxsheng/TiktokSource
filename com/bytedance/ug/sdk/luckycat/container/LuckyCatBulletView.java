package com.bytedance.ug.sdk.luckycat.container;

import X.C1155860g4j;
import X.C1155910g4o;
import X.C1156400g5b;
import X.C1157470g7K;
import X.C818870Vxa;
import X.C823050WAi;
import X.InterfaceC1155450g44;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyCatBulletView implements InterfaceC1155450g44 {
    public final BulletContainerView a;

    @Override // X.InterfaceC1155450g44
    public final void LIZ(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1155450g44
    public final C1156400g5b LIZIZ(String str) {
        return null;
    }

    @Override // X.InterfaceC1155450g44
    public final void initView() {
    }

    @Override // X.InterfaceC1155450g44
    public final boolean isShowing() {
        return false;
    }

    @Override // X.InterfaceC1155450g44
    public final void registerXBridges(List<Class<? extends XBridgeMethod>> list) {
    }

    @Override // X.InterfaceC1155450g44
    public final void setGlobalProps(Map<String, ? extends Object> map) {
    }

    @Override // X.InterfaceC1155450g44
    public final void updateScreenMetrics(int i, int i2) {
    }

    @Override // X.InterfaceC1155450g44
    public final View getRealView() {
        return this.a;
    }

    @Override // X.InterfaceC1155450g44
    public final void onClose() {
        BulletContainerView bulletContainerView = this.a;
        if (bulletContainerView != null) {
            bulletContainerView.onClose();
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void onHide() {
        BulletContainerView bulletContainerView = this.a;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterBackground();
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void onOpen() {
        BulletContainerView bulletContainerView = this.a;
        if (bulletContainerView != null) {
            bulletContainerView.onOpen();
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void onShow() {
        BulletContainerView bulletContainerView = this.a;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterForeground();
        }
    }

    @Override // X.InterfaceC1155450g44
    public final void destroy() {
        BulletContainerView bulletContainerView;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "enable_release_bullet_view");
        if ((!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) && (bulletContainerView = this.a) != null) {
            bulletContainerView.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[PHI: r0
      0x0028: PHI (r0v16 java.lang.String) = (r0v15 java.lang.String), (r0v17 java.lang.String) binds: [B:18:0x0052, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1155450g44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r5 = this;
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.a
            boolean r0 = r0.isLoadSuccess()
            if (r0 == 0) goto L6a
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.a
            android.net.Uri r4 = r0.getCurrentUri()
            r3 = 1
            java.lang.String r2 = ""
            if (r4 == 0) goto L29
            java.lang.String r0 = "surl"
            java.lang.String r1 = r4.getQueryParameter(r0)
            if (r1 != 0) goto L1c
            r1 = r2
        L1c:
            int r0 = r1.length()
            if (r0 != 0) goto L45
            java.lang.String r0 = r4.getPath()
            if (r0 == 0) goto L29
        L28:
            r2 = r0
        L29:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reloadUriIfNeed path="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LuckyCatBulletImpl"
            X.C1160410gC4.LIZ(r0, r1)
            int r0 = r2.length()
            if (r0 != 0) goto L55
            return
        L45:
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r0 = "Uri.parse(surl)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r0 = r1.getPath()
            if (r0 == 0) goto L29
            goto L28
        L55:
            java.lang.Class<X.0g8U> r0 = X.InterfaceC1158190g8U.class
            com.bytedance.ug.sdk.service.IUgService r1 = com.bytedance.ug.sdk.service.UgServiceMgr.get(r0)
            X.0g8U r1 = (X.InterfaceC1158190g8U) r1
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.a
            boolean r0 = r0.hasKitView()
            if (r0 != 0) goto L6b
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.a
            r0.reLoadUri()
        L6a:
            return
        L6b:
            if (r1 == 0) goto L6a
            boolean r0 = r1.LJJIIJ(r2)
            if (r0 != r3) goto L6a
            X.0g8S r0 = new X.0g8S
            r0.<init>()
            r1.LJJIIZ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.container.LuckyCatBulletView.LIZJ():void");
    }

    public LuckyCatBulletView(BulletContainerView bulletContainerView) {
        this.a = bulletContainerView;
    }

    @Override // X.InterfaceC1155450g44
    public final void loadUrl(String str) {
        Uri finalUri;
        IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get("BDUG_BID", IViewService.class);
        if (iViewService != null) {
            this.a.setLoadingView(iViewService);
            this.a.setErrorView(iViewService, AFLambdaS323S0000000_25.get$arr$(129), new ALambdaS856S0100000_25(this, 83));
        }
        if (this.a.hasKitView()) {
            this.a.removeKitView();
        }
        LuckyCatConfigManager.getInstance().secReport();
        try {
            str = C1155860g4j.LIZIZ(str);
            finalUri = Uri.parse(C1155910g4o.LIZ(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyCatBulletView", "lour", "java/lang/Throwable", ProfileManager.VERSION);
            finalUri = Uri.parse(str);
        }
        Intrinsics.checkExpressionValueIsNotNull(finalUri, "finalUri");
        C823050WAi.LIZ(finalUri);
        this.a.loadUri(finalUri, null, new IBulletLifeCycle.Base() { // from class: X.0g8T
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }
        });
    }

    @Override // X.InterfaceC1155450g44
    public final void sendEvent(String str, JSONObject jSONObject) {
        IKitViewService kitView;
        Object objJsonObjectToJavaOnlyMap;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try send event : ");
            sb.append(str);
            sb.append("  params : ");
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsKt.isBlank(str)) {
            ArrayList arrayList = new ArrayList();
            if (jSONObject != null && (objJsonObjectToJavaOnlyMap = C1157470g7K.b.jsonObjectToJavaOnlyMap(jSONObject)) != null) {
                arrayList.add(objJsonObjectToJavaOnlyMap);
            }
            BulletContainerView bulletContainerView = this.a;
            if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
                kitView.sendEvent(str, arrayList, false);
            }
        }
    }
}

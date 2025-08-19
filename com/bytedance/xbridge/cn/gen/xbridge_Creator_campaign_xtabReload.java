package com.bytedance.xbridge.cn.gen;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_xtabReload {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fsc
            public final String a = "campaign.xtabReload";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Object objCreateFailure;
                BulletContainerView bulletContainerView;
                Object objCreateFailure2;
                BulletContainerView bulletContainerView2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C20710515uG.LIZ(this.a);
                String strLIZ = C602102Gi.LIZ(XCollectionsKt.optString(params, "schema", ""));
                boolean z = true;
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZ)) {
                    try {
                        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                        if (contextProviderFactory != null && (bulletContainerView = (BulletContainerView) contextProviderFactory.provideInstance(BulletContainerView.class)) != null) {
                            Uri uri = Uri.parse(strLIZ);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView, uri, null, null, 6, null);
                        } else {
                            z = false;
                        }
                        objCreateFailure = Boolean.valueOf(z);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.xta1", "rel2uri", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = bool;
                    }
                    if (((Boolean) objCreateFailure).booleanValue()) {
                        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                        return;
                    } else {
                        XCoreBridgeMethod.onFailure$default(this, callback, 0, null, null, 12, null);
                        return;
                    }
                }
                CampaignLogger.INSTANCE.w("XTabReloadMethod", "schema is empty");
                try {
                    ContextProviderFactory contextProviderFactory2 = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                    if (contextProviderFactory2 != null && (bulletContainerView2 = (BulletContainerView) contextProviderFactory2.provideInstance(BulletContainerView.class)) != null) {
                        bulletContainerView2.reLoadUri();
                    } else {
                        z = false;
                    }
                    objCreateFailure2 = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cam2.bri.xta1", "rel2uri", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = bool2;
                }
                if (((Boolean) objCreateFailure2).booleanValue()) {
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                } else {
                    XCoreBridgeMethod.onFailure$default(this, callback, -3, "schema is null", null, 8, null);
                }
            }
        };
    }
}

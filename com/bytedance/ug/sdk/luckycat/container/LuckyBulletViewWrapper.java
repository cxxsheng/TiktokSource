package com.bytedance.ug.sdk.luckycat.container;

import X.C1155860g4j;
import X.C1155910g4o;
import X.C1157470g7K;
import X.InterfaceC1158220g8X;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class LuckyBulletViewWrapper implements ILuckyLynxView {
    public final LuckyBulletView LIZ;

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final View getRealView() {
        return this.LIZ;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final String getContainerId() {
        BulletContext bulletContext = this.LIZ.getBulletContext();
        if (bulletContext != null) {
            return bulletContext.getSessionId();
        }
        return null;
    }

    public LuckyBulletViewWrapper(LuckyBulletView luckyBulletView) {
        this.LIZ = luckyBulletView;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final void loadUrl(String str) {
        loadUrl(str, null, new InterfaceC1158220g8X() { // from class: X.0g8Y
            @Override // X.InterfaceC1158220g8X
            public final void LIZLLL(Uri uri) {
            }

            @Override // X.InterfaceC1158220g8X
            public final void onLoadFail(Uri uri, Throwable th) {
            }
        });
    }

    public static Map LIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && key != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final void updateData(Map<String, ? extends Object> map) {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (luckyCatConfigManager.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update data");
            sb.append(map);
            StringBuilderCache.release(sb);
        }
        IKitViewService kitView = this.LIZ.getKitView();
        if (kitView != null) {
            kitView.updateData(LIZ(map));
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final void sendEvent(String str, JSONObject jSONObject) {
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
            IKitViewService kitView = this.LIZ.getKitView();
            if (kitView != null) {
                kitView.sendEvent(str, arrayList, false);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView
    public final void loadUrl(String str, Map<String, Object> map, final InterfaceC1158220g8X interfaceC1158220g8X) {
        Uri finalUri;
        IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get("BDUG_BID", IViewService.class);
        if (iViewService != null) {
            this.LIZ.setLoadingView(iViewService);
            this.LIZ.setErrorView(iViewService, AFLambdaS323S0000000_25.get$arr$(128), new ALambdaS856S0100000_25(this, 82));
        }
        if (this.LIZ.hasKitView()) {
            this.LIZ.removeKitView();
        }
        try {
            str = C1155860g4j.LIZIZ(str);
            finalUri = Uri.parse(C1155910g4o.LIZ(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.LuckyBulletViewWrapper", "lour", "java/lang/Throwable", ProfileManager.VERSION);
            finalUri = Uri.parse(str);
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        if (map != null) {
            LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
            Map mapLIZ = LIZ(map);
            companion.getClass();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(mapLIZ));
        }
        LuckyBulletView luckyBulletView = this.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(finalUri, "finalUri");
        luckyBulletView.loadUri(finalUri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0g8W
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable th2) {
                super.onLoadFail(uri, th2);
                InterfaceC1158220g8X interfaceC1158220g8X2 = interfaceC1158220g8X;
                if (interfaceC1158220g8X2 != null) {
                    interfaceC1158220g8X2.onLoadFail(uri, th2);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                super.onLoadUriSuccess(uri, iKitViewService);
                InterfaceC1158220g8X interfaceC1158220g8X2 = interfaceC1158220g8X;
                if (interfaceC1158220g8X2 != null) {
                    interfaceC1158220g8X2.LIZLLL(uri);
                }
            }
        });
    }
}

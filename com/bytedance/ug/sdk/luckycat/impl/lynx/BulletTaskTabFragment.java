package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C1150310fvm;
import X.C1154310g2E;
import X.C1154350g2I;
import X.C1155410g40;
import X.C1155470g46;
import X.C1155740g4X;
import X.C1156380g5Z;
import X.C1156450g5g;
import X.C1156630g5y;
import X.C1157710g7i;
import X.C1160410gC4;
import X.C1529350pn8;
import X.C633902So;
import X.C818870Vxa;
import X.InterfaceC1154240g27;
import X.InterfaceC1154300g2D;
import X.InterfaceC1154330g2G;
import X.InterfaceC1155450g44;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class BulletTaskTabFragment extends C1156630g5y implements InterfaceC1154240g27 {
    public final long x;
    public InterfaceC1154300g2D y;

    @Override // X.C1156630g5y
    public final void _$_clearFindViewByIdCache() {
    }

    @Override // X.C1156630g5y, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/lynx/BulletTaskTabFragment";
    }

    @Override // X.C1156630g5y, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BulletTaskTabFragment";
    }

    @Override // X.C1156630g5y, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    @Override // X.C1156630g5y, X.InterfaceC1152050fya
    public final InterfaceC1155450g44 getLuckyCatView() {
        return this.k;
    }

    @Override // X.C1156630g5y
    public final Map<String, Object> vV() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isTaskTab", 1);
        return linkedHashMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BulletTaskTabFragment() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        this(luckyCatConfigManager.getLynxTabTaskUrl());
    }

    @Override // X.C1156630g5y, X.InterfaceC1152050fya
    public final boolean enableAutoRetry() {
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_auto_retry");
        if (objLJIIJ instanceof Boolean) {
            return ((Boolean) objLJIIJ).booleanValue();
        }
        return true;
    }

    @Override // X.C1156630g5y, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        super.onDestroy();
        InterfaceC1154300g2D interfaceC1154300g2D = this.y;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZJ();
        }
        if (LuckyCatConfigManager.getInstance().enableTabPageRelease() && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageDestroy(this.e, null);
        }
    }

    @Override // X.InterfaceC1154250g28
    public final void mH() throws JSONException {
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        InterfaceC1154300g2D interfaceC1154300g2D = this.y;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZIZ = false;
        }
        this.o = false;
        if (this.k != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPageVisibleEvent:");
            sb.append(false);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("from", "lynx");
            jSONObject.putOpt("data", jSONObject2);
            jSONObject.put("msg", "success");
            InterfaceC1155450g44 interfaceC1155450g44 = this.k;
            if (interfaceC1155450g44 != null) {
                interfaceC1155450g44.sendEvent("luckycatOnInvisible", jSONObject);
            }
            InterfaceC1155450g44 interfaceC1155450g442 = this.k;
            if (interfaceC1155450g442 != null) {
                interfaceC1155450g442.onHide();
            }
        }
        C1157710g7i c1157710g7i = this.q;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIL();
        }
        InterfaceC1155450g44 interfaceC1155450g443 = this.k;
        if (interfaceC1155450g443 != null) {
            interfaceC1155450g443.onClose();
        }
        if (LuckyCatConfigManager.getInstance().enableTabPageRelease() && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageHide(this.e, null);
        }
    }

    @Override // X.InterfaceC1154250g28
    public final void iQ() throws JSONException {
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        PageInfo pageInfo;
        InterfaceC1155450g44 interfaceC1155450g44 = this.k;
        if (interfaceC1155450g44 != null) {
            interfaceC1155450g44.LIZJ();
        }
        InterfaceC1154300g2D interfaceC1154300g2D = this.y;
        if (interfaceC1154300g2D != null) {
            C1154310g2E c1154310g2E = (C1154310g2E) interfaceC1154300g2D;
            c1154310g2E.LIZIZ = true;
            if (c1154310g2E.LIZ) {
                c1154310g2E.LIZJ.getClass();
                C1154350g2I.LIZIZ(true);
            }
        }
        C1160410gC4.LIZJ("LuckyCatBulletFragment", "onPageVisible");
        this.o = true;
        if (this.k != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPageVisibleEvent:");
            sb.append(true);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("from", "lynx");
            if (LuckyCatConfigManager.getInstance().enablePassPageVisibleParams()) {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                Map<String, Object> passPageVisibleParams = luckyCatConfigManager.getPassPageVisibleParams();
                if (passPageVisibleParams != null) {
                    for (Map.Entry<String, Object> entry : passPageVisibleParams.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                String str = this.e;
                if (str == null) {
                    str = "";
                }
                jSONObject2.put("url", str);
            }
            jSONObject.putOpt("data", jSONObject2);
            jSONObject.put("msg", "success");
            InterfaceC1155450g44 interfaceC1155450g442 = this.k;
            if (interfaceC1155450g442 != null) {
                interfaceC1155450g442.sendEvent("luckycatOnVisible", jSONObject);
            }
            InterfaceC1155450g44 interfaceC1155450g443 = this.k;
            if (interfaceC1155450g443 != null) {
                interfaceC1155450g443.onShow();
            }
        }
        C1157710g7i c1157710g7i = this.q;
        if (c1157710g7i != null && (pageInfo = c1157710g7i.c) != null) {
            pageInfo.LJII = true;
        }
        InterfaceC1155450g44 interfaceC1155450g444 = this.k;
        if (interfaceC1155450g444 != null) {
            interfaceC1155450g444.onOpen();
        }
        if (LuckyCatConfigManager.getInstance().enableTabPageRelease() && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageShow(this.e, null);
        }
    }

    @Override // X.InterfaceC1154240g27
    public final void LJJZ(String str) {
        if (TextUtils.isEmpty(str)) {
            C1160410gC4.LIZJ("LuckyCatBulletFragment", "reload schema is null");
        } else {
            this.e = str;
            xV(PageLoadReason.PAGE_RELOAD);
        }
    }

    @Override // X.C1156630g5y, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1154310g2E c1154310g2ELJJJIL;
        ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener;
        InterfaceC1154330g2G interfaceC1154330g2G = (InterfaceC1154330g2G) UgServiceMgr.get(InterfaceC1154330g2G.class);
        if (interfaceC1154330g2G != null && (c1154310g2ELJJJIL = interfaceC1154330g2G.LJJJIL()) != null) {
            c1154310g2ELJJJIL.LIZIZ();
        } else {
            c1154310g2ELJJJIL = null;
        }
        this.y = c1154310g2ELJJJIL;
        super.onCreate(bundle);
        if (LuckyCatConfigManager.getInstance().enableTabPageRelease() && (iLuckyDogContainerLifeCycleListener = (ILuckyDogContainerLifeCycleListener) UgServiceMgr.get(ILuckyDogContainerLifeCycleService.class)) != null) {
            iLuckyDogContainerLifeCycleListener.onPageCreated(this.e, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object, java.lang.String] */
    public BulletTaskTabFragment(String str) {
        String string;
        this.x = -1L;
        Bundle bundle = new Bundle();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (TextUtils.isEmpty(str)) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            objectRef.element = luckyCatConfigManager.getLynxTabTaskUrl();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config_url: ");
        sb.append((String) objectRef.element);
        C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
        if (C633902So.LIZIZ((String) objectRef.element)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ?? configUrl = C1155740g4X.LIZ(null, (String) objectRef.element, null);
            objectRef.element = configUrl;
            BulletTracert bulletTracert = BulletTracert.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(configUrl, "configUrl");
            bulletTracert.injectCategory(configUrl, "task_proxy_parse_duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("task_url: ");
            sb2.append((String) objectRef.element);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb2));
        }
        if (!TextUtils.isEmpty((String) objectRef.element) && C818870Vxa.LIZ.LIZJ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GoldenFinger.predefine, url = ");
            sb3.append((String) objectRef.element);
            C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb3));
            try {
                Uri uri = Uri.parse((String) objectRef.element);
                if (!TextUtils.isEmpty(uri.getQueryParameter("predefine"))) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("enableGameOptRoute, url");
                    sb4.append((String) objectRef.element);
                    C1160410gC4.LIZJ("LuckyCatBulletFragment", StringBuilderCache.release(sb4));
                    C1529350pn8.LIZJ(uri, "BDUG_BID");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ly.bul18", "<i", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Exception:");
                sb5.append(e.getMessage());
                C1160410gC4.LIZIZ("LuckyCatBulletFragment", StringBuilderCache.release(sb5));
            }
        }
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity != null) {
            C1155410g40 c1155410g40 = C1155410g40.b;
            String bulletTracertSessionID = c1155410g40.getBulletTracertSessionID(topActivity, (String) objectRef.element);
            C1156450g5g.LIZIZ(new BulletTaskTabFragment$$special$$inlined$apply$lambda$1(objectRef, this));
            if (!TextUtils.isEmpty(bulletTracertSessionID)) {
                String str2 = (String) objectRef.element;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(c1155410g40.getBulletTracertSessionIDKey());
                sb6.append("=");
                sb6.append(bulletTracertSessionID);
                ?? LIZIZ = C1155470g46.LIZIZ(str2, StringBuilderCache.release(sb6));
                objectRef.element = LIZIZ;
                c1155410g40.injectBulletTracertCategory(topActivity, LIZIZ, "enter_from", "task_tab");
            } else {
                C1160410gC4.LIZJ("LuckyCatBulletFragment", "sessionID is null");
            }
        } else {
            C1160410gC4.LIZJ("LuckyCatBulletFragment", "activity is null");
        }
        String str3 = (String) objectRef.element;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            Uri uri2 = Uri.parse((String) objectRef.element);
            String queryParameter = uri2.getQueryParameter("show_error");
            Uri.Builder builderBuildUpon = uri2.buildUpon();
            if (TextUtils.isEmpty(queryParameter)) {
                builderBuildUpon.appendQueryParameter("show_error", ProfileManager.VERSION);
            }
            if (TextUtils.isEmpty(uri2.getQueryParameter("show_loading"))) {
                builderBuildUpon.appendQueryParameter("show_loading", ProfileManager.VERSION);
            }
            if (C1150310fvm.LIZ().LIZLLL("bullet_first_load_task_tab", Boolean.TRUE)) {
                builderBuildUpon.appendQueryParameter("bullet_first_load_task_tab", ProfileManager.VERSION);
                C1150310fvm.LIZ().LJII("bullet_first_load_task_tab", false);
            }
            string = builderBuildUpon.build().toString();
        } else {
            string = (String) objectRef.element;
        }
        bundle.putString("luckycat_lynx_bundle_scheme", string);
        C1156380g5Z.LIZIZ(string, true);
        setArguments(bundle);
        this.r = true;
        this.x = System.currentTimeMillis();
    }

    @Override // X.C1156630g5y, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C1155410g40.b.injectBulletTracertCategory(getActivity(), this.e, "lucky_tab_init_duration", String.valueOf(System.currentTimeMillis() - this.x));
    }
}

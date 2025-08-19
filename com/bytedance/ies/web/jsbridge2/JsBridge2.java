package com.bytedance.ies.web.jsbridge2;

import X.AbstractC1520060pY9;
import X.AbstractC1520360pYd;
import X.C1429420nBx;
import X.C1429440nBz;
import X.C1519850pXo;
import X.C1519920pXv;
import X.C1520120pYF;
import X.C1520190pYM;
import X.C1520210pYO;
import X.C1520250pYS;
import X.C1520290pYW;
import X.C1520300pYX;
import X.C1520310pYY;
import X.C1520320pYZ;
import X.InterfaceC1520030pY6;
import X.InterfaceC1520050pY8;
import X.InterfaceC1520380pYf;
import X.InterfaceC1520440pYl;
import X.InterfaceC1520470pYo;
import X.InterfaceC1520510pYs;
import Y.ARunnableS163S0200000_31;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.ies.web.jsbridge2.PermissionConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.launcher.config.impl.JsBridge2ConfigImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes26.dex */
public class JsBridge2 {
    public static final C1520300pYX LJI = new AbstractC1520360pYd<InterfaceC1520380pYf>() { // from class: X.0pYX
        @Override // X.AbstractC1520360pYd
        public final InterfaceC1520380pYf LIZIZ() {
            return JsBridge2ConfigImpl.LJ().LIZIZ();
        }
    };
    public static final C1520290pYW LJII = new AbstractC1520360pYd<C1520250pYS>() { // from class: X.0pYW
        @Override // X.AbstractC1520360pYd
        public final C1520250pYS LIZIZ() {
            IBridgePermissionConfigurator iBridgePermissionConfiguratorLIZJ = JsBridge2ConfigImpl.LJ().LIZJ();
            if (iBridgePermissionConfiguratorLIZJ != null) {
                return new C1520250pYS(iBridgePermissionConfiguratorLIZJ);
            }
            return null;
        }
    };
    public static final C1520310pYY LJIIIIZZ = new AbstractC1520360pYd<InterfaceC1520030pY6>() { // from class: X.0pYY
        @Override // X.AbstractC1520360pYd
        public final InterfaceC1520030pY6 LIZIZ() {
            return JsBridge2ConfigImpl.LJ().LIZLLL();
        }
    };
    public static final List<TimeLineEvent> LJIIIZ = new CopyOnWriteArrayList();
    public static final C1520320pYZ LJIIJ = new AbstractC1520360pYd<InterfaceC1520050pY8>() { // from class: X.0pYZ
        @Override // X.AbstractC1520360pYd
        public final InterfaceC1520050pY8 LIZIZ() {
            return JsBridge2ConfigImpl.LJ().LIZ();
        }
    };
    public final AbstractBridge LIZ;
    public final WebView LIZIZ;
    public final Environment LIZJ;
    public final List<InterfaceC1520510pYs> LIZLLL;
    public InterfaceC1520440pYl LJ;
    public volatile boolean LJFF;

    public View getHybridView() {
        return this.LIZ.getHybridView();
    }

    public static PermissionConfig LIZIZ() {
        if (TextUtils.isEmpty("host")) {
            return null;
        }
        C1520290pYW c1520290pYW = LJII;
        if (c1520290pYW.LIZ() == null) {
            return null;
        }
        return c1520290pYW.LIZ().LIZJ("host", null);
    }

    public final void LIZ() {
        if (this.LJFF) {
            IllegalStateException illegalStateException = new IllegalStateException("JsBridge2 is already released!!!");
            if (C1429440nBz.LIZ) {
                throw illegalStateException;
            }
        }
    }

    public void release() {
        if (this.LJFF) {
            return;
        }
        this.LIZ.LJIILLIIL();
        this.LJFF = true;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC1520510pYs interfaceC1520510pYs = (InterfaceC1520510pYs) it.next();
            if (interfaceC1520510pYs != null) {
                interfaceC1520510pYs.LIZ();
            }
        }
    }

    public static Environment createWith(WebView webView) {
        return new Environment(webView);
    }

    public final void LJII(String str) {
        LIZ();
        C1520190pYM c1520190pYM = this.LIZ.LJII;
        ((ConcurrentHashMap) c1520190pYM.LIZJ).remove(str);
        ((ConcurrentHashMap) c1520190pYM.LIZLLL).remove(str);
        InterfaceC1520440pYl interfaceC1520440pYl = this.LJ;
        if (interfaceC1520440pYl != null) {
            interfaceC1520440pYl.LIZ(str);
        }
    }

    public final void LIZLLL(final JsBridge2 jsBridge2) {
        InterfaceC1520440pYl interfaceC1520440pYl;
        ((HashMap) this.LIZ.LJIIIZ).put("host", jsBridge2.LIZ.LJII);
        InterfaceC1520440pYl interfaceC1520440pYl2 = this.LJ;
        if (interfaceC1520440pYl2 != null && (interfaceC1520440pYl = jsBridge2.LJ) != null) {
            interfaceC1520440pYl2.LIZJ(interfaceC1520440pYl);
        }
        ((ArrayList) this.LIZLLL).add(new InterfaceC1520510pYs() { // from class: X.0pYj
            @Override // X.InterfaceC1520510pYs
            public final void LIZ() {
                this.LIZ.release();
            }
        });
    }

    public JsBridge2(Environment environment) {
        PermissionConfig permissionConfigLIZJ;
        AbstractC1520060pY9 c1520120pYF;
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        this.LJFF = false;
        this.LIZJ = environment;
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(Boolean.valueOf(environment.LJIIIIZZ), "enable_permission_check");
        C1520290pYW c1520290pYW = LJII;
        c1519850pXo.LIZJ(Boolean.valueOf(c1520290pYW.LIZ() != null), "permission_config_repository");
        c1519850pXo.LIZ("label_create_jsb_instance", environment.LJIJ);
        if (environment.LJIIIIZZ && c1520290pYW.LIZ() != null) {
            permissionConfigLIZJ = c1520290pYW.LIZ().LIZJ(environment.LJIIJJI, environment.LJIJ);
        } else {
            permissionConfigLIZJ = null;
        }
        if (environment.LIZ != null) {
            this.LIZ = new C1519920pXv();
        } else {
            this.LIZ = environment.LIZJ;
        }
        AbstractBridge abstractBridge = this.LIZ;
        abstractBridge.LIZ = abstractBridge.LJFF(environment);
        abstractBridge.LIZJ = environment.LJ;
        abstractBridge.LIZIZ = environment.LJIIIZ;
        abstractBridge.LJII = new C1520190pYM(environment, abstractBridge, permissionConfigLIZJ);
        abstractBridge.LJ = environment.LJIIJJI;
        abstractBridge.LJIIJ = environment.LJIJ;
        WebView webView = environment.LIZ;
        if (webView != null) {
            c1520120pYF = new C1520120pYF(webView);
        } else {
            c1520120pYF = environment.LIZIZ;
        }
        abstractBridge.LJFF = c1520120pYF;
        abstractBridge.LJI = environment.LIZ();
        abstractBridge.LJIIIZ(environment);
        this.LIZIZ = environment.LIZ;
        arrayList.add(environment.LJIIJ);
        C1429440nBz.LIZ = environment.LJI;
        C1429420nBx.LIZ = environment.LJII;
    }

    public final <T> void LJI(String str, T t2) {
        LIZ();
        this.LIZ.LJIIZILJ(str, t2);
    }

    public JsBridge2(Environment environment, Boolean bool) {
        this.LIZLLL = new ArrayList();
        this.LJFF = false;
        this.LIZJ = environment;
        environment.LJIILJJIL = bool.booleanValue();
        this.LIZIZ = null;
        this.LIZ = environment.LIZJ;
    }

    public final void LJ(String str, BaseStatefulMethod.Provider provider) {
        LIZ();
        ((ConcurrentHashMap) this.LIZ.LJII.LIZLLL).put(str, provider);
        InterfaceC1520440pYl interfaceC1520440pYl = this.LJ;
        if (interfaceC1520440pYl != null) {
            interfaceC1520440pYl.LIZIZ(str);
        }
    }

    public final void LJFF(String str, BaseStatelessMethod baseStatelessMethod) {
        LIZ();
        C1520190pYM c1520190pYM = this.LIZ.LJII;
        c1520190pYM.getClass();
        baseStatelessMethod.setName(str);
        ((ConcurrentHashMap) c1520190pYM.LIZJ).put(str, baseStatelessMethod);
        InterfaceC1520440pYl interfaceC1520440pYl = this.LJ;
        if (interfaceC1520440pYl != null) {
            interfaceC1520440pYl.LIZIZ(str);
        }
    }

    public static void LIZJ(boolean z, InterfaceC1520470pYo interfaceC1520470pYo) {
        C1520290pYW c1520290pYW = LJII;
        if (c1520290pYW.LIZ() != null) {
            if (z) {
                c1520290pYW.LIZ().LIZIZ(interfaceC1520470pYo);
                return;
            }
            C1520250pYS c1520250pYSLIZ = c1520290pYW.LIZ();
            if (c1520250pYSLIZ.LJIIIIZZ.compareAndSet(false, true)) {
                return;
            }
            c1520250pYSLIZ.LJFF.execute(new ARunnableS163S0200000_31(c1520250pYSLIZ, interfaceC1520470pYo, 1));
        }
    }

    public boolean isSafeHost(String str, String str2) {
        PermissionGroup permissionGroup = null;
        if (!TextUtils.isEmpty(str)) {
            C1520290pYW c1520290pYW = LJII;
            if (c1520290pYW.LIZ() != null) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = "host";
                }
                PermissionConfig permissionConfigLIZJ = c1520290pYW.LIZ().LIZJ(str2, null);
                if (!TextUtils.isEmpty(str)) {
                    Uri uri = Uri.parse(str);
                    String scheme = uri.getScheme();
                    String authority = uri.getAuthority();
                    String strLIZLLL = PermissionConfig.LIZLLL(authority);
                    if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(authority) && strLIZLLL != null) {
                        try {
                            List<C1520210pYO> listLIZIZ = permissionConfigLIZJ.LIZIZ(strLIZLLL);
                            if (listLIZIZ != null) {
                                for (C1520210pYO c1520210pYO : listLIZIZ) {
                                    if (c1520210pYO.LIZ.matcher(str).find() && (permissionGroup == null || c1520210pYO.LIZIZ.compareTo(permissionGroup) >= 0)) {
                                        permissionGroup = c1520210pYO.LIZIZ;
                                    }
                                }
                            }
                        } catch (PermissionConfig.IllegalRemoteConfigException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfig", "getPermissionGroup", "com/bytedance/ies/web/jsbridge2/PermissionConfig$IllegalRemoteConfigException", ProfileManager.VERSION);
                        }
                    }
                }
                String authority2 = Uri.parse(str).getAuthority();
                if (permissionGroup == null) {
                    if (!TextUtils.isEmpty(authority2)) {
                        for (String str3 : this.LIZ.LJII.LIZIZ.LIZ) {
                            if (!authority2.equals(str3)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(".");
                                sb.append(str3);
                                if (authority2.endsWith(StringBuilderCache.release(sb))) {
                                }
                            }
                            permissionGroup = PermissionGroup.PRIVATE;
                        }
                        return false;
                    }
                    return false;
                }
                if (permissionGroup != null && PermissionGroup.PUBLIC != permissionGroup) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}

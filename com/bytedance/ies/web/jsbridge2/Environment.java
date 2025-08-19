package com.bytedance.ies.web.jsbridge2;

import X.AbstractC1520060pY9;
import X.C1429430nBy;
import X.C1519850pXo;
import X.C1520120pYF;
import X.InterfaceC1520500pYr;
import X.InterfaceC1520510pYs;
import Y.ARunnableS356S0100000_20;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class Environment {
    public final WebView LIZ;
    public final AbstractC1520060pY9 LIZIZ;
    public AbstractBridge LIZJ;
    public String LIZLLL;
    public C1429430nBy LJ;
    public Context LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final Set<IMethodInvocationListener> LJIIIZ;
    public InterfaceC1520510pYs LJIIJ;
    public String LJIIJJI;
    public final Set<String> LJIIL;
    public final Set<String> LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public IBridgePermissionConfigurator.OpenJsbPermissionValidator LJIILLIIL;
    public IBridgePermissionConfigurator.PermissionCheckingListener LJIIZILJ;
    public final List<TimeLineEvent> LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public InterfaceC1520500pYr LJIJJLI;
    public String LJIL;
    public final boolean LJJ;
    public ISafeWebView LJJI;

    public Environment disableAllPermissionCheck() {
        this.LJIILL = true;
        return this;
    }

    public Context getContext() {
        return this.LJFF;
    }

    public final String LIZ() {
        String str = this.LJIL;
        if (str != null && !str.isEmpty()) {
            return this.LJIL;
        }
        return "host";
    }

    public Environment() {
        this.LIZLLL = "IESJSBridge";
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJJI = "host";
        this.LJIIL = new LinkedHashSet();
        this.LJIILIIL = new LinkedHashSet();
        this.LJIJ = new CopyOnWriteArrayList();
        this.LJIJI = true;
        this.LJJ = true;
    }

    public JsBridge2 build() {
        boolean z;
        if ((this.LIZ != null || this.LJIILJJIL || this.LIZJ != null) && ((!TextUtils.isEmpty(this.LIZLLL) || this.LIZ == null) && this.LJ != null)) {
            boolean z2 = this.LJI;
            boolean z3 = this.LJIJI;
            WebView webView = this.LIZ;
            if (z2 && z3 && webView != null && !(webView instanceof ISafeWebView)) {
                TimonTransmit.android_view_View_post(webView, new ARunnableS356S0100000_20(webView, 6));
            }
            C1519850pXo c1519850pXo = new C1519850pXo();
            c1519850pXo.LIZJ(this.LIZLLL, "jsObjectName");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJI), "debug");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJII), "shouldFlattenData");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJIIIIZZ), "enablePermissionCheck");
            c1519850pXo.LIZJ(this.LJIIJJI, "namespace");
            c1519850pXo.LIZJ(this.LJIIL, "safeHostSet");
            c1519850pXo.LIZJ(this.LJIILIIL, "publicMethodSet");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJIILJJIL), "dummy");
            if (this.LJIILLIIL != null) {
                z = true;
            } else {
                z = false;
            }
            c1519850pXo.LIZJ(Boolean.valueOf(z), "jsbPermissionValidator");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJIILL), "disableAllPermissionCheck");
            c1519850pXo.LIZJ(Boolean.valueOf(this.LJIJI), "isShowDebugToast");
            WebView webView2 = this.LIZ;
            if (webView2 != null) {
                c1519850pXo.LIZJ(webView2.getClass().getSimpleName(), "webView");
            }
            ISafeWebView iSafeWebView = this.LJJI;
            if (iSafeWebView != null) {
                c1519850pXo.LIZJ(iSafeWebView.getClass().getSimpleName(), "safeWebViewHandler");
            }
            c1519850pXo.LIZ("label_create_jsb_environment", this.LJIJ);
            return new JsBridge2(this);
        }
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    }

    public Environment addOpenJsbValidator(IBridgePermissionConfigurator.OpenJsbPermissionValidator openJsbPermissionValidator) {
        this.LJIILLIIL = openJsbPermissionValidator;
        return this;
    }

    public Environment addPermissionCheckingListener(IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener) {
        this.LJIIZILJ = permissionCheckingListener;
        return this;
    }

    public Environment enablePermissionCheck(boolean z) {
        this.LJIIIIZZ = z;
        return this;
    }

    public Environment setDebug(boolean z) {
        this.LJI = z;
        return this;
    }

    public Environment setJsObjectName(String str) {
        this.LIZLLL = str;
        return this;
    }

    public Environment setShouldFlattenData(boolean z) {
        this.LJII = z;
        return this;
    }

    public Environment addMethodInvocationListener(IMethodInvocationListener iMethodInvocationListener) {
        this.LJIIIZ.add(iMethodInvocationListener);
        return this;
    }

    public Environment addPublicMethod(Collection<String> collection) {
        this.LJIILIIL.addAll(collection);
        return this;
    }

    public Environment addSafeHost(Collection<String> collection) {
        this.LJIIL.addAll(collection);
        return this;
    }

    public Environment setMethodInvocationListener(IMethodInvocationListener iMethodInvocationListener) {
        addMethodInvocationListener(iMethodInvocationListener);
        return this;
    }

    public Environment setDataConverter(IDataConverter iDataConverter) {
        C1429430nBy c1429430nBy = new C1429430nBy(iDataConverter);
        this.LJ = c1429430nBy;
        c1429430nBy.LIZIZ = this.LJIJJ;
        return this;
    }

    public Environment(Environment environment) {
        this.LIZLLL = "IESJSBridge";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LJIIIZ = linkedHashSet;
        this.LJIIJJI = "host";
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        this.LJIIL = linkedHashSet2;
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        this.LJIILIIL = linkedHashSet3;
        this.LJIJ = new CopyOnWriteArrayList();
        this.LJIJI = true;
        this.LJJ = true;
        this.LIZ = environment.LIZ;
        this.LIZIZ = environment.LIZIZ;
        this.LIZLLL = environment.LIZLLL;
        this.LJ = environment.LJ;
        this.LJFF = environment.LJFF;
        this.LJI = environment.LJI;
        this.LJII = environment.LJII;
        this.LJIIIIZZ = environment.LJIIIIZZ;
        linkedHashSet.addAll(environment.LJIIIZ);
        this.LJIIJJI = environment.LJIIJJI;
        linkedHashSet2.addAll(environment.LJIIL);
        linkedHashSet3.addAll(environment.LJIILIIL);
        this.LJIILJJIL = environment.LJIILJJIL;
        this.LIZJ = environment.LIZJ;
        this.LJIIJ = environment.LJIIJ;
        this.LJIILL = environment.LJIILL;
        this.LJIJI = environment.LJIJI;
        this.LJIJJ = environment.LJIJJ;
        this.LJIL = environment.LJIL;
        this.LJJI = environment.LJJI;
    }

    public Environment(WebView webView) {
        this.LIZLLL = "IESJSBridge";
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJJI = "host";
        this.LJIIL = new LinkedHashSet();
        this.LJIILIIL = new LinkedHashSet();
        this.LJIJ = new CopyOnWriteArrayList();
        this.LJIJI = true;
        this.LJJ = true;
        this.LIZ = webView;
        this.LIZIZ = new C1520120pYF(webView);
    }

    public Environment(AbstractC1520060pY9 abstractC1520060pY9) {
        this.LIZLLL = "IESJSBridge";
        this.LJIIIZ = new LinkedHashSet();
        this.LJIIJJI = "host";
        this.LJIIL = new LinkedHashSet();
        this.LJIILIIL = new LinkedHashSet();
        this.LJIJ = new CopyOnWriteArrayList();
        this.LJIJI = true;
        this.LJJ = true;
        this.LIZIZ = abstractC1520060pY9;
    }
}

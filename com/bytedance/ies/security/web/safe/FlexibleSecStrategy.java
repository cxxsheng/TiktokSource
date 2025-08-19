package com.bytedance.ies.security.web.safe;

import X.AbstractC1571270qsk;
import X.C1557280qWB;
import X.C1557290qWC;
import X.C1571290qsm;
import X.C1571310qso;
import X.C1571440qt1;
import X.C1571470qt4;
import X.C1571550qtC;
import X.C959750ayQ;
import X.InterfaceC1524250peu;
import X.InterfaceC1571450qt2;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.seclink.Mode;
import com.bytedance.ies.security.web.safe.FlexibleSecStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class FlexibleSecStrategy extends AbstractC1571270qsk {
    public final C959750ayQ LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public C1571440qt1 LJ;
    public InterfaceC1524250peu LJFF;
    public final InterfaceC1571450qt2 LJI;
    public final WeakReference<WebView> LJII;
    public final C1557290qWC LJIIIIZZ;
    public final C1571310qso LJIIIZ;

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void prepare() {
        this.LIZJ = true;
        this.LIZLLL = null;
        this.LJ = null;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean canGoBack() {
        WebView webView = this.LJII.get();
        if (webView == null) {
            return true;
        }
        return AbstractC1571270qsk.LIZJ(webView, true);
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean handleGoBack() {
        WebView webView = this.LJII.get();
        if (webView == null || !AbstractC1571270qsk.LIZJ(webView, false)) {
            return false;
        }
        webView.goBackOrForward(-2);
        this.LJ = null;
        return true;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void LIZ(InterfaceC1524250peu interfaceC1524250peu) {
        this.LJFF = interfaceC1524250peu;
    }

    public final int LJ(String str) {
        if (C1571470qt4.LJ(this.LIZLLL, str)) {
            return 1;
        }
        if (this.LIZJ) {
            this.LIZJ = false;
            return 2;
        }
        return 3;
    }

    public final void LJFF(String str) {
        if (C1571470qt4.LJ(this.LIZLLL, str)) {
            C1557280qWB c1557280qWB = new C1557280qWB(str);
            c1557280qWB.LIZLLL = false;
            c1557280qWB.LIZJ = 0;
            C1571550qtC.LIZ().LIZLLL(this.LIZIZ, str, c1557280qWB);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache first url=");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
        C1571470qt4.LJFF(str, this.LIZIZ);
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final boolean LIZIZ(String url) {
        String str;
        C1571440qt1 c1571440qt1;
        C1557280qWB c1557280qWB;
        Intrinsics.checkNotNullParameter(url, "url");
        boolean zBooleanValue = false;
        try {
            LJFF(url);
            C1571440qt1 c1571440qt12 = this.LJ;
            Boolean boolValueOf = null;
            if (c1571440qt12 != null) {
                str = c1571440qt12.LIZ;
            } else {
                str = null;
            }
            if (!C1571470qt4.LJ(str, url) || ((c1571440qt1 = this.LJ) != null && (c1557280qWB = c1571440qt1.LIZIZ) != null && c1557280qWB.LIZJ == 9)) {
                InterfaceC1571450qt2 interfaceC1571450qt2 = this.LJI;
                if (interfaceC1571450qt2 != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1571450qt2.LIZ(url, this.LIZIZ, true));
                }
                C1557280qWB c1557280qWB2 = new C1557280qWB(url);
                c1557280qWB2.LIZIZ = false;
                LJI(url, c1557280qWB2);
                if (boolValueOf == null) {
                    return false;
                }
                zBooleanValue = boolValueOf.booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec.web.saf2.fle1", "syhovurloa", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final String handleLoadUrl(String url) {
        String str;
        C1571440qt1 c1571440qt1;
        C1557280qWB c1557280qWB;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZLLL = url;
        this.LIZJ = true;
        C1571440qt1 c1571440qt12 = this.LJ;
        String strLIZIZ = null;
        if (c1571440qt12 != null) {
            str = c1571440qt12.LIZ;
        } else {
            str = null;
        }
        if (!C1571470qt4.LJ(str, url) || (c1571440qt1 = this.LJ) == null || c1571440qt1.LIZIZ == null || (c1571440qt1 != null && (c1557280qWB = c1571440qt1.LIZIZ) != null && c1557280qWB.LIZJ == 9)) {
            InterfaceC1571450qt2 interfaceC1571450qt2 = this.LJI;
            if (interfaceC1571450qt2 != null) {
                strLIZIZ = interfaceC1571450qt2.LIZIZ(url, this.LIZIZ);
            }
            C1557280qWB c1557280qWB2 = new C1557280qWB(url);
            c1557280qWB2.LIZIZ = false;
            LJI(url, c1557280qWB2);
            return strLIZIZ;
        }
        return url;
    }

    @Override // com.bytedance.webx.seclink.base.ISecLinkStrategy
    public final void handleOverrideUrlLoading(String url) {
        String str;
        C1571440qt1 c1571440qt1;
        C1557280qWB c1557280qWB;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            LJFF(url);
            C1571440qt1 c1571440qt12 = this.LJ;
            if (c1571440qt12 != null) {
                str = c1571440qt12.LIZ;
            } else {
                str = null;
            }
            if (!C1571470qt4.LJ(str, url) || ((c1571440qt1 = this.LJ) != null && (c1557280qWB = c1571440qt1.LIZIZ) != null && c1557280qWB.LIZJ == 9)) {
                InterfaceC1571450qt2 interfaceC1571450qt2 = this.LJI;
                if (interfaceC1571450qt2 != null) {
                    interfaceC1571450qt2.LIZ(url, this.LIZIZ, false);
                }
                C1557280qWB c1557280qWB2 = new C1557280qWB(url);
                c1557280qWB2.LIZIZ = false;
                LJI(url, c1557280qWB2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec.web.saf2.fle1", "hovurloa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJI(String str, C1557280qWB c1557280qWB) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLastCheckResult: url=");
        sb.append(str);
        sb.append(", response=");
        if (c1557280qWB != null) {
            numValueOf = Integer.valueOf(c1557280qWB.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (this.LJ == null) {
            this.LJ = new C1571440qt1();
        }
        C1571440qt1 c1571440qt1 = this.LJ;
        if (c1571440qt1 != null) {
            c1571440qt1.LIZ = str;
            c1571440qt1.LIZIZ = c1557280qWB;
        }
    }

    public FlexibleSecStrategy(WebView webView, String originScene, C959750ayQ option, final boolean z) {
        InterfaceC1571450qt2 c1571290qsm;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(originScene, "originScene");
        Intrinsics.checkNotNullParameter(option, "option");
        this.LIZ = option;
        this.LIZIZ = originScene;
        this.LIZJ = true;
        this.LJII = new WeakReference<>(webView);
        C1557290qWC c1557290qWC = new C1557290qWC();
        this.LJIIIIZZ = c1557290qWC;
        this.LJIIIZ = new C1571310qso(c1557290qWC, new ALambdaS915S0100000_31(this, 95));
        int i = option.LIZ;
        if (i == Mode.TYPE_STANDARD.getValue()) {
            c1571290qsm = new InterfaceC1571450qt2() { // from class: X.0qsl
                @Override // X.InterfaceC1571450qt2
                public final String LIZIZ(String url, String scene) throws JSONException {
                    Object objCreateFailure;
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    String strLIZ = null;
                    if (this.LIZ.LIZLLL(url, scene) == 0) {
                        try {
                            objCreateFailure = Uri.parse(url);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.sec.web.saf2.fle4", "hlour", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Uri uri = (Uri) objCreateFailure;
                        if (uri == null || (strLIZIZ = C5767026o.LIZIZ(uri)) == null) {
                            strLIZIZ = "";
                        }
                        List<String> list = SecLinkFacade.LIZIZ.LJI;
                        if (list != null && (!list.isEmpty())) {
                            for (String str : list) {
                                if (!TextUtils.equals(str, strLIZIZ)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append('.');
                                    sb.append(str);
                                    if (StringsKt__StringsJVMKt.endsWith$default(strLIZIZ, StringBuilderCache.release(sb), false, 2, null)) {
                                    }
                                }
                                return url;
                            }
                        }
                        strLIZ = C1571470qt4.LIZ(url, -1, "", scene, "flexible_sec_strategy", this.LIZ.LJIIIIZZ.LIZ(scene, url));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleLoadUrl: ");
                        sb2.append(strLIZ);
                        StringBuilderCache.release(sb2);
                    }
                    if (strLIZ == null) {
                        return url;
                    }
                    return strLIZ;
                }

                @Override // X.InterfaceC1571450qt2
                public final boolean LIZ(String url, String scene, boolean z2) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (z2) {
                        FlexibleSecStrategy flexibleSecStrategy = this.LIZ;
                        return flexibleSecStrategy.LJIIIZ.LIZIZ(flexibleSecStrategy.LJ(url), url, scene);
                    }
                    FlexibleSecStrategy flexibleSecStrategy2 = this.LIZ;
                    flexibleSecStrategy2.LJIIIZ.LIZ(flexibleSecStrategy2.LJ(url), url, scene);
                    return false;
                }
            };
        } else if (i == Mode.TYPE_ASYNC.getValue()) {
            c1571290qsm = new C1571290qsm(this, z);
        } else if (i == Mode.TYPE_FULLY_ASYNC.getValue()) {
            c1571290qsm = new C1571290qsm(z) { // from class: X.0qsn
                @Override // X.C1571290qsm, X.InterfaceC1571450qt2
                public final boolean LIZ(String url, String scene, boolean z2) {
                    C1571440qt1 c1571440qt1;
                    C1557280qWB c1557280qWB;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (this.LIZ) {
                        return false;
                    }
                    C1571440qt1 c1571440qt12 = this.LIZJ.LJ;
                    String str = null;
                    if (c1571440qt12 != null) {
                        str = c1571440qt12.LIZ;
                    }
                    if (Intrinsics.areEqual(str, url) && (c1571440qt1 = this.LIZJ.LJ) != null && c1571440qt1.LIZIZ != null && (c1571440qt1 == null || (c1557280qWB = c1571440qt1.LIZIZ) == null || c1557280qWB.LIZJ != 9)) {
                        return false;
                    }
                    FlexibleSecStrategy flexibleSecStrategy = this.LIZJ;
                    flexibleSecStrategy.LJIIIZ.LIZ(flexibleSecStrategy.LJ(url), url, scene);
                    return false;
                }
            };
        } else {
            c1571290qsm = new InterfaceC1571450qt2() { // from class: X.0qsl
                @Override // X.InterfaceC1571450qt2
                public final String LIZIZ(String url, String scene) throws JSONException {
                    Object objCreateFailure;
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    String strLIZ = null;
                    if (this.LIZ.LIZLLL(url, scene) == 0) {
                        try {
                            objCreateFailure = Uri.parse(url);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.sec.web.saf2.fle4", "hlour", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Uri uri = (Uri) objCreateFailure;
                        if (uri == null || (strLIZIZ = C5767026o.LIZIZ(uri)) == null) {
                            strLIZIZ = "";
                        }
                        List<String> list = SecLinkFacade.LIZIZ.LJI;
                        if (list != null && (!list.isEmpty())) {
                            for (String str : list) {
                                if (!TextUtils.equals(str, strLIZIZ)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append('.');
                                    sb.append(str);
                                    if (StringsKt__StringsJVMKt.endsWith$default(strLIZIZ, StringBuilderCache.release(sb), false, 2, null)) {
                                    }
                                }
                                return url;
                            }
                        }
                        strLIZ = C1571470qt4.LIZ(url, -1, "", scene, "flexible_sec_strategy", this.LIZ.LJIIIIZZ.LIZ(scene, url));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleLoadUrl: ");
                        sb2.append(strLIZ);
                        StringBuilderCache.release(sb2);
                    }
                    if (strLIZ == null) {
                        return url;
                    }
                    return strLIZ;
                }

                @Override // X.InterfaceC1571450qt2
                public final boolean LIZ(String url, String scene, boolean z2) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (z2) {
                        FlexibleSecStrategy flexibleSecStrategy = this.LIZ;
                        return flexibleSecStrategy.LJIIIZ.LIZIZ(flexibleSecStrategy.LJ(url), url, scene);
                    }
                    FlexibleSecStrategy flexibleSecStrategy2 = this.LIZ;
                    flexibleSecStrategy2.LJIIIZ.LIZ(flexibleSecStrategy2.LJ(url), url, scene);
                    return false;
                }
            };
        }
        this.LJI = c1571290qsm;
    }
}

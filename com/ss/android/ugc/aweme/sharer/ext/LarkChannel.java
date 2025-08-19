package com.ss.android.ugc.aweme.sharer.ext;

import X.AbstractC20673315oG;
import X.C1092180eQ1;
import X.C1093370eRw;
import X.C12O1;
import X.C20673115oE;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.C20704615tJ;
import X.C20704815tL;
import X.C20704915tM;
import X.InterfaceC1094210eTI;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LarkChannel implements InterfaceC1094210eTI {
    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830e2;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830e2;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final float LJIIL() {
        return 0.34f;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "lark";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "飞书";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean s2() {
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C12O1.LIZIZ(context) != null) {
            long jLIZ = C12O1.LIZ(context);
            if (jLIZ > 1000000) {
                if (jLIZ >= 1000685) {
                    return true;
                }
                return false;
            }
            if (jLIZ >= 685) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView remoteImageView) {
        C1092180eQ1.LIZ(this, remoteImageView, z);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        boolean z;
        String string;
        CharSequence applicationLabel;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (content instanceof C20673115oE) {
            C20673115oE content2 = (C20673115oE) content;
            Intrinsics.checkNotNullParameter(content2, "content");
            C20704615tJ c20704615tJ = new C20704615tJ();
            C20704815tL c20704815tL = new C20704815tL();
            C20704915tM c20704915tM = new C20704915tM();
            c20704815tL.LIZ = content2.LIZLLL;
            c20704915tM.LIZ = c20704815tL;
            c20704615tJ.LIZ = c20704915tM;
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("46080002", C1093370eRw.LIZ, null);
            long jLIZ = C12O1.LIZ(context);
            if (jLIZ <= 1000000 ? jLIZ >= 685 : jLIZ >= 1000685) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (jLIZ == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "飞书未安装", 0));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "飞书版本太低，请升级到最新版本", 0));
                    return false;
                }
            } else {
                if (jLIZ > 1000000) {
                    jLIZ -= 1000000;
                }
                if (c20704615tJ.LIZIZ() <= jLIZ) {
                    if (c20704615tJ.LIZ()) {
                        Bundle bundle = new Bundle();
                        if (C12O1.LIZIZ(context) != null) {
                            try {
                                applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.lark.sha.LarkShareApi", "gapp2na", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (applicationLabel != null) {
                                string = applicationLabel.toString();
                            } else {
                                string = "";
                            }
                            bundle.putString("android.intent.lark.EXTRA_SOURCE_NAME", string);
                        }
                        c20704615tJ.LIZLLL(bundle);
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("lark://share.lark.com/im/forward.html"));
                        intent.setPackage("com.ss.android.lark");
                        intent.putExtras(bundle);
                        String packageName = context.getPackageName();
                        intent.putExtra("android.intent.lark.EXTRA_AP_OBJECT_SDK_VERSION", 1);
                        intent.putExtra("android.intent.lark.EXTRA_MESSAGE_APP_PACKAGE_NAME", packageName);
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                            return true;
                        } catch (ActivityNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.lark.sha.mes.LarkMessageAct", "sen", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                            return true;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.lark.sha.mes.LarkMessageAct", "sen", "java/lang/Exception", ProfileManager.VERSION);
                            return true;
                        }
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "飞书版本太低，请升级到最新版本", 0));
                    return false;
                }
            }
        }
        return false;
    }
}

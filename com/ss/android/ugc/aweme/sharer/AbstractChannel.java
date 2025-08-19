package com.ss.android.ugc.aweme.sharer;

import X.AbstractC20673315oG;
import X.C1092180eQ1;
import X.C20673115oE;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbstractChannel implements InterfaceC1094210eTI {
    @Override // X.InterfaceC1094210eTI
    public float LJIIL() {
        return 0.34f;
    }

    @Override // X.InterfaceC1094210eTI
    public boolean s2() {
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public int LIZLLL() {
        return LJIIJ();
    }

    @Override // X.InterfaceC1094210eTI
    public String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // X.InterfaceC1094210eTI
    public boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public void LJII(boolean z, RemoteImageView remoteImageView) {
        C1092180eQ1.LIZ(this, remoteImageView, z);
    }

    public boolean LIZ(C20673115oE content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(content, context);
    }

    public boolean LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (context.getPackageManager().resolveActivity(intent, 0) == null) {
            return false;
        }
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent("46080002", intent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (content instanceof C20673115oE) {
            return LIZ((C20673115oE) content, context);
        }
        if (content instanceof C20673215oF) {
            return LIZIZ((C20673215oF) content, context);
        }
        if (content instanceof C20693015rR) {
            return LJIILIIL((C20693015rR) content, context);
        }
        if (content instanceof C20693115rS) {
            return LJIIJJI((C20693115rS) content, context);
        }
        throw new NoWhenBranchMatchedException();
    }
}

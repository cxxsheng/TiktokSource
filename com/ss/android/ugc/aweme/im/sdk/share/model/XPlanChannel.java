package com.ss.android.ugc.aweme.im.sdk.share.model;

import X.AbstractC20673315oG;
import X.C1027220cjF;
import X.C1854550yFe;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.C20861016dR;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.share.model.IXPlanChannel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XPlanChannel implements IXPlanChannel {
    public final SharePackage a;

    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.im_xplan_share_small_icon;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.im_xplan_share_icon;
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
        return "duoshan";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "多闪";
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
        return true;
    }

    public XPlanChannel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = sharePackage;
    }

    @Override // X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView imageView) {
        int i;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (z) {
            i = 3;
        } else if (Intrinsics.areEqual(this.a.getItemType(), "aweme")) {
            i = 1;
        } else {
            i = 0;
        }
        C20861016dR.LJI(imageView.getContext(), imageView, i, true);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.a.getExtras().getString("ecom_share_track_params"), this.a.getItemType(), "duoshan", "duoshan", null, null);
        Bundle extras = this.a.getExtras();
        if (Intrinsics.areEqual(this.a.getExtras().getString("enter_method"), "click_share_button")) {
            str = "normal_share";
        } else {
            str = "long_press";
        }
        if (!ShareProxyService.shareService().isUsingSocialActionsPanel()) {
            str = "icon";
        }
        extras.putString("enter_method", str);
        new C1854550yFe();
        C1854550yFe.LLILZ(this.a, null, false, true, "");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!C20861016dR.LIZ(appMonitor.getCurrentActivity())) {
            if (appMonitor.getCurrentActivity() != null) {
                final ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 749);
                new Object() { // from class: X.0y5F
                };
            }
            return false;
        }
        appMonitor.getCurrentActivity();
        return true;
    }
}

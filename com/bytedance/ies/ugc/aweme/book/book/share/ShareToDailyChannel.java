package com.bytedance.ies.ugc.aweme.book.book.share;

import X.AbstractC20673315oG;
import X.C1092180eQ1;
import X.C1280360jJX;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class ShareToDailyChannel implements InterfaceC1094210eTI {
    public final BookSharePackage a;
    public final String b;

    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f0830a2;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830a2;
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
        return "share_to_story";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean s2() {
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        String string = BrandService.INSTANCE.getString("分享到{social_brand}");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.abTestService().shareToDailyText();
        }
        return string;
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

    public ShareToDailyChannel(BookSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = sharePackage;
        this.b = "book_detail";
        new AtomicBoolean(false);
    }

    @Override // X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView remoteImageView) {
        C1092180eQ1.LIZ(this, remoteImageView, z);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(C1280360jJX.LIZIZ(context), this.b, "click_shareim_button");
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BookShareToDailyDialog(context, this.a.a));
        return true;
    }
}

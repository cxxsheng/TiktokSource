package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C863580XnV;
import X.C865750Xr0;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomPlayUserModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomPlayUserModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xnv
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                C863860Xnx c863860Xnx;
                UrlModel urlModelLIZ;
                String strLIZJ;
                C863580XnV c863580XnV;
                C865750Xr0 c865750Xr0;
                C863860Xnx c863860Xnx2;
                UserVerify userVerify;
                Aweme aweme;
                User author;
                C863580XnV c863580XnV2;
                C865750Xr0 c865750Xr02;
                C863860Xnx c863860Xnx3;
                C865750Xr0 c865750Xr03;
                Intrinsics.checkNotNullParameter(model, "model");
                C865830Xr8 c865830Xr8 = model.b;
                if (c865830Xr8 == null) {
                    return;
                }
                C863580XnV c863580XnV3 = c865830Xr8.LIZ;
                String strLIZIZ = null;
                if (c863580XnV3 != null && (c865750Xr03 = c863580XnV3.LIZLLL) != null) {
                    c863860Xnx = c865750Xr03.LIZJ;
                } else {
                    c863860Xnx = null;
                }
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.user_avatar);
                if (c863860Xnx != null) {
                    urlModelLIZ = c863860Xnx.LIZ();
                } else {
                    urlModelLIZ = null;
                }
                FrescoHelper.LJI(simpleDraweeView, urlModelLIZ, (int) C850710XIs.LIZIZ(20), (int) C850710XIs.LIZIZ(20), "splayer_bottom_user_avatar");
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tv_user_name);
                C865830Xr8 c865830Xr82 = model.b;
                if (c865830Xr82 != null && (c863580XnV2 = c865830Xr82.LIZ) != null && (c865750Xr02 = c863580XnV2.LIZLLL) != null && (c863860Xnx3 = c865750Xr02.LIZJ) != null) {
                    strLIZJ = c863860Xnx3.LIZJ();
                } else {
                    strLIZJ = null;
                }
                textView.setText(strLIZJ);
                AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._33c_res_0x7f0ac2fd);
                if (avatarImageWithVerify != null) {
                    avatarImageWithVerify.setVisibility(0);
                    SearchCardParams searchCardParams = this.h;
                    if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null) {
                        userVerify = new UserVerify(author.getAvatarThumb(), author.getCustomVerify(), author.getEnterpriseVerifyReason(), Integer.valueOf(author.getVerificationType()), author.getWeiboVerify(), author.getAccountCertInfoStruct());
                    } else {
                        userVerify = null;
                    }
                    avatarImageWithVerify.setUserData(userVerify);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._12h_res_0x7f0ab63c);
                C865830Xr8 c865830Xr83 = model.b;
                if (c865830Xr83 != null && (c863580XnV = c865830Xr83.LIZ) != null && (c865750Xr0 = c863580XnV.LIZLLL) != null && (c863860Xnx2 = c865750Xr0.LIZJ) != null) {
                    strLIZIZ = c863860Xnx2.LIZIZ();
                }
                textView2.setText(strLIZIZ);
            }
        };
    }

    public SBottomPlayUserModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C865830Xr8 config;
        C863580XnV c863580XnV;
        C865750Xr0 c865750Xr0;
        if (qModel == null || (config = ((InterfaceC863380XnB) qModel).getConfig()) == null || (c863580XnV = config.LIZ) == null || (c865750Xr0 = c863580XnV.LIZLLL) == null || c865750Xr0.LIZJ == null) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3209);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, new ViewGroup.LayoutParams(-1, -2));
        return viewLJIIZILJ;
    }
}

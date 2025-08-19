package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.AbstractC1066610dkm;
import Y.ACListenerS37S0200000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.CloseFriendInviteChannelModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CloseFriendInviteItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CloseFriendInviteItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1066610dkm() { // from class: X.0dkn
            {
                ChannelKey channelKey = ChannelKey.f66default;
            }

            @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) throws Throwable {
                if (!(qModel instanceof C1069070dok)) {
                    return;
                }
                C1069070dok c1069070dok = (C1069070dok) qModel;
                QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
                if (!(qModel2 instanceof CloseFriendInviteChannelModel)) {
                    return;
                }
                d0(c1069070dok);
                c0((AbstractC1069140dor) qModel2);
                if (((AbstractC1069140dor) qModel2).i == 1) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
                    View view = getView();
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d33b7, (ViewGroup) view, true);
                } else {
                    LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getView().getContext());
                    View view2 = getView();
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d06d4, (ViewGroup) view2, true);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
                if (textView != null) {
                    textView.setText("分享加好友");
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x05);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0859e9);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.content_layout);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription("分享加好友，按钮");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS37S0200000_24(qModel2, qModel, 15));
                }
            }
        };
    }

    public CloseFriendInviteItem(int i) {
        super(i);
    }
}

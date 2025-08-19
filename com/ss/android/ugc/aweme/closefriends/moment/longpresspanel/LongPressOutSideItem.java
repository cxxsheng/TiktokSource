package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.AbstractC1066610dkm;
import Y.ACListenerS25S0300000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.OutSideModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressOutSideItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressOutSideItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1066610dkm() { // from class: X.0doZ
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
                if (!(qModel2 instanceof OutSideModel)) {
                    return;
                }
                d0(c1069070dok);
                c0((AbstractC1069140dor) qModel2);
                OutSideModel outSideModel = (OutSideModel) qModel2;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d06d4, (ViewGroup) view, true);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
                if (textView != null && outSideModel.LJIILLIIL().length() > 0) {
                    textView.setText(outSideModel.LJIILLIIL());
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x05);
                if (outSideModel.LJIILL() > 0 && imageView != null) {
                    imageView.setImageResource(outSideModel.LJIILL());
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.content_layout);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(outSideModel.LJIILLIIL());
                    sb.append("，按钮");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS25S0300000_24(this, c1069070dok, outSideModel, 3));
                }
            }
        };
    }

    public LongPressOutSideItem(int i) {
        super(i);
    }
}

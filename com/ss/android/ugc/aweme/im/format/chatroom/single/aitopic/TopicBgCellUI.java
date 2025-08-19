package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C05I4;
import X.C1704890uMG;
import X.C1748690vUu;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopicBgCellUI extends AbsCellUI<TopicBgState> {
    public SimpleDraweeView bgView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_g_res_0x7f0a194a;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        RoundCornerFrameLayout roundCornerFrameLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.bgView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ao2);
        int iDp2px = UnitUtils.dp2px(12.0d);
        View mMyView = getMMyView();
        if ((mMyView instanceof RoundCornerFrameLayout) && (roundCornerFrameLayout = (RoundCornerFrameLayout) mMyView) != null) {
            roundCornerFrameLayout.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d125a, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TopicBgState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TopicBgState state, int i, List<? extends Object> payloads) {
        TopicCardStyle style;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        TopicBgState mState = getMState();
        String bgUrlLight = null;
        if (mState != null && (style = mState.getStyle()) != null && C1704890uMG.LIZ[style.ordinal()] == 1) {
            if (TiktokSkinHelper.isNightMode()) {
                TopicBgState mState2 = getMState();
                if (mState2 != null) {
                    bgUrlLight = mState2.getBgUrlDark();
                }
            } else {
                TopicBgState mState3 = getMState();
                if (mState3 != null) {
                    bgUrlLight = mState3.getBgUrlLight();
                }
            }
            if (C1748690vUu.LIZ(bgUrlLight)) {
                ImFrescoUtils.INSTANCE.bindImage(this.bgView, bgUrlLight, "FormatTopicCardBg");
            }
        }
    }
}

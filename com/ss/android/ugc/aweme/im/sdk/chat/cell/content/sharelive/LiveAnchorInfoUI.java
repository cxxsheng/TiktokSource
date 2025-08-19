package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C1746200vQt;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveAnchorInfoUI extends AbsCellUI<LiveAnchorInfoState> {
    public LinearLayout anchorInfoContainer;
    public AvatarImageView avatarIv;
    public DuxTextView nameTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b3__res_0x7f0a11b3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b4q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.avatarIv = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b97);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.nameTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b3__res_0x7f0a11b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.anchorInfoContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16c7, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveAnchorInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LiveAnchorInfoState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int iLIZIZ = 0;
        LinearLayout linearLayout = null;
        if (state.getCanShow()) {
            LinearLayout linearLayout2 = this.anchorInfoContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorInfoContainer");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
        } else {
            LinearLayout linearLayout3 = this.anchorInfoContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorInfoContainer");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
        }
        if (state.getPreloadAvatarData() != null) {
            C1746200vQt preloadAvatarData = state.getPreloadAvatarData();
            AvatarImageView avatarImageView = this.avatarIv;
            if (avatarImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
                avatarImageView = null;
            }
            ImFrescoHelper.LJIIIZ(preloadAvatarData, avatarImageView, null, null, null, false);
        } else {
            AvatarImageView avatarImageView2 = this.avatarIv;
            if (avatarImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
                avatarImageView2 = null;
            }
            ImFrescoHelper.LIZ(avatarImageView2, state.getAvatarUrlModel(), state.getCallId());
        }
        DuxTextView duxTextView = this.nameTv;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameTv");
            duxTextView = null;
        }
        duxTextView.setText(state.getAnchorName());
        LinearLayout linearLayout4 = this.anchorInfoContainer;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorInfoContainer");
        } else {
            linearLayout = linearLayout4;
        }
        if (state.getShowLivePendantInfo()) {
            iLIZIZ = DimensUtilKt.LIZIZ(22);
        }
        linearLayout.setTranslationY(-iLIZIZ);
    }
}

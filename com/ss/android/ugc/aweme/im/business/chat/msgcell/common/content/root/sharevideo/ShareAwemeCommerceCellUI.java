package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C1720520ulT;
import X.C1732780v5F;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeCommerceCellUI extends AbsCellUI<ShareAwemeCommerceState> {
    public C1732780v5F commerceBottomViewStub;
    public SmartImageView coverView;
    public View mCoverAndShoot;
    public ViewStub mViewStub;

    private final void modifyCardHeight() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.lb5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final void updateUiForNormal() {
        RoundingParams roundingParams;
        SmartImageView smartImageView = this.coverView;
        if (smartImageView != null) {
            smartImageView.setBackgroundResource(R.drawable.im_video_loading_background_with_icon_opt);
            float fDp2px = UnitUtils.dp2px(12.0d);
            GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
            if (hierarchy != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
                roundingParams.setCornersRadius(fDp2px);
                GenericDraweeHierarchy hierarchy2 = smartImageView.getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setRoundingParams(roundingParams);
                }
            }
        }
    }

    private final void updateUiForShoot() {
        RoundingParams roundingParams;
        SmartImageView smartImageView = this.coverView;
        if (smartImageView != null) {
            smartImageView.setBackgroundResource(R.drawable.im_video_loading_background_for_shoot);
            float fDp2px = UnitUtils.dp2px(12.0d);
            GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
            if (hierarchy != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
                roundingParams.setCornersRadii(fDp2px, fDp2px, 0.0f, 0.0f);
                GenericDraweeHierarchy hierarchy2 = smartImageView.getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setRoundingParams(roundingParams);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1c1f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new ViewGroup.LayoutParams(-1, -2));
        this.mViewStub = viewStub;
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareAwemeCommerceState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareAwemeCommerceState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShareAwemeContent() == null) {
            C1732780v5F c1732780v5F = this.commerceBottomViewStub;
            if (c1732780v5F != null) {
                c1732780v5F.setVisibility(8);
            }
            updateUiForNormal();
            return;
        }
        if (this.commerceBottomViewStub == null) {
            ViewStub viewStub = this.mViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                viewStub = null;
            }
            this.commerceBottomViewStub = new C1732780v5F(viewStub);
        }
        if (this.coverView == null) {
            this.coverView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e33);
        }
        C1732780v5F c1732780v5F2 = this.commerceBottomViewStub;
        if (c1732780v5F2 != null) {
            c1732780v5F2.setVisibility(0);
        }
        C1732780v5F c1732780v5F3 = this.commerceBottomViewStub;
        if (c1732780v5F3 != null) {
            c1732780v5F3.LIZJ(state.getMsg(), state.getShareAwemeContent());
        }
        updateUiForShoot();
        if (this.mCoverAndShoot == null) {
            this.mCoverAndShoot = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.fai);
        }
        View view = this.mCoverAndShoot;
        if (view != null) {
            view.setBackground(AppCompatResources.getDrawable(getMHolderContext().getContext(), R.drawable.im_bg_msg_card_wallpaper_mask));
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(this.mCoverAndShoot);
        modifyCardHeight();
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C1720520ulT;
import X.C1732800v5H;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeShootCellUI extends AbsCellUI<ShareAwemeShootState> {
    public SmartImageView coverView;
    public View mCoverAndShoot;
    public ViewStub mViewStub;
    public C1732800v5H shootBottomViewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_1_res_0x7f0a4c5a;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(ShareAwemeShootCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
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
        viewStub.setLayoutResource(R.layout.__res_0x7f0d19d0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new ViewGroup.LayoutParams(-2, DuxUnitExtensionKt.LJIIIIZZ(40)));
        this.mViewStub = viewStub;
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareAwemeShootState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareAwemeShootState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShareAwemeContent() == null) {
            C1732800v5H c1732800v5H = this.shootBottomViewStub;
            if (c1732800v5H != null) {
                c1732800v5H.setVisibility(8);
            }
            updateUiForNormal();
            return;
        }
        if (this.shootBottomViewStub == null) {
            ViewStub viewStub = this.mViewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                viewStub = null;
            }
            this.shootBottomViewStub = new C1732800v5H(viewStub);
        }
        if (this.coverView == null) {
            this.coverView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.e33);
        }
        C1732800v5H c1732800v5H2 = this.shootBottomViewStub;
        if (c1732800v5H2 != null) {
            c1732800v5H2.setVisibility(0);
        }
        C1732800v5H c1732800v5H3 = this.shootBottomViewStub;
        if (c1732800v5H3 != null) {
            c1732800v5H3.LIZJ(state.getMsg(), state.getShareAwemeContent(), getSessionInfo());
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
    }
}

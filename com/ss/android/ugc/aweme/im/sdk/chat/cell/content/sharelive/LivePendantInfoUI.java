package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C1748690vUu;
import X.C2234501CQz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LivePendantInfoUI extends AbsCellUI<LivePendantInfoState> {
    public LinearLayout anchorInfoContainer;
    public AvatarImageView avatarIv;
    public ViewSwitcher bottomPendantInfoSwitcher;
    public DuxTextView nameTv;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b_s_res_0x7f0a12ba;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        LivePendantInfoCellLogic livePendantInfoCellLogic;
        super.onDetachedFromWindow();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (livePendantInfoCellLogic = (LivePendantInfoCellLogic) cellInteractLIZ.LJIJI(LivePendantInfoCellLogic.class)) != null) {
            livePendantInfoCellLogic.cancelPendantInfoSyncShow();
        }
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b_s_res_0x7f0a12ba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.anchorInfoContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b_t_res_0x7f0a12bb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.bottomPendantInfoSwitcher = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16c8, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LivePendantInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LivePendantInfoState state, int i, List<? extends Object> payloads) {
        LiveAnchorInfoCellLogic liveAnchorInfoCellLogic;
        List<String> urls;
        List<String> urls2;
        List<String> urls3;
        String str;
        List<String> urls4;
        LiveAnchorInfoCellLogic liveAnchorInfoCellLogic2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LinearLayout linearLayout = null;
        ViewSwitcher viewSwitcher = null;
        str = null;
        String str2 = null;
        if (state.getCanShow() && !state.getPreViewEnd()) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (liveAnchorInfoCellLogic2 = (LiveAnchorInfoCellLogic) cellInteractLIZ.LJIJI(LiveAnchorInfoCellLogic.class)) != null) {
                liveAnchorInfoCellLogic2.setShowLivePendantInfo(true);
            }
            LinearLayout linearLayout2 = this.anchorInfoContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorInfoContainer");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            if (state.getNeedAnim()) {
                ViewSwitcher viewSwitcher2 = this.bottomPendantInfoSwitcher;
                if (viewSwitcher2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomPendantInfoSwitcher");
                    viewSwitcher2 = null;
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSwitcher2.getNextView(), R.id.b_u_res_0x7f0a12bc)).setText(state.getChatGroupExtendData().getText());
                ViewSwitcher viewSwitcher3 = this.bottomPendantInfoSwitcher;
                if (viewSwitcher3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomPendantInfoSwitcher");
                    viewSwitcher3 = null;
                }
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSwitcher3.getNextView(), R.id.b_r_res_0x7f0a12b9);
                IImageModel icon = state.getChatGroupExtendData().getIcon();
                if (icon != null && (urls3 = icon.getUrls()) != null && C1748690vUu.LIZIZ(urls3)) {
                    IImageModel icon2 = state.getChatGroupExtendData().getIcon();
                    if (icon2 != null && (urls4 = icon2.getUrls()) != null) {
                        str = urls4.get(0);
                    } else {
                        str = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) str);
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(smartImageView);
                    lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
                }
                ViewSwitcher viewSwitcher4 = this.bottomPendantInfoSwitcher;
                if (viewSwitcher4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomPendantInfoSwitcher");
                } else {
                    viewSwitcher = viewSwitcher4;
                }
                viewSwitcher.showNext();
                return;
            }
            ViewSwitcher viewSwitcher5 = this.bottomPendantInfoSwitcher;
            if (viewSwitcher5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPendantInfoSwitcher");
                viewSwitcher5 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSwitcher5.getCurrentView(), R.id.b_u_res_0x7f0a12bc)).setText(state.getChatGroupExtendData().getText());
            ViewSwitcher viewSwitcher6 = this.bottomPendantInfoSwitcher;
            if (viewSwitcher6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPendantInfoSwitcher");
                viewSwitcher6 = null;
            }
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewSwitcher6.getCurrentView(), R.id.b_r_res_0x7f0a12b9);
            IImageModel icon3 = state.getChatGroupExtendData().getIcon();
            if (icon3 == null || (urls = icon3.getUrls()) == null || !C1748690vUu.LIZIZ(urls)) {
                return;
            }
            IImageModel icon4 = state.getChatGroupExtendData().getIcon();
            if (icon4 != null && (urls2 = icon4.getUrls()) != null) {
                str2 = urls2.get(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) str2);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2.into(smartImageView2);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2.display();
            return;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null && (liveAnchorInfoCellLogic = (LiveAnchorInfoCellLogic) cellInteractLIZ2.LJIJI(LiveAnchorInfoCellLogic.class)) != null) {
            liveAnchorInfoCellLogic.setShowLivePendantInfo(false);
        }
        LinearLayout linearLayout3 = this.anchorInfoContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorInfoContainer");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(8);
    }
}

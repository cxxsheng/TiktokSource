package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop;

import X.C05I4;
import X.C0MFH;
import X.C15ZV;
import X.C1746200vQt;
import X.C2234501CQz;
import X.C555440Ljf;
import X.InterfaceC1849290y7A;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharegoodsshop.ShareGoodsShopCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodsShopCellUI extends ShareBaseCellUI<ShareGoodsShopState> {
    public ShareGoodWindowV3Content currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String ecomShareTrackParams;
        super.onAttachedToWindow();
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            ShareGoodWindowV3Content shareGoodWindowV3Content = this.currentContent;
            if (shareGoodWindowV3Content != null) {
                ecomShareTrackParams = shareGoodWindowV3Content.getEcomShareTrackParams();
            } else {
                ecomShareTrackParams = null;
            }
            platformAbility.getShopping().LJIL();
            int conversationType = currentMessage.getConversationType();
            String conversationId = currentMessage.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "shop", conversationId);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MVZ
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                ShareGoodsShopCellUI shareGoodsShopCellUI;
                ShareGoodWindowV3Content shareGoodWindowV3Content;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Message currentMessage = this.a.getCurrentMessage();
                if (currentMessage != null && (shareGoodWindowV3Content = (shareGoodsShopCellUI = this.a).currentContent) != null) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    InterfaceC1849290y7A shopping = platformAbility.getShopping();
                    String ecomShareTrackParams = shareGoodWindowV3Content.getEcomShareTrackParams();
                    platformAbility.getShopping().LJIL();
                    int conversationType = currentMessage.getConversationType();
                    String conversationId = currentMessage.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    shopping.LJI(conversationType, ecomShareTrackParams, "shop", null, conversationId);
                    InterfaceC1849290y7A shopping2 = platformAbility.getShopping();
                    String url = shareGoodsShopCellUI.getUrl(shareGoodWindowV3Content);
                    String ecomShareTrackParams2 = shareGoodWindowV3Content.getEcomShareTrackParams();
                    platformAbility.getShopping().LJIL();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(shopping2.LJIIIZ(currentMessage.getConversationType(), Long.valueOf(currentMessage.getSender()), url, ecomShareTrackParams2, "shop"))));
                }
            }
        });
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
    }

    public final String getUrl(ShareGoodWindowV3Content originContent) {
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(originContent, "originContent");
        C15ZV c15zv = new C15ZV();
        c15zv.LIZIZ = "goods/store/";
        String secShopId = originContent.getSecShopId();
        String str2 = "";
        if (secShopId == null) {
            secShopId = "";
        }
        c15zv.LIZ("sec_shop_id", secShopId);
        String entranceLocation = originContent.getEntranceLocation();
        if (entranceLocation != null) {
            str2 = entranceLocation;
        }
        c15zv.LIZ("entrance_location", str2);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getShopping().LJIIJ()) {
            platformAbility.getShopping().LJIILJJIL();
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null && (ext = currentMessage.getExt()) != null) {
                str = ext.get("a:bcm");
            } else {
                str = null;
            }
            c15zv.LIZ("bcm", str);
        }
        return c15zv.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareGoodsShopState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareGoodsShopState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareGoodsShopState state, int i, List<? extends Object> payloads) {
        GenericDraweeHierarchy hierarchy;
        Context context;
        String name;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareGoodsShopCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        DmtTextView titleView = getTitleView();
        UrlModel avatar = null;
        if (titleView != null) {
            Locale locale = Locale.getDefault();
            DmtTextView titleView2 = getTitleView();
            if (titleView2 == null || (context = titleView2.getContext()) == null) {
                context = getItemView().getContext();
            }
            String string = context.getString(R.string.__res_0x7f114069);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            ShareGoodWindowV3Content shareGoodWindowV3Content = this.currentContent;
            if (shareGoodWindowV3Content != null) {
                name = shareGoodWindowV3Content.getName();
            } else {
                name = null;
            }
            objArr[0] = name;
            String str = String.format(locale, string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            titleView.setText(str);
        }
        DmtTextView descView = getDescView();
        if (descView != null) {
            descView.setVisibility(0);
            descView.setText(R.string.__res_0x7f114068);
        }
        RemoteImageView iconView = getIconView();
        if (iconView != null && (hierarchy = iconView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
        }
        C1746200vQt prePictureData = state.getPrePictureData();
        if (prePictureData != null) {
            ImFrescoHelper.LJIIIZ(prePictureData, getIconView(), null, null, null, false);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
        ShareGoodWindowV3Content shareGoodWindowV3Content2 = this.currentContent;
        if (shareGoodWindowV3Content2 != null) {
            avatar = shareGoodWindowV3Content2.getAvatar();
        }
        c555440Ljf.LIZ.setUrlModel(avatar);
        c555440Ljf.LIZ("cause_ShareGoodsShopViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }
}

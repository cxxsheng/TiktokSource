package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallenge;

import X.C05I4;
import X.C0MFH;
import X.C0MYS;
import X.C0MZ8;
import X.C1746200vQt;
import X.C1HGM;
import X.C2234501CQz;
import X.C555440Ljf;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareChallengeCellUI extends AbsCellUI<ShareChallengeState> {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareChallengeContent currentContent;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView img1View;
    public RemoteImageView img2View;
    public RemoteImageView img3View;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void updateContentBg() {
        Message message = this.currentMessage;
        boolean z = false;
        if (message != null && message.isSelf()) {
            z = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            Context context = dmtTextView.getContext();
            Intrinsics.checkNotNull(context);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.descView;
        if (dmtTextView2 != null) {
            Context context2 = dmtTextView2.getContext();
            Intrinsics.checkNotNull(context2);
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.fw7);
        this.img1View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li0);
        this.img2View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li1);
        this.img3View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.li2);
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.im_icon_share_challenge_default_opt);
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0MIf
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                String challengeId;
                String str;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                ShareChallengeContent shareChallengeContent = this.a.currentContent;
                Boolean boolValueOf = null;
                if (shareChallengeContent != null) {
                    challengeId = shareChallengeContent.getChallengeId();
                } else {
                    challengeId = null;
                }
                ShareChallengeContent shareChallengeContent2 = this.a.currentContent;
                if (shareChallengeContent2 != null) {
                    boolValueOf = Boolean.valueOf(shareChallengeContent2.isCommerce());
                }
                if (challengeId != null && boolValueOf != null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://challenge/detail/");
                    sb.append(challengeId);
                    C16ET c16etLIZ = C1726060uuP.LIZ(StringBuilderCache.release(sb), "share_challenge");
                    if (boolValueOf.booleanValue()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    c16etLIZ.LIZJ.putExtra("is_commerce", str);
                    c16etLIZ.LIZJ.putExtra("enter_from", "chat");
                    c16etLIZ.LIZJ.putExtra("process_id", string);
                    c16etLIZ.LIZIZ();
                    new C1854550yFe();
                    C1854550yFe.LJIJJ(challengeId, sessionInfo.getSingleChatFromUserId(), sessionInfo.getConversationId());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareChallengeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareChallengeState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        UrlModel urlModel;
        UrlModel urlModel2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMessage();
        this.currentContent = state.getContent();
        updateContentBg();
        ShareChallengeContent shareChallengeContent = this.currentContent;
        if (shareChallengeContent != null) {
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setText(shareChallengeContent.getTitle());
            }
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 != null) {
                String string = getItemView().getContext().getResources().getString(R.string.__res_0x7f113c14);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGM.LIZ(shareChallengeContent.getUserCount())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView3.setText(str);
            }
            List<C1746200vQt> preloadPicData = state.getPreloadPicData();
            if (preloadPicData != null && preloadPicData.size() > 2) {
                ImFrescoHelper.LJIIIZ(preloadPicData.get(0), this.img1View, null, null, null, false);
                ImFrescoHelper.LJIIIZ(preloadPicData.get(1), this.img2View, null, null, null, false);
                ImFrescoHelper.LJIIIZ(preloadPicData.get(2), this.img3View, null, null, null, false);
                return;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.img1View);
            List<UrlModel> coverUrl = shareChallengeContent.getCoverUrl();
            UrlModel urlModel3 = null;
            if (coverUrl != null) {
                urlModel = coverUrl.get(0);
            } else {
                urlModel = null;
            }
            c555440Ljf.LIZ.setUrlModel(urlModel);
            c555440Ljf.LIZ("cause_ShareChallengeCellHolder1");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.img2View);
            List<UrlModel> coverUrl2 = shareChallengeContent.getCoverUrl();
            if (coverUrl2 != null) {
                urlModel2 = coverUrl2.get(1);
            } else {
                urlModel2 = null;
            }
            c555440Ljf2.LIZ.setUrlModel(urlModel2);
            c555440Ljf2.LIZ("cause_ShareChallengeCellHolder2");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            C555440Ljf c555440Ljf3 = new C555440Ljf(this.img3View);
            List<UrlModel> coverUrl3 = shareChallengeContent.getCoverUrl();
            if (coverUrl3 != null) {
                urlModel3 = coverUrl3.get(2);
            }
            c555440Ljf3.LIZ.setUrlModel(urlModel3);
            c555440Ljf3.LIZ("cause_ShareChallengeCellHolder3");
            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
        }
    }
}

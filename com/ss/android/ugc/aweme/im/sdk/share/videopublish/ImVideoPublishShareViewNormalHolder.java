package com.ss.android.ugc.aweme.im.sdk.share.videopublish;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImVideoPublishShareViewNormalHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int h = 0;
    public final SharePanelViewModel a;
    public final DmtTextView b;
    public final AvatarImageView c;
    public final ImageView d;
    public final ImageView e;
    public IMContact f;
    public boolean g;

    public final void i2() {
        IMContact iMContact = this.f;
        boolean z = false;
        if (iMContact instanceof IMUser) {
            SharePanelViewModel sharePanelViewModel = this.a;
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            String secUid = iMContact.getSecUid();
            sharePanelViewModel.getClass();
            Long lLJ = SharePanelViewModel.LJ(secUid);
            if (lLJ != null && lLJ.longValue() > 0) {
                Pair<Boolean, String> pairLJJIFFI = UserActiveStatusManager.LJJIFFI(lLJ.longValue());
                if (pairLJJIFFI.getFirst().booleanValue()) {
                    this.d.setVisibility(0);
                    this.d.requestLayout();
                } else {
                    this.d.setVisibility(8);
                }
                new Triple(pairLJJIFFI.getFirst(), pairLJJIFFI.getSecond(), Boolean.FALSE);
                return;
            }
            this.d.setVisibility(8);
            return;
        }
        if (!(iMContact instanceof IMConversation)) {
            return;
        }
        SharePanelViewModel sharePanelViewModel2 = this.a;
        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
        String conversationId = ((IMConversation) iMContact).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        sharePanelViewModel2.getClass();
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SHARE_PULL, conversationId);
        if (groupActiveInfoLJIIIZ != null && groupActiveInfoLJIIIZ.getOnline()) {
            this.d.setVisibility(0);
            this.d.requestLayout();
        } else {
            this.d.setVisibility(8);
        }
        if (groupActiveInfoLJIIIZ == null) {
            return;
        }
        String toastContent = groupActiveInfoLJIIIZ.getToastContent();
        if (this.d.getVisibility() == 0) {
            z = true;
        }
        new Triple(Boolean.valueOf(z), toastContent, Boolean.TRUE);
    }

    public final void h2(int i) {
        int i2;
        SharePanelViewModel sharePanelViewModel = this.a;
        if (!sharePanelViewModel.f10869m && i == 0) {
            IMContact iMContact = this.f;
            if (iMContact != null) {
                sharePanelViewModel.LJI(iMContact, true, 0);
            }
            this.e.setImageResource(R.drawable.im_ic_member_default_selected);
            return;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(sharePanelViewModel.LIZJ(), this.f);
        this.g = zContains;
        ImageView imageView = this.e;
        if (zContains) {
            i2 = R.drawable.im_ic_selected_red;
        } else {
            i2 = R.drawable.im_ic_member_unselected_light;
        }
        imageView.setImageResource(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImVideoPublishShareViewNormalHolder(View itemView, SharePanelViewModel viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.le1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.let);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.le2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS50S0100000_13(this, 192));
        ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13(itemView, this, 46);
        viewModel.getClass();
        ((Set) viewModel.k.getValue()).add(aLambdaS538S0200000_13);
    }
}

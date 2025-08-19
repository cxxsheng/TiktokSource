package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharecoupon;

import X.C05I4;
import X.C0FQE;
import X.C0MFH;
import X.C1866710yZG;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C570350MIk;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCouponCellUI extends ShareBaseCellUI<ShareCouponState> {
    public final C570350MIk contentClickListener = new C0MFH() { // from class: X.0MIk
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            String activityId;
            String couponId;
            String strLIZ;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            try {
                ShareCouponContent shareCouponContent = this.a.currentContent;
                if (shareCouponContent == null) {
                    return;
                }
                String poiId = shareCouponContent.getPoiId();
                ShareCouponContent shareCouponContent2 = this.a.currentContent;
                String string = null;
                if (shareCouponContent2 != null) {
                    activityId = shareCouponContent2.getActivityId();
                } else {
                    activityId = null;
                }
                ShareCouponContent shareCouponContent3 = this.a.currentContent;
                if (shareCouponContent3 != null) {
                    couponId = shareCouponContent3.getCouponId();
                } else {
                    couponId = null;
                }
                Message currentMessage = this.a.getCurrentMessage();
                if (currentMessage != null && currentMessage.isSelf()) {
                    Message currentMessage2 = this.a.getCurrentMessage();
                    if (currentMessage2 != null) {
                        strLIZ = Long.valueOf(currentMessage2.getSender()).toString();
                    } else {
                        strLIZ = null;
                    }
                    string = C0FQE.LIZ();
                    string.toString();
                } else {
                    strLIZ = C0FQE.LIZ();
                    strLIZ.toString();
                    Message currentMessage3 = this.a.getCurrentMessage();
                    if (currentMessage3 != null) {
                        string = Long.valueOf(currentMessage3.getSender()).toString();
                    }
                }
                HashMap map = new HashMap();
                map.put("enter_from", "chat");
                map.put("from_user_id", string);
                map.put("to_user_id", strLIZ);
                map.put("conversation_id", sessionInfo.getConversationId());
                map.put("poi_id", poiId);
                map.put("coupon_id", couponId);
                map.put("activity_id", activityId);
                C1866710yZG.LJFF("click_receive_coupon_inner", map);
                C15ZV c15zv = new C15ZV();
                c15zv.LIZIZ = "poi/";
                if (poiId == null) {
                    poiId = "";
                }
                c15zv.LIZ("id", poiId);
                c15zv.LIZ("enter_from", "chat");
                c15zv.LIZ("to_user_id", strLIZ);
                c15zv.LIZ("from_user_id", string);
                if (activityId == null) {
                    activityId = "";
                }
                c15zv.LIZ("attached_activity_id", activityId);
                if (couponId == null) {
                    couponId = "";
                }
                c15zv.LIZ("coupon_id", couponId);
                c15zv.LIZ("enter_method", "click_poi_coupon");
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(c15zv.LIZIZ())));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharebase.sharecoupon.ShareCouponCellUI$contentClickListener$1", "onContentViewClick", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    };
    public ShareCouponContent currentContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    private final void onClickListener() {
        getMHolderContext().LIZIZ(getAlphaAnimTouchHandle());
        getMHolderContext().LIZLLL(this.contentClickListener);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19c9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final void mobShowCouponInner(ShareCouponContent shareCouponContent, boolean z) {
        String strLIZ;
        String string;
        String conversationId;
        String str = "";
        if (z) {
            Message currentMessage = getCurrentMessage();
            if (currentMessage == null || (strLIZ = Long.valueOf(currentMessage.getSender()).toString()) == null) {
                strLIZ = "";
            }
            string = C0FQE.LIZ();
            string.toString();
        } else {
            strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            Message currentMessage2 = getCurrentMessage();
            if (currentMessage2 == null || (string = Long.valueOf(currentMessage2.getSender()).toString()) == null) {
                string = "";
            }
        }
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("from_user_id", string);
        Message currentMessage3 = getCurrentMessage();
        if (currentMessage3 == null || (conversationId = currentMessage3.getConversationId()) == null) {
            conversationId = "";
        }
        map.put("conversation_id", conversationId);
        map.put("to_user_id", strLIZ);
        String poiId = shareCouponContent.getPoiId();
        if (poiId == null) {
            poiId = "";
        }
        map.put("poi_id", poiId);
        String couponId = shareCouponContent.getCouponId();
        if (couponId == null) {
            couponId = "";
        }
        map.put("coupon_id", couponId);
        String activityId = shareCouponContent.getActivityId();
        if (activityId != null) {
            str = activityId;
        }
        map.put("activity_id", str);
        C1866710yZG.LJFF("show_receive_coupon_inner", map);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(ShareBaseCellState shareBaseCellState, int i, List list) {
        onBindState((ShareCouponState) shareBaseCellState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShareCouponState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareCouponState state, int i, List<? extends Object> payloads) {
        String poiName;
        String couponDesc;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((ShareCouponCellUI) state, i, payloads);
        setCurrentMessage(state.getMsg());
        this.currentContent = state.getContent();
        DmtTextView titleView = getTitleView();
        UrlModel merchantIconUrl = null;
        if (titleView != null) {
            ShareCouponContent shareCouponContent = this.currentContent;
            if (shareCouponContent != null) {
                couponDesc = shareCouponContent.getCouponDesc();
            } else {
                couponDesc = null;
            }
            titleView.setText(couponDesc);
        }
        DmtTextView descView = getDescView();
        boolean z = false;
        if (descView != null) {
            descView.setVisibility(0);
        }
        DmtTextView descView2 = getDescView();
        if (descView2 != null) {
            ShareCouponContent shareCouponContent2 = this.currentContent;
            if (shareCouponContent2 != null) {
                poiName = shareCouponContent2.getPoiName();
            } else {
                poiName = null;
            }
            descView2.setText(poiName);
        }
        DmtTextView tagView = getTagView();
        if (tagView != null) {
            tagView.setText(R.string.__res_0x7f113db2);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(getIconView());
        ShareCouponContent shareCouponContent3 = this.currentContent;
        if (shareCouponContent3 != null) {
            merchantIconUrl = shareCouponContent3.getMerchantIconUrl();
        }
        c555440Ljf.LIZ.setUrlModel(merchantIconUrl);
        c555440Ljf.LIZ("cause_ShareCouponCellHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        ShareCouponContent shareCouponContent4 = this.currentContent;
        if (shareCouponContent4 != null) {
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null && currentMessage.isSelf()) {
                z = true;
            }
            mobShowCouponInner(shareCouponContent4, z);
        }
        onClickListener();
    }
}

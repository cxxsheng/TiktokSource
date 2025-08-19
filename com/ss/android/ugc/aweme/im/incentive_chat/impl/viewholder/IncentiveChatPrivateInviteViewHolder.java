package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import X.AbstractC1855290yGq;
import X.C0CVV;
import X.C0FQE;
import X.C11A6;
import X.C1705200uMl;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C1854550yFe;
import X.C1854570yFg;
import X.C1855070yGU;
import X.C1855830yHi;
import X.C2396851IlU;
import X.C3217016m;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveInvalidReason;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.AbImIncentiveTextFromServer;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveMsgCardSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes50.dex */
public final class IncentiveChatPrivateInviteViewHolder extends C2396851IlU<C1705200uMl> {
    public String U4;
    public String V4;
    public final IncentiveChatServiceLogic W4;
    public final AObjectS171S0100000_34 X4;
    public Disposable Y4;
    public C1855830yHi Z4;
    public IncentiveContent a5;
    public final Lazy b5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return !w4();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        if (w4()) {
            return false;
        }
        return super.K2();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final float M2() {
        if (w4()) {
            return 0.5f;
        }
        return super.M2();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int S2() {
        if (w4()) {
            return 8;
        }
        return -1;
    }

    public final void B4() {
        p4("Invitecard_Cancel", null);
        this.V4 = "cancel";
        G4("invalid", "Invitecard_Cancel");
        this.U4 = "invalid";
        K4(false);
    }

    public final void E4() {
        p4("Invitecard_Approved", null);
        this.V4 = "";
        G4("accepted", "Invitecard_Approved");
        this.U4 = "accepted";
        K4(false);
    }

    public final void F4() {
        p4("Invitecard_Expire", null);
        this.V4 = "expire";
        G4("invalid", "Invitecard_Expire");
        this.U4 = "invalid";
        K4(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unbind();
        IncentiveChatServiceLogic incentiveChatServiceLogic = this.W4;
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.removeObserver(this.X4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w4() {
        IncentiveContent incentiveContent;
        DmtTextView dmtTextView;
        T t2 = this.v2;
        if (t2 != 0 && (incentiveContent = (IncentiveContent) t2.LIZIZ) != null && incentiveContent.fromBackFlow() && ((dmtTextView = this.R4) == null || dmtTextView.getVisibility() != 0)) {
            return true;
        }
        return false;
    }

    public final void y4() {
        p4("Invitecard_Exit", null);
        this.V4 = "expire";
        G4("invalid", "Invitecard_Exit");
        this.U4 = "invalid";
        K4(false);
    }

    public final void N4() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View view = this.Q4;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
                return;
            }
            return;
        }
        View view2 = this.Q4;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundResource(R.drawable.im_bg_incentive_chat_card);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C4() {
        boolean z;
        IncentiveContent incentiveContent;
        T t2 = this.v2;
        if (t2 != 0 && (incentiveContent = (IncentiveContent) t2.LIZIZ) != null && incentiveContent.getInviteCanCancel()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            p4("Invitecard_Inviting_Cancel", null);
        } else {
            p4("Invitecard_Inviting", null);
        }
        this.V4 = "";
        if (Z2().isSelf()) {
            G4("to_be_accepted", "Invitecard_Inviting");
            this.U4 = "to_be_accepted";
            K4(false);
        } else {
            G4("to_accept", "Invitecard_Inviting");
            this.U4 = "to_accept";
            K4(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_w_res_0x7f0ac454);
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2s);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2r);
        this.S4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._34__res_0x7f0ac348);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2q);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6f);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_4_res_0x7f0a9222);
        this.T4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mpa);
    }

    public final void M4(String str) {
        Message messageZ2 = Z2();
        if (messageZ2 != null) {
            messageZ2.addLocalExt("card_final_status", str);
            C1736770vBg.LJJII(messageZ2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    public final String H4(boolean z) {
        Message message;
        T t2 = this.v2;
        boolean z2 = false;
        if (t2 != 0 && (message = t2.LIZ) != null && message.isSelf()) {
            z2 = true;
        }
        if (z2) {
            if (!z) {
                return "receiver_quota_limit";
            }
        } else if (z) {
            return "receiver_quota_limit";
        }
        return "quota_limit";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatPrivateInviteViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = "";
        this.V4 = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.W4 = (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
        this.X4 = new AObjectS171S0100000_34(this, 125);
        this.b5 = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 42));
    }

    public final boolean J4(C1855830yHi c1855830yHi) {
        boolean z;
        boolean z2;
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (IMIncentiveMangoControlSettings.LIZ().LJ()) {
            DmtTextView dmtTextView = this.R4;
            if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            L4(c1855830yHi);
            DmtTextView dmtTextView2 = this.R4;
            if (dmtTextView2 != null && dmtTextView2.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                return false;
            }
            return true;
        }
        L4(c1855830yHi);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onInviteCancelEvent(C0CVV c0cvv) {
        String string;
        IncentiveContent incentiveContent;
        Long relationId;
        if (c0cvv == null) {
            return;
        }
        String str = c0cvv.LIZ;
        T t2 = this.v2;
        if (t2 != 0 && (incentiveContent = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
            string = relationId.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string)) {
            B4();
            M4("7");
        }
    }

    @Override // X.C2396851IlU
    public final void r4(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual("7", status)) {
            B4();
        } else {
            p4("Invitecard_Fallback", null);
            this.V4 = "expire";
            G4("invalid", "Invitecard_Fallback");
            this.U4 = "invalid";
            K4(false);
        }
        M4(status);
    }

    public final void K4(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.P4;
            if (duxTextView != null) {
                duxTextView.setTextColor(-1);
            }
            DuxTextView duxTextView2 = this.P4;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
            }
            DuxTextView duxTextView3 = this.P4;
            if (duxTextView3 != null) {
                duxTextView3.setEnabled(true);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.P4;
        if (duxTextView4 != null) {
            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView duxTextView5 = this.P4;
        if (duxTextView5 != null) {
            duxTextView5.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView6 = this.P4;
        if (duxTextView6 == null) {
            return;
        }
        duxTextView6.setEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2396851IlU
    public final void t4(String schema) {
        String str;
        String str2;
        String string;
        String str3;
        String string2;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveContent incentiveContent2;
        Long relationId2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        String str4 = this.U4;
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "click_location");
        if (queryParameterSafely == null) {
            queryParameterSafely = "open_chat_panel";
        }
        I4(this, false, str4, null, queryParameterSafely, 4);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        C1855830yHi c1855830yHi = this.Z4;
        String str5 = "";
        if (c1855830yHi == null || (str = c1855830yHi.LIZIZ) == null) {
            str = "";
        }
        builderBuildUpon.appendQueryParameter("relation_id", str);
        String str6 = "2";
        if (!conversationLJII.isSingleChat()) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
        }
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str2);
        builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        builderBuildUpon.appendQueryParameter("current_uid", C0FQE.LIZ());
        String strLJII = C11A6.LJII(conversationLJII);
        if (strLJII == null) {
            strLJII = "";
        }
        builderBuildUpon.appendQueryParameter("opposite_uid", strLJII);
        T t2 = this.v2;
        if (t2 == 0 || (incentiveContent2 = (IncentiveContent) t2.LIZIZ) == null || (relationId2 = incentiveContent2.getRelationId()) == null || (string = relationId2.toString()) == null) {
            string = "";
        }
        builderBuildUpon.appendQueryParameter("cur_relation_id", string);
        builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), builderBuildUpon.build().toString());
        C1855830yHi c1855830yHi2 = this.Z4;
        if (c1855830yHi2 == null || (str3 = c1855830yHi2.LIZIZ) == null) {
            str3 = "";
        }
        smartRouteBuildRoute.withParam("relation_id", str3);
        T t3 = this.v2;
        if (t3 == 0 || (incentiveContent = (IncentiveContent) t3.LIZIZ) == null || (relationId = incentiveContent.getRelationId()) == null || (string2 = relationId.toString()) == null) {
            string2 = "";
        }
        smartRouteBuildRoute.withParam("cur_relation_id", string2);
        if (conversationLJII.isSingleChat()) {
            str6 = ProfileManager.VERSION;
        }
        smartRouteBuildRoute.withParam(Scene.SCENE_SERVICE, str6);
        smartRouteBuildRoute.withParam("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        smartRouteBuildRoute.withParam("current_uid", C0FQE.LIZ());
        String strLJII2 = C11A6.LJII(conversationLJII);
        if (strLJII2 != null) {
            str5 = strLJII2;
        }
        smartRouteBuildRoute.withParam("opposite_uid", str5);
        smartRouteBuildRoute.withParam("skip_app_hot", "true");
        smartRouteBuildRoute.withParam("device_platform", "android");
        smartRouteBuildRoute.withParam("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    public final void L4(C1855830yHi c1855830yHi) {
        String str;
        Integer numValueOf;
        String string;
        IncentiveContent incentiveContent;
        Long relationId;
        Map<String, String> localExt;
        MutableLiveData<C1855830yHi> mutableLiveData;
        if (c1855830yHi == null) {
            IncentiveChatServiceLogic incentiveChatServiceLogic = this.W4;
            if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
                c1855830yHi = mutableLiveData.getValue();
            } else {
                c1855830yHi = null;
            }
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IncentiveChatPrivateInviteViewHolder updateByRelationData: relationId=");
            sb.append(c1855830yHi.LIZIZ);
            sb.append(", relationStatus=");
            sb.append(c1855830yHi.LIZ);
            sb.append(", selfNoQuote=");
            sb.append(c1855830yHi.LJ);
            sb.append(", otherNoQuote=");
            sb.append(c1855830yHi.LJFF);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        this.Z4 = c1855830yHi;
        if (!IncentiveChatEntranceSetting.LIZLLL()) {
            DmtTextView dmtTextView = this.R4;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            View view = this.Q4;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (C3217016m.LIZ()) {
            DmtTextView dmtTextView2 = this.R4;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            N4();
            View view2 = this.Q4;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            if (C2396851IlU.s4()) {
                DmtTextView dmtTextView3 = this.R4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(0);
                }
                View view3 = this.Q4;
                if (view3 == null) {
                    return;
                }
                view3.setVisibility(8);
                return;
            }
            DmtTextView dmtTextView4 = this.R4;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
            N4();
            View view4 = this.Q4;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        Message messageZ2 = Z2();
        if (messageZ2 != null && (localExt = messageZ2.getLocalExt()) != null) {
            str = localExt.get("card_final_status");
        } else {
            str = null;
        }
        if (str != null && str.length() > 0) {
            int iHashCode = str.hashCode();
            if (iHashCode != -359771092) {
                if (iHashCode != 49) {
                    if (iHashCode != 50) {
                        switch (iHashCode) {
                            case 52:
                                if (str.equals("4")) {
                                    p4("Invitecard_SelfNoQuota", null);
                                    this.V4 = H4(true);
                                    G4("invalid", "Invitecard_SelfNoQuota");
                                    this.U4 = "invalid";
                                    K4(false);
                                    return;
                                }
                                break;
                            case 53:
                                if (str.equals("5")) {
                                    F4();
                                    return;
                                }
                                break;
                            case 54:
                                if (str.equals("6")) {
                                    y4();
                                    return;
                                }
                                break;
                            case 55:
                                if (str.equals("7")) {
                                    B4();
                                    return;
                                }
                                break;
                        }
                    } else if (str.equals("2")) {
                        F4();
                        return;
                    }
                } else if (str.equals(ProfileManager.VERSION)) {
                    E4();
                    return;
                }
            } else if (str.equals("2147483647")) {
                p4("Invitecard_Fallback", null);
                this.V4 = "expire";
                G4("invalid", "Invitecard_Fallback");
                this.U4 = "invalid";
                K4(false);
                return;
            }
            y4();
            return;
        }
        if (c1855830yHi != null) {
            String str2 = c1855830yHi.LIZIZ;
            if (str2 != null) {
                T t2 = this.v2;
                if (t2 != 0 && (incentiveContent = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                    string = relationId.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(str2, string)) {
                    F4();
                    return;
                }
            }
            if (c1855830yHi != null && (numValueOf = Integer.valueOf(c1855830yHi.LIZ)) != null) {
                if (numValueOf.intValue() == 2) {
                    E4();
                    return;
                }
                if (numValueOf.intValue() == 4) {
                    y4();
                    M4("6");
                    return;
                }
                if (numValueOf.intValue() == 3) {
                    if (IncentiveInvalidReason.INVITE_CANCEL.getKey() == c1855830yHi.LJIIIZ) {
                        B4();
                        M4("7");
                        return;
                    } else {
                        F4();
                        M4("2");
                        return;
                    }
                }
                if (numValueOf.intValue() == 5) {
                    F4();
                    M4("2");
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    if (c1855830yHi.LJ) {
                        p4("Invitecard_SelfNoQuota", null);
                        this.V4 = H4(true);
                        G4("invalid", "Invitecard_SelfNoQuota");
                        this.U4 = "invalid";
                        K4(false);
                        return;
                    }
                    if (c1855830yHi.LJFF) {
                        p4("Invitecard_PeerNoQuota", null);
                        this.V4 = H4(false);
                        G4("invalid", "Invitecard_PeerNoQuota");
                        this.U4 = "invalid";
                        K4(false);
                        return;
                    }
                    if (c1855830yHi.LIZLLL == 2) {
                        E4();
                        return;
                    } else {
                        C4();
                        return;
                    }
                }
                if (numValueOf.intValue() == 0) {
                    if (C3217016m.LIZ() && C2396851IlU.s4()) {
                        AbstractC1855290yGq abstractC1855290yGqLIZ = C1855070yGU.LIZIZ.LJI().LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("invitecard_");
                        sb2.append(abstractC1855290yGqLIZ.LIZ());
                        p4(StringBuilderCache.release(sb2), (C1854570yFg) ((LinkedHashMap) IncentiveMsgCardSetting.LIZIZ()).get("invitecard_other_reason"));
                        this.V4 = abstractC1855290yGqLIZ.LIZ();
                        G4("invalid", null);
                        this.U4 = "invalid";
                        K4(false);
                        return;
                    }
                    C4();
                    return;
                }
            }
        }
        C4();
    }

    public final void G4(String str, String str2) {
        if (!Intrinsics.areEqual(this.U4, str)) {
            I4(this, true, str, str2, null, 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIc
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2396851IlU, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: x4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void r2(C1705200uMl item, int i, List<Object> payloads) {
        IncentiveChatServiceLogic incentiveChatServiceLogic;
        MutableLiveData<C1855830yHi> mutableLiveData;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        IncentiveContent incentiveContent = (IncentiveContent) item.LIZIZ;
        if (incentiveContent == null) {
            return;
        }
        this.a5 = incentiveContent;
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS73S0100000_36(this, 32));
        }
        if (J4(null)) {
            super.r2(item, i, payloads);
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveChatServiceLogic = this.W4) != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.observe(lifecycleOwner, this.X4);
        }
    }

    public static void I4(IncentiveChatPrivateInviteViewHolder incentiveChatPrivateInviteViewHolder, boolean z, String status, String str, String str2, int i) {
        String strValueOf;
        String str3;
        String string;
        Long relationId;
        String str4;
        String string2;
        Long relationId2;
        C1854570yFg c1854570yFg;
        IncentiveContent incentiveContent;
        Map<String, C1854570yFg> singleIncentiveCardConfig;
        String location = str2;
        String str5 = null;
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            location = "accepted_button";
        }
        incentiveChatPrivateInviteViewHolder.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String curUserId = platformAbility.getAccount().getCurUserId();
        String curUserId2 = (String) incentiveChatPrivateInviteViewHolder.b5.getValue();
        if (!incentiveChatPrivateInviteViewHolder.Z2().isSelf()) {
            curUserId2 = platformAbility.getAccount().getCurUserId();
            strValueOf = String.valueOf(incentiveChatPrivateInviteViewHolder.b5.getValue());
        } else {
            strValueOf = curUserId;
        }
        if (z) {
            if (AbImIncentiveTextFromServer.LIZ() && str != null) {
                BaseContent baseContent = incentiveChatPrivateInviteViewHolder.C1;
                if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null && (singleIncentiveCardConfig = incentiveContent.getSingleIncentiveCardConfig()) != null) {
                    c1854570yFg = singleIncentiveCardConfig.get(str);
                } else {
                    c1854570yFg = null;
                }
                C1854550yFe.LJLIIL(str, c1854570yFg);
            }
            String str6 = incentiveChatPrivateInviteViewHolder.V4;
            C1855830yHi c1855830yHi = incentiveChatPrivateInviteViewHolder.Z4;
            if (c1855830yHi != null) {
                str4 = c1855830yHi.LJI;
            } else {
                str4 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str4, curUserId);
            IncentiveContent incentiveContent2 = incentiveChatPrivateInviteViewHolder.a5;
            if (incentiveContent2 != null && (relationId2 = incentiveContent2.getRelationId()) != null) {
                string2 = relationId2.toString();
            } else {
                string2 = null;
            }
            C1855830yHi c1855830yHi2 = incentiveChatPrivateInviteViewHolder.Z4;
            if (c1855830yHi2 != null) {
                str5 = c1855830yHi2.LIZIZ;
            }
            C1854550yFe.LJLIIIL("invite", curUserId2, strValueOf, status, str6, zAreEqual, !Intrinsics.areEqual(string2, str5));
            return;
        }
        String str7 = incentiveChatPrivateInviteViewHolder.V4;
        C1855830yHi c1855830yHi3 = incentiveChatPrivateInviteViewHolder.Z4;
        if (c1855830yHi3 != null) {
            str3 = c1855830yHi3.LJI;
        } else {
            str3 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(str3, curUserId);
        IncentiveContent incentiveContent3 = incentiveChatPrivateInviteViewHolder.a5;
        if (incentiveContent3 != null && (relationId = incentiveContent3.getRelationId()) != null) {
            string = relationId.toString();
        } else {
            string = null;
        }
        C1855830yHi c1855830yHi4 = incentiveChatPrivateInviteViewHolder.Z4;
        if (c1855830yHi4 != null) {
            str5 = c1855830yHi4.LIZIZ;
        }
        C1854550yFe.LJLI("invite", zAreEqual2, !Intrinsics.areEqual(string, str5), curUserId2, strValueOf, status, str7, location);
    }
}

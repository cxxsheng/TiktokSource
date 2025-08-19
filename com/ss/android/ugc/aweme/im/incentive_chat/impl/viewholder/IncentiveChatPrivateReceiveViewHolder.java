package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import X.C0FF8;
import X.C0FQE;
import X.C0MM5;
import X.C11A6;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1746200vQt;
import X.C1854550yFe;
import X.C1854570yFg;
import X.C1855830yHi;
import X.C2396851IlU;
import X.C575070MaE;
import X.C577040MdP;
import X.InterfaceC1709500uTh;
import Y.ACListenerS46S0200000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.AbImIncentiveTextFromServer;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IncentiveChatPrivateReceiveViewHolder extends C2396851IlU<C0MM5> {
    public RemoteImageView U4;
    public RemoteImageView V4;
    public String W4;
    public String X4;
    public C1855830yHi Y4;
    public IncentiveContent Z4;
    public final IncentiveChatServiceLogic a5;
    public final AObjectS171S0100000_34 b5;
    public final Lazy c5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unbind();
        IncentiveChatServiceLogic incentiveChatServiceLogic = this.a5;
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.removeObserver(this.b5);
        }
    }

    public final void B4() {
        p4("OutSite_Expire", null);
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            duxTextView.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView2 = this.P4;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setEnabled(false);
        }
        this.X4 = "expire";
        C4("invalid", "OutSite_Expire");
        this.W4 = "invalid";
    }

    public final void G4() {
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

    public final void x4() {
        p4("Approvecard_Approve", null);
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
        }
        this.X4 = "";
        C4("accepted", "Approvecard_Approve");
        this.W4 = "accepted";
    }

    public final void y4() {
        p4("Approvecard_Exit", null);
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            duxTextView.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView2 = this.P4;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setEnabled(false);
        }
        this.X4 = "expire";
        C4("invalid", "Approvecard_Exit");
        this.W4 = "invalid";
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
        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onc);
        this.V4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_g_res_0x7f0a918d);
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2s);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2r);
        this.S4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._34__res_0x7f0ac348);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2q);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6f);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_4_res_0x7f0a9222);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatPrivateReceiveViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.W4 = "";
        this.X4 = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a5 = (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
        this.b5 = new AObjectS171S0100000_34(this, 126);
        this.c5 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 823));
    }

    @Override // X.C2396851IlU
    public final void t4(String schema) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        E4(this, false, this.W4, null, "open_chat_panel", 4);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        C1855830yHi c1855830yHi = this.Y4;
        String str3 = "";
        if (c1855830yHi == null || (str = c1855830yHi.LIZIZ) == null) {
            str = "";
        }
        builderBuildUpon.appendQueryParameter("relation_id", str);
        if (conversationLJII.isSingleChat()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str2);
        builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        builderBuildUpon.appendQueryParameter("current_uid", C0FQE.LIZ());
        String strLJII = C11A6.LJII(conversationLJII);
        if (strLJII != null) {
            str3 = strLJII;
        }
        builderBuildUpon.appendQueryParameter("opposite_uid", str3);
        builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F4(X.C1855830yHi r15) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateReceiveViewHolder.F4(X.0yHi):void");
    }

    public final void C4(String str, String str2) {
        if (!Intrinsics.areEqual(this.W4, str)) {
            E4(this, true, str, str2, null, 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uId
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

    public final void v4(RemoteImageView remoteImageView, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "IncentiveChatInviteViewHolder-bindAvatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13((SimpleDraweeView) remoteImageView, 469));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2396851IlU, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: w4, reason: merged with bridge method [inline-methods] */
    public final void r2(C0MM5 item, int i, List<Object> payloads) {
        C1746200vQt c1746200vQt;
        C1746200vQt c1746200vQt2;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        MutableLiveData<C1855830yHi> mutableLiveData;
        IncentiveChatServiceLogic incentiveChatServiceLogic;
        MutableLiveData<C1855830yHi> mutableLiveData2;
        List<C1746200vQt> listLJIIJJI;
        List<C1746200vQt> listLJIIJJI2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        IncentiveContent incentiveContent = (IncentiveContent) item.LIZIZ;
        if (incentiveContent == null) {
            return;
        }
        this.Z4 = incentiveContent;
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        C1855830yHi value = null;
        if (c577040MdP != null && (listLJIIJJI2 = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI2);
        } else {
            c1746200vQt = null;
        }
        C577040MdP c577040MdP2 = (C577040MdP) this.v2;
        if (c577040MdP2 != null && (listLJIIJJI = c577040MdP2.LJIIJJI()) != null) {
            c1746200vQt2 = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 1);
        } else {
            c1746200vQt2 = null;
        }
        if (this.g2) {
            remoteImageView = this.U4;
            remoteImageView2 = this.V4;
        } else {
            remoteImageView = this.V4;
            remoteImageView2 = this.U4;
        }
        if (c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, null, null, null, false);
        } else {
            v4(remoteImageView, (String) this.c5.getValue(), ConversationExtKt.LJIJI(Z2().getConversationId()));
        }
        if (c1746200vQt2 != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt2, remoteImageView2, null, null, null, false);
        } else {
            v4(remoteImageView2, this.b2.getUid(), this.b2.getSecUid());
        }
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS46S0200000_34(duxTextView, this, 14));
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveChatServiceLogic = this.a5) != null && (mutableLiveData2 = incentiveChatServiceLogic.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.b5);
        }
        IncentiveChatServiceLogic incentiveChatServiceLogic2 = this.a5;
        if (incentiveChatServiceLogic2 != null && (mutableLiveData = incentiveChatServiceLogic2.f) != null) {
            value = mutableLiveData.getValue();
        }
        F4(value);
    }

    public static void E4(IncentiveChatPrivateReceiveViewHolder incentiveChatPrivateReceiveViewHolder, boolean z, String status, String str, String str2, int i) {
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
            location = "rule_introduction";
        }
        incentiveChatPrivateReceiveViewHolder.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String curUserId = platformAbility.getAccount().getCurUserId();
        String curUserId2 = (String) incentiveChatPrivateReceiveViewHolder.c5.getValue();
        if (!incentiveChatPrivateReceiveViewHolder.Z2().isSelf()) {
            curUserId2 = platformAbility.getAccount().getCurUserId();
            strValueOf = String.valueOf(incentiveChatPrivateReceiveViewHolder.c5.getValue());
        } else {
            strValueOf = curUserId;
        }
        if (z) {
            if (AbImIncentiveTextFromServer.LIZ() && str != null) {
                BaseContent baseContent = incentiveChatPrivateReceiveViewHolder.C1;
                if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null && (singleIncentiveCardConfig = incentiveContent.getSingleIncentiveCardConfig()) != null) {
                    c1854570yFg = singleIncentiveCardConfig.get(str);
                } else {
                    c1854570yFg = null;
                }
                C1854550yFe.LJLIIL(str, c1854570yFg);
            }
            String str6 = incentiveChatPrivateReceiveViewHolder.X4;
            C1855830yHi c1855830yHi = incentiveChatPrivateReceiveViewHolder.Y4;
            if (c1855830yHi != null) {
                str4 = c1855830yHi.LJI;
            } else {
                str4 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str4, curUserId);
            IncentiveContent incentiveContent2 = incentiveChatPrivateReceiveViewHolder.Z4;
            if (incentiveContent2 != null && (relationId2 = incentiveContent2.getRelationId()) != null) {
                string2 = relationId2.toString();
            } else {
                string2 = null;
            }
            C1855830yHi c1855830yHi2 = incentiveChatPrivateReceiveViewHolder.Y4;
            if (c1855830yHi2 != null) {
                str5 = c1855830yHi2.LIZIZ;
            }
            C1854550yFe.LJLIIIL("accept", curUserId2, strValueOf, status, str6, zAreEqual, !Intrinsics.areEqual(string2, str5));
            return;
        }
        String str7 = incentiveChatPrivateReceiveViewHolder.X4;
        C1855830yHi c1855830yHi3 = incentiveChatPrivateReceiveViewHolder.Y4;
        if (c1855830yHi3 != null) {
            str3 = c1855830yHi3.LJI;
        } else {
            str3 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(str3, curUserId);
        IncentiveContent incentiveContent3 = incentiveChatPrivateReceiveViewHolder.Z4;
        if (incentiveContent3 != null && (relationId = incentiveContent3.getRelationId()) != null) {
            string = relationId.toString();
        } else {
            string = null;
        }
        C1855830yHi c1855830yHi4 = incentiveChatPrivateReceiveViewHolder.Y4;
        if (c1855830yHi4 != null) {
            str5 = c1855830yHi4.LIZIZ;
        }
        C1854550yFe.LJLI("accept", zAreEqual2, !Intrinsics.areEqual(string, str5), curUserId2, strValueOf, status, str7, location);
    }
}

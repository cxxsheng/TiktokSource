package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import X.C0FF8;
import X.C0MM7;
import X.C1736770vBg;
import X.C1746200vQt;
import X.C1849320y7D;
import X.C1855830yHi;
import X.C2384051IEe;
import X.C2396851IlU;
import X.C2396861IlV;
import X.C575070MaE;
import X.C577040MdP;
import X.InterfaceC1709500uTh;
import X.InterfaceC1866720yZH;
import Y.ACListenerS48S0200000_36;
import Y.AObjectS188S0100000_53;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "群聊消息卡已经由前端实现，此类废弃")
/* loaded from: classes50.dex */
public final class IncentiveChatGroupReceiveViewHolder extends C2396851IlU<C0MM7> {
    public RemoteImageView U4;
    public RemoteImageView V4;
    public String W4;
    public final IncentiveChatServiceLogic X4;
    public IncentiveReceiveCardStatus Y4;
    public final AObjectS188S0100000_53 Z4;
    public Disposable a5;
    public C1855830yHi b5;
    public String c5;
    public String d5;
    public boolean e5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unbind();
        IncentiveChatServiceLogic incentiveChatServiceLogic = this.X4;
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.removeObserver(this.Z4);
        }
    }

    public final void B4() {
        IncentiveContent incentiveContent;
        this.Y4 = IncentiveReceiveCardStatus.FALLBACK;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIJ = IMIncentiveCardSettings.LJIIJ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIIJ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIIJ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIIJ.LIZ());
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
        if (duxTextView6 != null) {
            duxTextView6.setEnabled(false);
        }
    }

    public final void C4() {
        IncentiveContent incentiveContent;
        this.Y4 = IncentiveReceiveCardStatus.RULE;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIJJI = IMIncentiveCardSettings.LJIIJJI(groupIncentiveCardConfig);
        F4(c2384051IEeLJIIJJI.LIZJ());
        DuxTextView duxTextView = this.O4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIIJJI.LIZIZ());
        }
        DuxTextView duxTextView2 = this.P4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIIJJI.LIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
        }
        DuxTextView duxTextView4 = this.P4;
        if (duxTextView4 != null) {
            duxTextView4.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView5 = this.P4;
        if (duxTextView5 != null) {
            duxTextView5.setEnabled(true);
        }
    }

    public final void E4() {
        IncentiveContent incentiveContent;
        this.Y4 = IncentiveReceiveCardStatus.INVALID;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIILJJIL = IMIncentiveCardSettings.LJIILJJIL(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIILJJIL.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIILJJIL.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIILJJIL.LIZ());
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
        if (duxTextView6 != null) {
            duxTextView6.setEnabled(false);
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
        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onc);
        this.V4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_g_res_0x7f0a918d);
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2s);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2r);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2q);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_w_res_0x7f0ac454);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6f);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_4_res_0x7f0a9222);
    }

    public final void y4() {
        IncentiveContent incentiveContent;
        this.Y4 = IncentiveReceiveCardStatus.EXIT;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJFF = IMIncentiveCardSettings.LJFF(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJFF.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJFF.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJFF.LIZ());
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
        if (duxTextView6 != null) {
            duxTextView6.setEnabled(false);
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

    @Override // X.C2396851IlU
    public final void r4(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        B4();
        Message messageZ2 = Z2();
        if (messageZ2 != null) {
            messageZ2.addLocalExt("card_final_status", "2147483647");
            C1736770vBg.LJJII(messageZ2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatGroupReceiveViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.W4 = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.X4 = (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
        this.Y4 = IncentiveReceiveCardStatus.DEFAULT;
        this.Z4 = new AObjectS188S0100000_53(this, 7);
        this.c5 = "";
        this.d5 = "";
        this.e5 = true;
    }

    public final void x4(String str) {
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        this.e5 = false;
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 0)) != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.V4, null, null, null, false);
        } else {
            v4(this.V4, this.b2.getUid(), this.b2.getSecUid());
        }
        v4(this.U4, str, null);
    }

    public final void F4(String str) {
        Long lValueOf;
        Message message;
        Message messageZ2 = Z2();
        String conversationId = null;
        if (messageZ2 != null) {
            lValueOf = Long.valueOf(messageZ2.getSender());
        } else {
            lValueOf = null;
        }
        T t2 = this.v2;
        if (t2 != 0 && (message = t2.LIZ) != null) {
            conversationId = message.getConversationId();
        }
        if (lValueOf != null && conversationId != null) {
            try {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                GroupMemberManager.LJIILL(lValueOf.longValue(), new ALambdaS161S1100000_36(this, str, 12), conversationId, "incentive_receive_card");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.inc12", "bitit", "java/lang/Exception", ProfileManager.VERSION);
                DuxTextView duxTextView = this.N4;
                if (duxTextView != null) {
                    duxTextView.setText(str);
                    return;
                }
                return;
            }
        }
        DuxTextView duxTextView2 = this.N4;
        if (duxTextView2 != null) {
            duxTextView2.setText(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G4(String str) {
        String string;
        String str2;
        String str3;
        IncentiveContent incentiveContent;
        Long relationId;
        if (!Intrinsics.areEqual(this.c5, str)) {
            T t2 = this.v2;
            String conversationId = null;
            if (t2 != 0 && (incentiveContent = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.b5;
            if (c1855830yHi != null) {
                str2 = c1855830yHi.LIZIZ;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str2);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
            c1849320y7DLJI.LJJIFFI("conversation_id", conversationId);
            c1849320y7DLJI.LJJIFFI("card_type", "accept");
            c1849320y7DLJI.LJJIFFI("card_status", str);
            c1849320y7DLJI.LJJIFFI("invalid_reason", this.d5);
            c1849320y7DLJI.LJJIFFI("user_perspective", this.W4);
            if (zAreEqual) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            c1849320y7DLJI.LJJIFFI("is_relation_exit", str3);
            mobEvent.onEventV3("invite_chat_group_card_show", c1849320y7DLJI.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I4(X.C1855830yHi r15) {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder.I4(X.0yHi):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIb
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
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13((SimpleDraweeView) remoteImageView, 468));
    }

    public final void H4(boolean z, String str, String str2) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "accept");
        c1849320y7DLJI.LJJIFFI("card_status", this.c5);
        c1849320y7DLJI.LJJIFFI("click_location", str2);
        c1849320y7DLJI.LJJIFFI("invalid_reason", this.d5);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.W4);
        c1849320y7DLJI.LJJIFFI("is_relation_exit", "0");
        mobEvent.onEventV3("invite_chat_group_card_click", c1849320y7DLJI.builder());
    }

    @Override // X.C2396851IlU, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: w4, reason: merged with bridge method [inline-methods] */
    public final void r2(C0MM7 item, int i, List<Object> payloads) {
        MutableLiveData<C1855830yHi> mutableLiveData;
        Map<String, String> localExt;
        String str;
        IncentiveChatServiceLogic incentiveChatServiceLogic;
        MutableLiveData<C1855830yHi> mutableLiveData2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        if (item.LIZIZ == 0) {
            return;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1855830yHi value = null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveChatServiceLogic = this.X4) != null && (mutableLiveData2 = incentiveChatServiceLogic.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.Z4);
        }
        Message messageZ2 = Z2();
        if (messageZ2 != null && (localExt = messageZ2.getLocalExt()) != null && (str = localExt.get("card_invite_uid")) != null) {
            this.e5 = false;
            x4(str);
        }
        IncentiveChatServiceLogic incentiveChatServiceLogic2 = this.X4;
        if (incentiveChatServiceLogic2 != null && (mutableLiveData = incentiveChatServiceLogic2.f) != null) {
            value = mutableLiveData.getValue();
        }
        I4(value);
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS48S0200000_36(duxTextView, this, 11));
        }
    }
}

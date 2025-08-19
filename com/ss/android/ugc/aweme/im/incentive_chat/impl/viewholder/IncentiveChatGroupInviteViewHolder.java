package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import X.C1705190uMk;
import X.C1736770vBg;
import X.C1750870vYQ;
import X.C1849320y7D;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855830yHi;
import X.C2384051IEe;
import X.C2389201IXz;
import X.C2396851IlU;
import X.C2396861IlV;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import X.InterfaceC1866720yZH;
import Y.ACListenerS48S0200000_36;
import Y.AObjectS188S0100000_53;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "群聊消息卡已经由前端实现，此类废弃")
/* loaded from: classes50.dex */
public final class IncentiveChatGroupInviteViewHolder extends C2396851IlU<C1705190uMk> {
    public Disposable U4;
    public C1855830yHi V4;
    public IncentiveInviteCardStatus W4;
    public String X4;
    public final IncentiveChatServiceLogic Y4;
    public final AObjectS188S0100000_53 Z4;
    public final Lazy a5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unbind();
        IncentiveChatServiceLogic incentiveChatServiceLogic = this.Y4;
        if (incentiveChatServiceLogic != null && (mutableLiveData = incentiveChatServiceLogic.f) != null) {
            mutableLiveData.removeObserver(this.Z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.SELF_NO_QUOTA;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIL = IMIncentiveCardSettings.LJIIL(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIIL.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIIL.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIIL.LIZ());
        }
        I4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZ = IMIncentiveCardSettings.LIZ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLIZ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLIZ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLIZ.LIZ());
        }
        I4(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.TIME_OUT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIILL = IMIncentiveCardSettings.LJIILL(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIILL.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIILL.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIILL.LIZ());
        }
        I4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.TO_BE_ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIZILJ = IMIncentiveCardSettings.LJIIZILJ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIIZILJ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIIZILJ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIIZILJ.LIZ());
        }
        I4(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2s);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2r);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a2q);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_w_res_0x7f0ac454);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l6f);
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_4_res_0x7f0a9222);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.DEFAULT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZJ = IMIncentiveCardSettings.LIZJ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLIZJ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLIZJ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLIZJ.LIZ());
        }
        I4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.EXIT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJ = IMIncentiveCardSettings.LJ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJ.LIZ());
        }
        I4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y4() {
        boolean z;
        IncentiveContent incentiveContent;
        String string;
        String str;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.FALLBACK;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str = c1855830yHi.LIZIZ;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIIZ = IMIncentiveCardSettings.LJIIIZ(groupIncentiveCardConfig);
        DuxTextView duxTextView = this.N4;
        if (duxTextView != null) {
            duxTextView.setText(c2384051IEeLJIIIZ.LIZJ());
        }
        DuxTextView duxTextView2 = this.O4;
        if (duxTextView2 != null) {
            duxTextView2.setText(c2384051IEeLJIIIZ.LIZIZ());
        }
        DuxTextView duxTextView3 = this.P4;
        if (duxTextView3 != null) {
            duxTextView3.setText(c2384051IEeLJIIIZ.LIZ());
        }
        I4(false);
    }

    public final void K4(String str) {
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

    @Override // X.C2396851IlU
    public final void r4(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        y4();
        K4("2147483647");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatGroupInviteViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.W4 = IncentiveInviteCardStatus.DEFAULT;
        this.X4 = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.Y4 = (IncentiveChatServiceLogic) RipsDslKt.getRipsService(context, IncentiveChatServiceLogic.class, RipsScene.ChatRoom);
        this.Z4 = new AObjectS188S0100000_53(this, 6);
        this.a5 = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 41));
    }

    public final void I4(boolean z) {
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
    public final void C4(int i) {
        boolean z;
        IncentiveContent incentiveContent;
        Message message;
        IncentiveContent incentiveContent2;
        DuxTextView duxTextView;
        String str;
        IncentiveContent incentiveContent3;
        String string;
        String str2;
        String conversationId;
        IncentiveContent incentiveContent4;
        Long relationId;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.PART_ACCEPT;
        if (incentiveInviteCardStatus != incentiveInviteCardStatus2) {
            z = true;
        } else {
            z = false;
        }
        this.W4 = incentiveInviteCardStatus2;
        C2396861IlV groupIncentiveCardConfig = null;
        if (z) {
            T t2 = this.v2;
            if (t2 != 0 && (incentiveContent4 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent4.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.V4;
            if (c1855830yHi != null) {
                str2 = c1855830yHi.LIZIZ;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str2);
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                conversationId = messageZ2.getConversationId();
            } else {
                conversationId = null;
            }
            H4(zAreEqual, conversationId);
        }
        T t3 = this.v2;
        if (t3 != 0 && (message = t3.LIZ) != null && message.isSelf()) {
            if (i > 0) {
                C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
                BaseContent baseContent = this.C1;
                if ((baseContent instanceof IncentiveContent) && (incentiveContent3 = (IncentiveContent) baseContent) != null) {
                    groupIncentiveCardConfig = incentiveContent3.getGroupIncentiveCardConfig();
                }
                C2384051IEe c2384051IEeLJIJ = IMIncentiveCardSettings.LJIJ(groupIncentiveCardConfig);
                DuxTextView duxTextView2 = this.N4;
                if (duxTextView2 != null) {
                    duxTextView2.setText(c2384051IEeLJIJ.LIZJ());
                }
                DuxTextView duxTextView3 = this.O4;
                if (duxTextView3 != null) {
                    duxTextView3.setText(c2384051IEeLJIJ.LIZIZ());
                }
                String strLIZ = c2384051IEeLJIJ.LIZ();
                if (strLIZ != null && (duxTextView = this.P4) != null) {
                    try {
                        str = String.format(strLIZ, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.inc29", "bipar9acc3", "java/lang/Exception", ProfileManager.VERSION);
                        str = "已接受";
                    }
                    duxTextView.setText(str);
                }
            } else {
                C2396861IlV c2396861IlV2 = IMIncentiveCardSettings.LIZ;
                BaseContent baseContent2 = this.C1;
                if ((baseContent2 instanceof IncentiveContent) && (incentiveContent2 = (IncentiveContent) baseContent2) != null) {
                    groupIncentiveCardConfig = incentiveContent2.getGroupIncentiveCardConfig();
                }
                C2384051IEe c2384051IEeLJIIZILJ = IMIncentiveCardSettings.LJIIZILJ(groupIncentiveCardConfig);
                DuxTextView duxTextView4 = this.N4;
                if (duxTextView4 != null) {
                    duxTextView4.setText(c2384051IEeLJIIZILJ.LIZJ());
                }
                DuxTextView duxTextView5 = this.O4;
                if (duxTextView5 != null) {
                    duxTextView5.setText(c2384051IEeLJIIZILJ.LIZIZ());
                }
                DuxTextView duxTextView6 = this.P4;
                if (duxTextView6 != null) {
                    duxTextView6.setText(c2384051IEeLJIIZILJ.LIZ());
                }
            }
        } else {
            C2396861IlV c2396861IlV3 = IMIncentiveCardSettings.LIZ;
            BaseContent baseContent3 = this.C1;
            if ((baseContent3 instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent3) != null) {
                groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
            }
            C2384051IEe c2384051IEeLJII = IMIncentiveCardSettings.LJII(groupIncentiveCardConfig);
            DuxTextView duxTextView7 = this.N4;
            if (duxTextView7 != null) {
                duxTextView7.setText(c2384051IEeLJII.LIZJ());
            }
            DuxTextView duxTextView8 = this.O4;
            if (duxTextView8 != null) {
                duxTextView8.setText(c2384051IEeLJII.LIZIZ());
            }
            DuxTextView duxTextView9 = this.P4;
            if (duxTextView9 != null) {
                duxTextView9.setText(c2384051IEeLJII.LIZ());
            }
        }
        I4(false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    public final void J4(C1855830yHi c1855830yHi) {
        String str;
        boolean z;
        int size;
        IncentiveContent incentiveContent;
        String string;
        String str2;
        String conversationId;
        IncentiveContent incentiveContent2;
        Long relationId;
        int size2;
        Map<String, String> localExt;
        this.V4 = c1855830yHi;
        C2396861IlV groupIncentiveCardConfig = null;
        boolean z2 = true;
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
        C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855070yGU.LIZIZ.LJI().LJJIII().getValue();
        if (c1750870vYQ != null) {
            C1855180yGf c1855180yGf = c1750870vYQ.LJ;
            if (!c1750870vYQ.LIZIZ(true) && c1855180yGf != null && c1855180yGf.LJI() != 0) {
                DmtTextView dmtTextView2 = this.R4;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    View view2 = this.Q4;
                    if (view2 != null) {
                        view2.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
                    }
                } else {
                    View view3 = this.Q4;
                    if (view3 != null) {
                        view3.setBackgroundResource(R.drawable.im_bg_incentive_chat_card);
                    }
                }
                View view4 = this.Q4;
                if (view4 != null) {
                    view4.setVisibility(0);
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
                        if (iHashCode != 50) {
                            switch (iHashCode) {
                                case 52:
                                    if (str.equals("4")) {
                                        B4();
                                        return;
                                    }
                                    break;
                                case 53:
                                    if (str.equals("5")) {
                                        w4();
                                        return;
                                    }
                                    break;
                                case 54:
                                    if (str.equals("6")) {
                                        x4();
                                        return;
                                    }
                                    break;
                            }
                        } else if (str.equals("2")) {
                            F4();
                            return;
                        }
                    } else if (str.equals("2147483647")) {
                        y4();
                        return;
                    }
                    F4();
                    return;
                }
                if (c1855830yHi != null) {
                    if (c1855830yHi.LIZ != 1 && c1855830yHi.LIZ != 2) {
                        if (c1855830yHi.LIZ == 3) {
                            K4("2");
                            F4();
                            return;
                        }
                        if (c1855830yHi.LIZ == 0) {
                            if (this.u2) {
                                List<RelationIdentity> list = c1855830yHi.LJIIIIZZ;
                                if (list != null) {
                                    size2 = list.size();
                                } else {
                                    size2 = 0;
                                }
                                int iMax = Math.max(size2 - 1, 0);
                                if (iMax > 0) {
                                    C4(iMax);
                                    return;
                                } else {
                                    G4();
                                    return;
                                }
                            }
                            E4();
                            return;
                        }
                        if (c1855830yHi.LIZ == 5) {
                            K4("5");
                            w4();
                            return;
                        } else if (c1855830yHi.LIZ == 4) {
                            K4("6");
                            x4();
                            return;
                        }
                    } else {
                        List<RelationIdentity> list2 = c1855830yHi.LJIIIIZZ;
                        if (list2 != null) {
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (Intrinsics.areEqual(((RelationIdentity) next).getIdentityId(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                                    if (next != null) {
                                        z = true;
                                    }
                                }
                            }
                            z = false;
                        } else {
                            z = false;
                        }
                        if (c1855830yHi.LJII) {
                            IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
                            IncentiveInviteCardStatus incentiveInviteCardStatus2 = IncentiveInviteCardStatus.GROUP_NO_QUOTA;
                            if (incentiveInviteCardStatus == incentiveInviteCardStatus2) {
                                z2 = false;
                            }
                            this.W4 = incentiveInviteCardStatus2;
                            if (z2) {
                                T t2 = this.v2;
                                if (t2 != 0 && (incentiveContent2 = (IncentiveContent) t2.LIZIZ) != null && (relationId = incentiveContent2.getRelationId()) != null) {
                                    string = relationId.toString();
                                } else {
                                    string = null;
                                }
                                C1855830yHi c1855830yHi2 = this.V4;
                                if (c1855830yHi2 != null) {
                                    str2 = c1855830yHi2.LIZIZ;
                                } else {
                                    str2 = null;
                                }
                                boolean zAreEqual = Intrinsics.areEqual(string, str2);
                                Message messageZ22 = Z2();
                                if (messageZ22 != null) {
                                    conversationId = messageZ22.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                H4(zAreEqual, conversationId);
                            }
                            C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
                            BaseContent baseContent = this.C1;
                            if ((baseContent instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContent) != null) {
                                groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
                            }
                            C2384051IEe c2384051IEeLJI = IMIncentiveCardSettings.LJI(groupIncentiveCardConfig);
                            DuxTextView duxTextView = this.N4;
                            if (duxTextView != null) {
                                duxTextView.setText(c2384051IEeLJI.LIZJ());
                            }
                            DuxTextView duxTextView2 = this.O4;
                            if (duxTextView2 != null) {
                                duxTextView2.setText(c2384051IEeLJI.LIZIZ());
                            }
                            DuxTextView duxTextView3 = this.P4;
                            if (duxTextView3 != null) {
                                duxTextView3.setText(c2384051IEeLJI.LIZ());
                            }
                            I4(false);
                            return;
                        }
                        if (!z && !this.u2) {
                            if (!c1855830yHi.LJ) {
                                E4();
                                return;
                            } else {
                                B4();
                                return;
                            }
                        }
                        List<RelationIdentity> list3 = c1855830yHi.LJIIIIZZ;
                        if (list3 != null) {
                            size = list3.size();
                        } else {
                            size = 0;
                        }
                        int iMax2 = Math.max(size - 1, 0);
                        if (iMax2 > 0) {
                            C4(iMax2);
                            return;
                        } else {
                            G4();
                            return;
                        }
                    }
                }
                w4();
                return;
            }
        }
        DmtTextView dmtTextView3 = this.R4;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        View view5 = this.Q4;
        if (view5 == null) {
            return;
        }
        view5.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIa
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

    public final void H4(boolean z, String str) {
        String str2;
        String str3;
        String str4;
        IncentiveInviteCardStatus incentiveInviteCardStatus = this.W4;
        int[] iArr = C2389201IXz.LIZ;
        int i = iArr[incentiveInviteCardStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 7) {
                    str2 = "invalid";
                } else {
                    str2 = "to_be_accepted";
                }
            } else {
                str2 = "accepted";
            }
        } else {
            str2 = "accept";
        }
        int i2 = iArr[this.W4.ordinal()];
        if (i2 != 3) {
            if (i2 != 4) {
                if (i2 != 5) {
                    str3 = null;
                } else {
                    str3 = "time_out";
                }
            } else {
                C1855830yHi c1855830yHi = this.V4;
                if (c1855830yHi != null && c1855830yHi.LJ) {
                    str3 = "no_quota";
                } else {
                    str3 = "group_num_limit";
                }
            }
        } else {
            str3 = "num_limit";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "invite");
        c1849320y7DLJI.LJJIFFI("card_status", str2);
        c1849320y7DLJI.LJJIFFI("invalid_reason", str3);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.X4);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_relation_exit", str4);
        mobEvent.onEventV3("invite_chat_group_card_show", c1849320y7DLJI.builder());
    }

    @Override // X.C2396851IlU, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: v4, reason: merged with bridge method [inline-methods] */
    public final void r2(C1705190uMk item, int i, List<Object> payloads) {
        MutableLiveData<C1855830yHi> mutableLiveData;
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
        if (lifecycleOwner != null && (incentiveChatServiceLogic = this.Y4) != null && (mutableLiveData2 = incentiveChatServiceLogic.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.Z4);
        }
        if (Z2().isSelf()) {
            this.X4 = "inviter";
        } else {
            this.X4 = "receiver";
        }
        IncentiveChatServiceLogic incentiveChatServiceLogic2 = this.Y4;
        if (incentiveChatServiceLogic2 != null && (mutableLiveData = incentiveChatServiceLogic2.f) != null) {
            value = mutableLiveData.getValue();
        }
        J4(value);
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS48S0200000_36(duxTextView, this, 10));
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: X.04jU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1221704jU.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1221704jU viewOnClickListenerC1221704jU, View view) {
                    String simpleName;
                    viewOnClickListenerC1221704jU.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1221704jU.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.IncentiveChatGroupInviteViewHolder$bindCommon$3", "com_ss_android_ugc_aweme_im_incentive_chat_impl_viewholder_IncentiveChatGroupInviteViewHolder$bindCommon$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}

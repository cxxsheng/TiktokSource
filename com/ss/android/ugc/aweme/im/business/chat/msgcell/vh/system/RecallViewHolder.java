package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system;

import X.C0FQE;
import X.C0MU0;
import X.C1702080uHj;
import X.C1729600v07;
import X.C1754270vdu;
import X.C559610LqO;
import X.C573360MTz;
import X.C577340Mdt;
import X.C577350Mdu;
import X.C577440Me3;
import X.C581450MkW;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallTextRewriteViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextRecallRewriteExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class RecallViewHolder extends C577440Me3<C573360MTz, C0MU0> {
    public RecallTextRewriteViewModel O4;
    public final TextView P4;
    public final InterceptTouchLinearLayout Q4;
    public final ChatListStillServiceLogic R4;
    public final AObjectS151S0100000_13 S4;
    public final AObjectS151S0100000_13 T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean y3() {
        return this.N4.y3();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        C1754270vdu.LJFF().LJJIIJ();
        return false;
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        RecallTextRewriteViewModel recallTextRewriteViewModel;
        LiveData liveData;
        super.onDetachedFromWindow();
        if (TextRecallRewriteExperiment.LIZ() && (recallTextRewriteViewModel = this.O4) != null && (liveData = (LiveData) recallTextRewriteViewModel.b.getValue()) != null) {
            liveData.removeObserver(this.T4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        if (TextRecallRewriteExperiment.LIZ()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.O4 = C577350Mdu.LIZ((FragmentActivity) context);
        }
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        RecallTextRewriteViewModel recallTextRewriteViewModel;
        LiveData liveData;
        super.onAttachedToWindow();
        if (TextRecallRewriteExperiment.LIZ() && (recallTextRewriteViewModel = this.O4) != null && (liveData = (LiveData) recallTextRewriteViewModel.b.getValue()) != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe((ComponentActivity) context, this.T4);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int a3(Message message) {
        if (message != null) {
            return 0;
        }
        return b3(2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void l4(C1702080uHj c1702080uHj) {
        super.l4(c1702080uHj);
        if (IMExperienceOpt.LIZ(9)) {
            MsgTimeLayout msgTimeLayout = this.u;
            if (msgTimeLayout != null) {
                msgTimeLayout.setTimeTvMarginBottom(12);
                return;
            }
            return;
        }
        MsgTimeLayout msgTimeLayout2 = this.u;
        if (msgTimeLayout2 == null) {
            return;
        }
        msgTimeLayout2.setTimeTvMarginBottom(14);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int c3(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return d3(6);
        }
        int iD3 = d3(7);
        ChatListStillServiceLogic chatListStillServiceLogic = this.R4;
        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iD3 + iIntValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecallViewHolder(View itemView, Function0<SystemViewHolder> delegateProvider) {
        super(itemView, delegateProvider, AFLambdaS367S0000000_13.get$arr$(113));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.P4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.Q4 = (InterceptTouchLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.R4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
        this.S4 = new AObjectS151S0100000_13(this, 70);
        this.T4 = new AObjectS151S0100000_13(this, 71);
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        if (!TextRecallRewriteExperiment.LIZ()) {
            this.P4.setText(C577340Mdt.LIZIZ(message));
        }
        Object objLJII = GsonUtil.LJII(TextContent.class, message.getContent());
        DefaultFlavorService.LIZIZ().LJJIJ();
        if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ()) && y3() && objLJII != null) {
            if (C1729600v07.LJIILL(message) != null) {
                DmtTextView dmtTextView = this.s;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                C581450MkW.LIZJ(this.s, C1729600v07.LJIILLIIL(message), C1729600v07.LJIIZILJ(message), message.getConversationId());
            } else {
                DmtTextView dmtTextView2 = this.s;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(8);
                }
            }
        } else {
            DmtTextView dmtTextView3 = this.s;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        }
        RecallTextRewriteViewModel recallTextRewriteViewModel = this.O4;
        if (recallTextRewriteViewModel != null) {
            recallTextRewriteViewModel.Zk1(message);
        }
        if (!((Boolean) IMAbRecallNoticeNotDeleteExperiment.LIZ.getValue()).booleanValue()) {
            Set<String> set = C559610LqO.LIZ;
            C559610LqO.LIZJ(Z2());
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this.S4);
        }
        C1754270vdu.LJFF().LJJIIJ();
        float f = 8;
        float f2 = 2;
        this.P4.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        MessageViewHelper.LJIILL(this.itemView.getContext(), this.P4, isWallpaperFinalSet());
    }
}

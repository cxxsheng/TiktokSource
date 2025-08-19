package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade;

import X.AbstractC1832210xfc;
import X.AbstractC1832320xfn;
import X.C1832130xfU;
import X.C394640FSp;
import X.C561310Lt8;
import X.InterfaceC1832150xfW;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade.GroupUpgradeConfirmBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.HintNotice;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupUpgradeConfirmBlock extends AbstractC1832320xfn<GroupUpgradeConfirmBlock> {
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1832150xfW f10630t;
    public boolean w;
    public GroupUpgradeInfoResponse x;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 382));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 381));
    public final C1832130xfU y = new AbstractC1832210xfc<GroupUpgradeInfoResponse>() { // from class: X.0xfU
        {
            super(true);
        }

        @Override // X.AbstractC1832210xfc
        public final void LIZIZ(GroupUpgradeInfoResponse groupUpgradeInfoResponse) {
            int iLJJJJJ;
            boolean zBooleanValue;
            HintNotice confirmUpgradeHintMsg;
            Boolean allowUpgrade;
            Integer numValueOf;
            GroupUpgradeConfirmBlock groupUpgradeConfirmBlock = this.LIZIZ;
            groupUpgradeConfirmBlock.x = groupUpgradeInfoResponse;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupUpgradeConfirmBlock.s);
            groupUpgradeConfirmBlock.LJJIIZ().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(groupUpgradeConfirmBlock.LJJIIZ(), null);
            GroupUpgradeInfoResponse groupUpgradeInfoResponse2 = groupUpgradeConfirmBlock.x;
            if (groupUpgradeInfoResponse2 != null && (numValueOf = Integer.valueOf(groupUpgradeInfoResponse2.getNextGroupMemberLimit())) != null) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                iLJJJJJ = numValueOf.intValue();
            } else {
                iLJJJJJ = GroupConfigsManager.LJJJJJ(conversationLJII);
            }
            GroupUpgradeInfoResponse groupUpgradeInfoResponse3 = groupUpgradeConfirmBlock.x;
            if (groupUpgradeInfoResponse3 != null && (allowUpgrade = groupUpgradeInfoResponse3.getAllowUpgrade()) != null) {
                zBooleanValue = allowUpgrade.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (ConversationExtKt.LJJJJIZL(conversationLJII) < iLJJJJJ) {
                if (zBooleanValue) {
                    groupUpgradeConfirmBlock.LJJIIZI().setVisibility(0);
                    groupUpgradeConfirmBlock.LJJIJIIJI(R.string.__res_0x7f114221, R.color.ConstTextInverse, ContextCompat.getDrawable(groupUpgradeConfirmBlock.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_submit), true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(groupUpgradeConfirmBlock.LJJIIZ(), new ACListenerS73S0100000_36(groupUpgradeConfirmBlock, 31));
                } else {
                    groupUpgradeConfirmBlock.LJJIIZI().setVisibility(8);
                    groupUpgradeConfirmBlock.LJJIJIIJI(R.string.__res_0x7f114221, R.color.__res_0x7f060187, ContextCompat.getDrawable(groupUpgradeConfirmBlock.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_not_submit), false);
                }
            } else {
                groupUpgradeConfirmBlock.LJJIIZI().setVisibility(8);
                groupUpgradeConfirmBlock.LJJIJIIJI(R.string.__res_0x7f114224, R.color.__res_0x7f060187, ContextCompat.getDrawable(groupUpgradeConfirmBlock.LJIILJJIL().getContext(), R.drawable.im_bg_upgrade_group_not_submit), false);
            }
            GroupUpgradeConfirmBlock groupUpgradeConfirmBlock2 = this.LIZIZ;
            String strLJ = groupUpgradeConfirmBlock2.LJIILLIIL().LJ("conversation_id");
            if (strLJ == null) {
                strLJ = "";
            }
            GroupUpgradeInfoResponse groupUpgradeInfoResponse4 = groupUpgradeConfirmBlock2.x;
            if (groupUpgradeInfoResponse4 != null && (confirmUpgradeHintMsg = groupUpgradeInfoResponse4.getConfirmUpgradeHintMsg()) != null) {
                groupUpgradeConfirmBlock2.LJJIIZI().setVisibility(0);
                C1832380xft.LIZ(groupUpgradeConfirmBlock2.LJJIIZI(), strLJ, confirmUpgradeHintMsg);
            } else {
                groupUpgradeConfirmBlock2.LJJIIZI().setVisibility(8);
            }
        }
    };
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(368));

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        LJIILLIIL().LJFF("group_upgrade_info_response", this.y);
    }

    public final DuxTextView LJJIIZ() {
        return (DuxTextView) this.v.getValue();
    }

    public final DuxTextView LJJIIZI() {
        return (DuxTextView) this.u.getValue();
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        LJIILLIIL().LJII("group_upgrade_info_response", this.y);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1824, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0xfU] */
    public GroupUpgradeConfirmBlock(String str, InterfaceC1832150xfW interfaceC1832150xfW) {
        this.s = str;
        this.f10630t = interfaceC1832150xfW;
    }

    public final void LJJIJ(int i, long j, Integer num) {
        String str;
        int iIntValue;
        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
        String str2 = this.s;
        if (i == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - j);
        Integer numValueOf = Integer.valueOf(i);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c561310Lt8.LIZJ("GroupUpgradeConfirmBlock", "upgrade", "/aweme/v1/im/group/update/", str2, str, lValueOf, numValueOf, Integer.valueOf(iIntValue), null);
    }

    public final void LJJIJIIJI(int i, int i2, Drawable drawable, boolean z) {
        if (this.w && z) {
            return;
        }
        LJJIIZ().setText(i);
        LJJIIZ().setBackground(drawable);
        DuxTextView duxTextViewLJJIIZ = LJJIIZ();
        C394640FSp c394640FSp = this.d;
        Intrinsics.checkNotNull(c394640FSp);
        duxTextViewLJJIIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c394640FSp.LIZ.getResources(), i2));
        LJJIIZ().setEnabled(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[PHI: r2
      0x0011: PHI (r2v13 java.lang.String) = (r2v0 java.lang.String), (r2v14 java.lang.String) binds: [B:9:0x000f, B:7:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0124 A[PHI: r2
      0x0124: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v13 java.lang.String) binds: [B:9:0x000f, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(int r11, java.lang.String r12, com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupUpdateResponse r13, com.bytedance.im.core.model.Conversation r14, int r15) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade.GroupUpgradeConfirmBlock.LJJIIJZLJL(int, java.lang.String, com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupUpdateResponse, com.bytedance.im.core.model.Conversation, int):void");
    }
}

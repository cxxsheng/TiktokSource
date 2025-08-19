package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C1723450uqC;
import X.C2288008r5;
import X.C398730FdU;
import X.C399500Fej;
import X.C399510Fek;
import X.C522410KUa;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupControlMutualFanDiggBlock extends CommonSettingSwitchBlock {
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        boolean z;
        super.LJJIIZI();
        ImImageView imImageView = new ImImageView(LJJI());
        imImageView.setImageResource(R.drawable.im_question);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UExKt.LIZIZ(16), UExKt.LIZIZ(16));
        layoutParams.leftToRight = R.id.oos;
        layoutParams.topToTop = R.id.oos;
        layoutParams.bottomToBottom = R.id.oos;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UExKt.LIZIZ(4);
        View viewLJIILJJIL = LJIILJJIL();
        Intrinsics.checkNotNull(viewLJIILJJIL, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ((ViewGroup) viewLJIILJJIL).addView(imImageView, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS18S0200000_4(this, imImageView, 193));
        GroupManageSettingsInfo value = ((C398730FdU) this.y.getValue()).c.getValue();
        if (value != null) {
            SwitchCompat switchCompatLJJIJL = LJJIJL();
            if (value.LIZJ == 0) {
                z = true;
            } else {
                z = false;
            }
            switchCompatLJJIJL.setChecked(z);
        }
        ((C398730FdU) this.y.getValue()).c.observe(this, new C2288008r5(new ALambdaS892S0100000_8(this, CameraPositionSearchWaitTime.DEFAULT)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupControlMutualFanDiggBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 195));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String str;
        Long lValueOf;
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        GroupManageSettingsInfo.Builder builder = new GroupManageSettingsInfo.Builder();
        builder.LIZJ = C522410KUa.LIZIZ(-1, str);
        GroupManageSettingsInfo groupManageSettingsInfoLIZ = builder.LIZ();
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        Intrinsics.checkNotNull(lValueOf);
        long jLongValue = lValueOf.longValue();
        Intrinsics.checkNotNull(groupManageSettingsInfoLIZ);
        c399500FejLIZ.LIZIZ(jLongValue, 6, str, groupManageSettingsInfoLIZ, new IRequestListener<Object>() { // from class: X.0Lt0
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupControlMutualFanDiggBlock update fail ");
                if (iMError != null) {
                    string = iMError.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                this.LJJIJL().setChecked(!this.LJJIJL().isChecked());
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                String string;
                String str2;
                if (z) {
                    string = this.LJJI().getString(R.string.__res_0x7f1140f8);
                } else {
                    string = this.LJJI().getString(R.string.__res_0x7f1140f7);
                }
                Intrinsics.checkNotNull(string);
                SystemContent systemContent = new SystemContent();
                systemContent.setType(100125);
                systemContent.setTips(string);
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                builderLIZ.conversation(conversationLJII);
                builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                builderLIZ.msgType(1);
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(5);
                CommonExtKt.addMessage(messageBuild, null);
                if (z) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                C1854550yFe.LJJLIIIJILLIZJL("forbid_member_share_self_video", str2);
            }
        });
    }
}

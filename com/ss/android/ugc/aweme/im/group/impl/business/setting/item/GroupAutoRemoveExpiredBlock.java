package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1832920xgl;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C2287908r4;
import X.C398730FdU;
import X.C399500Fej;
import X.C399510Fek;
import X.C522410KUa;
import X.C568800MCl;
import Y.ACListenerS18S0200000_4;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAutoRemoveExpiredBlock extends CommonSettingSwitchBlock {
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS18S0200000_4(this, imImageView, 192));
        GroupManageSettingsInfo value = ((C398730FdU) this.y.getValue()).c.getValue();
        if (value != null) {
            SwitchCompat switchCompatLJJIJL = LJJIJL();
            int i = value.LJFF;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            switchCompatLJJIJL.setChecked(z);
        }
        ((C398730FdU) this.y.getValue()).c.observe(this, new C2287908r4(new ALambdaS892S0100000_8(this, 198)));
        ((C1832920xgl) this.z.getValue()).b.observe(this, new C2287908r4(new ALambdaS481S0200000_8(this, conversationModelImplLIZ, 67)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAutoRemoveExpiredBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 178));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 177));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String str;
        String str2;
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        if (TextUtils.equals(ProfileManager.VERSION, str)) {
            str2 = "open";
        } else {
            str2 = "close";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(C568800MCl.LIZLLL(), "anchor_id");
        c1849320y7D.LJJIFFI("button_type", str2);
        C1866710yZG.LJFF("livesdk_livevip_expired_member_autoclean_button_click", c1849320y7D.builder());
        GroupManageSettingsInfo.Builder builder = new GroupManageSettingsInfo.Builder();
        builder.LJFF = C522410KUa.LIZIZ(-1, str);
        GroupManageSettingsInfo groupManageSettingsInfoLIZ = builder.LIZ();
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        Intrinsics.checkNotNull(groupManageSettingsInfoLIZ);
        c399500FejLIZ.LIZIZ(conversationShortId, 9, str, groupManageSettingsInfoLIZ, new IRequestListener<Object>() { // from class: X.0FSx
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the error auto remove expired vip is ");
                sb.append(iMError);
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                this.a.LJJIJL().setChecked(!z);
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }
        });
    }
}

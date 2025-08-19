package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1723450uqC;
import Y.ACListenerS45S0100000_8;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupQrBlock extends AbstractC1755130vfI<GroupChatMemberListBlock> {
    public final Lazy v;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f3;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 32));
        LJJIJL();
    }

    public final void LJJIJL() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJIILJJIL(conversationLJII)) {
            LJJIIJ(8);
            return;
        }
        LJJIIJ(0);
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        } else {
            Object value2 = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText("群二维码");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupQrBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 204));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJIJL();
    }
}

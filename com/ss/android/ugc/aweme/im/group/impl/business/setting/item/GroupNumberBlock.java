package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1839270xr0;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupNumberBlock extends AbstractC1755130vfI<GroupNumberBlock> {
    public final Lazy v;
    public final Lazy w;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f4;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        LJJIJL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2591));
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (conversationLJII != null) {
            String strLJJJJLL = ConversationExtKt.LJJJJLL(conversationLJII);
            if (strLJJJJLL == null || strLJJJJLL.length() == 0) {
                C1839270xr0.LIZIZ.LJIILL(this.f3733t, new ALambdaS920S0100000_36(this, 194));
            }
        }
    }

    public final void LJJIJL() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        TextView textView = (TextView) value;
        String strLJFF = this.s.LIZ;
        if (strLJFF == null) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113bc4);
        }
        textView.setText(strLJFF);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Object value2 = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        TextView textView2 = (TextView) value2;
        String strLJJJJLL = ConversationExtKt.LJJJJLL(conversationLJII);
        if (strLJJJJLL == null) {
            strLJJJJLL = "";
        }
        textView2.setText(strLJJJJLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupNumberBlock(C0FQ7 itemData) {
        super(itemData);
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 335));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 334));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJIJL();
    }
}

package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1835070xkE;
import X.C531960Kmt;
import Y.ACListenerS45S0100000_8;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupQrV2Block extends AbstractC1755130vfI<GroupQrV2Block> {
    public final Lazy v;
    public final Lazy w;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d1ab2;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        TextView textView = (TextView) this.v.getValue();
        if (textView != null) {
            textView.setText(this.s.LIZ);
        }
        TextView textView2 = (TextView) this.w.getValue();
        if (textView2 != null) {
            textView2.setText(this.s.LIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 35));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupQrV2Block(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 503));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 502));
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        boolean zLIZ;
        int i2;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (ConversationExtKt.LLJJ(conversation)) {
            zLIZ = ((Boolean) C531960Kmt.LIZ.LIZIZ(conversation.getConversationId(), GroupOwnerABConstantsKt.LJIIJJI)).booleanValue();
        } else {
            zLIZ = C1835070xkE.LIZ(conversation);
        }
        if (zLIZ) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        LJJIIJ(i2);
    }
}

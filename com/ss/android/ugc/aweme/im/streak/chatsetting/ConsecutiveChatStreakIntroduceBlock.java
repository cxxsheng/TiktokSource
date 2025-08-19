package com.ss.android.ugc.aweme.im.streak.chatsetting;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C15NY;
import X.C1723450uqC;
import X.C1755000vf5;
import X.C1849310y7C;
import X.C20553215Nv;
import X.InterfaceC1754980vf3;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.ImStreakSwitchTextConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ConsecutiveChatStreakIntroduceBlock extends AbstractC1755130vfI<ConsecutiveChatStreakIntroduceBlock> implements InterfaceC1754980vf3 {
    public InterfaceC1861020yQ5 v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16fd;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final DuxTextView LJJIJL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final ViewGroup LJJIJLIJ() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public ConsecutiveChatStreakIntroduceBlock() {
        super(new C0FQ7(null, null, 0, 63));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 813));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 812));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 811));
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        String strLIZJ;
        String strLIZIZ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        TextView textView = (TextView) value;
        boolean z = true;
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strLIZJ = ImStreakSwitchTextConfig.LIZ().LJFF();
        } else {
            strLIZJ = ImStreakSwitchTextConfig.LIZ().LIZJ();
        }
        textView.setText(strLIZJ);
        DuxTextView duxTextViewLJJIJL = LJJIJL();
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strLIZIZ = ImStreakSwitchTextConfig.LIZ().LJ();
        } else {
            strLIZIZ = ImStreakSwitchTextConfig.LIZ().LIZIZ();
        }
        duxTextViewLJJIJL.setText(strLIZIZ);
        if (conversationLJII == null || !C1755000vf5.LIZ(conversationLJII)) {
            z = false;
        }
        if (z) {
            LJJIJL().setVisibility(8);
            LJJIL(this.f3733t);
        } else {
            LJJIJLIJ().setVisibility(8);
            LJJIJL().setVisibility(0);
        }
        View viewLJIILJJIL = LJIILJJIL();
        if (viewLJIILJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new ACListenerS45S0100000_8(this, 72));
        }
    }

    public final void LJJIL(String str) {
        if (str == null) {
            return;
        }
        if (this.v == null) {
            this.v = C20553215Nv.LIZIZ.LJIILLIIL();
        }
        ViewGroup viewGroupLJJIJLIJ = LJJIJLIJ();
        StreakUIConfigParams.Companion.getClass();
        C1849310y7C c1849310y7C = new C1849310y7C();
        c1849310y7C.LIZ.setTextSizeDp(14);
        c1849310y7C.LIZ.setAdaptLargeFontMode(false);
        C15NY c15ny = new C15NY((View) viewGroupLJJIJLIJ, str, "chat_setting", false, c1849310y7C.LIZ, 32);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.v;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(0);
        }
        LJJIJLIJ().setVisibility(0);
        InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.v;
        if (interfaceC1861020yQ52 != null) {
            interfaceC1861020yQ52.LIZ(c15ny);
        }
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (C1755000vf5.LIZ(conversation)) {
            LJJIJL().setVisibility(8);
            LJJIL(this.f3733t);
        } else {
            LJJIJLIJ().setVisibility(8);
            LJJIJL().setVisibility(0);
        }
    }
}

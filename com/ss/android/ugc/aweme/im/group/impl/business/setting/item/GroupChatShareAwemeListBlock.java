package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1723450uqC;
import X.C395790FXa;
import X.C575280MaZ;
import Y.ACListenerS21S0200000_8;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupChatShareAwemeListBlock extends AbstractC1755130vfI<GroupChatShareAwemeListBlock> {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16ee;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SpecificMsgListView) value).LIZIZ();
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        int i;
        String conversationId;
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        } else {
            Object value2 = this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(LJJI().getString(R.string.__res_0x7f1140df));
        }
        int screenWidth = UIUtils.getScreenWidth(LJIILJJIL().getContext());
        if (screenWidth > UExKt.LIZIZ(528)) {
            i = 5;
        } else {
            i = 4;
        }
        int iLIZIZ = (((screenWidth - UExKt.LIZIZ(32)) - LJJIJIL(32)) - (UExKt.LIZIZ(8) * (i - 1))) / i;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Object value3 = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        SpecificMsgListView specificMsgListView = (SpecificMsgListView) value3;
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        C395790FXa c395790FXa = new C395790FXa();
        c395790FXa.LIZ = 3;
        c395790FXa.LIZIZ = i;
        c395790FXa.LIZJ = iLIZIZ;
        c395790FXa.LIZLLL = (int) ((iLIZIZ / 75.0f) * 102);
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(C575280MaZ.LIZ);
        Intrinsics.checkNotNullParameter(intArray, "<set-?>");
        c395790FXa.LJ = intArray;
        specificMsgListView.LIZJ(conversationId, c395790FXa);
        Object value4 = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((SpecificMsgListView) value4).LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS21S0200000_8(this, conversationLJII, 22));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatShareAwemeListBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 194));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 192));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 193));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 191));
    }
}

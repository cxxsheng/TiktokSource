package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.AbstractC1755130vfI;
import X.C0FEA;
import X.C0FQ7;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C393710FPa;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupDissolveSettings;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupDissolveAndExitBlock extends AbstractC1755130vfI<GroupDissolveAndExitBlock> {
    public boolean v;
    public final Lazy w;
    public final Lazy x;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d16f0;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2593));
        if (!TextUtils.isEmpty(this.s.LIZ)) {
            Object value = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(this.s.LIZ);
        } else {
            Object value2 = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText("解散并退出群聊");
        }
        Object value3 = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((ImageView) value3).setImageResource(R.drawable.im_icon_group_dissolve);
        if (Intrinsics.areEqual(LJIILLIIL().LJ("quit"), ProfileManager.VERSION)) {
            LJJIJL();
        }
    }

    public final void LJJIJL() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        this.v = true;
        Lazy lazy = ImGroupDissolveSettings.LIZIZ;
        String strLIZIZ = ((C393710FPa) lazy.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = C0FEA.LIZ(R.string.__res_0x7f113caf);
        }
        duxAlertDialogBuilder.title(strLIZIZ);
        String strLIZ = ((C393710FPa) lazy.getValue()).LIZ();
        if (strLIZ == null) {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f113e6c);
        }
        duxAlertDialogBuilder.message(strLIZ);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113e6b, new ALambdaS945S0100000_8(this, 44));
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f113bee, AFLambdaS417S0000000_4.get$arr$(68));
        duxAlertDialogBuilder.show();
        C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(conversationLJII);
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        C1866710yZG.LJFF("chat_disband_click", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupDissolveAndExitBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 197));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 196));
    }
}

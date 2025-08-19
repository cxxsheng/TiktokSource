package com.ss.android.ugc.aweme.im.sdk.group.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS580S0200000_2;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RemoveMemberDialogHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static void LIZ(Context context, Conversation conversation, Function1 callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJLIL(conversation)) {
                final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d188f, (ViewGroup) null);
                DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k8w);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2((Object) duxCheckBox, 2798));
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title(R.string.__res_0x7f114364);
                duxAlertDialogBuilder.body(new StyleController() { // from class: X.03nH
                    @Override // com.bytedance.dux.dialog.alert.StyleController
                    public final void attachToDialog(DuxAlertDialog dialog) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                    }

                    @Override // com.bytedance.dux.dialog.alert.StyleController
                    public final void attachToParent(Context context2, FrameLayout parent) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        parent.addView(viewInflate);
                    }
                });
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS580S0200000_2(callback, (Function1<? super Boolean, Unit>) duxCheckBox, (DuxCheckBox) 6));
                duxAlertDialogBuilder.show();
                return;
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder2.title(R.string.__res_0x7f114364);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder2, R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder2.LJIILIIL(R.string.__res_0x7f113d5f, new ALambdaS938S0100000_1(callback, (Function1<? super Integer, Unit>) 21));
            duxAlertDialogBuilder2.show();
        }
    }
}

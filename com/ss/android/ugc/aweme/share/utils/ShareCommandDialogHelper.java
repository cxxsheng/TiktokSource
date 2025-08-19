package com.ss.android.ugc.aweme.share.utils;

import X.C20657915lm;
import X.InterfaceC20657615lj;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareCommandDialogHelper {
    public static final ShareCommandDialogHelper LIZ = new ShareCommandDialogHelper();

    public static void LIZIZ(InterfaceC20657615lj interfaceC20657615lj, String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (ShareAppJumpUtils.LIZIZ(ShareManager.inst().getShareItem(channel), UGFileUtilsKt.getContext(), C20657915lm.LIZ())) {
            if (interfaceC20657615lj != null) {
                interfaceC20657615lj.LIZIZ();
            }
        } else {
            if (interfaceC20657615lj == null) {
                return;
            }
            interfaceC20657615lj.LIZJ();
        }
    }

    public static void LIZ(String str, Context context, LinearLayout linearLayout, ViewGroup.LayoutParams layoutParams) {
        if (str.length() == 0) {
            return;
        }
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setText(str);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse2));
        duxTextView.setGravity(17);
        linearLayout.addView(duxTextView, layoutParams);
    }

    public static void LIZJ(Context context, String channel, String message, String desc, int i, int i2, final Function0 function0, final Function0 function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(desc, "desc");
        InterfaceC20657615lj interfaceC20657615lj = new InterfaceC20657615lj() { // from class: X.15ll
            @Override // X.InterfaceC20657615lj
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC20657615lj
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20657615lj
            public final void onDismiss() {
            }

            @Override // X.InterfaceC20657615lj
            public final void onShow() {
            }

            @Override // X.InterfaceC20657615lj
            public final void LIZ() {
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // X.InterfaceC20657615lj
            public final void LIZLLL() {
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        };
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZLLL(context, channel, message, desc, string, string2, interfaceC20657615lj, new Bundle());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r4, java.lang.String r5, final java.lang.String r6, final java.lang.String r7, java.lang.String r8, java.lang.String r9, final X.InterfaceC20657615lj r10, final android.os.Bundle r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "positiveButton"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "negativeButton"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r0 = r5.hashCode()
            switch(r0) {
                case -929929834: goto L8b;
                case -791575966: goto L94;
                case 3616: goto La0;
                case 108102557: goto La9;
                case 113011944: goto Lb7;
                default: goto L2a;
            }
        L2a:
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r3 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r3.<init>(r4)
            android.app.Activity r0 = X.C1280360jJX.LIZIZ(r4)
            boolean r0 = X.C1084620eDp.LIZ(r0)
            r2 = 1
            if (r0 != 0) goto L42
            X.15k7 r0 = new X.15k7
            r0.<init>()
            r3.LJIILL(r0, r2)
        L42:
            r0 = 2131853380(0x7f118044, float:1.9340405E38)
            r3.title(r0)
            X.15dZ r0 = new X.15dZ
            r0.<init>()
            r3.body(r0)
            kotlin.jvm.internal.ALambdaS241S1100000_42 r1 = new kotlin.jvm.internal.ALambdaS241S1100000_42
            r0 = 2
            r1.<init>(r10, r5, r0)
            r3.positiveButton(r8, r1)
            kotlin.jvm.internal.ALambdaS979S0100000_42 r1 = new kotlin.jvm.internal.ALambdaS979S0100000_42
            r0 = 59
            r1.<init>(r10, r0)
            r3.negativeButton(r9, r1)
            X.15lk r0 = new X.15lk
            r0.<init>()
            r3.getClass()
            r3.LIZIZ = r0
            Y.ADListenerS722S0100000_42 r1 = new Y.ADListenerS722S0100000_42
            r0 = 18
            r1.<init>(r10, r0)
            r3.onDismiss(r1)
            com.bytedance.dux.dialog.alert.DuxAlertDialog r1 = r3.LIZ()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r1)
            r0 = 0
            r1.setCanceledOnTouchOutside(r0)
            X.15lo r0 = new X.15lo
            r0.<init>(r2)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            return
        L8b:
            java.lang.String r0 = "weixin_moments"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L9d
            goto L2a
        L94:
            java.lang.String r0 = "weixin"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L9d
            goto L2a
        L9d:
            java.lang.String r8 = "去微信粘贴"
            goto L2a
        La0:
            java.lang.String r0 = "qq"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Lb3
            goto L2a
        La9:
            java.lang.String r0 = "qzone"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Lb3
            goto L2a
        Lb3:
            java.lang.String r8 = "去QQ粘贴"
            goto L2a
        Lb7:
            java.lang.String r0 = "weibo"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2a
            java.lang.String r8 = "去微博粘贴"
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.utils.ShareCommandDialogHelper.LIZLLL(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.15lj, android.os.Bundle):void");
    }
}

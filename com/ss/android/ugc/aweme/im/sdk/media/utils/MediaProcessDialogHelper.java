package com.ss.android.ugc.aweme.im.sdk.media.utils;

import android.app.AlertDialog;
import com.bytedance.ies.popviewmanager.utils.CommonUtilsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes48.dex */
public final class MediaProcessDialogHelper {
    public static final MediaProcessDialogHelper LIZ = new MediaProcessDialogHelper();

    public static void LIZ(AlertDialog alertDialog) {
        CommonUtilsKt.LIZ(new ALambdaS873S0100000_42(alertDialog, 342));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.AlertDialog LIZIZ(X.C1GMQ r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9) {
        /*
            r7 = this;
            java.lang.String r0 = "onCanCel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.app.Activity r5 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            r1 = 0
            if (r5 != 0) goto Ld
            return r1
        Ld:
            r0 = 2131564482(0x7f0d17c2, float:1.875445E38)
            android.view.View r4 = android.view.View.inflate(r5, r0, r1)
            r0 = 2131380072(0x7f0a4768, float:1.8380423E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0 = 2131398066(0x7f0a8db2, float:1.8416919E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 0
            if (r8 == 0) goto La8
            X.1GMO r0 = r8.LIZIZ
            if (r0 == 0) goto L9e
            boolean r1 = r0.LIZLLL
            r0 = 1
            if (r1 != r0) goto L9e
            X.1GMO r0 = r8.LIZIZ
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto L40
            X.1GMO r0 = r8.LIZIZ
            java.lang.String r0 = r0.LIZ()
        L40:
            r2.setText(r0)
            com.bytedance.dux.drawable.SpinnerProgressDrawable r0 = new com.bytedance.dux.drawable.SpinnerProgressDrawable
            r0.<init>()
            r6.setImageDrawable(r0)
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r5)
            android.app.AlertDialog r2 = r0.create()
            r0 = 2131368363(0x7f0a19ab, float:1.8356674E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            Y.ACListenerS4S0300000_2 r1 = new Y.ACListenerS4S0300000_2
            r0 = 104(0x68, float:1.46E-43)
            r1.<init>(r5, r9, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r5, r1)
            r0 = 2131401749(0x7f0a9c15, float:1.8424389E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "0%"
            r1.setText(r0)
            if (r8 == 0) goto L81
            com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper$showDialog$2 r0 = new com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper$showDialog$2
            r0.<init>()
            r8.LIZLLL = r0
        L81:
            android.view.Window r1 = r2.getWindow()
            if (r1 == 0) goto L8d
            r0 = 17170445(0x106000d, float:2.461195E-38)
            r1.setBackgroundDrawableResource(r0)
        L8d:
            r2.setView(r4)
            r2.setCancelable(r3)
            kotlin.jvm.internal.ALambdaS833S0100000_2 r1 = new kotlin.jvm.internal.ALambdaS833S0100000_2
            r0 = 312(0x138, float:4.37E-43)
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt.runOnMain(r7, r1)
            return r2
        L9e:
            X.1GMO r0 = r8.LIZIZ
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.LIZ()
            if (r0 != 0) goto L40
        La8:
            java.lang.String r0 = "加载中"
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper.LIZIZ(X.1GMQ, kotlin.jvm.functions.Function0):android.app.AlertDialog");
    }
}

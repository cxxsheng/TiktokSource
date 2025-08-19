package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system;

import X.C1747390vSo;
import X.C1ITA;
import X.C581490Mka;
import X.InterfaceC1747450vSu;
import X.InterfaceC581770Ml2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TextGuideNoticeComponent implements InterfaceC581770Ml2 {
    public final String LIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public TextGuideNoticeComponent() {
        String FULL_ACTION = SystemContent.StyleType.FULL_ACTION;
        Intrinsics.checkNotNullExpressionValue(FULL_ACTION, "FULL_ACTION");
        this.LIZ = FULL_ACTION;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, boolean z) {
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        String strLIZJ = ImPushGuideUnificationSetting.LIZ().LIZJ();
        if (strLIZJ == null) {
            if (systemContent != null) {
                strLIZJ = systemContent.getLeftIconUrl();
            } else {
                strLIZJ = null;
            }
        }
        C1747390vSo.LIZ(iconIv, strLIZJ, new InterfaceC1747450vSu() { // from class: X.0vSt
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                iconIv.setVisibility(8);
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                iconIv.setVisibility(0);
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZJ(Message msg, SystemContent systemContent, TextView textView, boolean z) {
        String style;
        SystemContent.Key[] template;
        SystemContent.Key[] template2;
        SystemContent.Key key;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (systemContent != null && (template = systemContent.getTemplate()) != null && template.length > 0 && systemContent != null && (template2 = systemContent.getTemplate()) != null && (key = template2[0]) != null) {
            String str = C1ITA.LJII;
            if (str == null) {
                str = "去开启 >";
            }
            key.setName(str);
        }
        if (systemContent != null) {
            style = systemContent.getStyle();
        } else {
            style = null;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    @Override // X.InterfaceC581770Ml2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.im.core.model.Message r11, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r12, android.content.Context r13, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r14) {
        /*
            r10 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LIZ
            r0.getClass()
            java.lang.String r1 = "text_notice"
            com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide r0 = com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager.LJIIJ(r1)
            if (r0 == 0) goto L1a
            r0.LJ()
        L1a:
            com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp$ImPushGuideUnificationExpConfig r0 = com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp.LIZIZ()
            boolean r0 = r0.getNotice_use_psort()
            if (r0 == 0) goto La3
            r9 = 0
            if (r12 == 0) goto L6c
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r12.getTemplate()
            if (r0 == 0) goto L6c
            int r0 = r0.length
            if (r0 <= 0) goto L6c
            r4 = 0
            if (r12 == 0) goto L6f
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent$Key[] r0 = r12.getTemplate()
            if (r0 == 0) goto L6f
            r0 = r0[r9]
            if (r0 == 0) goto L6f
            java.util.Map r0 = r0.getExtra()
            if (r0 == 0) goto L70
            java.lang.Object r5 = r0.get(r1)
            java.lang.String r5 = (java.lang.String) r5
        L49:
            java.lang.String r8 = "group_id"
            if (r0 == 0) goto L6d
            java.lang.Object r7 = r0.get(r8)
        L51:
            java.lang.String r6 = "rule_id"
            if (r0 == 0) goto L59
            java.lang.Object r4 = r0.get(r6)
        L59:
            if (r5 != 0) goto L72
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0ve1 r1 = r0.getInnerPush()
            r0 = 350(0x15e, float:4.9E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            r1.LJIIJ(r0)
        L6c:
            return
        L6d:
            r7 = r4
            goto L51
        L6f:
            r0 = r4
        L70:
            r5 = r4
            goto L49
        L72:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0ve1 r3 = r0.getInnerPush()
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "show_reason"
            java.lang.String r0 = "first_send_message"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r9] = r0
            r1 = 1
            kotlin.Pair r0 = kotlin.TuplesKt.to(r8, r7)
            r2[r1] = r0
            r1 = 2
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r4)
            r2[r1] = r0
            java.util.HashMap r1 = kotlin.collections.MapsKt.hashMapOf(r2)
            r0 = 351(0x15f, float:4.92E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            r3.LJIILLIIL(r5, r1, r0)
            return
        La3:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0ve1 r1 = r0.getInnerPush()
            r0 = 352(0x160, float:4.93E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            r1.LJIIJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.TextGuideNoticeComponent.LJI(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent, android.content.Context, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }
}

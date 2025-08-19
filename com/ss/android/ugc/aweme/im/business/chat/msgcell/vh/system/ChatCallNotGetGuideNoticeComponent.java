package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system;

import X.C1747390vSo;
import X.C581490Mka;
import X.InterfaceC1747450vSu;
import X.InterfaceC581770Ml2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatCallNotGetGuideNoticeComponent implements InterfaceC581770Ml2 {
    public final String LIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public ChatCallNotGetGuideNoticeComponent() {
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
        C1747390vSo.LIZ(iconIv, strLIZJ, new InterfaceC1747450vSu() { // from class: X.0vSs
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
        if (systemContent != null) {
            systemContent.setTips("开启朋友通知，不再错过通话和一起看  {{1}}");
            if (systemContent != null && (template = systemContent.getTemplate()) != null && template.length > 0 && systemContent != null && (template2 = systemContent.getTemplate()) != null && (key = template2[0]) != null) {
                key.setName("去开启 >");
            }
        }
        if (systemContent != null) {
            style = systemContent.getStyle();
        } else {
            style = null;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message msg, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
        PlatformAbility.LIZIZ.getInnerPush().LJIIJ(AFLambdaS365S0000000_12.get$arr$(349));
    }
}

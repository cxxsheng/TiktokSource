package com.ss.android.ugc.aweme.im.streak.notice;

import X.C1747390vSo;
import X.C581490Mka;
import X.InterfaceC1747450vSu;
import X.InterfaceC581770Ml2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FlameNewSystemComponent implements InterfaceC581770Ml2 {
    public final String LIZ;
    public String LIZIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public FlameNewSystemComponent() {
        String FULL_ACTION = SystemContent.StyleType.FULL_ACTION;
        Intrinsics.checkNotNullExpressionValue(FULL_ACTION, "FULL_ACTION");
        this.LIZ = FULL_ACTION;
        this.LIZIZ = "";
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        SystemContent.Key[] template;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (systemContent != null && (template = systemContent.getTemplate()) != null) {
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null && (str = extra.get("consecutive_chat_level")) != null) {
                    this.LIZIZ = str;
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, boolean z) {
        String leftIconUrl;
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        if (systemContent != null) {
            leftIconUrl = systemContent.getLeftIconUrl();
        } else {
            leftIconUrl = null;
        }
        C1747390vSo.LIZ(iconIv, leftIconUrl, new InterfaceC1747450vSu() { // from class: com.ss.android.ugc.aweme.im.streak.notice.FlameNewSystemComponent$bindLeftIcon$1
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                Map<String, String> map = ChatMilestoneUIManager.LIZ;
                ChatMilestoneUIManager.LIZ(this.LIZIZ, "", false, new ALambdaS918S0100000_34(iconIv, 865));
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        String str;
        SystemContent.Key key;
        Map<String, String> extra;
        Intrinsics.checkNotNullParameter(msg, "msg");
        SystemContent.Key[] template = systemContent.getTemplate();
        if (template == null || (key = (SystemContent.Key) ArraysKt___ArraysKt.getOrNull(template, 0)) == null || (extra = key.getExtra()) == null || (str = extra.get("consecutive_chat_level")) == null) {
            str = "";
        }
        SystemNoticeMobHelper.LIZJ(str, msg, systemContent, sessionInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    @Override // X.InterfaceC581770Ml2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r3, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r4, android.widget.TextView r5, boolean r6) {
        /*
            r2 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "textView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 == 0) goto L1e
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting.LIZ
            java.lang.String r1 = r2.LIZIZ
            r0 = 0
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting.LIZJ(r1, r6, r0)
            r4.setTips(r0)
            java.lang.String r1 = r4.getStyle()
            if (r1 != 0) goto L20
        L1e:
            java.lang.String r1 = r2.LIZ
        L20:
            r0 = 0
            com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper.LJIIZILJ(r3, r4, r5, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.notice.FlameNewSystemComponent.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent, android.widget.TextView, boolean):void");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message msg, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        C581490Mka.LIZIZ(msg, context);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = msg.getConversationId();
        ALambdaS257S0300000_34 aLambdaS257S0300000_34 = new ALambdaS257S0300000_34(context, msg, this, 32);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS257S0300000_34, false);
    }
}

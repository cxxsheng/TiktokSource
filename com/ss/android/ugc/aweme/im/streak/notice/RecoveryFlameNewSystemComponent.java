package com.ss.android.ugc.aweme.im.streak.notice;

import X.C0K4F;
import X.C1707880uR5;
import X.C1747390vSo;
import X.C581490Mka;
import X.InterfaceC1747450vSu;
import X.InterfaceC581770Ml2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class RecoveryFlameNewSystemComponent implements InterfaceC581770Ml2 {
    public final String LIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public RecoveryFlameNewSystemComponent() {
        String TEXT_ACTION = SystemContent.StyleType.TEXT_ACTION;
        Intrinsics.checkNotNullExpressionValue(TEXT_ACTION, "TEXT_ACTION");
        this.LIZ = TEXT_ACTION;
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
        SystemNoticeMobHelper.LIZJ("chat_failed", msg, systemContent, sessionInfo);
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
        C1747390vSo.LIZ(iconIv, leftIconUrl, new InterfaceC1747450vSu() { // from class: com.ss.android.ugc.aweme.im.streak.notice.RecoveryFlameNewSystemComponent$bindLeftIcon$1
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                C1707880uR5.LJFF(iconIv);
                Map<String, String> map = ChatMilestoneUIManager.LIZ;
                ChatMilestoneUIManager.LIZ("disable", "", false, new ALambdaS918S0100000_34(iconIv, 866));
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C1707880uR5.LJFF(iconIv);
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message message, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        C581490Mka.LIZIZ(message, context);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZJ(Message msg, SystemContent systemContent, TextView textView, boolean z) {
        SystemContent systemContent2;
        String str;
        String style;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (systemContent == null) {
            systemContent2 = new SystemContent();
        } else {
            systemContent2 = systemContent;
        }
        String strLIZIZ = IMChatMilestoneSetting.LIZIZ("recovery", z);
        String strLIZJ = IMChatMilestoneSetting.LIZJ("recovery", z, false);
        SystemContent.Key[] template = systemContent2.getTemplate();
        String str4 = "";
        if (template == null) {
            str = "";
        } else {
            String str5 = "";
            str = "";
            for (SystemContent.Key key : template) {
                Map<String, String> extra = key.getExtra();
                if (extra != null) {
                    str2 = extra.get("recover_require_days");
                } else {
                    str2 = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                    if (str2 == null) {
                        str5 = "";
                    } else {
                        str5 = str2;
                    }
                }
                Map<String, String> extra2 = key.getExtra();
                if (extra2 != null && (str3 = extra2.get("recover_to_days")) != null) {
                    str = str3;
                }
            }
            str4 = str5;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZJ, "{day}", str4, false, 4, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strReplace$default);
        sb.append("  {{1}}");
        systemContent2.setTips(StringBuilderCache.release(sb));
        SystemContent.Key key2 = new SystemContent.Key();
        key2.setAction(18);
        key2.setKey(ProfileManager.VERSION);
        key2.setName(strLIZIZ);
        key2.setExtra(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recover_require_days", str4)));
        SystemContent.Key key3 = new SystemContent.Key();
        key3.setAction(18);
        key3.setKey("2");
        key3.setName(str4);
        key3.setExtra(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recover_require_days", str4)));
        SystemContent.Key key4 = new SystemContent.Key();
        key4.setAction(18);
        key4.setKey("3");
        key4.setName(str);
        key4.setExtra(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recover_to_days", str)));
        systemContent2.setTemplate(new SystemContent.Key[]{key2, key3, key4});
        String strLIZJ2 = C0K4F.LIZJ(systemContent2);
        if (strLIZJ2 != null) {
            msg.setContent(strLIZJ2);
        }
        if (systemContent == null || (style = systemContent.getStyle()) == null) {
            style = this.LIZ;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }
}

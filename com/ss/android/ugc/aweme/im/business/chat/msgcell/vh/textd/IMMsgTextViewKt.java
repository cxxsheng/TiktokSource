package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C0MYS;
import X.C0MZP;
import X.C1709480uTf;
import X.C1736770vBg;
import X.InterfaceC2297211EpA;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMMsgTextViewKt {
    public static final void LIZIZ(IMMsgTextView iMMsgTextView, TextContent textContent) {
        String text;
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        if (textContent != null) {
            text = textContent.getText();
        } else {
            text = null;
        }
        LIZJ(iMMsgTextView, text, "bpea-im_text_message_long_click_copy");
    }

    public static final void LIZ(Context context, String str, String bpeaScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bpeaScene, "bpeaScene");
        if (str != null && str.length() != 0) {
            Options.copyToClipboard(context, str, bpeaScene);
            PlatformAbility.LIZIZ.getReflow().LJFF(str);
        }
    }

    public static final void LIZJ(IMMsgTextView iMMsgTextView, String str, String bpeaScene) {
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(bpeaScene, "bpeaScene");
        if (str != null && str.length() != 0) {
            Options.copyToClipboard(iMMsgTextView.getContext(), str, bpeaScene);
            PlatformAbility.LIZIZ.getReflow().LJFF(str);
        }
    }

    public static final void LJFF(IMMsgTextView iMMsgTextView, Message msg, String text, boolean z) {
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(text, "text");
        LIZLLL(iMMsgTextView, msg, text, false, null, false, false, false, z, null, null);
    }

    public static final void LJIIIIZZ(IMMsgTextView iMMsgTextView, Message message, BaseContent baseContent, final BasicViewHolder<?> basicViewHolder) {
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(basicViewHolder, "basicViewHolder");
        if (message != null && baseContent != null) {
            if (C1709480uTf.LIZ(baseContent) && !message.isSelf()) {
                return;
            }
            iMMsgTextView.n = baseContent;
            iMMsgTextView.o = message;
            iMMsgTextView.LJII(message.isSelf(), new InterfaceC2297211EpA() { // from class: X.0MZR
                @Override // X.InterfaceC2297211EpA
                public final void LIZJ(CharSequence str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    basicViewHolder.g3().dismiss();
                }

                @Override // X.InterfaceC2297211EpA
                public final void LIZ(CharSequence str) {
                    View view;
                    Intrinsics.checkNotNullParameter(str, "str");
                    BasicViewHolder<?> basicViewHolder2 = basicViewHolder;
                    ContentViewContainer contentViewContainer = basicViewHolder2.x;
                    if (contentViewContainer != null && (view = contentViewContainer.LIZ) != null) {
                        basicViewHolder2.e4(view);
                    }
                }

                @Override // X.InterfaceC2297211EpA
                public final void LIZIZ(int i, int i2, CharSequence charSequence) {
                    int i3 = i2 - i;
                    if (charSequence != null && charSequence.length() == i3) {
                        return;
                    }
                    basicViewHolder.g3().dismiss();
                }
            });
        }
    }

    public static final void LJI(IMMsgTextView iMMsgTextView, Message msg, boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        iMMsgTextView.setAlpha(1.0f);
        if (!z2 && !Intrinsics.areEqual(MsgExtKt.LIZ(msg), Boolean.TRUE)) {
            z3 = false;
        } else {
            z3 = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z3);
        Context context = iMMsgTextView.getContext();
        if (msg.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else if (!z2 && z) {
            i = c0mysLIZ.LJJIII;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        iMMsgTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        if (z2) {
            i2 = 8388613;
        } else {
            i2 = 8388611;
        }
        iMMsgTextView.setGravity(i2);
    }

    public static final void LJIIIZ(IMMsgTextView iMMsgTextView, Message message, BaseContent baseContent, final InterfaceC581950MlK holderContext, final boolean z) {
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        if (message != null && baseContent != null) {
            if (C1709480uTf.LIZ(baseContent) && !message.isSelf()) {
                return;
            }
            iMMsgTextView.LJII(message.isSelf(), new InterfaceC2297211EpA() { // from class: X.0MZO
                @Override // X.InterfaceC2297211EpA
                public final void LIZJ(CharSequence str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    CellInteract cellInteractLIZ = holderContext.LIZ();
                    if (cellInteractLIZ != null) {
                        cellInteractLIZ.LJJIIZ();
                    }
                }

                @Override // X.InterfaceC2297211EpA
                public final void LIZ(CharSequence str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    View contentView = holderContext.getContentView();
                    if (contentView != null) {
                        boolean z2 = z;
                        InterfaceC581950MlK interfaceC581950MlK = holderContext;
                        if (z2) {
                            CellInteract cellInteractLIZ = interfaceC581950MlK.LIZ();
                            if (cellInteractLIZ != null) {
                                C0MZQ c0mzq = new C0MZQ();
                                c0mzq.LIZ = str.toString();
                                cellInteractLIZ.LJJJLZIJ(contentView, c0mzq);
                                return;
                            }
                            return;
                        }
                        CellInteract cellInteractLIZ2 = interfaceC581950MlK.LIZ();
                        if (cellInteractLIZ2 == null) {
                            return;
                        }
                        cellInteractLIZ2.LJJJLL(contentView);
                    }
                }

                @Override // X.InterfaceC2297211EpA
                public final void LIZIZ(int i, int i2, CharSequence charSequence) {
                    CellInteract cellInteractLIZ;
                    int i3 = i2 - i;
                    if ((charSequence != null && charSequence.length() == i3) || (cellInteractLIZ = holderContext.LIZ()) == null) {
                        return;
                    }
                    cellInteractLIZ.LJJIIZ();
                }
            });
        }
    }

    public static void LJII(IMMsgTextView iMMsgTextView, Message msg, TextContent content, boolean z, boolean z2, boolean z3, C0MZP c0mzp, Integer num, int i) {
        C0MZP c0mzp2 = c0mzp;
        boolean z4 = z2;
        if ((i & 8) != 0) {
            z4 = false;
        }
        Integer num2 = null;
        if ((i & 32) != 0) {
            c0mzp2 = null;
        }
        if ((i & 64) == 0) {
            num2 = num;
        }
        Intrinsics.checkNotNullParameter(iMMsgTextView, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        LIZLLL(iMMsgTextView, msg, content.getText(), C1736770vBg.LJIIIZ(msg, content), content.getRichTextInfos(), z, content.isDefault(), z4, z3, c0mzp2, num2);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r21, com.bytedance.im.core.model.Message r22, java.lang.String r23, boolean r24, java.util.ArrayList<com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo> r25, boolean r26, boolean r27, boolean r28, boolean r29, X.C0MZP r30, java.lang.Integer r31) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt.LIZLLL(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView, com.bytedance.im.core.model.Message, java.lang.String, boolean, java.util.ArrayList, boolean, boolean, boolean, boolean, X.0MZP, java.lang.Integer):void");
    }
}

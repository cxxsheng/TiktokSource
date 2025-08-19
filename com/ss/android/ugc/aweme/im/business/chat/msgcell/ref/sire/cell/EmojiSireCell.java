package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0MYS;
import X.C1702080uHj;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745320vPT;
import X.C576700Mcr;
import X.C576790Md0;
import X.InterfaceC576170Mc0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.EmojiSireCell;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EmojiSireCell extends AbstractC576280McB {
    public static final int o = UnitUtils.dp2px(120.0d);
    public static final int p = UnitUtils.dp2px(120.0d);
    public static final int q = UnitUtils.dp2px(48.0d);
    public static final String r = "EmojiSireCell";
    public static final float s;
    public EmojiContent i;
    public DmtTextView j;
    public RemoteImageView k;
    public final C0MYS l;

    /* renamed from: m, reason: collision with root package name */
    public String f10497m;
    public String n;

    @Override // X.AbstractC576280McB
    public final void LJIILL() {
        this.g = null;
        this.f10497m = null;
        this.n = null;
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        Companion.LIZIZ(this.e, this.g, this.f, this.i, this.j);
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        DmtTextView dmtTextView;
        super.LJFF();
        View view = this.d;
        RemoteImageView remoteImageView = null;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
        } else {
            dmtTextView = null;
        }
        this.j = dmtTextView;
        View view2 = this.d;
        if (view2 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tc8);
        }
        this.k = remoteImageView;
    }

    static {
        float dimensionPixelSize;
        if (ABIMExperienceOptPart1.LJFF()) {
            dimensionPixelSize = ABIMExperienceOptPart1.LJIIL();
        } else if (ABIMExperienceOptPart1.LIZLLL()) {
            dimensionPixelSize = ABIMExperienceOptPart1.LJ();
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        s = dimensionPixelSize;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiSireCell(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c5b);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.l = MessageCellStyleHelper.LIZ(false);
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        String uri;
        String emojiId;
        UrlModel url;
        String emojiId2;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
        String content = null;
        if (!(refMsgContent instanceof EmojiContent)) {
            refMsgContent = null;
        }
        EmojiContent emojiContent = (EmojiContent) refMsgContent;
        this.i = emojiContent;
        if (emojiContent != null && emojiContent.getEmojiId() != null) {
            String str = this.f10497m;
            EmojiContent emojiContent2 = this.i;
            if (emojiContent2 != null) {
                emojiId2 = emojiContent2.getEmojiId();
            } else {
                emojiId2 = null;
            }
            if (Intrinsics.areEqual(str, emojiId2)) {
                return;
            }
        }
        EmojiContent emojiContent3 = this.i;
        if (emojiContent3 != null && (url = emojiContent3.getUrl()) != null) {
            uri = url.getUri();
            if (uri != null && Intrinsics.areEqual(uri, this.n)) {
                return;
            }
        } else {
            uri = null;
        }
        this.n = uri;
        EmojiContent emojiContent4 = this.i;
        if (emojiContent4 != null) {
            emojiId = emojiContent4.getEmojiId();
        } else {
            emojiId = null;
        }
        this.f10497m = emojiId;
        if (Companion.LIZ(this.i, refMsgHint.getCurrentMsg(), this.k, true, new ALambdaS1000S0100000_13(this, 4), new ALambdaS941S0100000_4(this, 58), new ALambdaS897S0100000_13(this, 370))) {
            RemoteImageView remoteImageView = this.k;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            DmtTextView dmtTextView = this.j;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = this.j;
        if (dmtTextView2 != null) {
            RefMsgHint refMsgHint2 = this.g;
            if (refMsgHint2 != null) {
                content = refMsgHint2.getContent();
            }
            dmtTextView2.setText(content);
        }
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
            DmtTextView dmtTextView3 = this.j;
            if (dmtTextView3 != null) {
                dmtTextView3.setBackgroundResource(this.l.LIZJ);
            }
        } else {
            DmtTextView dmtTextView4 = this.j;
            if (dmtTextView4 != null) {
                dmtTextView4.setBackgroundResource(this.l.LIZ);
            }
        }
        RemoteImageView remoteImageView2 = this.k;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        DmtTextView dmtTextView5 = this.j;
        if (dmtTextView5 == null) {
            return;
        }
        dmtTextView5.setVisibility(0);
    }

    /* loaded from: classes29.dex */
    public static final class Companion {
        public static void LIZIZ(InterfaceC576170Mc0 interfaceC576170Mc0, RefMsgHint refMsgHint, final Context context, final EmojiContent emojiContent, final View view) {
            final Message currentMsg;
            final SessionInfo sessionInfo;
            ReferenceInfo referenceInfo;
            Long l;
            Intrinsics.checkNotNullParameter(context, "context");
            if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null && (sessionInfo = interfaceC576170Mc0.getSessionInfo()) != null && (referenceInfo = currentMsg.getReferenceInfo()) != null && (l = referenceInfo.referenced_message_id) != null) {
                final long jLongValue = l.longValue();
                C576700Mcr c576700Mcr = C576700Mcr.LIZ;
                ReferenceInfo referenceInfo2 = currentMsg.getReferenceInfo();
                c576700Mcr.getClass();
                if (C576700Mcr.LJ(referenceInfo2) || sessionInfo.getChatType() == 6) {
                    return;
                }
                C576790Md0.LJIIJ(context, refMsgHint);
                C1745320vPT.LIZ().LJFF(jLongValue, C1723450uqC.LIZ().LJII(currentMsg.getConversationId()), new IRequestListener<Message>() { // from class: X.0Me2
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String str = EmojiSireCell.r;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RefMsg Detail Error ");
                        sb.append(iMError);
                        IMLog.e(str, StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        String str;
                        boolean z;
                        String str2;
                        Message message2 = message;
                        if (message2 != null && C1731120v2Z.LIZIZ(message2, emojiContent)) {
                            C1724700usD.LJIILJJIL(message2);
                            int i = EmojiSireCell.o;
                            SessionInfo sessionInfo2 = sessionInfo;
                            Message message3 = currentMsg;
                            long j = jLongValue;
                            Context context2 = context;
                            EmojiContent emojiContent2 = emojiContent;
                            View view2 = view;
                            if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                                str = "group";
                            } else {
                                str = "private";
                            }
                            if (message3.getMsgStatus() != 2 && message3.getMsgStatus() != 5) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (emojiContent2 != null) {
                                String conversationId = message3.getConversationId();
                                long conversationShortId = message3.getConversationShortId();
                                long sender = message2.getSender();
                                Fragment fragmentLIZ = C1728220uxt.LIZ(21, view2);
                                if (sessionInfo2 != null && sessionInfo2.getFromHalfScreen()) {
                                    str2 = "chat_half";
                                } else {
                                    str2 = "chat";
                                }
                                C1731120v2Z.LIZLLL(context2, conversationId, emojiContent2, str, "single_click", z, j, conversationShortId, sender, null, fragmentLIZ, false, null, str2, 23040);
                            }
                        }
                    }
                });
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x009d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZ(final com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r14, com.bytedance.im.core.model.Message r15, final com.ss.android.ugc.aweme.base.ui.RemoteImageView r16, final boolean r17, kotlin.jvm.functions.Function3 r18, kotlin.jvm.functions.Function2 r19, kotlin.jvm.functions.Function1 r20) {
            /*
                Method dump skipped, instructions count: 374
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.EmojiSireCell.Companion.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.base.ui.RemoteImageView, boolean, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):boolean");
        }
    }
}

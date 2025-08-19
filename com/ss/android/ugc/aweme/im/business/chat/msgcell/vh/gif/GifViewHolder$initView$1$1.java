package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif;

import X.C1723450uqC;
import X.C1724530urw;
import X.C1724620us5;
import X.C1848800y6N;
import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes29.dex */
public /* synthetic */ class GifViewHolder$initView$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public GifViewHolder$initView$1$1(Object obj) {
        super(0, obj, GifViewHolder.class, "onPKClick", "onPKClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EmojiContent emojiContent;
        String str;
        String str2;
        final GifViewHolder gifViewHolder = (GifViewHolder) this.receiver;
        BaseContent baseContent = gifViewHolder.C1;
        Context context = null;
        if (baseContent instanceof EmojiContent) {
            emojiContent = (EmojiContent) baseContent;
        } else {
            emojiContent = null;
        }
        final EmojiContent emojiContentCopy = EmojiContent.copy(false, emojiContent);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(gifViewHolder.b5);
        if (conversationLJII != null) {
            if (ConversationExtKt.LJZI(conversationLJII)) {
                str = "creator_fans";
            } else if (ConversationExtKt.LLIIJI(conversationLJII)) {
                str = "fans";
            } else {
                str = "";
            }
            if (conversationLJII.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            String str3 = C1848800y6N.LIZ;
            C1848800y6N.LJJZZIII(str, str2);
            final C1724620us5 c1724620us5 = new C1724620us5();
            SessionInfo sessionInfo = gifViewHolder.n4;
            if (sessionInfo != null) {
                C1724530urw.LIZIZ(c1724620us5, sessionInfo);
            }
            RemoteImageView remoteImageView = gifViewHolder.M4;
            if (remoteImageView != null) {
                context = remoteImageView.getContext();
            }
            new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uPH
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = gifViewHolder.b5;
                    c1743650vMmLIZIZ.LJI(c1724620us5);
                    c1743650vMmLIZIZ.LJIIJ(emojiContentCopy);
                    c1743650vMmLIZIZ.LJII();
                }
            }).sendMsg();
        }
    }
}

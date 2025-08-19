package com.bytedance.ies.ugc.aweme.hunter.jsbmethod.comment.reply;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import X.InterfaceC1051350dMA;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentTrackNodeForSearch implements InterfaceC1051350dMA {
    public Map<String, ? extends Object> a;

    public CommentTrackNodeForSearch() {
        this(null);
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA SE() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return null;
    }

    public CommentTrackNodeForSearch(Object obj) {
        this.a = null;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 params, String eventName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.a == null) {
            return;
        }
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, this, 3));
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.ENTER_PERSONAL_DETAIL);
    }
}

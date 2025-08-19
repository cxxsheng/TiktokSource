package com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter;

import X.C105Y;
import X.C14M6;
import X.C1AIX;
import android.view.View;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.LimitedSizeQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import java.util.AbstractSequentialList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RecentShowItemsPresenter extends CellAppearStatePresenter {
    public final Lazy n;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter
    public final String LJI() {
        Aweme aweme = this.i;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellAppearStatePresenter
    public final void LJII(Aweme aweme) {
        boolean z;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        HangoutPageBridge hangoutPageBridge = (HangoutPageBridge) this.n.getValue();
        FeedScene scene = this.f;
        hangoutPageBridge.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C14M6.LIZ[scene.LIZ.ordinal()] == 1) {
            z = true;
        } else {
            z = false;
        }
        String nickname = null;
        if (z && (aid = aweme.getAid()) != null && aid.length() != 0) {
            Iterator it = ((AbstractSequentialList) hangoutPageBridge.c.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(aweme.getAid(), ((AfterFeedExtra.SugSource) next).getId())) {
                    if (next != null) {
                        ((LinkedList) hangoutPageBridge.c.getValue()).remove(next);
                    }
                }
            }
            ((LimitedSizeQueue) hangoutPageBridge.c.getValue()).add(new AfterFeedExtra.SugSource(aweme.getAid(), Long.valueOf(System.currentTimeMillis())));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppear: author=");
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentShowItemsPresenter(View itemView, C1AIX vhContext) {
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 43));
    }
}

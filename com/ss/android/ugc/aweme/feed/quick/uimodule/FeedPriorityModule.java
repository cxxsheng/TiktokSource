package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.InterfaceC792730UwW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class FeedPriorityModule extends QUIModule implements InterfaceC792730UwW {
    public FeedPriorityModule() {
        super(-1);
    }

    public FeedPriorityModule(int i) {
        super(i);
    }

    public FeedPriorityModule(Object obj) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPriorityModule.handleConflict old (");
        String desc = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(')');
        StringBuilderCache.release(sb);
        Iterator<QUIModule> it = conflictModule.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (QUIModule) it.next();
            if (obj instanceof InterfaceC792730UwW) {
                if (((InterfaceC792730UwW) obj).priority() >= priority()) {
                    return QUIAction.HIDE;
                }
            } else {
                return QUIAction.HIDE;
            }
        }
        return QUIAction.REPLACE;
    }
}

package com.ss.android.ugc.aweme.task.commontask.videotask.rule.detail;

import X.C1037103uo;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRuleV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TaskDetailComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "TaskDetailComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause:");
        sb.append(this.a.getFeedParamP().getEventType());
        ALog.d("TaskDetailComponent", StringBuilderCache.release(sb));
        PageRuleV2.LJIIIIZZ.a.postValue("");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        C1037103uo c1037103uo = PageRuleV2.LJIIIIZZ;
        c1037103uo.a.postValue(this.a.getFeedParamP().getEventType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume:");
        sb.append(this.a.getFeedParamP().getEventType());
        ALog.d("TaskDetailComponent", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskDetailComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1037103uo c1037103uo = PageRuleV2.LJIIIIZZ;
        if (!Intrinsics.areEqual(c1037103uo.a.getValue(), this.a.getFeedParamP().getEventType())) {
            c1037103uo.a.postValue(this.a.getFeedParamP().getEventType());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleResumeP:");
            sb.append(this.a.getFeedParamP().getEventType());
            ALog.d("TaskDetailComponent", StringBuilderCache.release(sb));
        }
    }
}

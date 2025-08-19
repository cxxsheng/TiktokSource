package com.ss.android.ugc.aweme.feed.plato.localtest;

import X.C03DB;
import X.C03DC;
import X.C1690660tzJ;
import X.C360801Ln;
import X.InterfaceC1659530tB6;
import Y.AContinuationS657S0100000_1;
import android.os.Bundle;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEventbusUnregisterRemove;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class UgLocalTestComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "UgLocalTestComponent";
    }

    public static final class UgLocalTestComponentFactory implements IBaseListFragmentComponentFactory {
        public static UgLocalTestComponentFactory LJJIIJ() {
            return new UgLocalTestComponentFactory();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
        public final String getId() {
            return "com.ss.android.ugc.aweme.feed.plato.localtest.UgLocalTestComponentFactory";
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
        public final ComponentCreateType createType() {
            return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
        public final boolean LIZ(FeedParam feedParam) {
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            return false;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
        public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new UgLocalTestComponent(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (!((Boolean) LivePreviewEventbusUnregisterRemove.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgLocalTestComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onGetLivePreviewAwemeEvent(C03DB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.feedDataContext().getCurrentItem();
    }

    @Subscribe
    public final void onInsertLivePreviewEvent(C360801Ln event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (!((Boolean) LivePreviewEventbusUnregisterRemove.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onInsertVsBarEvent(C03DC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Task.delay(100L).continueWith(new AContinuationS657S0100000_1(this, 1), Task.UI_THREAD_EXECUTOR);
    }
}

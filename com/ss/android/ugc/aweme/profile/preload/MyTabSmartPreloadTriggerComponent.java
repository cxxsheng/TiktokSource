package com.ss.android.ugc.aweme.profile.preload;

import X.C13ES;
import X.C871930Y2i;
import X.C928050a9I;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class MyTabSmartPreloadTriggerComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MyTabSmartPreloadTriggerComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        Log.i("MyTabPreload", "onDestroy");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyTabSmartPreloadTriggerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe
    public final void onLivePreviewPlayEventListener(C928050a9I c928050a9I) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLivePreviewPlayEventListener status:");
        if (c928050a9I != null) {
            numValueOf = Integer.valueOf(c928050a9I.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Log.i("MyTabPreload", StringBuilderCache.release(sb));
        if (c928050a9I != null && c928050a9I.LIZIZ == 0) {
            C13ES.LIZJ();
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoPlayerEvent status:");
        if (c871930Y2i != null) {
            numValueOf = Integer.valueOf(c871930Y2i.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Log.i("MyTabPreload", StringBuilderCache.release(sb));
        if (c871930Y2i != null && c871930Y2i.LIZJ == 5) {
            C13ES.LIZJ();
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        Log.i("MyTabPreload", "onViewCreated");
    }
}

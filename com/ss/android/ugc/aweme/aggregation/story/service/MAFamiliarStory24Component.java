package com.ss.android.ugc.aweme.aggregation.story.service;

import X.C21629419e5;
import X.C21629519e6;
import X.C8294035t;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes12.dex */
public final class MAFamiliarStory24Component extends BaseComponent<ViewModel> {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFamiliarStory24Component";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        EventBusWrapper.safeRegisterOnCreate(this, getActivity());
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 15) {
            Object obj = event.LIZIZ;
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            if (C21629519e6.LJJJZ(aweme)) {
                C8294035t.LIZ().storeLong("story_24_publish_timestamp", System.currentTimeMillis());
            }
        }
    }
}

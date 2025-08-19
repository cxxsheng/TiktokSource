package com.ss.android.ugc.aweme.profile.changemusic;

import X.C0LO8;
import X.C0LTH;
import X.InterfaceC2264641Ddj;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class ChangeMusicDataExtension extends DetailFeedDataExtension<FeedParam, List<? extends Aweme>> {
    public InterfaceC2264641Ddj view;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        this.view = view;
        EventBusWrapper.register(this);
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void onMusicEditStatusChangeEvent(C0LTH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null && injectData.size() == 1) {
            getActivity().finish();
            return;
        }
        List<? extends Aweme> injectData2 = getInjectData();
        if (injectData2 != null) {
            Iterator<T> it = injectData2.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), event.LIZ) && event.LIZIZ == MusicEditStatus.EDITING.getValue()) {
                    InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
                    if (interfaceC2264641Ddj == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("view");
                        interfaceC2264641Ddj = null;
                    }
                    interfaceC2264641Ddj.E71(C0LO8.LIZ(CollectionsKt__CollectionsJVMKt.listOf(event.LIZ)));
                }
            }
        }
    }
}

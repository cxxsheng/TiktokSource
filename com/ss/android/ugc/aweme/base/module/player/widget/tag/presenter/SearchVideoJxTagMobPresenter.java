package com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter;

import X.C1080250e6m;
import Y.AObserverS251S0100000_21;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.VideoTagType;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoJxTagMobPresenter extends SearchBasePresenter implements LifecycleEventObserver {
    public boolean j;
    public boolean k;
    public boolean l;
    public long n;
    public final SearchObserver p;
    public final AObserverS251S0100000_21 q;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(33));

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Boolean> f8654m = new LinkedHashMap();
    public int o = -1;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        d0();
        this.j = false;
        this.l = false;
        this.o = -1;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        if (!this.j) {
            return;
        }
        d0();
        this.f8654m.put("card", Boolean.FALSE);
        c0();
    }

    public SearchVideoJxTagMobPresenter() {
        SearchObserver searchObserver = new SearchObserver();
        searchObserver.LIZ(new SearchStateListener() { // from class: X.0YYg
            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void LIZIZ() {
                SearchStateListener.CC.$default$onPageHidden(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void onPageResume() {
                SearchStateListener.CC.$default$onPageResume(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final void LIZ(boolean z) {
                this.LIZ.f8654m.put(MiPushMessage.KEY_CONTENT, Boolean.valueOf(z));
                this.LIZ.c0();
            }
        });
        this.p = searchObserver;
        this.q = new AObserverS251S0100000_21(this, 4);
    }

    public final void d0() {
        if (!this.k) {
            return;
        }
        this.k = false;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        SearchStateViewModel.Yk1(fragmentActivityActivity).searchState.removeObserver(this.p);
        getQContext().lifecycleOwner().getLifecycle().removeObserver(this);
        ((SearchTabStatusViewModel) ViewModelProviders.of(fragmentActivityActivity).get(SearchTabStatusViewModel.class)).Zk1().removeObserver(this.q);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        String eventType;
        String aid;
        int i;
        if (!this.j) {
            return;
        }
        this.f8654m.put("card", Boolean.TRUE);
        if (!this.k) {
            this.k = true;
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            SearchStateViewModel.Yk1(fragmentActivityActivity).searchState.observe(getQContext().lifecycleOwner(), this.p);
            getQContext().lifecycleOwner().getLifecycle().addObserver(this);
            NextLiveData<TabInfo> nextLiveDataZk1 = ((SearchTabStatusViewModel) ViewModelProviders.of(fragmentActivityActivity).get(SearchTabStatusViewModel.class)).Zk1();
            nextLiveDataZk1.observe(getQContext().lifecycleOwner(), this.q);
            TabInfo value = nextLiveDataZk1.getValue();
            if (value != null) {
                i = value.LIZ;
            } else {
                i = -1;
            }
            this.o = i;
        }
        if (!this.l) {
            JXBrandExposeService jXBrandExposeService = (JXBrandExposeService) this.i.getValue();
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams == null || (eventType = searchCardParams.getEventType()) == null) {
                eventType = "";
            }
            Aweme aweme = getAweme();
            String eventType2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = getAweme();
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                eventType2 = searchCardParams2.getEventType();
            }
            jXBrandExposeService.LIZLLL("weekly_select", "card_label", "search", eventType, aid, C1080250e6m.LIZIZ(aweme2, eventType2));
            this.l = true;
        }
    }

    public final void c0() {
        boolean z;
        String eventType;
        String aid;
        Collection collectionValues = ((LinkedHashMap) this.f8654m).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = true;
        } else {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (z) {
            if (this.n <= 0) {
                this.n = SystemClock.elapsedRealtime();
                return;
            }
            return;
        }
        if (this.n <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        JXBrandExposeService jXBrandExposeService = (JXBrandExposeService) this.i.getValue();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams == null || (eventType = searchCardParams.getEventType()) == null) {
            eventType = "";
        }
        Aweme aweme = getAweme();
        String eventType2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = getAweme();
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            eventType2 = searchCardParams2.getEventType();
        }
        jXBrandExposeService.LIZIZ(jElapsedRealtime, "weekly_select", "card_label", "search", eventType, aid, C1080250e6m.LIZIZ(aweme2, eventType2));
        this.n = 0L;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Video video;
        List<VideoTag> videoTags;
        VideoTag videoTag;
        View viewFindViewByIdFromParent;
        Intrinsics.checkNotNullParameter(model, "model");
        this.j = false;
        Aweme aweme = model.f8617m;
        if (aweme != null && (video = aweme.getVideo()) != null && (videoTags = video.getVideoTags()) != null && (videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull((List) videoTags)) != null && videoTag.getType() == VideoTagType.JING_XUAN.getValue() && (viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.xid)) != null && viewFindViewByIdFromParent.getVisibility() == 0) {
            ((LinkedHashMap) this.f8654m).clear();
            this.j = true;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        this.f8654m.put("lifecycle", Boolean.valueOf(source.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)));
        c0();
    }
}

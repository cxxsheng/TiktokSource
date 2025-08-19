package com.ss.android.ugc.aweme.feed.pioneer.impl;

import X.AbstractC1023460cdB;
import X.C083V;
import X.C20222613xl;
import X.C20234513zg;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.util.IFollowLoadStateHook;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedDataContextImpl {
    public final C20234513zg LIZ;
    public final PublishSubject<FollowFeedListWrapper> LIZIZ;
    public final PublishSubject<FollowFeedListWrapper> LIZJ;
    public final PublishSubject<Triple<IFollowLoadStateHook.Type, Boolean, RefreshTrigger>> LIZLLL;
    public final Lazy LJ;

    public final Observable<Triple<IFollowLoadStateHook.Type, Boolean, RefreshTrigger>> LJ() {
        return this.LIZLLL.hide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZLLL() {
        return ((FollowFeedModelV2) this.LIZ.GV().getModel()).d;
    }

    public final boolean LJIIIZ() {
        return this.LIZ.GV().LJJLI();
    }

    public final void LJIIJJI() {
        this.LIZ.VV().P0 = false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0G80] */
    public final FollowFeedList LIZJ() {
        return (FollowFeedList) this.LIZ.GV().getModel().getData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJFF() {
        return ((AbstractC1023460cdB) this.LIZ.GV().getModel()).isHasMore();
    }

    public final boolean LJII() {
        T t2;
        C20222613xl c20222613xlGV = this.LIZ.GV();
        T t3 = c20222613xlGV.mModel;
        if (t3 != 0 && t3.isLoading() && (t2 = c20222613xlGV.mModel) != 0 && ((AbstractC1023460cdB) t2).getListQueryType() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        T t2 = this.LIZ.GV().mModel;
        if (t2 != 0 && t2.isLoading()) {
            return true;
        }
        return false;
    }

    public final void LJIIL() {
        FollowFeedModelV2 followFeedModelV2 = (FollowFeedModelV2) this.LIZ.r.getModel();
        if (followFeedModelV2.mListQueryType == 4 && followFeedModelV2.isLoading()) {
            followFeedModelV2.u = true;
        }
    }

    public final C083V LIZ(DeleteParams deleteParams) {
        Intrinsics.checkNotNullParameter(deleteParams, "deleteParams");
        return this.LIZ.Q7(deleteParams);
    }

    public final boolean LJIILIIL(RefreshTrigger refreshTrigger) {
        Intrinsics.checkNotNullParameter(refreshTrigger, "refreshTrigger");
        return this.LIZ.TV(false, refreshTrigger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        ((FollowFeedModelV2) this.LIZ.GV().getModel()).LJJIJL(uid);
    }

    public final void LJI(FollowFeed followFeed) {
        C20222613xl c20222613xlGV = this.LIZ.GV();
        T t2 = c20222613xlGV.mModel;
        if (t2 != 0 && t2.isLoading() && ((AbstractC1023460cdB) c20222613xlGV.mModel).getListQueryType() == 1 && CollectionUtils.isEmpty(((AbstractC1023460cdB) c20222613xlGV.mModel).getItems())) {
            c20222613xlGV.LJJJLL(followFeed, 0);
            ((FollowFeedModelV2) c20222613xlGV.mModel).f10213m.add(0, followFeed);
        } else {
            c20222613xlGV.LJJJLL(followFeed, 0);
        }
    }

    public FollowFeedDataContextImpl(C20234513zg followFragment) {
        Intrinsics.checkNotNullParameter(followFragment, "followFragment");
        this.LIZ = followFragment;
        PublishSubject<FollowFeedListWrapper> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        PublishSubject<FollowFeedListWrapper> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZJ = publishSubjectCreate2;
        PublishSubject<Triple<IFollowLoadStateHook.Type, Boolean, RefreshTrigger>> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LIZLLL = publishSubjectCreate3;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 113));
        followFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.13v3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_CREATE) {
                    FollowFeedDataContextImpl followFeedDataContextImpl = this.a;
                    C20222613xl c20222613xlGV = followFeedDataContextImpl.LIZ.GV();
                    ((HashSet) c20222613xlGV.f).add(followFeedDataContextImpl.LJ.getValue());
                }
            }
        });
        ((ArrayList) followFragment.L).add(new IFollowLoadStateHook() { // from class: X.0VhI
            @Override // com.ss.android.ugc.aweme.feed.util.IFollowLoadStateHook
            public final void LIZ(boolean z, RefreshTrigger refreshTrigger) {
                Intrinsics.checkNotNullParameter(refreshTrigger, "refreshTrigger");
                this.LIZ.LIZLLL.onNext(new Triple<>(IFollowLoadStateHook.Type.AFTER_FRESH, Boolean.valueOf(z), refreshTrigger));
            }

            @Override // com.ss.android.ugc.aweme.feed.util.IFollowLoadStateHook
            public final void LIZIZ(boolean z, RefreshTrigger refreshTrigger) {
                Intrinsics.checkNotNullParameter(refreshTrigger, "refreshTrigger");
                this.LIZ.LIZLLL.onNext(new Triple<>(IFollowLoadStateHook.Type.BEFORE_REFRESH, Boolean.valueOf(z), refreshTrigger));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(String aid) {
        List<FollowFeed> items;
        Intrinsics.checkNotNullParameter(aid, "aid");
        FollowFeedModelV2 followFeedModelV2 = (FollowFeedModelV2) this.LIZ.GV().getModel();
        followFeedModelV2.getClass();
        T t2 = followFeedModelV2.mData;
        if (t2 != 0 && ((FollowFeedList) t2).getItems() != null && (items = ((FollowFeedList) followFeedModelV2.mData).getItems()) != null) {
            for (FollowFeed followFeed : items) {
                if (followFeed != null && followFeed.getAweme() != null) {
                    Aweme aweme = followFeed.getAweme();
                    Intrinsics.checkNotNull(aweme);
                    if (TextUtils.equals(aid, aweme.getAid())) {
                        followFeedModelV2.j.add(followFeed);
                    }
                }
            }
        }
    }
}

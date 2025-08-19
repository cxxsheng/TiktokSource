package com.ss.android.ugc.aweme.feed.plato.core;

import X.C1690660tzJ;
import X.C21629419e5;
import X.C773130UEi;
import X.InterfaceC1659530tB6;
import Y.AComparatorS50S1000000_7;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentPerfOptAB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class FeedComponentGroup extends AbsFeedComponent {
    public final List<IFeedComponent> j;
    public final Map<String, List<IFeedComponent>> k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Iterator<T> it = LJL("onCurrentPageDataChange", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        Iterator<T> it = LJL("onAdaptationFinish", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).VL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void YE() {
        Iterator<T> it = LJL("handleDoubleClick", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).YE();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void handleSingleClick() {
        Iterator<T> it = LJL("handleSingleClick()", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).handleSingleClick();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
        Iterator<T> it = LJL("onDetach", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onDetach();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        Iterator<T> it = LJL("onStart", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        Iterator<T> it = LJL("onStop", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final boolean disableExpandSeekbarArea() {
        Iterator<T> it = LJL("disableExpandSeekbarArea", new Object[0]).iterator();
        while (it.hasNext()) {
            if (((IFeedLifeComponent) it.next()).disableExpandSeekbarArea()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean ignorePageSelectedForPlayer() {
        Iterator<T> it = LJL("ignorePageSelectedForPlayer", new Object[0]).iterator();
        while (it.hasNext()) {
            if (((IFeedComponent) it.next()).ignorePageSelectedForPlayer()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onContentPrepared() {
        super.onContentPrepared();
        Iterator<T> it = LJL("onContentPrepared", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onContentPrepared();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
        Iterator<T> it = LJL("onDestroy", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onDestroy();
        }
        this.j.clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator<T> it = LJL("onDestroyView", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onDestroyView();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        Iterator<T> it = LJL("onPause", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        Iterator<T> it = LJL("onResume", new Object[0]).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onResume();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    public final void LJJZ(IFeedComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.j.add(component);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedComponentGroup(InterfaceC1659530tB6 feedContext) {
        List<IFeedComponent> arrayList;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Lazy lazy = FeedComponentPerfOptAB.LIZ;
        if (FeedComponentPerfOptAB.LIZ(getEventType())) {
            arrayList = Collections.synchronizedList(new ArrayList());
            Intrinsics.checkNotNullExpressionValue(arrayList, "synchronizedList(...)");
        } else {
            arrayList = new ArrayList<>();
        }
        this.j = arrayList;
        this.k = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJ(boolean z) {
        Iterator<T> it = LJL("onHiddenChanged", Boolean.valueOf(z)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).LJ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJLILLLLZI(int i) {
        Iterator<T> it = LJL("onPageStartToSettle", Integer.valueOf(i)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).LJLILLLLZI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void afterSaveInstanceState(Bundle bundle) {
        Iterator<T> it = LJL("afterSaveInstanceState", bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).afterSaveInstanceState(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void ce(IFeedViewHolder iFeedViewHolder) {
        Iterator<T> it = LJL("invokeViewHolderUnSelected", iFeedViewHolder).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).ce(iFeedViewHolder);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Iterator<T> it = LJL("handlePauseP", params).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).handlePauseP(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Iterator<T> it = LJL("handleResumeP", params).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).handleResumeP(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean handleVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = LJL("handleVideoEvent", new Object[0]).iterator();
        while (it.hasNext()) {
            if (((IFeedComponent) it.next()).handleVideoEvent(event)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onActivityCreated(Bundle bundle) {
        Iterator<T> it = LJL("onActivityCreated", bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onActivityCreated(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
        Iterator<T> it = LJL("onConfigurationChanged", configuration).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onConfigurationChanged(configuration);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Iterator<T> it = LJL("onCreate", bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onCreate(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
        super.onInternalEvent(c21629419e5);
        Iterator<T> it = LJL("onInternalEvent", c21629419e5).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).onInternalEvent(c21629419e5);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onLoadError(Throwable th) {
        Iterator<T> it = LJL("onLoadError", th).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onLoadError(th);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        Iterator<T> it = LJL("onPageScrollStateChanged", Integer.valueOf(i)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onPageScrollStateChanged(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Iterator<T> it = LJL("onPageSelected", Integer.valueOf(i)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onPageSelected(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = LJL("onRefreshResult", list).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onRefreshResult(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onSaveInstanceState(Bundle bundle) {
        Iterator<T> it = LJL("onSaveInstanceState", bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onSaveInstanceState(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewStateRestored(Bundle bundle) {
        Iterator<T> it = LJL("onViewStateRestored", bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onViewStateRestored(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Iterator<T> it = LJL("disableDoubleClickOnce", aweme).iterator();
        while (it.hasNext()) {
            if (((IFeedComponent) it.next()).qJ(aweme)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Iterator<T> it = LJL("disableSingleClickOnce", aweme).iterator();
        while (it.hasNext()) {
            if (((IFeedComponent) it.next()).rq(aweme)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void showLoadMoreError(Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        Iterator<T> it = LJL("showLoadMoreError", err).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).showLoadMoreError(err);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        Iterator<T> it = LJL("invokeViewHolderSelected", feedViewHolder, Integer.valueOf(i)).iterator();
        while (it.hasNext()) {
            ((IFeedComponent) it.next()).Hq(feedViewHolder, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = LJL("handleRefreshResult", list, Boolean.valueOf(z)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).LJJJLZIJ(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = LJL("handleLoadMore", list, Boolean.valueOf(z)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).LJJLIIIJJI(list, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean WI(MotionEvent preUpEvent, MotionEvent curDownEvent) {
        Intrinsics.checkNotNullParameter(preUpEvent, "preUpEvent");
        Intrinsics.checkNotNullParameter(curDownEvent, "curDownEvent");
        Iterator<T> it = LJL("interceptDoubleClick", preUpEvent, curDownEvent).iterator();
        while (it.hasNext()) {
            if (((IFeedComponent) it.next()).WI(preUpEvent, curDownEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
        LJJLIIJ();
        Iterator<T> it = LJL("onAttach", activity, fragment).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onAttach(LJJLIIJ(), fragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
        Iterator<T> it = LJL("onViewCreated", view, bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onViewCreated(view, bundle);
        }
    }

    public List<IFeedComponent> LJL(String methodName, Object... args) {
        Iterable components;
        List listSynchronizedList;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        Lazy lazy = FeedComponentPerfOptAB.LIZ;
        boolean zLIZ = FeedComponentPerfOptAB.LIZ(getEventType());
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.k;
        Object obj = linkedHashMap.get(methodName);
        Object obj2 = obj;
        if (obj == null) {
            if (zLIZ) {
                synchronized (this.j) {
                    components = new ArrayList(this.j);
                }
            } else {
                components = this.j;
            }
            C773130UEi.LIZ.getClass();
            Intrinsics.checkNotNullParameter(components, "components");
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(components, new AComparatorS50S1000000_7(methodName, 1));
            if (listSortedWith instanceof ArrayList) {
                listSynchronizedList = (ArrayList) listSortedWith;
            } else {
                listSynchronizedList = null;
            }
            if (listSynchronizedList == null) {
                listSynchronizedList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSortedWith);
            }
            if (zLIZ) {
                listSynchronizedList = Collections.synchronizedList(listSynchronizedList);
                Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
            }
            linkedHashMap.put(methodName, listSynchronizedList);
            obj2 = listSynchronizedList;
        }
        return (List) obj2;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean checkCanPlay(Aweme aweme, int i) {
        String aid;
        for (IFeedComponent iFeedComponent : LJL("checkCanPlay", aweme, Integer.valueOf(i))) {
            if (!iFeedComponent.checkCanPlay(aweme, i)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCanPlay false, aid=");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" component=");
                sb.append(iFeedComponent.getClass().getSimpleName());
                ALog.d("PlayerController", StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Iterator<T> it = LJL("onCreateView", layoutInflater, viewGroup, bundle).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onCreateView(layoutInflater, viewGroup, bundle);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        Iterator<T> it = LJL("onPageScrolled", Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)).iterator();
        while (it.hasNext()) {
            ((IFeedLifeComponent) it.next()).onPageScrolled(i, f, i2);
        }
    }
}

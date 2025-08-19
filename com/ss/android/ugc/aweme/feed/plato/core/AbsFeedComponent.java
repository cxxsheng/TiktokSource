package com.ss.android.ugc.aweme.feed.plato.core;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1690660tzJ;
import X.C21629419e5;
import X.C983703mC;
import X.InterfaceC1009270cGI;
import X.InterfaceC1090940eO1;
import X.InterfaceC1339640kr9;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209291BSa;
import X.InterfaceC983603mB;
import Y.AObjectS78S0200000_22;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.components.FeedState;
import com.ss.android.ugc.aweme.feed.plato.core.play.AbsFeedFixAb;
import com.ss.android.ugc.aweme.feed.plato.core.play.AbsFeedOptimizeAB;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.component.CastInnerPageControlComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsFeedComponent implements IFeedComponent {
    public final InterfaceC1659530tB6 a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public ComponentCreateType e;
    public int f;
    public int g;
    public boolean h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public void LJJLJLI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJLILLLLZI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void VL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean WI(MotionEvent preUpEvent, MotionEvent curDownEvent) {
        Intrinsics.checkNotNullParameter(preUpEvent, "preUpEvent");
        Intrinsics.checkNotNullParameter(curDownEvent, "curDownEvent");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void YE() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void afterSaveInstanceState(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void ce(IFeedViewHolder iFeedViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean checkCanPlay(Aweme aweme, int i) {
        return !(this instanceof CastInnerPageControlComponent);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public boolean disableExpandSeekbarArea() {
        return false;
    }

    public Collection<C0O4K<FeedState>> getComponentMessages() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void handleSingleClick() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    @UnStickyLifecycle
    public boolean ignorePageSelectedForPlayer() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onActivityCreated(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onAttach(Activity activity, Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onContentPrepared() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDetach() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onLoadError(Throwable th) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewStateRestored(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean qJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // X.C0O4J
    public final void setParent(InterfaceC983603mB<FeedState> group) {
        Intrinsics.checkNotNullParameter(group, "group");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void showLoadMoreError(Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
    }

    public final ComponentCreateType getCreateType() {
        return this.e;
    }

    public final IFeedViewHolder getCurrentViewHolder() {
        return this.a.getCurrentViewHolderP();
    }

    public final Fragment getFragment() {
        return this.a.getFragmentP();
    }

    public String key() {
        return C983703mC.LIZ(this);
    }

    public final FragmentActivity LJJLIIJ() {
        return (FragmentActivity) this.b.getValue();
    }

    public final int LJJLIL() {
        return this.a.feedDataContext().getCurrentPosition();
    }

    public final Context getContext() {
        return (Context) this.d.getValue();
    }

    public final Aweme getCurrentAweme() {
        return this.a.feedDataContext().getCurrentItem();
    }

    public final FragmentActivity getNullableActivity() {
        return (FragmentActivity) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroyView() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC320060CZt
    public final Map<String, Integer> priority() {
        return (Map) this.i.getValue();
    }

    public final String getEventType() {
        String eventType;
        FeedParam paramP = this.a.getParamP();
        if (paramP == null || (eventType = paramP.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPause() {
        if (this.h) {
            handlePauseP(new C1690660tzJ(1, 2, 0));
        } else {
            this.f++;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onResume() {
        if (this.h) {
            this.f = 0;
            return;
        }
        int i = this.f;
        if (i >= 1) {
            this.f = i - 1;
            return;
        }
        if (i == 0) {
            handleResumeP(new C1690660tzJ(1, 2, 0));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mOnPauseCount invalid(");
        sb.append(this.f);
        sb.append(")!!!");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public boolean handleVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    public final void setCreateType(ComponentCreateType componentCreateType) {
        Intrinsics.checkNotNullParameter(componentCreateType, "<set-?>");
        this.e = componentCreateType;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = this.h;
        this.h = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = this.h;
        this.h = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageSelected(int i) {
        if (!this.h) {
            handleResumeP(new C1690660tzJ(1, 1));
        }
    }

    public AbsFeedComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = feedContext;
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<FragmentActivity>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent$activity$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FragmentActivity invoke() {
                Activity activityP = this.this$0.a.getActivityP();
                Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return (FragmentActivity) activityP;
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, ReportExperiment.MASK_REPORT));
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<Context>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent$context$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Context invoke() {
                return this.this$0.a.getContextP();
            }
        });
        this.e = ComponentCreateType.BOOT_START;
        this.i = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent$priorityMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
                Collection<C0O4K<FeedState>> componentMessages = this.this$0.getComponentMessages();
                if (componentMessages != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(componentMessages, 10));
                    Iterator<T> it = componentMessages.iterator();
                    while (it.hasNext()) {
                        C0O4K c0o4k = (C0O4K) it.next();
                        arrayList.add(TuplesKt.to(c0o4k.LJ, Integer.valueOf(c0o4k.LIZJ)));
                    }
                    return MapsKt__MapsKt.toMap(arrayList);
                }
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onCreate(Bundle bundle) {
        int iZk1;
        if (!((Boolean) AbsFeedOptimizeAB.LIZ.getValue()).booleanValue() || (this instanceof FeedComponentGroup)) {
            AbstractC21647719h2 scrollSwitchStateManagerP = this.a.getScrollSwitchStateManagerP(LJJLIIJ());
            if (scrollSwitchStateManagerP != null) {
                iZk1 = scrollSwitchStateManagerP.Zk1();
            } else {
                iZk1 = 0;
            }
            this.g = iZk1;
            if (scrollSwitchStateManagerP != null) {
                scrollSwitchStateManagerP.ul1(LJJLIIJ(), new AObjectS78S0200000_22(scrollSwitchStateManagerP, this, 9));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Fragment LJJLJ(AbstractC21647719h2 abstractC21647719h2, int i) {
        CommonPageFragment commonPageFragmentEl1;
        if (abstractC21647719h2 != null && (commonPageFragmentEl1 = abstractC21647719h2.el1(i)) != null) {
            if (!(commonPageFragmentEl1 instanceof InterfaceC1339640kr9)) {
                return commonPageFragmentEl1;
            }
            Fragment fragmentYk1 = abstractC21647719h2.Yk1();
            if (!(fragmentYk1 instanceof InterfaceC2209291BSa)) {
                return fragmentYk1;
            }
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            companion.getClass();
            Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(fragmentActivityLJJLIIJ);
            if (((Boolean) AbsFeedFixAb.LIZ.getValue()).booleanValue() && (fragmentLIZ instanceof InterfaceC1090940eO1)) {
                return ((InterfaceC1090940eO1) fragmentLIZ).LJJLIL();
            }
            if (!(fragmentLIZ instanceof InterfaceC1009270cGI)) {
                return fragmentLIZ;
            }
            return ((InterfaceC1009270cGI) fragmentLIZ).getFragment();
        }
        return null;
    }

    @Override // X.C0O4J
    public final /* bridge */ /* synthetic */ void run(int i, FeedState feedState, Bundle bundle, C039G c039g, boolean z) {
        LJJLJLI();
    }
}

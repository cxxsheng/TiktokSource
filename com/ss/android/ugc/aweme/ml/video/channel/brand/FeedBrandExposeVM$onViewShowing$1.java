package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C1878720ysd;
import X.C1BN0;
import X.C1BQH;
import X.C2266471Dgg;
import X.C565630M0g;
import X.C788130Up6;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM$onViewShowing$1", f = "FeedBrandExposeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes44.dex */
public final class FeedBrandExposeVM$onViewShowing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2266471Dgg $exposeParam;
    public final /* synthetic */ View $view;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedBrandExposeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBrandExposeVM$onViewShowing$1(C2266471Dgg c2266471Dgg, FeedBrandExposeVM feedBrandExposeVM, View view, Continuation<? super FeedBrandExposeVM$onViewShowing$1> continuation) {
        super(2, continuation);
        this.$exposeParam = c2266471Dgg;
        this.this$0 = feedBrandExposeVM;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedBrandExposeVM$onViewShowing$1 feedBrandExposeVM$onViewShowing$1 = new FeedBrandExposeVM$onViewShowing$1(this.$exposeParam, this.this$0, this.$view, continuation);
        feedBrandExposeVM$onViewShowing$1.L$0 = obj;
        return feedBrandExposeVM$onViewShowing$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0yse, android.view.View$OnAttachStateChangeListener] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            boolean zAreEqual = Intrinsics.areEqual(((FeedItemFragmentVM) ViewModelProviders.of(this.$exposeParam.LJFF).get(FeedItemFragmentVM.class)).C3.getValue(), Boxing.boxBoolean(true));
            this.this$0.e = zAreEqual;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(obj2.hashCode());
            sb.append(")onViewShowing isSelect: ");
            sb.append(zAreEqual);
            sb.append(", ");
            Aweme aweme = this.$exposeParam.LJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
            if (zAreEqual) {
                FeedBrandExposeVM feedBrandExposeVM = this.this$0;
                C2266471Dgg c2266471Dgg = this.$exposeParam;
                feedBrandExposeVM.getClass();
                FeedBrandExposeVM.Zk1(c2266471Dgg);
            }
            Set setKeySet = ((LinkedHashMap) this.this$0.b).keySet();
            FeedBrandExposeVM feedBrandExposeVM2 = this.this$0;
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                feedBrandExposeVM2.b.put(it.next(), Boxing.boxBoolean(true));
            }
            this.this$0.b.put("STATE_PAGE_SELECT", Boxing.boxBoolean(zAreEqual));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.$exposeParam.LIZIZ);
            sb2.append('_');
            sb2.append(this.$exposeParam.LIZJ);
            String strRelease = StringBuilderCache.release(sb2);
            C1878720ysd c1878720ysd = (C1878720ysd) ((LinkedHashMap) this.this$0.c).get(strRelease);
            if (c1878720ysd != null) {
                c1878720ysd.LIZ();
            }
            final FeedBrandExposeVM feedBrandExposeVM3 = this.this$0;
            final View view = this.$view;
            final C2266471Dgg c2266471Dgg2 = this.$exposeParam;
            ?? r4 = new View.OnAttachStateChangeListener() { // from class: X.0yse
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    feedBrandExposeVM3.bl1(c2266471Dgg2);
                }
            };
            if (view != 0) {
                view.addOnAttachStateChangeListener(r4);
            }
            this.this$0.c.put(strRelease, new C1878720ysd(new WeakReference(this.$view), this.$exposeParam, r4));
            final FeedBrandExposeVM feedBrandExposeVM4 = this.this$0;
            C2266471Dgg c2266471Dgg3 = this.$exposeParam;
            String str = c2266471Dgg3.LIZ;
            Fragment fragment = c2266471Dgg3.LJFF;
            Fragment fragment2 = c2266471Dgg3.LJI;
            if (!feedBrandExposeVM4.j) {
                feedBrandExposeVM4.j = true;
                fragment.getLifecycle().addObserver(feedBrandExposeVM4);
                FragmentActivity activity = fragment2.getActivity();
                if (activity != null) {
                    AbstractC21647719h2.w.getClass();
                    AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                    feedBrandExposeVM4.i = abstractC21647719h2LIZ.Zk1();
                    abstractC21647719h2LIZ.ul1(fragment, feedBrandExposeVM4.n);
                    DialogShowingManager.Companion.getInstance(activity).observeLiveData("any_panel", fragment, feedBrandExposeVM4.p);
                    ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
                    if (iCleanModeExecutorLJJIIJ != null) {
                        iCleanModeExecutorLJJIIJ.observeHolderClean(fragment2, str, feedBrandExposeVM4.o);
                    }
                    if (activity instanceof IMainActivity) {
                        C1BQH c1bqhLIZ = C0M1D.LIZ(activity);
                        feedBrandExposeVM4.g = c1bqhLIZ.sc();
                        c1bqhLIZ.x7(feedBrandExposeVM4.k);
                        feedBrandExposeVM4.h = abstractC21647719h2LIZ.al1();
                        abstractC21647719h2LIZ.Cl1(fragment, feedBrandExposeVM4.f11327m);
                        if (abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
                            C788130Up6.LIZ.getClass();
                            C1BN0 c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, activity);
                            if (c1bn0 != null) {
                                c1bn0.yV(feedBrandExposeVM4.l, "homepage_hot_container");
                            }
                        }
                    }
                    final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class);
                    if (feedItemFragmentVM != null) {
                        feedItemFragmentVM.b.observe(fragment, new Observer<Boolean>() { // from class: X.1Dgd
                            @Override // androidx.lifecycle.Observer
                            public final void onChanged(Boolean bool) {
                                boolean zBooleanValue = bool.booleanValue();
                                feedBrandExposeVM4.b.put("STATE_PAGE_SELECT", Boolean.valueOf(zBooleanValue));
                                feedBrandExposeVM4.al1();
                                if (!zBooleanValue) {
                                    feedItemFragmentVM.b.removeObserver(this);
                                    return;
                                }
                                Collection<C1878720ysd> collectionValues = ((LinkedHashMap) feedBrandExposeVM4.c).values();
                                FeedBrandExposeVM feedBrandExposeVM5 = feedBrandExposeVM4;
                                for (C1878720ysd c1878720ysd2 : collectionValues) {
                                    View view2 = c1878720ysd2.LIZ.get();
                                    if (view2 != null && view2.isShown()) {
                                        C2266471Dgg c2266471Dgg4 = c1878720ysd2.LIZIZ;
                                        feedBrandExposeVM5.getClass();
                                        FeedBrandExposeVM.Zk1(c2266471Dgg4);
                                    }
                                }
                            }
                        });
                    }
                }
            }
            this.this$0.al1();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.bytedance.locallife.aweme.groupon.guesslike.contain;

import X.AbstractC977140bQT;
import X.C021S;
import X.C021T;
import X.C0XNL;
import X.C1000820c2f;
import X.C1002760c5n;
import X.C1003890c7c;
import X.C1007360cDD;
import X.C1009520cGh;
import X.C1009820cHB;
import X.C1013880cNj;
import X.C1910490zhs;
import X.C19818112Zc;
import X.C422801dv;
import X.C423701e4;
import X.C460860HvV;
import X.C930390aD4;
import X.C962920b3X;
import X.C973470bKY;
import X.C975320bNX;
import X.C975330bNY;
import X.C977170bQW;
import X.C977190bQY;
import X.C977360bQp;
import X.C983060ba1;
import X.C984910bd0;
import X.C987000bgN;
import X.C987080bgV;
import X.C990980bmn;
import X.C991020bmr;
import X.C991130bn2;
import X.C991160bn5;
import X.C991280bnH;
import X.C991430bnW;
import X.C991450bnY;
import X.C991610bno;
import X.C991710bny;
import X.C991850boC;
import X.C992170boi;
import X.C992180boj;
import X.C995960bup;
import X.C996820bwD;
import X.C997570bxQ;
import X.C997880bxv;
import X.C998060byD;
import X.C998070byE;
import X.C998080byF;
import X.InterfaceC1002100c4j;
import X.InterfaceC2287851Ea4;
import X.InterfaceC975440bNj;
import X.InterfaceC979830bUo;
import X.InterfaceC982810bZc;
import X.InterfaceC985750beM;
import X.InterfaceC991150bn4;
import X.InterfaceC991220bnB;
import X.InterfaceC991310bnK;
import X.InterfaceC991360bnP;
import X.InterfaceC991370bnQ;
import X.InterfaceC991420bnV;
import X.InterfaceC991600bnn;
import X.InterfaceC991700bnx;
import X.RunnableC977180bQX;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponRefreshRefactorExp;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.LifemallStaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.LynxContext;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.SingleFeatureUploadHandlerKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuessLikeContainer extends FrameLayout implements InterfaceC991600bnn, InterfaceC982810bZc, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int A = 0;
    public boolean a;
    public boolean b;
    public final C991430bnW c;
    public final GuessLikeAdapter d;
    public volatile boolean e;
    public boolean f;
    public GuessLikeRecyclerView g;
    public SmartRefreshLayout h;
    public boolean i;
    public C991710bny j;
    public C995960bup k;
    public GuessLikeFeedRequestVM l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelStore f7956m;
    public Disposable n;
    public Disposable o;
    public final CoroutineScope p;
    public boolean q;
    public C991020bmr r;
    public final C1002760c5n s;

    /* renamed from: t, reason: collision with root package name */
    public final C1002760c5n f7957t;
    public final C991850boC u;
    public LifecycleOwner v;
    public LifecycleOwner w;
    public final List<InterfaceC991370bnQ> x;
    public final C991130bn2 y;
    public boolean z;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC991600bnn
    public GuessLikeAdapter getAdapter() {
        return this.d;
    }

    @Override // X.InterfaceC991600bnn
    public LifecycleOwner getLifeCycleOwner() {
        return this.v;
    }

    @Override // X.InterfaceC982810bZc
    public GuessLikeRecyclerView getRecyclerView() {
        return this.g;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.f7956m;
    }

    @Override // X.InterfaceC982810bZc
    public List<C992170boi> getBodyViewModelList() {
        return this.d.c;
    }

    @Override // X.InterfaceC982810bZc
    public InterfaceC979830bUo getFeedPlayStrategy() {
        return this.c.d;
    }

    @Override // X.InterfaceC991600bnn
    public GuessLikeRecyclerView getGuessLikeRecyclerView() {
        return getRecyclerView();
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIIJ() {
        MutableLiveData<Boolean> mutableLiveData;
        C995960bup c995960bup = this.c.f;
        if (c995960bup != null && (mutableLiveData = c995960bup.e) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC991600bnn
    public final boolean M3() {
        if (!this.e && this.f) {
            return true;
        }
        return false;
    }

    public final void LJIJJ() {
        this.q = true;
        final C991710bny c991710bny = this.j;
        if (c991710bny != null) {
            TimonTransmit.android_view_View_post(c991710bny.LIZ, new Runnable() { // from class: X.0bnA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OScrollStateHelper oScrollStateHelper = c991710bny.LIZLLL;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJ(CardContextState.TriggerReason.LIFECYCLE);
                    }
                }
            });
        }
        this.c.d.LJII();
    }

    @Override // X.InterfaceC982810bZc
    public final void showEmpty() {
        if ((!this.d.c.isEmpty()) && this.i) {
            GuessLikeRecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0FTg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                    }
                });
                return;
            }
            return;
        }
        LJIJI();
    }

    @Override // X.InterfaceC982810bZc
    public final void showError() {
        if ((!this.d.c.isEmpty()) && this.i) {
            GuessLikeRecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0FTh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                    }
                });
                return;
            }
            return;
        }
        LJIJI();
    }

    @Override // X.InterfaceC991600bnn
    public final boolean vB0() {
        Boolean boolHl;
        InterfaceC985750beM interfaceC985750beM = this.c.h;
        if (interfaceC985750beM != null && (boolHl = interfaceC985750beM.hl()) != null) {
            if (boolHl.booleanValue() && this.q) {
                return true;
            }
            return false;
        }
        return this.q;
    }

    @Override // X.InterfaceC991600bnn
    public final void KF0() {
        C991430bnW c991430bnW = this.c;
        if (!c991430bnW.e.LIZLLL) {
            InterfaceC985750beM interfaceC985750beM = c991430bnW.h;
            if (interfaceC985750beM != null) {
                interfaceC985750beM.LLILZLL();
                return;
            }
            return;
        }
        if (this.e) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new GuessLikeContainer$tryReUpdate$1(this, null), 3, null);
    }

    @Override // X.InterfaceC982810bZc
    public final void LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.c.b.LIZ("feed_login_card"));
        this.i = false;
        SmartRefreshLayout smartRefreshLayout = this.h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.LIZIZ(false);
        }
        this.d.setData(arrayList);
    }

    @Override // X.InterfaceC982810bZc
    public final void LJFF() {
        C987080bgV highLightStyle;
        Iterator<C992170boi> it = this.d.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            C992170boi next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GuessLikeBizData guessLikeBizDataLJJI = next.LJJI();
            if (guessLikeBizDataLJJI != null && (highLightStyle = guessLikeBizDataLJJI.getHighLightStyle()) != null) {
                LJIILIIL(i, highLightStyle);
            }
            i = i2;
        }
    }

    public final void LJIJI() {
        if (!this.r.LIZIZ) {
            return;
        }
        this.d.b = false;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.c.b.LIZ("feed_net_error_card"));
        this.i = false;
        SmartRefreshLayout smartRefreshLayout = this.h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.LIZIZ(false);
        }
        this.d.setData(arrayList);
    }

    public final void LJIJJLI() {
        this.q = false;
        GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy = this.c.d;
        CoroutineScope coroutineScope = guessLikeFeedPlayStrategy.LIZLLL;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        guessLikeFeedPlayStrategy.LIZLLL = null;
        InterfaceC991150bn4 interfaceC991150bn4 = guessLikeFeedPlayStrategy.LJ;
        if (interfaceC991150bn4 != null) {
            interfaceC991150bn4.stop();
        }
        guessLikeFeedPlayStrategy.LJ = null;
        Iterator<InterfaceC991310bnK> it = this.c.f2772t.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ();
        }
    }

    public final void LJJIIZ() {
        if (!this.r.LIZJ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(this.c.b.LIZ("feed_skeleton_card"));
            i++;
        } while (i < 6);
        this.i = false;
        SmartRefreshLayout smartRefreshLayout = this.h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.LIZIZ(false);
        }
        this.d.setData(arrayList);
    }

    @Override // X.InterfaceC991600bnn
    public int getBodyWidth() {
        int width;
        GuessLikeRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null && (width = recyclerView.getWidth()) > 0) {
            return width;
        }
        C991430bnW c991430bnW = this.c;
        c991430bnW.getClass();
        if (NearbyUtils.LIZIZ()) {
            return C1007360cDD.LIZLLL();
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return C1007360cDD.LIZ()[1];
        }
        return UIUtils.getScreenWidth(c991430bnW.a.getContext());
    }

    @Override // X.InterfaceC991600bnn
    public final void tryLoadMore() {
        C991280bnH c991280bnH = this.c.w.LIZIZ;
        if (!c991280bnH.LIZJ) {
            c991280bnH.LIZJ = true;
            c991280bnH.LIZIZ = System.currentTimeMillis();
        }
        if (this.e) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new AnonymousClass1(null), 3, null);
    }

    public final Pair<Integer, Integer> getVisibleRange() {
        RecyclerView.LayoutManager layoutManager;
        GuessLikeRecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || !(layoutManager instanceof StaggeredGridLayoutManager)) {
            return null;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        int spanCount2 = staggeredGridLayoutManager.getSpanCount();
        int[] iArr2 = new int[spanCount2];
        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
        int i = iArr[0];
        int i2 = iArr2[0];
        for (int i3 = 1; i3 < spanCount; i3++) {
            int i4 = iArr[i3];
            if (i > i4) {
                i = i4;
            }
        }
        for (int i5 = 1; i5 < spanCount2; i5++) {
            int i6 = iArr2[i5];
            if (i2 < i6) {
                i2 = i6;
            }
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // X.InterfaceC991600bnn
    public final void O90() {
        Integer num;
        if (!this.i) {
            return;
        }
        C422801dv c422801dv = C422801dv.LIZ;
        String str = this.c.f2771m;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "life_feeds_prerequest_after_slide"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_feeds_prerequest_after_slide"));
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                num = (Integer) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_feeds_prerequest_after_slide");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bnJ
                    }.getType());
                    if (!(objFromJson instanceof Integer)) {
                        objFromJson = null;
                    }
                    num = (Integer) objFromJson;
                } else {
                    num = null;
                }
                map.put(new C423701e4(str, "life_feeds_prerequest_after_slide"), num);
            }
            if (num != null && num.intValue() == 1) {
                C991710bny c991710bny = this.j;
                if ((c991710bny != null && c991710bny.LJIIIIZZ) || this.d.getItemCount() < 4) {
                    if (this.e) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new GuessLikeContainer$preloadMoreImpl$1(this, null), 3, null);
                    return;
                } else {
                    SmartRefreshLayout smartRefreshLayout = this.h;
                    if (smartRefreshLayout != null) {
                        smartRefreshLayout.finishLoadMore();
                    }
                    this.e = false;
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "trpre1lomor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        if (this.e) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new GuessLikeContainer$preloadMoreImpl$1(this, null), 3, null);
    }

    @Override // X.InterfaceC991600bnn
    public int getPreLoadMoreCount() {
        Integer num;
        C422801dv c422801dv = C422801dv.LIZ;
        String str = this.c.f2771m;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "life_feeds_loadmore_count"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_feeds_loadmore_count"));
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                num = (Integer) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_feeds_loadmore_count");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bnI
                    }.getType());
                    boolean z = objFromJson instanceof Integer;
                    Object obj2 = objFromJson;
                    if (!z) {
                        obj2 = null;
                    }
                    num2 = (Integer) obj2;
                }
                map.put(new C423701e4(str, "life_feeds_loadmore_count"), num2);
                num = num2;
            }
            if (num != null) {
                return num.intValue();
            }
            return 4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "gpre1lomorcou", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                return 4;
            }
            throw new KotlinNothingValueException();
        }
    }

    public void setRecyclerView(GuessLikeRecyclerView guessLikeRecyclerView) {
        this.g = guessLikeRecyclerView;
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIILL(C1000820c2f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bmm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.LayoutManager layoutManager;
                Object objCreateFailure;
                final GuessLikeContainer guessLikeContainer = this.a;
                C991430bnW c991430bnW = guessLikeContainer.c;
                if (c991430bnW.e.LJII) {
                    int iLIZIZ = c991430bnW.LIZIZ();
                    GuessLikeRecyclerView recyclerView = guessLikeContainer.getRecyclerView();
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof StaggeredGridLayoutManager) {
                        if (layoutManager instanceof LifemallStaggeredGridLayoutManager) {
                            LifemallStaggeredGridLayoutManager lifemallStaggeredGridLayoutManager = (LifemallStaggeredGridLayoutManager) layoutManager;
                            lifemallStaggeredGridLayoutManager.getClass();
                            if (NearbyUtils.LIZIZ()) {
                                lifemallStaggeredGridLayoutManager.b = C1007360cDD.LIZJ();
                            }
                        }
                        ((StaggeredGridLayoutManager) layoutManager).setSpanCount(iLIZIZ);
                        try {
                            guessLikeContainer.getFeedPlayStrategy().stopPlay();
                            GuessLikeRecyclerView recyclerView2 = guessLikeContainer.getRecyclerView();
                            if (recyclerView2 != null) {
                                if (!recyclerView2.isComputingLayout() && recyclerView2.getScrollState() == 0) {
                                    GuessLikeAdapter guessLikeAdapter = guessLikeContainer.d;
                                    guessLikeAdapter.notifyItemRangeChanged(0, guessLikeAdapter.getItemCount(), "PAYLOAD_FEED_CONFIGURATION_CHANGED");
                                } else {
                                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0bn8
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            GuessLikeAdapter guessLikeAdapter2 = guessLikeContainer.d;
                                            guessLikeAdapter2.notifyItemRangeChanged(0, guessLikeAdapter2.getItemCount(), "PAYLOAD_FEED_CONFIGURATION_CHANGED");
                                        }
                                    });
                                }
                            }
                            guessLikeContainer.getFeedPlayStrategy().stopPlay();
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "changeColumnCount", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        }
                    }
                }
            }
        });
    }

    public void setHostAbility(InterfaceC985750beM hostAbility) {
        Intrinsics.checkNotNullParameter(hostAbility, "hostAbility");
        this.c.h = hostAbility;
    }

    @Override // X.InterfaceC982810bZc
    public final void LIZLLL(InterfaceC991700bnx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C991710bny c991710bny = this.j;
        if (c991710bny != null) {
            ((ArrayList) c991710bny.LJFF).add(listener);
        }
    }

    @Override // X.InterfaceC982810bZc
    public final void LJI(InterfaceC1002100c4j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C991710bny c991710bny = this.j;
        if (c991710bny != null) {
            OScrollStateHelper oScrollStateHelper = c991710bny.LIZLLL;
            if (oScrollStateHelper != null) {
                oScrollStateHelper.LIZ(listener);
            } else {
                ((ArrayList) c991710bny.LJ).add(listener);
            }
        }
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIIIZ(InterfaceC1002100c4j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C991710bny c991710bny = this.j;
        if (c991710bny != null) {
            OScrollStateHelper oScrollStateHelper = c991710bny.LIZLLL;
            if (oScrollStateHelper != null) {
                ((CopyOnWriteArrayList) oScrollStateHelper.u).remove(listener);
            } else {
                ((ArrayList) c991710bny.LJ).remove(listener);
            }
        }
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIIJJI(String id) {
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(id, "id");
        C995960bup c995960bup = this.c.f;
        if (c995960bup != null && (mutableLiveData = c995960bup.d) != null) {
            mutableLiveData.setValue(id);
        }
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIILLIIL(InterfaceC991700bnx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C991710bny c991710bny = this.j;
        if (c991710bny != null) {
            ((ArrayList) c991710bny.LJFF).remove(listener);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.q) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bmv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<InterfaceC991310bnK> arrayList = this.a.c.f2772t;
                    if (arrayList != null) {
                        Iterator<InterfaceC991310bnK> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ(AppStatusManager.getInstance().isAppBackground());
                        }
                    }
                }
            });
        }
    }

    public final void setRequestInfo(C998080byF it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C998060byD c998060byD = this.c.w.LIZJ;
        c998060byD.getClass();
        c998060byD.LJIIIZ = it;
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$setInitData$2", f = "GuessLikeContainer.kt", i = {}, l = {627}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$setInitData$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GuessLikeContainer.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GuessLikeContainer guessLikeContainer = GuessLikeContainer.this;
                this.label = 1;
                if (guessLikeContainer.LJJIIJZLJL(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$tryLoadMore$1", f = "GuessLikeContainer.kt", i = {}, l = {1304}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$tryLoadMore$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GuessLikeContainer.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (!GuessLikeContainer.this.e) {
                    GuessLikeContainer guessLikeContainer = GuessLikeContainer.this;
                    this.label = 1;
                    if (guessLikeContainer.LJJI(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC982810bZc
    public final View LIZJ(String card_id) {
        int iIntValue;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(card_id, "card_id");
        Integer numLJIILJJIL = LJIILJJIL(card_id);
        if (numLJIILJJIL != null) {
            iIntValue = numLJIILJJIL.intValue();
        } else {
            iIntValue = -1;
        }
        GuessLikeRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            return layoutManager.findViewByPosition(iIntValue);
        }
        return null;
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIIIIZZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.c.e.LIZ && this.u.k) {
            SmartRefreshLayout smartRefreshLayout = this.h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.finishLoadMore();
            }
            this.u.setListenerTask(new Runnable() { // from class: X.0JaR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke();
                }
            });
            return;
        }
        action.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC982810bZc
    public final void LJIIL(HashMap<String, JSONObject> updateDataMap) {
        Intrinsics.checkNotNullParameter(updateDataMap, "updateDataMap");
        Iterator<C992170boi> it = this.d.c.iterator();
        while (it.hasNext()) {
            C992170boi next = it.next();
            String strLJJIFFI = next.LJJIFFI();
            if (updateDataMap.containsKey(strLJJIFFI)) {
                JSONObject jSONObject = updateDataMap.get(strLJJIFFI);
                if (next instanceof InterfaceC991360bnP) {
                    ((InterfaceC991360bnP) next).LJI(jSONObject);
                }
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0bNl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair<Integer, Integer> visibleRange = this.a.getVisibleRange();
                if (visibleRange != null) {
                    GuessLikeContainer guessLikeContainer = this.a;
                    if (visibleRange.getFirst().intValue() <= visibleRange.getSecond().intValue()) {
                        guessLikeContainer.d.notifyItemRangeChanged(visibleRange.getFirst().intValue(), (visibleRange.getSecond().intValue() - visibleRange.getFirst().intValue()) + 1);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC982810bZc
    public final Integer LJIILJJIL(String card_id) {
        Intrinsics.checkNotNullParameter(card_id, "card_id");
        Iterator<C992170boi> it = this.d.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            C992170boi next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(next.LJJIFFI(), card_id)) {
                return Integer.valueOf(i);
            }
            i = i2;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.gue2", "com_bytedance_locallife_aweme_groupon_guesslike_contain_GuessLikeContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC982810bZc
    public final void LJII(HashMap<String, String> updateDataMap) {
        Intrinsics.checkNotNullParameter(updateDataMap, "updateDataMap");
        CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", "updateSaasUpdateInfo");
        final ArrayList arrayList = new ArrayList();
        Iterator<C992170boi> it = this.d.c.iterator();
        while (it.hasNext()) {
            C992170boi next = it.next();
            String strLJJIFFI = next.LJJIFFI();
            if (C1009520cGh.LIZ(strLJJIFFI) && updateDataMap.containsKey(strLJJIFFI)) {
                String str = updateDataMap.get(strLJJIFFI);
                if ((next instanceof InterfaceC991360bnP) && C1009520cGh.LIZ(strLJJIFFI)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateSaasUpdateInfo id: ");
                    sb.append(strLJJIFFI);
                    CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", StringBuilderCache.release(sb));
                    ((InterfaceC991360bnP) next).LJIILL(str);
                    if (strLJJIFFI != null) {
                        arrayList.add(strLJJIFFI);
                    }
                }
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0bNk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair<Integer, Integer> visibleRange = this.a.getVisibleRange();
                if (visibleRange != null) {
                    List<String> list = arrayList;
                    GuessLikeContainer guessLikeContainer = this.a;
                    for (String str2 : list) {
                        Iterator<C992170boi> it2 = guessLikeContainer.d.c.iterator();
                        int i = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (TextUtils.equals(it2.next().LJJIFFI(), str2)) {
                                if (i != -1 && visibleRange.getFirst().intValue() <= visibleRange.getSecond().intValue()) {
                                    int iIntValue = visibleRange.getFirst().intValue();
                                    if (i <= visibleRange.getSecond().intValue() && iIntValue <= i) {
                                        guessLikeContainer.d.notifyItemChanged(i, "PAYLOAD_FEED_PARTLY_REFRESH");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("updateSaasUpdateInfoUI id: ");
                                        sb2.append(str2);
                                        sb2.append("，index: ");
                                        sb2.append(i);
                                        CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", StringBuilderCache.release(sb2));
                                    }
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
        });
    }

    public final void LJJIIJ(GuessLikePageViewModel guessLikePageViewModel) {
        String strLIZ;
        Map<String, GuessLikeNode> mapLJ;
        GuessLikeNode guessLikeNode;
        C1910490zhs c1910490zhsLIZJ;
        if (guessLikePageViewModel != null && (mapLJ = guessLikePageViewModel.LJ()) != null && (guessLikeNode = mapLJ.get("page")) != null && (c1910490zhsLIZJ = guessLikeNode.LIZJ()) != null) {
            strLIZ = c1910490zhsLIZJ.LIZ();
        } else {
            strLIZ = null;
        }
        if (C1009520cGh.LIZ(strLIZ)) {
            try {
                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "upagbacgro", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        C977360bQp c977360bQp;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (vB0()) {
            GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy = this.c.d;
            CoroutineScope coroutineScope = guessLikeFeedPlayStrategy.LIZLLL;
            if (coroutineScope != null) {
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
            }
            guessLikeFeedPlayStrategy.LIZLLL = null;
            InterfaceC991150bn4 interfaceC991150bn4 = guessLikeFeedPlayStrategy.LJ;
            if (interfaceC991150bn4 != null) {
                interfaceC991150bn4.stop();
            }
            guessLikeFeedPlayStrategy.LJ = null;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bms
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolHl;
                    ArrayList<InterfaceC991310bnK> arrayList;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPause post: ");
                    InterfaceC985750beM interfaceC985750beM = this.a.c.h;
                    if (interfaceC985750beM != null) {
                        boolHl = interfaceC985750beM.hl();
                    } else {
                        boolHl = null;
                    }
                    sb.append(boolHl);
                    StringBuilderCache.release(sb);
                    InterfaceC985750beM interfaceC985750beM2 = this.a.c.h;
                    if (interfaceC985750beM2 != null && Intrinsics.areEqual(interfaceC985750beM2.hl(), Boolean.FALSE) && (arrayList = this.a.c.f2772t) != null) {
                        Iterator<InterfaceC991310bnK> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LJIIIZ();
                        }
                    }
                }
            });
        }
        C991430bnW c991430bnW = this.c;
        if (c991430bnW.e.LJFF && (c977360bQp = c991430bnW.v) != null) {
            Iterator it = ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).values().iterator();
            while (it.hasNext()) {
                ((AbstractC977140bQT) it.next()).LJFF();
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        C977360bQp c977360bQp;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.q) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0bn1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.vB0()) {
                        this.a.c.d.LJII();
                    }
                    this.a.y.onPageResume();
                }
            });
        }
        C991430bnW c991430bnW = this.c;
        if (c991430bnW.e.LJFF && (c977360bQp = c991430bnW.v) != null) {
            Iterator it = ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).values().iterator();
            while (it.hasNext()) {
                ((AbstractC977140bQT) it.next()).LJI();
            }
        }
        this.c.w.LIZLLL.LIZLLL = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJZLJL(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer.LJJIIJZLJL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Object objCreateFailure;
        Disposable disposable;
        Map<String, C992170boi> map;
        Map<String, C992170boi> map2;
        C977360bQp c977360bQp;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        try {
            C991430bnW c991430bnW = this.c;
            if (c991430bnW.e.LJFF && (c977360bQp = c991430bnW.v) != null) {
                c977360bQp.LIZIZ();
            }
            Iterator it = ((ArrayList) this.y.LIZ).iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC991220bnB) it.next()).onInit();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "opagdes", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            ArrayList<InterfaceC991310bnK> arrayList = this.c.f2772t;
            if (arrayList != null) {
                Iterator<InterfaceC991310bnK> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().destroy();
                }
            }
            GuessLikePageViewModel guessLikePageViewModel = this.c.c;
            if (guessLikePageViewModel != null && (map2 = guessLikePageViewModel.d) != null) {
                Iterator it3 = ((LinkedHashMap) map2).entrySet().iterator();
                while (it3.hasNext()) {
                    ((C992170boi) ((Map.Entry) it3.next()).getValue()).LJJJI();
                }
            }
            GuessLikePageViewModel guessLikePageViewModel2 = this.c.c;
            if (guessLikePageViewModel2 != null && (map = guessLikePageViewModel2.d) != null) {
                ((LinkedHashMap) map).clear();
            }
            this.c.onDestroy();
            Disposable disposable2 = this.n;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.n) != null) {
                disposable.dispose();
            }
            C991710bny c991710bny = this.j;
            if (c991710bny != null) {
                ((ArrayList) c991710bny.LJFF).clear();
            }
            this.f7956m.clear();
            ((ArrayList) this.x).clear();
            this.s.destroy();
            this.f7957t.destroy();
            CoroutineScopeKt.cancel$default(this.p, null, 1, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public final int LJJII(C973470bKY data) {
        String strJoinToString$default;
        C975320bNX c975320bNX;
        C977170bQW c977170bQWLIZLLL;
        RunnableC977180bQX runnableC977180bQX;
        List<C992170boi> list;
        C975320bNX c975320bNX2;
        C975330bNY c975330bNYLIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.c.e.LIZLLL) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData data start: adapter data: ");
        CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList = this.d.c;
        String strJoinToString$default2 = null;
        if (copyOnWriteArrayList != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(copyOnWriteArrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(89), 30, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb));
        if (data.LJII && (c975320bNX2 = data.LIZLLL) != null && (c975330bNYLIZJ = c975320bNX2.LIZJ()) != null) {
            c975330bNYLIZJ.LJIILIIL();
        }
        GuessLikeFeedRequestVM guessLikeFeedRequestVM = this.l;
        if (guessLikeFeedRequestVM != null && (c975320bNX = data.LIZLLL) != null) {
            GuessLikeRepository guessLikeRepository = (GuessLikeRepository) guessLikeFeedRequestVM.c.getValue();
            guessLikeRepository.getClass();
            try {
                GuessLikePageViewModel guessLikePageViewModelLIZIZ = guessLikeRepository.LIZIZ(guessLikeRepository.LIZLLL, c975320bNX);
                if (guessLikePageViewModelLIZIZ != null) {
                    if (data.LJII && (list = guessLikePageViewModelLIZIZ.f) != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            ((C992170boi) it.next()).LJIIJJI = true;
                        }
                    }
                    C977190bQY c977190bQY = this.c.u;
                    if (c977190bQY != null && (c977170bQWLIZLLL = c977190bQY.LIZLLL()) != null && (runnableC977180bQX = c977170bQWLIZLLL.LIZJ) != null) {
                        runnableC977180bQX.e = true;
                    }
                    if (guessLikePageViewModelLIZIZ.c) {
                        LJIJ(guessLikePageViewModelLIZIZ, null, data.LJII);
                    } else {
                        LJIIZILJ(guessLikePageViewModelLIZIZ, null);
                    }
                    if (!this.i) {
                        return -1;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateData data final: adapter data: ");
                    CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList2 = this.d.c;
                    if (copyOnWriteArrayList2 != null) {
                        strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(copyOnWriteArrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(90), 30, null);
                    }
                    sb2.append(strJoinToString$default2);
                    CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb2));
                    return this.d.c.size();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.rep.gue31", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CrashlyticsWrapper.log(6, "GuessLikeData", "handleData error" + thM1869exceptionOrNullimpl.getMessage());
                }
            }
        }
        if ((!this.d.c.isEmpty()) && this.i) {
            GuessLikeRecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bmp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartRefreshLayout smartRefreshLayout;
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络错误", null, null, 0, true, null, false, 220, null);
                        GuessLikeContainer guessLikeContainer = this.a;
                        if (guessLikeContainer.c.e.LIZ && (smartRefreshLayout = guessLikeContainer.h) != null) {
                            smartRefreshLayout.finishLoadMore();
                        }
                    }
                });
            }
        } else {
            LJIJI();
        }
        CrashlyticsWrapper.log(6, "GuessLikeData", "updateData data empty");
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setInitData(com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData r19) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer.setInitData(com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikePageInitData):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        C991430bnW c991430bnW = new C991430bnW(this);
        this.c = c991430bnW;
        this.d = new GuessLikeAdapter(c991430bnW);
        this.f = true;
        this.f7956m = new ViewModelStore();
        this.p = CoroutineScopeKt.MainScope();
        this.q = true;
        this.r = new C991020bmr(false, false, 255);
        this.s = new C1002760c5n(true);
        this.f7957t = new C1002760c5n(true);
        Context context2 = getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.u = new C991850boC(context2);
        this.v = new LifecycleOwner() { // from class: X.0bnN
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return C991390bnS.LIZ;
            }
        };
        this.x = new ArrayList();
        this.y = new C991130bn2();
        C1013880cNj.LIZ.LIZIZ();
        C460860HvV.LIZ.LIZJ(context);
    }

    @Override // X.InterfaceC982810bZc
    public final void LJ(String type, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (final String str : list) {
            if (C1009520cGh.LIZ(str)) {
                if (Intrinsics.areEqual(type, "2")) {
                    arrayList.add(new InterfaceC975440bNj() { // from class: X.0bn6
                        @Override // X.InterfaceC975440bNj
                        public final RemoveType LIZ(C992170boi model) {
                            String authorId;
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (!model.LJJIJIIJI()) {
                                GuessLikeBizData guessLikeBizDataLJJI = model.LJJI();
                                if (guessLikeBizDataLJJI != null) {
                                    authorId = guessLikeBizDataLJJI.getAuthorId();
                                } else {
                                    authorId = null;
                                }
                                if (Intrinsics.areEqual(authorId, str)) {
                                    return RemoveType.REMOVE_ALL;
                                }
                            }
                            return RemoveType.NOT_REMOVE;
                        }
                    });
                } else if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
                    arrayList.add(new InterfaceC975440bNj() { // from class: X.0bn7
                        @Override // X.InterfaceC975440bNj
                        public final RemoveType LIZ(C992170boi model) {
                            String authorId;
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (!model.LJJIJIIJI()) {
                                GuessLikeBizData guessLikeBizDataLJJI = model.LJJI();
                                if (guessLikeBizDataLJJI != null) {
                                    authorId = guessLikeBizDataLJJI.getAuthorId();
                                } else {
                                    authorId = null;
                                }
                                if (Intrinsics.areEqual(authorId, str)) {
                                    return RemoveType.REMOVE_ALL;
                                }
                            }
                            return RemoveType.NOT_REMOVE;
                        }
                    });
                } else {
                    arrayList.add(new InterfaceC975440bNj() { // from class: X.0baT
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC975440bNj
                        public final RemoveType LIZ(C992170boi model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            if (model instanceof InterfaceC983310baQ) {
                                if (!Intrinsics.areEqual(model.LJJIFFI(), str) && !Intrinsics.areEqual(model.LIZIZ.LJIIIIZZ, str)) {
                                    if (Intrinsics.areEqual(((InterfaceC983310baQ) model).LJIIL(), str)) {
                                        return RemoveType.REMOVE_RECOMMEND_AFTER;
                                    }
                                } else {
                                    if (((InterfaceC983310baQ) model).LIZ() != null) {
                                        return RemoveType.REMOVE_SELF;
                                    }
                                    return RemoveType.REMOVE_ALL;
                                }
                            } else if (Intrinsics.areEqual(model.LJJIFFI(), str) || Intrinsics.areEqual(model.LIZIZ.LJIIIIZZ, str)) {
                                return RemoveType.REMOVE_ALL;
                            }
                            return RemoveType.NOT_REMOVE;
                        }
                    });
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.d.LLLLLIL(arrayList);
        }
    }

    public final void LJIL(GuessLikePageViewModel guessLikePageViewModel, boolean z) {
        String str;
        int size;
        List<C992170boi> list;
        C975330bNY c975330bNYLJFF;
        Map<String, Object> mapLIZIZ;
        if (((ArrayList) this.x).size() == 0) {
            return;
        }
        Object obj = null;
        if (guessLikePageViewModel != null && (c975330bNYLJFF = guessLikePageViewModel.LJFF()) != null && (mapLIZIZ = c975330bNYLJFF.LIZIZ()) != null) {
            obj = mapLIZIZ.get("biz_data");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        boolean z2 = false;
        if (guessLikePageViewModel != null && (list = guessLikePageViewModel.f) != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        C1009820cHB c1009820cHB = new C1009820cHB(z, size, str);
        Iterator<InterfaceC991370bnQ> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1009820cHB);
        }
        C977360bQp c977360bQp = this.c.v;
        if (c977360bQp != null) {
            if (!z) {
                z2 = true;
            }
            Iterator it2 = ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).values().iterator();
            while (it2.hasNext()) {
                ((AbstractC977140bQT) it2.next()).LJIIJJI(z2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJI(boolean r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer.LJJI(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC982810bZc
    public final void LJIILIIL(int i, C987080bgV c987080bgV) {
        GuessLikeBizData guessLikeBizDataLJJI;
        CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList = this.d.c;
        if (i >= 0 && i < copyOnWriteArrayList.size()) {
            final C992170boi c992170boi = copyOnWriteArrayList.get(i);
            AttributeSet attributeSet = null;
            if (c987080bgV == null && ((guessLikeBizDataLJJI = c992170boi.LJJI()) == null || (c987080bgV = guessLikeBizDataLJJI.getHighLightStyle()) == null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("frame_attr is null but expected not: [");
                sb.append(i);
                sb.append(']');
                sb.append(c992170boi.LIZIZ.LJIIIIZZ);
                CrashlyticsWrapper.log("NearbyC2Feed", StringBuilderCache.release(sb));
                return;
            }
            final BaseComponentView<? super C992170boi> baseComponentView = c992170boi.LIZJ;
            if (baseComponentView != null) {
                final C984910bd0 c984910bd0LIZIZ = c987080bgV.LIZIZ();
                int iLIZJ = C997880bxv.LIZJ(c984910bd0LIZIZ.LIZLLL);
                Context context = baseComponentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context, attributeSet, 6, 0);
                roundFrameLayout.setBackgroundColor(0);
                Integer numLIZ = c987080bgV.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    try {
                        roundFrameLayout.setBackground(ContextCompat.getDrawable(baseComponentView.getContext(), R.drawable.__res_0x7f0849ff));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.BaseViewModel", "showHighlightFrame", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(e.getMessage());
                    }
                } else {
                    roundFrameLayout.LJIJJ(Integer.valueOf(iLIZJ), Float.valueOf(C983060ba1.LIZ(3)));
                    roundFrameLayout.setRadius(C983060ba1.LIZIZ(8));
                }
                baseComponentView.addView(roundFrameLayout);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 1.0f, 0.0f));
                animatorSet.setDuration(c984910bd0LIZIZ.LIZJ);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.07xC
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(baseComponentView, roundFrameLayout);
                        CollectionsKt__MutableCollectionsKt.removeAll((List) c992170boi.LJIIIIZZ, (Function1) new ALambdaS888S0100000_4(roundFrameLayout, 102));
                    }
                });
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 0.0f, 1.0f));
                animatorSet2.setDuration(c984910bd0LIZIZ.LIZ);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0bd1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        BaseComponentView baseComponentView2 = baseComponentView;
                        final AnimatorSet animatorSet3 = animatorSet;
                        final C992170boi c992170boi2 = c992170boi;
                        TimonTransmit.android_view_View_postDelayed(baseComponentView2, new Runnable() { // from class: X.0bUs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                animatorSet3.start();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
                                linkedHashMap.put("type", "highlight");
                                C992170boi c992170boi3 = c992170boi2;
                                c992170boi3.LIZ.LJ("nearby_c2_homepage_quality_event", linkedHashMap, c992170boi3);
                            }
                        }, c984910bd0LIZIZ.LIZIZ);
                    }
                });
                c992170boi.LJIIIIZZ.add(TuplesKt.to(roundFrameLayout, TuplesKt.to(animatorSet2, animatorSet)));
                animatorSet2.start();
                c992170boi.LIZ.a.getLifeCycleOwner().getLifecycle().addObserver(new C990980bmn(c992170boi));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel r18, X.C976470bPO r19) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer.LJIIZILJ(com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel, X.0bPO):void");
    }

    public final void LJJIII(GuessLikePageViewModel guessLikePageViewModel, boolean z) {
        GuessLikeNode guessLikeNode;
        Map<String, Object> mapLIZIZ;
        C997570bxQ c997570bxQLIZIZ;
        InterfaceC2287851Ea4 refreshFooter;
        View view;
        List<Float> listListOf;
        C1910490zhs c1910490zhsLIZJ;
        boolean z2;
        List<TagDesc> listLIZ;
        boolean z3;
        C962920b3X noMoreBottomBar;
        List<TagDesc> listLIZ2;
        C992170boi next;
        InterfaceC2287851Ea4 refreshFooter2;
        View view2;
        if (!z && guessLikePageViewModel != null && (guessLikeNode = guessLikePageViewModel.h) != null && (mapLIZIZ = guessLikeNode.LIZIZ()) != null) {
            C991610bno c991610bno = guessLikePageViewModel.i;
            if (c991610bno != null) {
                this.d.d = c991610bno;
            }
            try {
                C991850boC c991850boC = this.u;
                C977190bQY c977190bQY = this.c.u;
                Boolean boolValueOf = null;
                if (c977190bQY != null) {
                    c997570bxQLIZIZ = c977190bQY.LIZIZ();
                } else {
                    c997570bxQLIZIZ = null;
                }
                c991850boC.LJIJ(c997570bxQLIZIZ);
                SaasFooterData saasFooterData = (SaasFooterData) GsonUtil.fromJson(C021S.LJIIIIZZ(mapLIZIZ), SaasFooterData.class);
                if (!saasFooterData.getHasMore() && (noMoreBottomBar = saasFooterData.getNoMoreBottomBar()) != null && (listLIZ2 = noMoreBottomBar.LIZ()) != null && (!listLIZ2.isEmpty())) {
                    Iterator<C992170boi> it = this.d.c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof C987000bgN) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next == null) {
                        CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList = this.d.c;
                        C991430bnW c991430bnW = this.c;
                        GuessLikeNode guessLikeNode2 = new GuessLikeNode(null, null, "refresh", null, null, null, null, null, null);
                        guessLikeNode2.LJIILLIIL();
                        guessLikeNode2.LJIILL("feed_footer_bottom_bar");
                        copyOnWriteArrayList.add(new C987000bgN(c991430bnW, guessLikeNode2, saasFooterData.getNoMoreBottomBar()));
                    }
                    SmartRefreshLayout smartRefreshLayout = this.h;
                    if (smartRefreshLayout != null && (refreshFooter2 = smartRefreshLayout.getRefreshFooter()) != null && (view2 = refreshFooter2.getView()) != null) {
                        C996820bwD.LJFF(view2);
                    }
                } else {
                    C991850boC c991850boC2 = this.u;
                    Intrinsics.checkNotNull(saasFooterData);
                    c991850boC2.LJIIZILJ(saasFooterData);
                    SmartRefreshLayout smartRefreshLayout2 = this.h;
                    if (smartRefreshLayout2 != null && (refreshFooter = smartRefreshLayout2.getRefreshFooter()) != null && (view = refreshFooter.getView()) != null) {
                        C996820bwD.LJI(view);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLoadMore:hasMore:");
                sb.append(saasFooterData.getHasMore());
                sb.append(",hasBottomBar:");
                C962920b3X noMoreBottomBar2 = saasFooterData.getNoMoreBottomBar();
                if (noMoreBottomBar2 != null && (listLIZ = noMoreBottomBar2.LIZ()) != null) {
                    if (!listLIZ.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                SmartRefreshLayout smartRefreshLayout3 = this.h;
                if (smartRefreshLayout3 != null) {
                    if (!saasFooterData.getHasMore()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    smartRefreshLayout3.LJJI(z2);
                }
                this.f = saasFooterData.getHasMore();
                GuessLikeNode guessLikeNode3 = guessLikePageViewModel.h;
                if (guessLikeNode3 == null || (c1910490zhsLIZJ = guessLikeNode3.LIZJ()) == null || (listListOf = c1910490zhsLIZJ.LIZJ()) == null) {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)});
                }
                this.u.setContainMargin(listListOf);
                int nextPullIndex = saasFooterData.getNextPullIndex();
                if (nextPullIndex > 0) {
                    this.c.s = nextPullIndex;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.gue2", "ulomor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LJJIFFI(C998070byE containerTimingInfo, C991160bn5 componentTimingInfo, JSONObject bizCustomParams) {
        Intrinsics.checkNotNullParameter(containerTimingInfo, "containerTimingInfo");
        Intrinsics.checkNotNullParameter(componentTimingInfo, "componentTimingInfo");
        Intrinsics.checkNotNullParameter(bizCustomParams, "bizCustomParams");
        C998060byD c998060byD = this.c.w.LIZJ;
        c998060byD.getClass();
        c998060byD.LJIIJ = containerTimingInfo;
        C998060byD c998060byD2 = this.c.w.LIZJ;
        c998060byD2.getClass();
        c998060byD2.LIZLLL = componentTimingInfo;
        C991450bnY c991450bnY = this.c.w;
        c991450bnY.getClass();
        SingleFeatureUploadHandlerKt.putAll(c991450bnY.LIZ, bizCustomParams);
    }

    @Override // X.InterfaceC982810bZc
    public final void LIZIZ(String cardId, String str, String str2) {
        String roomId;
        C992170boi c992170boi;
        String authorId;
        int iIntValue;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Iterator it = new ArrayList(this.d.c).iterator();
        do {
            roomId = null;
            if (it.hasNext()) {
                c992170boi = (C992170boi) it.next();
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(c992170boi.LJJIFFI(), cardId));
        AwemeRawAd awemeRawAdLJJIIZI = c992170boi.LJJIIZI();
        if (awemeRawAdLJJIIZI != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            if (str2 == null) {
                str2 = "realtime_click";
            }
            if (str == null) {
                str = "cover";
            }
            C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", str2, awemeRawAdLJJIIZI, str);
            GuessLikeBizData guessLikeBizDataLJJI = c992170boi.LJJI();
            if (guessLikeBizDataLJJI != null) {
                roomId = guessLikeBizDataLJJI.getRoomId();
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(roomId, "room_id");
            GuessLikeBizData guessLikeBizDataLJJI2 = c992170boi.LJJI();
            if (guessLikeBizDataLJJI2 == null || (authorId = guessLikeBizDataLJJI2.getAuthorId()) == null) {
                authorId = "";
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(authorId, "author_id");
            Integer numLJJII = c992170boi.LJJII();
            if (numLJJII != null) {
                iIntValue = numLJJII.intValue();
            } else {
                iIntValue = 0;
            }
            c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(iIntValue), "card_type");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("click", awemeRawAdLJJIIZI.getClickTrackUrlList(), awemeRawAdLJJIIZI.getCreativeId(), awemeRawAdLJJIIZI.getLogExtra());
        }
    }

    public final void LJJ(LifecycleOwner lifecycleOwner, LifecycleOwner parentLifecycleOwner, C991020bmr containStrategy) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        boolean z;
        LynxContext lynxContext;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(parentLifecycleOwner, "parentLifecycleOwner");
        Intrinsics.checkNotNullParameter(containStrategy, "containStrategy");
        this.r = containStrategy;
        C991430bnW c991430bnW = this.c;
        c991430bnW.getClass();
        c991430bnW.e = containStrategy;
        this.c.i = this.y;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.v = lifecycleOwner;
        this.w = parentLifecycleOwner;
        this.k = (C995960bup) new ViewModelProvider(this).get(C995960bup.class);
        C991430bnW guessLikeContext = this.c;
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        GuessLikeFeedRequestVM guessLikeFeedRequestVM = (GuessLikeFeedRequestVM) new ViewModelProvider(this).get(GuessLikeFeedRequestVM.class);
        guessLikeFeedRequestVM.getClass();
        guessLikeFeedRequestVM.b = guessLikeContext;
        this.l = guessLikeFeedRequestVM;
        this.c.f = this.k;
        if (this.r.LIZ) {
            if (GrouponRefreshRefactorExp.LIZ()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1003890c7c.LIZ(R.layout.__res_0x7f0d14fb, this);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d14fb, this, false);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d14fa, this, false);
        }
        setRecyclerView((GuessLikeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j___res_0x7f0a4622));
        InterfaceC985750beM interfaceC985750beM = this.c.h;
        NearbyPageType pageType = null;
        if (interfaceC985750beM != null) {
            pageType = interfaceC985750beM.getPageType();
        }
        if (pageType == NearbyPageType.TAB_GROUP_BUY) {
            z = true;
        } else {
            z = false;
        }
        GuessLikeRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LifemallStaggeredGridLayoutManager(getContext(), this.c.LIZIZ(), z));
            recyclerView.setOverScrollMode(2);
            recyclerView.setAdapter(this.d);
            C991430bnW c991430bnW2 = this.c;
            LifecycleOwner lifecycleOwner2 = this.w;
            Intrinsics.checkNotNull(lifecycleOwner2);
            C991710bny c991710bny = new C991710bny(recyclerView, c991430bnW2, lifecycleOwner2);
            this.j = c991710bny;
            this.c.g = c991710bny;
        }
        if (this.r.LIZ) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kaa);
            this.h = smartRefreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setEnableRefresh(false);
                smartRefreshLayout.LIZIZ(true);
                smartRefreshLayout.LJJIII(this.u, -2);
                smartRefreshLayout.f = 0;
                smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$initSmartRefreshLayout$1$1

                    @DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$initSmartRefreshLayout$1$1$1", f = "GuessLikeContainer.kt", i = {}, l = {1291}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer$initSmartRefreshLayout$1$1$1, reason: invalid class name */
                    /* loaded from: classes6.dex */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public int label;
                        public final /* synthetic */ GuessLikeContainer this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(GuessLikeContainer guessLikeContainer, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = guessLikeContainer;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                GuessLikeContainer guessLikeContainer = this.this$0;
                                this.label = 1;
                                if (guessLikeContainer.LJJI(false, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                    public final void onLoadMore(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        C991280bnH c991280bnH = this.a.c.w.LIZIZ;
                        if (!c991280bnH.LIZJ) {
                            c991280bnH.LIZJ = true;
                            c991280bnH.LIZIZ = System.currentTimeMillis();
                        }
                        if (!this.a.e) {
                            GuessLikeContainer guessLikeContainer = this.a;
                            BuildersKt__Builders_commonKt.launch$default(guessLikeContainer.p, null, null, new AnonymousClass1(guessLikeContainer, null), 3, null);
                        }
                    }
                });
            }
        }
        C991020bmr c991020bmr = this.r;
        List<Float> list = c991020bmr.LJ;
        if (list != null && list.size() == 4) {
            int iLIZIZ = DimensUtilKt.LIZIZ(c991020bmr.LJ.get(0));
            int iLIZIZ2 = DimensUtilKt.LIZIZ(c991020bmr.LJ.get(1));
            int iLIZIZ3 = DimensUtilKt.LIZIZ(c991020bmr.LJ.get(2));
            int iLIZIZ4 = DimensUtilKt.LIZIZ(c991020bmr.LJ.get(3));
            this.c.getClass();
            GuessLikeRecyclerView recyclerView2 = getRecyclerView();
            if (recyclerView2 != null) {
                C996820bwD.LJ(recyclerView2, iLIZIZ4, iLIZIZ, iLIZIZ2, iLIZIZ3);
            }
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
        C991710bny c991710bny2 = this.j;
        if (c991710bny2 != null) {
            ((ArrayList) c991710bny2.LJFF).add(new InterfaceC991700bnx() { // from class: X.0bnC
                @Override // X.InterfaceC991700bnx
                public final void LIZLLL(int i) {
                }

                @Override // X.InterfaceC991700bnx
                public final void LIZJ() {
                    final GuessLikeContainer guessLikeContainer = this.LIZ;
                    TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bnD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            guessLikeContainer.c.d.LIZLLL(false);
                        }
                    });
                }

                @Override // X.InterfaceC991700bnx
                public final void LIZ(RecyclerView recyclerView3, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                }

                @Override // X.InterfaceC991700bnx
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                }
            });
        }
        Context context = getContext();
        if ((context instanceof LynxContext) && (lynxContext = (LynxContext) context) != null && (lynxView = lynxContext.getLynxView()) != null) {
            lynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0bnZ
                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingSetup(Map<String, Object> map) {
                    super.onTimingSetup(map);
                    this.a.c.w.LIZJ.LJ(map);
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                    super.onTimingUpdate(map, map2, str);
                    this.a.c.w.LIZJ.LJ(map);
                }
            });
        }
        C991710bny c991710bny3 = this.j;
        if (c991710bny3 != null) {
            ((ArrayList) c991710bny3.LJFF).add(new InterfaceC991700bnx() { // from class: X.0bmo
                public final int[] LIZ;
                public int LIZIZ;
                public Boolean LIZJ;

                @Override // X.InterfaceC991700bnx
                public final void LIZJ() {
                }

                @Override // X.InterfaceC991700bnx
                public final void LIZLLL(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.LIZJ = Boolean.TRUE;
                            return;
                        }
                        return;
                    }
                    this.LIZJ = Boolean.FALSE;
                }

                {
                    new Rect();
                    this.LIZ = new int[]{0, 0};
                    this.LIZIZ = -1;
                }

                @Override // X.InterfaceC991700bnx
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    if (i != 0) {
                        if (i == 1) {
                            this.LIZJ = Boolean.TRUE;
                            return;
                        }
                        return;
                    }
                    this.LIZJ = Boolean.FALSE;
                }

                @Override // X.InterfaceC991700bnx
                public final void LIZ(RecyclerView recyclerView3, int i) {
                    boolean z2;
                    InterfaceC991760bo3 scrollStrategy;
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    C991710bny c991710bny4 = this.LIZLLL.j;
                    boolean zLIZIZ = false;
                    if (c991710bny4 != null && c991710bny4.LJIIIIZZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (this.LIZJ == null) {
                            if (c991710bny4 != null && (scrollStrategy = c991710bny4.LIZ.getScrollStrategy()) != null) {
                                zLIZIZ = scrollStrategy.LIZIZ();
                            }
                            this.LIZJ = Boolean.valueOf(!zLIZIZ);
                        }
                        Boolean bool = this.LIZJ;
                        Intrinsics.checkNotNull(bool);
                        if (bool.booleanValue()) {
                            C998060byD c998060byD = this.LIZLLL.c.w.LIZJ;
                            if (!c998060byD.LJIIL) {
                                c998060byD.LJIILIIL = true;
                            }
                        }
                    }
                    if (recyclerView3.getHeight() == 0 || recyclerView3.getChildCount() == 0) {
                        if (this.LIZIZ == -1) {
                            this.LIZIZ = UIUtils.getScreenHeight(recyclerView3.getContext());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView3, this.LIZ);
                        if (this.LIZ[1] <= this.LIZIZ) {
                            C998060byD c998060byD2 = this.LIZLLL.c.w.LIZJ;
                            if (!c998060byD2.LJIIL && !c998060byD2.LJIIIIZZ && c998060byD2.LJIILIIL) {
                                c998060byD2.LJIIIIZZ = true;
                                c998060byD2.LJII = System.currentTimeMillis();
                            }
                        }
                    }
                }
            });
        }
        final C1002760c5n c1002760c5n = this.f7957t;
        GuessLikeRecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            recyclerView3.LJIJJLI(new InterfaceC991420bnV() { // from class: X.0bnL
                @Override // X.InterfaceC991420bnV
                public final void LJJJJLI() {
                    c1002760c5n.al1();
                }
            });
        }
        c1002760c5n.Yk1(getRecyclerView());
        final C1002760c5n c1002760c5n2 = this.s;
        GuessLikeRecyclerView recyclerView4 = getRecyclerView();
        if (recyclerView4 != null) {
            recyclerView4.LJIJJLI(new InterfaceC991420bnV() { // from class: X.0bnM
                @Override // X.InterfaceC991420bnV
                public final void LJJJJLI() {
                    c1002760c5n2.al1();
                }
            });
        }
        c1002760c5n2.Yk1(getRecyclerView());
        C992180boj c992180boj = this.c.w.LIZLLL;
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, BalanceExecutionNormalLow.ID);
        c992180boj.getClass();
        c992180boj.LIZJ = aLambdaS907S0100000_23;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel r26, X.C976470bPO r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer.LJIJ(com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel, X.0bPO, boolean):void");
    }
}

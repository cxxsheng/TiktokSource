package com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter;

import X.C1075160dyZ;
import X.C1327800kY3;
import X.C1327810kY4;
import X.C14C3;
import X.C14MT;
import X.C1AE2;
import X.C1AE3;
import X.C1AE4;
import X.C1AE6;
import X.C1AE9;
import X.C1AF4;
import X.C1AF8;
import X.C1AFQ;
import X.C1AFW;
import X.C1AGH;
import X.C1AGZ;
import X.C20295714Mu;
import X.C21629419e5;
import X.C21629519e6;
import X.C2180391AEw;
import X.C2180741AGf;
import X.InterfaceC1067880dmp;
import Y.AConsumerS133S0100000_46;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public class FeedListPresenter<Response, ReqParam> extends C14MT implements C1AGZ<Response, ReqParam> {
    public final C1AGH<Response, ReqParam> g;
    public final Lazy h;
    public final int i;
    public RecyclerView j;
    public C1327800kY3 k;
    public FluentManagerImpl2 l;

    /* renamed from: m, reason: collision with root package name */
    public final C2180741AGf f7684m;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final boolean LLJLILLLLZIIL() {
        return true;
    }

    public final RecyclerView LLJZ() {
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
        GlobalDiggStateManager.LIZLLL(this.f7684m);
    }

    @Override // X.C1AGZ
    public final C1AFW<Aweme, Response, ReqParam> LLLLLLZZ() {
        if (hasBind()) {
            FluentManagerImpl2 fluentManagerImpl2 = this.l;
            if (fluentManagerImpl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fluentManager");
            } else {
                return fluentManagerImpl2;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        C1AF8<Response, ReqParam> repository = this.g.LIZJ;
        C1AE2 c1ae2 = C1AE2.LIZ;
        Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(iOThreadExecutor, "getIOThreadExecutor(...)");
        c1ae2.getClass();
        C1AE2.LIZJ = iOThreadExecutor;
        Fragment lifecycleOwner = getFragment();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        C1AE9 c1ae9 = new C1AE9(lifecycleOwner, repository);
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, (FeedListPresenter<Object, Object>) 18);
        C1AE3 c1ae3 = new C1AE3();
        aLambdaS930S0100000_46.invoke(c1ae3);
        c1ae9.LIZJ = new C1AE4<>(c1ae3.LIZ, c1ae3.LIZIZ);
        C1AE6 c1ae6LIZ = c1ae9.LIZ(new ALambdaS518S0200000_46((C1AF8) repository, (C1AF8<Object, Object>) this, (FeedListPresenter<Object, Object>) 3));
        ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, (FeedListPresenter<Object, Object>) 661);
        LogConfig.Builder builder = new LogConfig.Builder();
        aLambdaS890S0100000_6.invoke(builder);
        c1ae6LIZ.LJI = new LogConfig<>(builder.LIZ, builder.LIZIZ);
        c1ae6LIZ.LIZJ.getClass();
        C2180391AEw c2180391AEwLIZ = c1ae6LIZ.LIZ(LLJZ());
        this.l = new FluentManagerImpl2(c2180391AEwLIZ);
        C20295714Mu c20295714Mu = (C20295714Mu) this.h.getValue();
        FluentManagerImpl2 manager = this.l;
        if (manager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fluentManager");
            manager = null;
        }
        c20295714Mu.getClass();
        Intrinsics.checkNotNullParameter(manager, "manager");
        c20295714Mu.b.setValue(manager);
        Disposable disposableSubscribe = this.c.LJIIIIZZ.LJFF.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, (FeedListPresenter<Object, Object>) 17), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableSubscribe);
        c2180391AEwLIZ.LIZJ().LIZIZ(AFLambdaS405S0000000_46.get$arr$(23)).LJFF(getFragment(), new C1AFQ(this) { // from class: X.1AGh
            public final /* synthetic */ FeedListPresenter<Object, Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C1AFQ
            public final void update(Object obj) {
                FeedListPresenter<Object, Object> feedListPresenter = this.LIZ;
                if (feedListPresenter.j != null) {
                    C1703300uJh.LIZIZ(String.valueOf(feedListPresenter.LLJZ().hashCode()));
                }
            }
        });
        getFragment().getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: X.0AxS
            public final /* synthetic */ FeedListPresenter<Object, Object> a;

            {
                this.a = this;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (C276420Alh.LIZ[event.ordinal()] == 1) {
                    this.a.LLJZ().setAdapter(null);
                }
            }
        });
        WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
        GlobalDiggStateManager.LIZIZ(this.f7684m, getFragment());
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0kY3] */
    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public void LLJLIL() {
        Object objCreateFailure;
        int i = this.g.LJIIIZ;
        C1327800kY3 c1327800kY3 = null;
        if (i > 0) {
            try {
                objCreateFailure = LLJL(i);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.fra.pre.fee357", "inba", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            View view = (View) objCreateFailure;
            if (view != null) {
                Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0823f7);
                boolean z = this.e;
                Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f0823ed);
                if (z) {
                    numValueOf = numValueOf2;
                }
                view.setBackgroundResource(numValueOf.intValue());
            }
        }
        RecyclerView recyclerView = (RecyclerView) LLJL(this.g.LIZIZ);
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.j = recyclerView;
        LLJZ().setItemAnimator(null);
        LLJZ().setMotionEventSplittingEnabled(false);
        if (this.c.LJII) {
            RecyclerView recyclerViewLLJZ = LLJZ();
            WrapStaggeredGridLayoutManager wrapStaggeredGridLayoutManager = new WrapStaggeredGridLayoutManager(this.i);
            if (this.d.LIZ == FeedScene.ID.HOMEPAGE_HANGOUT) {
                wrapStaggeredGridLayoutManager.setGapStrategy(0);
            }
            recyclerViewLLJZ.setLayoutManager(wrapStaggeredGridLayoutManager);
        }
        final C1327810kY4 c1327810kY4 = this.c.LJI;
        LLJZ().setPadding(c1327810kY4.LJIIIZ, c1327810kY4.LJIIJJI, c1327810kY4.LJIIJ, c1327810kY4.LJIIL);
        if (this.k != null) {
            RecyclerView recyclerViewLLJZ2 = LLJZ();
            C1327800kY3 c1327800kY32 = this.k;
            if (c1327800kY32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
                c1327800kY32 = null;
            }
            recyclerViewLLJZ2.removeItemDecoration(c1327800kY32);
        }
        this.k = new RecyclerView.ItemDecoration() { // from class: X.0kY3
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Integer num;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                Object tag = view2.getTag(R.id.khp);
                if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                    if (num.intValue() == 1) {
                        outRect.set(0, 0, 0, 0);
                        return;
                    } else if (num.intValue() == 2) {
                        int i2 = c1327810kY4.LJII;
                        outRect.set(i2, 0, i2, 0);
                        return;
                    }
                }
                C1327810kY4 c1327810kY42 = c1327810kY4;
                int i3 = c1327810kY42.LJII;
                int i4 = c1327810kY42.LJIIIIZZ;
                outRect.set(i3, i4, i3, i4);
            }
        };
        RecyclerView recyclerViewLLJZ3 = LLJZ();
        C1327800kY3 c1327800kY33 = this.k;
        if (c1327800kY33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
        } else {
            c1327800kY3 = c1327800kY33;
        }
        recyclerViewLLJZ3.addItemDecoration(c1327800kY3);
        this.h.getValue().getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1AGf] */
    public FeedListPresenter(C1AGH<Response, ReqParam> config) {
        super(config.LIZ);
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = config;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46((FeedListPresenter) this, 50));
        this.i = 2;
        this.f7684m = new InterfaceC1067880dmp(this) { // from class: X.1AGf
            public final /* synthetic */ FeedListPresenter<Response, ReqParam> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC1067880dmp
            public final void LIZIZ(Set<String> aids, boolean z) {
                Intrinsics.checkNotNullParameter(aids, "aids");
                FeedListPresenter<Response, ReqParam> feedListPresenter = this.a;
                for (Object aid : aids) {
                    C20295714Mu c20295714Mu = (C20295714Mu) feedListPresenter.h.getValue();
                    c20295714Mu.getClass();
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    c20295714Mu.c.setValue(aid);
                }
            }
        };
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!hasBind() || !TextUtils.equals(this.d.LIZIZ, event.LIZIZ) || this.d.LIZ == FeedScene.ID.LEARNING || (aweme = event.LIZ) == null) {
            return;
        }
        FluentManagerImpl2 fluentManagerImpl2 = this.l;
        if (fluentManagerImpl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fluentManager");
            fluentManagerImpl2 = null;
        }
        C1AF4 c1af4BeginTransaction = fluentManagerImpl2.beginTransaction();
        c1af4BeginTransaction.LIZ(aweme);
        c1af4BeginTransaction.LIZJ(null);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!hasBind()) {
            return;
        }
        Object obj = event.LIZIZ;
        if ((obj instanceof String) && (str = (String) obj) != null) {
            int i = event.LIZ;
            if (i != 2) {
                if (i == 13) {
                    C20295714Mu c20295714Mu = (C20295714Mu) this.h.getValue();
                    c20295714Mu.getClass();
                    c20295714Mu.c.setValue(str);
                    return;
                }
                return;
            }
            FluentManagerImpl2 fluentManagerImpl2 = this.l;
            if (fluentManagerImpl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fluentManager");
                fluentManagerImpl2 = null;
            }
            C1AF4 c1af4BeginTransaction = fluentManagerImpl2.beginTransaction();
            Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
            Intrinsics.checkNotNullExpressionValue(awemeLJIIJJI, "getToDeleteAwemeById(...)");
            c1af4BeginTransaction.LIZ(awemeLJIIJJI);
            c1af4BeginTransaction.LIZJ(null);
        }
    }
}

package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C19WH;
import X.C19WI;
import X.C20289914Ko;
import X.C818380Vwn;
import X.C986103ma;
import X.InterfaceC1077550e2Q;
import X.InterfaceC1350650l8u;
import X.InterfaceC1669210tQi;
import Y.AObserverS272S0100000_44;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.o.comment.core.viewmodel.CommentViewModel;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FTVideoInteractionPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final Set<IFTVideoInteractionObserver> f10013m = ServiceManager.get().getServices(IFTVideoInteractionObserver.class);
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;

    public FTVideoInteractionPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 340));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 339));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 338));
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        if (TextUtils.equals(this.h, "homepage_familiar")) {
            InterfaceC1669210tQi interfaceC1669210tQiV = V(this.videoItemParams);
            if (interfaceC1669210tQiV != null) {
                interfaceC1669210tQiV.LIZLLL(InterfaceC1350650l8u.class, (C19WI) this.n.getValue());
            }
            InterfaceC1669210tQi interfaceC1669210tQiV2 = V(this.videoItemParams);
            if (interfaceC1669210tQiV2 != null) {
                interfaceC1669210tQiV2.LIZLLL(InterfaceC1077550e2Q.class, (C19WH) this.o.getValue());
            }
            try {
                CommentViewModel commentViewModel = (CommentViewModel) getQContext().vmOfManager(CommentViewModel.class);
                if (commentViewModel != null) {
                    Object value = this.p.getValue();
                    C20289914Ko c20289914Ko = commentViewModel.e;
                    if (value != null) {
                        c20289914Ko.LIZ.remove(value);
                    } else {
                        c20289914Ko.getClass();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FTVideoInteractionPresenter", "gcom1vmod", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void W(String str) {
        C986103ma.LIZ("FTVideoInteractionPresenter", str);
    }

    public final InterfaceC1669210tQi V(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return C1328480kZ9.LIZ(c1025120cfr);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        if (videoItemParams == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: eventType= ");
        sb.append(this.h);
        W(StringBuilderCache.release(sb));
        if (TextUtils.equals(this.h, "homepage_familiar")) {
            InterfaceC1669210tQi interfaceC1669210tQiV = V(videoItemParams);
            if (interfaceC1669210tQiV != null) {
                interfaceC1669210tQiV.LIZIZ(InterfaceC1350650l8u.class, (C19WI) this.n.getValue());
            }
            InterfaceC1669210tQi interfaceC1669210tQiV2 = V(videoItemParams);
            if (interfaceC1669210tQiV2 != null) {
                interfaceC1669210tQiV2.LIZIZ(InterfaceC1077550e2Q.class, (C19WH) this.o.getValue());
            }
            try {
                CommentViewModel commentViewModel = (CommentViewModel) getQContext().vmOfManager(CommentViewModel.class);
                if (commentViewModel != null) {
                    Object value = this.p.getValue();
                    C20289914Ko c20289914Ko = commentViewModel.e;
                    if (value != null) {
                        c20289914Ko.LIZ.add(value);
                    } else {
                        c20289914Ko.getClass();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FTVideoInteractionPresenter", "gcom1vmod", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind: eventType= ");
        sb.append(this.h);
        W(StringBuilderCache.release(sb));
        if (TextUtils.equals(this.h, "homepage_familiar")) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).z4.observe(fragment, new AObserverS272S0100000_44(this, 19));
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).C4.observe(fragment, new AObserverS272S0100000_44(this, 20));
        }
    }
}

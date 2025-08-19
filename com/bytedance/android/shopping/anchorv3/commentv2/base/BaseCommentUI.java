package com.bytedance.android.shopping.anchorv3.commentv2.base;

import X.AbstractC616570O0e;
import X.C0DYR;
import X.C11KZ;
import X.C15PC;
import X.C15PQ;
import X.C15QJ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.commentv2.base.a;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.root.CommentRootUI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseCommentUI<State extends C15PC, Logic extends a<State>> extends C15QJ<State, Logic> {
    public View d;
    public Context e;
    public CommentViewModelV2 f;
    public BaseCommentUI<?, ?> g;
    public C15PQ h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(11));

    public void LJJJJLI() {
    }

    public int LJJJJZI() {
        return -1;
    }

    @Override // X.C15QJ, X.C15QK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QJ, X.C15QK
    public void onCreate() {
        super.onCreate();
        LJJJJLI();
    }

    public final String LJJJLIIL() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final FragmentActivity LJJL() {
        C15PQ c15pq = this.h;
        if (c15pq != null) {
            return c15pq.LIZIZ.getActivity();
        }
        return null;
    }

    public final Fragment LJJLI() {
        C15PQ c15pq = this.h;
        if (c15pq != null) {
            return c15pq.LIZIZ;
        }
        return null;
    }

    @Override // X.C0B0X
    public Lifecycle bW() {
        Lifecycle lifecycleBW;
        BaseCommentUI<?, ?> baseCommentUI = this.g;
        if (baseCommentUI == null || (lifecycleBW = baseCommentUI.bW()) == null) {
            return new AbstractC616570O0e() { // from class: X.0O6K
                @Override // X.AbstractC616570O0e
                public final Lifecycle.State LIZLLL() {
                    return Lifecycle.State.DESTROYED;
                }

                @Override // androidx.lifecycle.Lifecycle
                public final void addObserver(LifecycleObserver observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    ECLogService.INSTANCE.tag("InvalidLifecycle").i("try add observer to invalid lifecycle");
                }

                @Override // androidx.lifecycle.Lifecycle
                public final void removeObserver(LifecycleObserver observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    ECLogService.INSTANCE.tag("InvalidLifecycle").i("try remove observer from invalid lifecycle");
                }
            };
        }
        return lifecycleBW;
    }

    public final void LJJJLZIJ() {
        C15PQ c15pq;
        CommentApiCenter commentApiCenter;
        Lifecycle lifecycleBW;
        if (!this.a) {
            onDestroy();
        }
        while (!((Map) this.i.getValue()).isEmpty()) {
            try {
                LJJJJZ((BaseCommentUI) CollectionsKt___CollectionsKt.first(((Map) this.i.getValue()).values()));
            } catch (NoSuchElementException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.ba.bas44", "odet2", "java/util/NoSuchElementException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                ECLogService.INSTANCE.tag(LJJJLIIL()).e(e.getMessage(), e);
            }
        }
        BaseCommentUI<?, ?> baseCommentUI = this.g;
        if (baseCommentUI != null && (lifecycleBW = baseCommentUI.bW()) != null) {
            lifecycleBW.removeObserver(this);
        }
        this.g = null;
        if ((this instanceof C11KZ) && (c15pq = this.h) != null && (commentApiCenter = c15pq.LIZ) != null && commentApiCenter.LIZIZ().contains(this)) {
            commentApiCenter.LIZIZ().remove(this);
        }
        this.h = null;
    }

    public final void LJJJJZ(BaseCommentUI<?, ?> baseCommentUI) {
        if (baseCommentUI == null) {
            ECLogService.INSTANCE.tag("BaseCommentUI").i("detachChild, child is null");
        } else {
            baseCommentUI.LJJJLZIJ();
            ((Map) this.i.getValue()).remove(baseCommentUI.LJJJLIIL());
        }
    }

    public final void LJJJLL(BaseCommentUI<?, ?> parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(LJJJLIIL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttached, this: ");
        sb.append(LJJJLIIL());
        sb.append(", parent: ");
        sb.append(parent.LJJJLIIL());
        sb.append('}');
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public final boolean LJJJJLL(BaseCommentUI<?, ?> child) {
        Intrinsics.checkNotNullParameter(child, "child");
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(LJJJLIIL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canChildBeAttached, this.key: ");
        sb.append(LJJJLIIL());
        sb.append(", child: ");
        sb.append(child.LJJJLIIL());
        sb.append('}');
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (((Map) this.i.getValue()).containsKey(child.LJJJLIIL())) {
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag(LJJJLIIL());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canChildBeAttached, has attached, child.key: ");
            sb2.append(child.LJJJLIIL());
            eCLoggerTag2.i(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJL(BaseCommentUI<?, ?> child) {
        Context context;
        Lifecycle lifecycleBW;
        C15PQ c15pq;
        CommentApiCenter commentApiCenter;
        BaseCommentLogic baseCommentLogic;
        CommentApiCenter commentApiCenter2;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(child, "child");
        ((Map) this.i.getValue()).put(child.LJJJLIIL(), child);
        child.g = this.g;
        C15PQ c15pq2 = this.h;
        child.h = c15pq2;
        if (c15pq2 != null && (fragment = c15pq2.LIZIZ) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        child.e = context;
        C15PQ c15pq3 = child.h;
        if (c15pq3 != null && (commentApiCenter2 = c15pq3.LIZ) != null) {
            for (C11KZ c11kz : commentApiCenter2.LIZIZ()) {
                if (c11kz instanceof CommentViewModelV2) {
                    break;
                }
            }
            c11kz = null;
        } else {
            c11kz = null;
        }
        if (!(c11kz instanceof CommentViewModelV2)) {
            c11kz = null;
        }
        child.f = (CommentViewModelV2) c11kz;
        BaseCommentLogic baseCommentLogic2 = child.b;
        if ((baseCommentLogic2 instanceof BaseCommentLogic) && (baseCommentLogic = baseCommentLogic2) != null) {
            baseCommentLogic.LIZJ = c15pq2;
        }
        if ((child instanceof C11KZ) && (c15pq = this.h) != null && (commentApiCenter = c15pq.LIZ) != null) {
            commentApiCenter.LIZ((C11KZ) child);
        }
        BaseCommentUI<?, ?> baseCommentUI = this.g;
        if (baseCommentUI != null && (lifecycleBW = baseCommentUI.bW()) != null) {
            lifecycleBW.addObserver(child);
        }
    }

    public final void LJJJZ(BaseCommentUI<?, ?> child, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        Intrinsics.checkNotNullParameter(child, "child");
        if (!(child instanceof CommentRootUI)) {
            BaseCommentUI<?, ?> baseCommentUI = this.g;
            if (baseCommentUI != null && (view = baseCommentUI.d) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            int iLJJJJZI = child.LJJJJZI();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            child.d = C0DYR.LIZ(iLJJJJZI, simpleName, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }
}

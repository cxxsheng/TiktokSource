package com.bytedance.android.shopping.commentv3.base;

import X.AbstractC616570O0e;
import X.C15QR;
import X.C15QT;
import X.C15RP;
import X.C20559515Qg;
import X.C357840Dtj;
import X.InterfaceC20556715Pe;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.commentv3.base.a;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BaseCommentUI<State extends InterfaceC20556715Pe, Logic extends a<State>> extends C15QT<State, Logic> {
    public View c;
    public Context d;
    public C15RP e;
    public BaseCommentUI<?, ?> f;
    public C20559515Qg g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(19));

    public void LJIIIIZZ() {
    }

    public int LJIIJ() {
        return -1;
    }

    @Override // X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QT, X.C15QV
    public void onCreate() {
        super.onCreate();
        LJIIIIZZ();
    }

    public final String LJIIJJI() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // X.C0B0X
    public Lifecycle bW() {
        Lifecycle lifecycleBW;
        BaseCommentUI<?, ?> baseCommentUI = this.f;
        if (baseCommentUI == null || (lifecycleBW = baseCommentUI.bW()) == null) {
            return new AbstractC616570O0e() { // from class: X.0O6L
                @Override // X.AbstractC616570O0e
                public final Lifecycle.State LIZLLL() {
                    return Lifecycle.State.DESTROYED;
                }

                @Override // androidx.lifecycle.Lifecycle
                public final void addObserver(LifecycleObserver observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    ECLogService.INSTANCE.tag("InvalidLifecycle_v3").i("try add observer to invalid lifecycle");
                }

                @Override // androidx.lifecycle.Lifecycle
                public final void removeObserver(LifecycleObserver observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    ECLogService.INSTANCE.tag("InvalidLifecycle_v3").i("try remove observer from invalid lifecycle");
                }
            };
        }
        return lifecycleBW;
    }

    public final int LJIILIIL(Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        C20559515Qg c20559515Qg = this.g;
        if (c20559515Qg != null) {
            return c20559515Qg.LIZ(number);
        }
        return C357840Dtj.LIZIZ(number);
    }

    public final float LJIILJJIL(Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        C20559515Qg c20559515Qg = this.g;
        if (c20559515Qg != null) {
            return c20559515Qg.LIZLLL.LIZ.LJFF.invoke(number).floatValue();
        }
        return C357840Dtj.LIZJ(number);
    }

    public final void LJIIL(BaseCommentUI<?, ?> parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(LJIIJJI());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttached, this: ");
        sb.append(LJIIJJI());
        sb.append(", parent: ");
        sb.append(parent.LJIIJJI());
        sb.append('}');
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public final void LJII(BaseCommentUI<?, ?> child) {
        Context context;
        C15RP c15rp;
        Lifecycle lifecycleBW;
        C20559515Qg c20559515Qg;
        CommentApiCenter commentApiCenter;
        BaseCommentLogic baseCommentLogic;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(child, "child");
        ((Map) this.h.getValue()).put(child.LJIIJJI(), child);
        child.f = this.f;
        C20559515Qg c20559515Qg2 = this.g;
        child.g = c20559515Qg2;
        C15RP c15rp2 = null;
        if (c20559515Qg2 != null && (fragment = c20559515Qg2.LIZIZ) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        child.d = context;
        if (c20559515Qg2 != null) {
            c15rp = c20559515Qg2.LJ;
        } else {
            c15rp = null;
        }
        child.e = c15rp;
        BaseCommentLogic baseCommentLogic2 = child.a;
        if ((baseCommentLogic2 instanceof BaseCommentLogic) && (baseCommentLogic = baseCommentLogic2) != null) {
            baseCommentLogic.LIZJ = c20559515Qg2;
            if (c20559515Qg2 != null) {
                c15rp2 = c20559515Qg2.LJ;
            }
            baseCommentLogic.LIZLLL = c15rp2;
        }
        if ((child instanceof C15QR) && (c20559515Qg = this.g) != null && (commentApiCenter = c20559515Qg.LIZ) != null && !commentApiCenter.LIZ().contains(child)) {
            commentApiCenter.LIZ().add(child);
        }
        BaseCommentUI<?, ?> baseCommentUI = this.f;
        if (baseCommentUI != null && (lifecycleBW = baseCommentUI.bW()) != null) {
            lifecycleBW.addObserver(child);
        }
    }

    public final boolean LJIIIZ(BaseCommentUI<?, ?> child) {
        Intrinsics.checkNotNullParameter(child, "child");
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(LJIIJJI());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canChildBeAttached, this.key: ");
        sb.append(LJIIJJI());
        sb.append(", child: ");
        sb.append(child.LJIIJJI());
        sb.append('}');
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (((Map) this.h.getValue()).containsKey(child.LJIIJJI())) {
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag(LJIIJJI());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canChildBeAttached, has attached, child.key: ");
            sb2.append(child.LJIIJJI());
            eCLoggerTag2.i(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }
}

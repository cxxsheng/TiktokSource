package com.ss.android.ugc.aweme.recuser.decoupling;

import X.C104Q;
import X.C1212670hYM;
import X.C192315105m;
import X.C19334710dq;
import X.C19334810dr;
import X.InterfaceC19329010cv;
import X.InterfaceC19334910ds;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.recuser.decoupling.RecUserBizFoldModeModule;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class RecUserBizFoldModeModule<T> extends AbsRecUserBizModule<T> {
    public final InterfaceC19334910ds<T> LJI;
    public boolean LJII;
    public final Lazy LJIIIIZZ;
    public final C19334710dq LJIIIZ;

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule
    public final C104Q LJIILJJIL() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule, X.C0FFS
    public final boolean LJII() {
        return LJIIL().g;
    }

    @Override // X.C0FFS
    public final void LIZLLL() {
        C192315105m.LIZJ("stashRecUserList fold");
        if (this.LIZLLL) {
            LJIIIIZZ();
            this.LJII = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public final BizAdapterFoldModeWrapper<T> LJIIL() {
        return (BizAdapterFoldModeWrapper) this.LJIIIIZZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule
    public final boolean LJIIJ() {
        if (super.LJIIJ() && !LJIIL().l) {
            return true;
        }
        return false;
    }

    @Override // X.C0FFS
    public final void LJIIJJI() {
        C192315105m.LIZJ("onBizLoadMoreDone");
        LJIIL().l = false;
        if (!this.LJII) {
            if (LJIIJ()) {
                LJIJ();
            }
        } else if (Intrinsics.areEqual(this.LIZJ, Boolean.TRUE)) {
            LJIJ();
        }
        this.LJII = false;
    }

    public final void LJIJJLI() {
        if (LJIIL().g) {
            LJIJI("click_close_rec_user");
        } else {
            if (!this.LIZLLL) {
                return;
            }
            LJIIIIZZ();
            if (AbsRecUserBizModule.LJIILL(this.LIZ)) {
                this.LIZ.LIZIZ(false);
            }
            this.LIZ.LIZLLL();
        }
    }

    public final void LJIL() {
        Boolean bool;
        LinearLayoutManager linearLayoutManager;
        boolean z;
        C19334810dr c19334810dr = this.LIZIZ;
        if (c19334810dr != null && (bool = this.LIZJ) != null) {
            boolean zBooleanValue = bool.booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n            tryHandleRefreshDone:\n                mRecUserIsNotEmpty = ");
            sb.append(this.LIZJ);
            sb.append("\n                mBizRefreshResp = ");
            sb.append(this.LIZIZ);
            sb.append("\n        ");
            C192315105m.LIZJ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
            if (c19334810dr.LIZ) {
                if (zBooleanValue) {
                    InterfaceC19329010cv interfaceC19329010cvLJIILIIL = LJIILIIL();
                    interfaceC19329010cvLJIILIIL.LJIIJ(true);
                    interfaceC19329010cvLJIILIIL.LJIILJJIL();
                    interfaceC19329010cvLJIILIIL.LJIIJ(false);
                }
                if (c19334810dr.LIZ()) {
                    if (zBooleanValue) {
                        if (LJIIL().j >= 0 && !LJIIL().k && (c19334810dr.LIZLLL > LJIIL().j || LJIIL().l)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LJIIL().g = z;
                        BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapperLJIIL = LJIIL();
                        if (Intrinsics.areEqual(bizAdapterFoldModeWrapperLJIIL.f11956m, Boolean.FALSE)) {
                            bizAdapterFoldModeWrapperLJIIL.n.onChanged();
                        }
                        this.LJI.LJFF();
                        if (LJIIL().g) {
                            LJIIIZ(true);
                        } else if (!LJIIL().l) {
                            LJIJ();
                        }
                    } else {
                        BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapperLJIIL2 = LJIIL();
                        if (Intrinsics.areEqual(bizAdapterFoldModeWrapperLJIIL2.f11956m, Boolean.FALSE)) {
                            bizAdapterFoldModeWrapperLJIIL2.n.onChanged();
                        }
                        this.LJI.LJFF();
                        LJIIIZ(false);
                    }
                } else if (!zBooleanValue) {
                    this.LJI.LIZIZ(false);
                } else {
                    this.LJI.LIZIZ(true);
                    LJIJ();
                }
                if (c19334810dr.LIZ() || zBooleanValue) {
                    RecyclerView recyclerViewLLLLLJIL = LJIIL().LLLLLJIL();
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerViewLLLLLJIL != null) {
                        layoutManager = recyclerViewLLLLLJIL.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(0, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            this.LJI.LJI();
        }
    }

    @Override // X.C0FFS
    public final void LIZJ(boolean z) {
        C192315105m.LIZJ("onBizRefreshStart");
        this.LIZIZ = null;
        this.LIZJ = null;
        BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapperLJIIL = LJIIL();
        bizAdapterFoldModeWrapperLJIIL.d = true;
        bizAdapterFoldModeWrapperLJIIL.f11956m = null;
        bizAdapterFoldModeWrapperLJIIL.j = UserPublishActiveness.INVALID_VALUE;
        LJIIL().l = true;
        this.LJII = false;
        if (!z) {
            LJIIIZ(false);
            BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapperLJIIL2 = LJIIL();
            bizAdapterFoldModeWrapperLJIIL2.g = false;
            bizAdapterFoldModeWrapperLJIIL2.h = null;
            LJIILIIL().reset();
        }
        AbsRecUserBizModule.LJIIZILJ(this, false, z, 1);
    }

    @Override // X.C0FFS
    public final void LJFF(C19334810dr resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.LIZIZ = resp;
        LJIIL().l = resp.LIZJ;
        LJIIL().j = Math.min(this.LJI.LJIIJ(), resp.LIZIZ);
        LJIL();
    }

    public final void LJIJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doExpand: way=");
        sb.append(str);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        LJIIIZ(false);
        BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapperLJIIL = LJIIL();
        List<T> list = bizAdapterFoldModeWrapperLJIIL.h;
        if (list == null) {
            C1212670hYM.LIZIZ("loadAllBizData: unFoldItems is null!");
        } else {
            bizAdapterFoldModeWrapperLJIIL.g = false;
            bizAdapterFoldModeWrapperLJIIL.h = null;
            bizAdapterFoldModeWrapperLJIIL.k = true;
            int size = list.size();
            bizAdapterFoldModeWrapperLJIIL.notifyItemRemoved(size);
            bizAdapterFoldModeWrapperLJIIL.c = size;
            bizAdapterFoldModeWrapperLJIIL.b.notifyItemRangeInserted(size, bizAdapterFoldModeWrapperLJIIL.b.getItemCount() - size);
            RecyclerView recyclerViewLLLLLJIL = bizAdapterFoldModeWrapperLJIIL.LLLLLJIL();
            if (recyclerViewLLLLLJIL != null) {
                recyclerViewLLLLLJIL.scrollToPosition(size);
            }
        }
        if (!LJIIL().l && !Intrinsics.areEqual(str, "click_close_rec_user")) {
            LJIJ();
        }
        this.LJI.LJIIJJI(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.10dq] */
    public RecUserBizFoldModeModule(Context context, InterfaceC19334910ds<T> mBizHost) {
        super(context, mBizHost);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        this.LJI = mBizHost;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38((RecUserBizFoldModeModule) this, 688));
        this.LJIIIZ = new C104Q(this) { // from class: X.10dq
            public final /* synthetic */ RecUserBizFoldModeModule<T> LIZ;

            @Override // X.C104Q
            public final void LIZIZ() {
            }

            {
                this.LIZ = this;
            }

            @Override // X.C104Q
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                LIZJ(true);
            }

            @Override // X.C104Q
            public final void LIZJ(boolean z) {
                RecUserBizFoldModeModule<T> recUserBizFoldModeModule = this.LIZ;
                if (recUserBizFoldModeModule.LIZJ == null) {
                    recUserBizFoldModeModule.LIZJ = Boolean.valueOf(!z);
                    this.LIZ.LJIL();
                } else if (z) {
                    recUserBizFoldModeModule.LIZJ = Boolean.FALSE;
                    recUserBizFoldModeModule.LJIJJLI();
                } else {
                    recUserBizFoldModeModule.LIZJ = Boolean.TRUE;
                    recUserBizFoldModeModule.LJIILLIIL();
                }
            }
        };
    }
}

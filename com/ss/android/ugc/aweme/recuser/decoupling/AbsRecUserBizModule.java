package com.ss.android.ugc.aweme.recuser.decoupling;

import X.C0FFS;
import X.C0FFU;
import X.C104Q;
import X.C192315105m;
import X.C19334810dr;
import X.InterfaceC19329010cv;
import X.InterfaceC19334510do;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsRecUserBizModule<T> implements C0FFS {
    public final InterfaceC19334510do<T> LIZ;
    public C19334810dr LIZIZ;
    public Boolean LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.C0FFS
    public boolean LJII() {
        return false;
    }

    public abstract AbsBizAdapterWrapper<T> LJIIL();

    public abstract C104Q LJIILJJIL();

    @Override // X.C0FFS
    public final AbsBizAdapterWrapper LJ() {
        return LJIIL();
    }

    @Override // X.C0FFS
    public final boolean LIZ() {
        return !LJIILIIL().isDataEmpty();
    }

    @Override // X.C0FFS
    public final RecyclerView.Adapter<?> LIZIZ() {
        return LJIILIIL().adapter();
    }

    @Override // X.C0FFS
    public final C0FFU LJI() {
        return LJIILIIL().LJI();
    }

    public final void LJIIIIZZ() {
        LJIIIZ(false);
        LJIIL().LLLLL();
    }

    public final InterfaceC19329010cv LJIILIIL() {
        return (InterfaceC19329010cv) this.LJ.getValue();
    }

    public final void LJIJ() {
        LJIIL().LLLLLIL();
        LJIIIZ(true);
    }

    @Override // X.C0FFS
    public final ConcatAdapter adapter() {
        return (ConcatAdapter) this.LJFF.getValue();
    }

    public boolean LJIIJ() {
        if (!RelationService.INSTANCE.recUserService().LJIIJJI(this.LIZ.LJIILJJIL().LIZLLL.LJJ) || LJIILIIL().isDataEmpty()) {
            return false;
        }
        return true;
    }

    public final void LJIILLIIL() {
        if (!LJIIJ()) {
            return;
        }
        if (SettingsManager.getInstance().getBooleanValue("fix_rec_user_onRecUserNotEmpty", true)) {
            C19334810dr c19334810dr = this.LIZIZ;
            if (c19334810dr == null) {
                EnsureManager.ensureNotReachHere("bizRefreshResp is null!");
                return;
            }
            if (c19334810dr.LIZ) {
                if (LJIILL(this.LIZ)) {
                    this.LIZ.LIZIZ(true);
                }
                LJIJ();
                return;
            } else {
                if (!LJIILL(this.LIZ)) {
                    LJIJ();
                    return;
                }
                return;
            }
        }
        if (LJIILL(this.LIZ)) {
            this.LIZ.LIZIZ(true);
        }
        LJIJ();
    }

    public static boolean LJIILL(InterfaceC19334510do interfaceC19334510do) {
        Intrinsics.checkNotNullParameter(interfaceC19334510do, "<this>");
        List<T> listLIZJ = interfaceC19334510do.LIZJ();
        if (listLIZJ != null) {
            if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                return true;
            }
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (interfaceC19334510do.LJIIIIZZ(it.next())) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void LJIIIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrRemoveRecUserAdapter: bool=");
        sb.append(z);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        if (z) {
            ((ConcatAdapter) this.LJFF.getValue()).LLLLIL(LJIILIIL().adapter());
        } else {
            ((ConcatAdapter) this.LJFF.getValue()).LLLLLIL(LJIILIIL().adapter());
        }
        this.LIZLLL = z;
    }

    public AbsRecUserBizModule(Context context, InterfaceC19334510do<T> mBizHost) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        this.LIZ = mBizHost;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS563S0200000_38(context, (Context) this, 102));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 687));
    }

    public static void LJIIZILJ(AbsRecUserBizModule absRecUserBizModule, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        absRecUserBizModule.LJIILIIL().LJIIIIZZ(absRecUserBizModule.LJIILJJIL(), z, z2);
    }
}

package com.ss.android.ugc.aweme.comment.adapter;

import X.C082100Ci;
import X.C1053000dOp;
import Y.AConsumerS111S0100000_24;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* loaded from: classes18.dex */
public final class CommentPreBindWrapper {
    public final RecyclerView LIZ;
    public LinearLayoutManager LIZJ;
    public RecyclerView.RecycledViewPool LIZLLL;
    public RecyclerView.Recycler LJ;
    public List<? extends RecyclerView.ViewHolder> LJFF;
    public List<Integer> LJI;
    public Field LJII;
    public Field LJIIIIZZ;
    public Field LJIIIZ;
    public Disposable LJIIJ;
    public Observable<Long> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final Map<Integer, RecyclerView.ViewHolder> LIZIZ = new HashMap();
    public final int LJIILLIIL = 3;

    public final void LIZ() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        if (this.LJIILL) {
            return;
        }
        this.LJIILIIL = true;
        this.LJIILL = true;
        if (C082100Ci.LIZ == 1) {
            try {
                for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
                    ((Number) entry.getKey()).intValue();
                    RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) entry.getValue();
                    RecyclerView.RecycledViewPool recycledViewPool = this.LIZLLL;
                    if (recycledViewPool != null) {
                        recycledViewPool.putRecycledView(viewHolder);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.com293", "cle", "java/lang/Exception", ProfileManager.VERSION);
                if ((e instanceof ArrayIndexOutOfBoundsException) && (recyclerView = this.LIZ) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    layoutManager.setItemPrefetchEnabled(false);
                }
                Ensure.ensureNotReachHere(e, "commentPreBindExceptionClear");
                C1053000dOp.LJFF("PreBind#clear error: " + e);
            }
        }
        ((HashMap) this.LIZIZ).clear();
        this.LJIILL = false;
    }

    public final void LIZIZ() {
        Disposable disposableSubscribe;
        if (this.LJIIL || !this.LJIILIIL) {
            return;
        }
        Disposable disposable = this.LJIIJ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LJIIJJI == null) {
            this.LJIIJJI = Observable.timer(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
        }
        Observable<Long> observable = this.LJIIJJI;
        if (observable != null) {
            disposableSubscribe = observable.subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 139), 3));
        } else {
            disposableSubscribe = null;
        }
        this.LJIIJ = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0182 A[PHI: r2
      0x0182: PHI (r2v4 androidx.recyclerview.widget.RecyclerView$ViewHolder) = 
      (r2v3 androidx.recyclerview.widget.RecyclerView$ViewHolder)
      (r2v5 androidx.recyclerview.widget.RecyclerView$ViewHolder)
     binds: [B:90:0x0169, B:81:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper.LIZJ():void");
    }

    public CommentPreBindWrapper(RecyclerView recyclerView) {
        this.LIZ = recyclerView;
    }
}

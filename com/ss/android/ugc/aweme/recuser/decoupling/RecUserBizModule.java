package com.ss.android.ugc.aweme.recuser.decoupling;

import X.C104L;
import X.C104Q;
import X.C192315105m;
import X.C19334310dm;
import X.C19334810dr;
import X.InterfaceC19334510do;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule;
import com.ss.android.ugc.aweme.recuser.decoupling.RecUserBizModule;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserBizModule<T> extends AbsRecUserBizModule<T> {
    public final InterfaceC19334510do<T> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final C104L LJIIIZ;
    public final Lazy LJIIJ;
    public final C19334310dm LJIIJJI;

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule
    public final C104Q LJIILJJIL() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule
    public final AbsBizAdapterWrapper LJIIL() {
        return (AbsBizAdapterWrapper) this.LJIIJ.getValue();
    }

    @Override // X.C0FFS
    public final void LIZLLL() {
        C192315105m.LIZJ("stashRecUserList");
        this.LJIIIZ.LIZIZ("stashRecUserList");
        if (this.LIZLLL) {
            LJIIIIZZ();
            this.LJII = true;
        }
    }

    @Override // X.C0FFS
    public final void LJIIJJI() {
        C192315105m.LIZJ("onBizLoadMoreDone");
        this.LJIIIZ.LIZIZ("onBizLoadMoreDone");
        this.LJIIIIZZ = true;
        if (!this.LJII) {
            LJIJ();
            AbsRecUserBizModule.LJIIZILJ(this, this.LJI.LIZ(), false, 2);
        } else {
            if (LJIILIIL().isDataEmpty()) {
                return;
            }
            LJIJ();
        }
    }

    @Override // X.C0FFS
    public final void LIZJ(boolean z) {
        C192315105m.LIZJ("onBizRefreshStart");
        this.LJIIIZ.LIZIZ("onBizRefreshStart");
        this.LIZIZ = null;
        this.LIZJ = null;
        ((AbsBizAdapterWrapper) this.LJIIJ.getValue()).d = true;
        LJIIIZ(false);
        LJIILIIL().reset();
        this.LJII = false;
        this.LJIIIIZZ = false;
    }

    @Override // X.C0FFS
    public final void LJFF(C19334810dr resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBizRefreshDone: resp=");
        sb.append(resp);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        C104L c104l = this.LJIIIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onBizRefreshDone: resp=");
        sb2.append(resp);
        c104l.LIZIZ(StringBuilderCache.release(sb2));
        this.LIZIZ = resp;
        if (!resp.LIZ) {
            this.LJI.LJI();
            this.LJIIIZ.LIZIZ("mBizHost.onBizError()");
        } else if (resp.LIZ()) {
            this.LJIIIZ.LIZIZ("mBizHost.onBizSuccess()");
            this.LJI.LJFF();
        } else {
            AbsRecUserBizModule.LJIIZILJ(this, false, false, 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.10dm] */
    public RecUserBizModule(Context context, InterfaceC19334510do<T> mBizHost) {
        super(context, mBizHost);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        this.LJI = mBizHost;
        this.LJIIIZ = new C104L(mBizHost.LJIILJJIL());
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38((RecUserBizModule) this, 689));
        this.LJIIJJI = new C104Q(this) { // from class: X.10dm
            public final /* synthetic */ RecUserBizModule<T> LIZ;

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
                AbsRecUserBizModule absRecUserBizModule = this.LIZ;
                if (absRecUserBizModule.LIZJ == null) {
                    absRecUserBizModule.LIZJ = Boolean.valueOf(!z);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRecUserRefreshDone: bizRefreshResp=");
                    sb.append(this.LIZ.LIZIZ);
                    sb.append(", recUserIsNotEmpty=");
                    sb.append(this.LIZ.LIZJ);
                    C192315105m.LIZJ(StringBuilderCache.release(sb));
                    C104L c104l = this.LIZ.LJIIIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onRecUserRefreshDone: bizRefreshResp=");
                    sb2.append(this.LIZ.LIZIZ);
                    sb2.append(", recUserIsNotEmpty=");
                    sb2.append(this.LIZ.LIZJ);
                    c104l.LIZIZ(StringBuilderCache.release(sb2));
                    RecUserBizModule<T> recUserBizModule = this.LIZ;
                    C19334810dr c19334810dr = recUserBizModule.LIZIZ;
                    Boolean bool = recUserBizModule.LIZJ;
                    if (c19334810dr != null && bool != null) {
                        if (!c19334810dr.LIZ) {
                            recUserBizModule.LJI.LJI();
                            this.LIZ.LJIIIZ.LIZIZ("mBizHost.onBizError()");
                            return;
                        }
                        if (bool.booleanValue()) {
                            this.LIZ.LJIILIIL().LJIILJJIL();
                        }
                        if (c19334810dr.LIZ()) {
                            RecUserBizModule<T> recUserBizModule2 = this.LIZ;
                            if (!recUserBizModule2.LJIIIIZZ || !AbsRecUserBizModule.LJIILL(recUserBizModule2.LJI)) {
                                if (this.LIZ.LJIILIIL().isDataEmpty()) {
                                    this.LIZ.LJIIIIZZ();
                                }
                                C104L c104l2 = this.LIZ.LJIIIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("mBizHost.onRecUserDone(");
                                sb3.append(!this.LIZ.LJIILIIL().isDataEmpty());
                                sb3.append(')');
                                c104l2.LIZIZ(StringBuilderCache.release(sb3));
                                this.LIZ.LJI.LJII(!r0.LJIILIIL().isDataEmpty());
                                return;
                            }
                        }
                        this.LIZ.LJIIIIZZ();
                        this.LIZ.LJI.LIZIZ(!r0.LJIILIIL().isDataEmpty());
                        C104L c104l3 = this.LIZ.LJIIIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("mBizHost.onBizEmpty(");
                        sb4.append(!this.LIZ.LJIILIIL().isDataEmpty());
                        sb4.append(')');
                        c104l3.LIZIZ(StringBuilderCache.release(sb4));
                        if (this.LIZ.LJIILIIL().isDataEmpty()) {
                            return;
                        }
                        this.LIZ.LJIJ();
                        return;
                    }
                    return;
                }
                if (z) {
                    if (!absRecUserBizModule.LIZLLL) {
                        return;
                    }
                    absRecUserBizModule.LJIIIIZZ();
                    if (AbsRecUserBizModule.LJIILL(absRecUserBizModule.LIZ)) {
                        absRecUserBizModule.LIZ.LIZIZ(false);
                    }
                    absRecUserBizModule.LIZ.LIZLLL();
                    return;
                }
                absRecUserBizModule.LJIILLIIL();
            }
        };
    }
}

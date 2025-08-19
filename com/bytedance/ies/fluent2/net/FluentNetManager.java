package com.bytedance.ies.fluent2.net;

import X.C1ADO;
import X.C1ADX;
import X.C1AE2;
import X.C1AF4;
import X.C1AFH;
import X.C1AFJ;
import X.C2180021ADl;
import X.C2180031ADm;
import X.C2180051ADo;
import X.C2180061ADp;
import X.InterfaceC2179991ADi;
import X.InterfaceC2180401AEx;
import Y.ARunnableS95S0300000_46;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentNetManager<Item, Response, RequestParam> implements InterfaceC2180401AEx<Item, Response, RequestParam> {
    public final C2180061ADp<Item, Response, RequestParam> LIZ;
    public final LogConfig<Item> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LIZJ() {
        return (C1AFJ) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LJI() {
        return (C1AFJ) this.LJFF.getValue();
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LJIIIIZZ() {
        return (C1AFJ) this.LJ.getValue();
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADO<RequestParam>> getStatus() {
        return (C1AFJ) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC2180401AEx
    public final Response LJIILJJIL() {
        C2180061ADp<Item, Response, RequestParam> c2180061ADp = this.LIZ;
        RequestType type = RequestType.REFRESH;
        c2180061ADp.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C2180021ADl<Item, Response, RequestParam> c2180021ADl = c2180061ADp.LIZ;
        c2180021ADl.getClass();
        C2180031ADm<Item, Response, RequestParam> c2180031ADm = c2180021ADl.LJFF;
        c2180031ADm.getClass();
        C1AFJ<Response> c1afj = c2180031ADm.LJ.get(type);
        Intrinsics.checkNotNull(c1afj);
        return c1afj.LIZ();
    }

    @Override // X.InterfaceC2180401AEx
    public final Response LJIILL() {
        C2180061ADp<Item, Response, RequestParam> c2180061ADp = this.LIZ;
        RequestType type = RequestType.APPEND;
        c2180061ADp.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C2180021ADl<Item, Response, RequestParam> c2180021ADl = c2180061ADp.LIZ;
        c2180021ADl.getClass();
        C2180031ADm<Item, Response, RequestParam> c2180031ADm = c2180021ADl.LJFF;
        c2180031ADm.getClass();
        C1AFJ<Response> c1afj = c2180031ADm.LJ.get(type);
        Intrinsics.checkNotNull(c1afj);
        return c1afj.LIZ();
    }

    @Override // X.InterfaceC2180401AEx
    public final void retry() {
        InterfaceC2179991ADi interfaceC2179991ADi;
        LogConfig<Item> logConfig = this.LIZIZ;
        if (logConfig != null) {
            logConfig.LIZ("FluentManager", "触发失败重试");
        }
        C2180021ADl<Item, Response, RequestParam> c2180021ADl = this.LIZ.LIZ;
        c2180021ADl.LJIILJJIL = false;
        if (c2180021ADl.LIZIZ.size() == 0) {
            FluentRepository<Item, Response, RequestParam> fluentRepository = c2180021ADl.LIZ;
            if ((fluentRepository instanceof InterfaceC2179991ADi) && (interfaceC2179991ADi = (InterfaceC2179991ADi) fluentRepository) != null) {
                RequestType requestType = RequestType.REFRESH;
                if (interfaceC2179991ADi.LIZ()) {
                    C1AE2.LIZJ.execute(new ARunnableS95S0300000_46(requestType, c2180021ADl, interfaceC2179991ADi, 1));
                    return;
                }
            }
            c2180021ADl.LIZLLL(RequestType.REFRESH).LIZLLL(null, "retry", false);
            return;
        }
        c2180021ADl.LIZLLL(RequestType.APPEND).LIZLLL(null, "retry", false);
        c2180021ADl.LIZLLL(RequestType.PREPEND).LIZLLL(null, "retry", false);
    }

    @Override // X.InterfaceC2180401AEx
    public final void LJ(int i) {
        LogConfig<Item> logConfig = this.LIZIZ;
        if (logConfig != null) {
            logConfig.LIZ("FluentManager", Intrinsics.stringPlus("触发数据预取，预取位置(position): ", Integer.valueOf(i)));
        }
        C2180061ADp<Item, Response, RequestParam> c2180061ADp = this.LIZ;
        if (!c2180061ADp.LIZ.LJIILJJIL) {
            c2180061ADp.LIZIZ.LIZ(i, true);
        }
    }

    public FluentNetManager(C2180061ADp<Item, Response, RequestParam> eventDispatcher, LogConfig<Item> logConfig) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.LIZ = eventDispatcher;
        this.LIZIZ = logConfig;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 27));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 26));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 24));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 25));
    }

    @Override // X.InterfaceC2180401AEx
    public final void LIZ(boolean z, boolean z2) {
        InterfaceC2179991ADi interfaceC2179991ADi;
        LogConfig<Item> logConfig = this.LIZIZ;
        if (logConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("触发刷新，是否保留当前数据(stayCache): ");
            sb.append(z);
            sb.append("，是否强制刷新(force): ");
            sb.append(z2);
            sb.append(", param: null");
            logConfig.LIZ("FluentManager", StringBuilderCache.release(sb));
        }
        C2180061ADp<Item, Response, RequestParam> c2180061ADp = this.LIZ;
        c2180061ADp.LIZ.LJIILJJIL = false;
        C2180051ADo<Item, Response, RequestParam> c2180051ADo = c2180061ADp.LIZIZ;
        c2180051ADo.LIZLLL = 0;
        C2180021ADl<Item, Response, RequestParam> c2180021ADl = c2180051ADo.LIZ;
        c2180021ADl.getClass();
        RequestType requestType = RequestType.REFRESH;
        if (c2180021ADl.LIZLLL(requestType).LJII && !z2) {
            LogConfig<Item> logConfig2 = c2180021ADl.LIZJ;
            if (logConfig2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("触发刷新，stayCache: ");
                sb2.append(z);
                sb2.append("，force: false —— 正在刷新中，丢弃冗余刷新请求");
                logConfig2.LIZ("FluentDataSource", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        C2180021ADl<Item, Response, RequestParam>.c cVar = c2180021ADl.LJIIJ;
        if (cVar != null && !cVar.LIZLLL && c2180021ADl.LIZIZ() && !z2) {
            if (cVar instanceof C2180021ADl.e) {
                LogConfig<Item> logConfig3 = c2180021ADl.LIZJ;
                if (logConfig3 == null) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("触发刷新，stayCache: ");
                sb3.append(z);
                sb3.append("，force: false —— 正在预加载中，丢弃冗余刷新请求");
                logConfig3.LIZ("FluentDataSource", StringBuilderCache.release(sb3));
                return;
            }
            LogConfig<Item> logConfig4 = c2180021ADl.LIZJ;
            if (logConfig4 == null) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("触发刷新，stayCache: ");
            sb4.append(z);
            sb4.append("，force: false —— 正在分段刷新中，丢弃冗余刷新请求");
            logConfig4.LIZ("FluentDataSource", StringBuilderCache.release(sb4));
            return;
        }
        if (!z) {
            C1AF4<Item> c1af4LJFF = c2180021ADl.LIZIZ.LJFF(new C1AFH(c2180021ADl, null, null));
            c1af4LJFF.clear();
            c1af4LJFF.LIZJ(null);
        }
        c2180021ADl.LIZLLL(requestType).LIZJ();
        FluentRepository<Item, Response, RequestParam> fluentRepository = c2180021ADl.LIZ;
        if (fluentRepository instanceof InterfaceC2179991ADi) {
            interfaceC2179991ADi = (InterfaceC2179991ADi) fluentRepository;
        } else {
            interfaceC2179991ADi = null;
        }
        if (interfaceC2179991ADi != null && interfaceC2179991ADi.LIZ()) {
            LogConfig<Item> logConfig5 = c2180021ADl.LIZJ;
            if (logConfig5 != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("触发刷新，stayCache: ");
                sb5.append(z);
                sb5.append("，force: ");
                sb5.append(z2);
                sb5.append(" —— 触发分段刷新");
                logConfig5.LIZ("FluentDataSource", StringBuilderCache.release(sb5));
            }
            C1AE2.LIZJ.execute(new ARunnableS95S0300000_46(requestType, c2180021ADl, interfaceC2179991ADi, 1));
            return;
        }
        LogConfig<Item> logConfig6 = c2180021ADl.LIZJ;
        if (logConfig6 != null) {
            logConfig6.LIZ("FluentDataSource", "触发刷新，stayCache: " + z + "，force: " + z2 + " —— 触发正常刷新");
        }
        c2180021ADl.LIZLLL(requestType).LIZLLL(null, "refresh", z2);
    }
}

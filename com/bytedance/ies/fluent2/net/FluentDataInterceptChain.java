package com.bytedance.ies.fluent2.net;

import X.C2180141ADx;
import X.C2180391AEw;
import X.InterfaceC2180411AEy;
import X.InterfaceC431310Gow;
import X.InterfaceC431320Gox;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.net.FluentDataInterceptChain;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentDataInterceptChain<Item, Response, ReqParam> implements InterfaceC431310Gow<Item, Response, ReqParam> {
    public final int LIZ;
    public final List<Item> LIZIZ;
    public final RequestType LIZJ;
    public final Response LIZLLL;
    public final ReqParam LJ;
    public final List<InterfaceC431320Gox<Item, Response, ReqParam>> LJFF;
    public final InterfaceC2180411AEy<Item> LJI;
    public final C2180391AEw<Item, Response, ?> LJII;
    public final LogConfig<Item> LJIIIIZZ;
    public C2180141ADx LJIIIZ;

    @Override // X.InterfaceC431310Gow
    public final RequestType LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC431310Gow
    public final List<Item> LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC431310Gow
    public final Response response() {
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1ADx] */
    @Override // X.InterfaceC431310Gow
    public final List<Item> LIZ(List<? extends Item> list) {
        List listLIZ = list;
        C2180141ADx c2180141ADx = this.LJIIIZ;
        if (c2180141ADx != null) {
            c2180141ADx.LIZ(listLIZ);
        }
        this.LJIIIZ = null;
        List<InterfaceC431320Gox<Item, Response, ReqParam>> list2 = this.LJFF;
        if (list2 != null && this.LIZ < list2.size()) {
            FluentDataInterceptChain fluentDataInterceptChain = new FluentDataInterceptChain(this.LIZ + 1, listLIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
            fluentDataInterceptChain.LJIIIZ = new Object() { // from class: X.1ADx
                public final void LIZ(List list3) {
                    String strJoinToString$default;
                    FluentDataInterceptChain this$0 = this.LIZ;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    LogConfig<Item> logConfig = this$0.LJIIIIZZ;
                    if (logConfig != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("type: ");
                        sb.append(this$0.LIZJ);
                        sb.append("，数据处理，经拦截器(");
                        sb.append(this$0.LJFF.get(this$0.LIZ));
                        sb.append(")，处理后数据: [");
                        if (list3 == null) {
                            strJoinToString$default = null;
                        } else {
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list3, null, null, null, 0, null, new ALambdaS930S0100000_46(this$0, 6), 31, null);
                        }
                        sb.append((Object) strJoinToString$default);
                        sb.append(']');
                        logConfig.LIZ("FluentDataInterceptChain", StringBuilderCache.release(sb));
                    }
                }
            };
            listLIZ = this.LJFF.get(this.LIZ).LIZ(fluentDataInterceptChain);
            C2180141ADx c2180141ADx2 = fluentDataInterceptChain.LJIIIZ;
            if (c2180141ADx2 != null) {
                c2180141ADx2.LIZ(listLIZ);
            }
        }
        return listLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FluentDataInterceptChain(int i, List<? extends Item> list, RequestType rawRequestType, Response response, ReqParam reqparam, List<? extends InterfaceC431320Gox<Item, Response, ReqParam>> list2, InterfaceC2180411AEy<Item> listCache, C2180391AEw<Item, Response, ?> manager, LogConfig<Item> logConfig) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(rawRequestType, "rawRequestType");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = rawRequestType;
        this.LIZLLL = response;
        this.LJ = reqparam;
        this.LJFF = list2;
        this.LJI = listCache;
        this.LJII = manager;
        this.LJIIIIZZ = logConfig;
        if (i == 0 && logConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type: ");
            sb.append(rawRequestType);
            sb.append("，开始处理数据，处理前数据: [");
            if (list == 0) {
                strJoinToString$default = null;
            } else {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, new ALambdaS930S0100000_46(this, 5), 31, null);
            }
            sb.append((Object) strJoinToString$default);
            sb.append(']');
            logConfig.LIZ("FluentDataInterceptChain", StringBuilderCache.release(sb));
        }
    }
}

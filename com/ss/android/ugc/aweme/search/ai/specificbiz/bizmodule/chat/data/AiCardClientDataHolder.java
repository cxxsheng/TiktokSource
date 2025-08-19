package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import X.C1189270gwc;
import X.C1197360h9f;
import X.C1205590hMw;
import X.C1207320hPj;
import X.C1207510hQ2;
import X.C1207610hQC;
import X.C898510Z6o;
import X.InterfaceC1204910hLq;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold.FoldStatus;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiCardClientDataHolder extends C1207320hPj {
    public static final /* synthetic */ int N = 0;
    public final Lazy A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12004J;
    public Boolean K;
    public final Lazy L;
    public C1207610hQC M;
    public final int a;
    public final C1197360h9f b;
    public String c;
    public String d;
    public C898510Z6o e;
    public FeedStructModel f;
    public C1207510hQ2 g;
    public FeedStructModel h;
    public FeedStructModel i;
    public C898510Z6o j;
    public FeedStructModel k;
    public FoldStatus l;

    /* renamed from: m, reason: collision with root package name */
    public long f12005m;
    public QueryState n;
    public String o;
    public String p;
    public AiConversationInfo q;
    public boolean r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f12006t;
    public boolean u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final AiStatusRecordInfo LJII() {
        return LIZIZ().LIZ;
    }

    public final C1205590hMw LIZIZ() {
        return (C1205590hMw) this.L.getValue();
    }

    public final List<InterfaceC1204910hLq> LIZJ() {
        return (List) this.f12004J.getValue();
    }

    public final Map<String, Boolean> LIZLLL() {
        return (Map) this.x.getValue();
    }

    public final List<AiStreamCommand> LJI() {
        return (List) this.v.getValue();
    }

    public final Map<String, List<String>> LJIIIIZZ() {
        return (Map) this.w.getValue();
    }

    public final Boolean LJ() {
        Boolean bool = this.K;
        if (bool != null) {
            return bool;
        }
        FeedStructModel feedStructModel = this.h;
        if (feedStructModel != null) {
            feedStructModel.traverseLeafNode(new ALambdaS910S0100000_26(this, 266));
        }
        return this.K;
    }

    public final C1207610hQC LJFF() {
        C1207610hQC c1207610hQC = this.M;
        if (c1207610hQC != null) {
            return c1207610hQC;
        }
        FeedStructModel feedStructModel = this.h;
        if (feedStructModel != null) {
            feedStructModel.traverseLeafNode(new ALambdaS910S0100000_26(this, 267));
        }
        return this.M;
    }

    public final void LJIIL(QueryState queryState) {
        Intrinsics.checkNotNullParameter(queryState, "<set-?>");
        this.n = queryState;
    }

    public final void LJIIJ(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        LJIIIIZZ().remove(cardId);
        LIZLLL().remove(cardId);
        ((Map) this.y.getValue()).remove(cardId);
        ((Map) this.G.getValue()).remove(cardId);
        ((Map) this.I.getValue()).remove(cardId);
        ((Map) this.z.getValue()).remove(cardId);
    }

    public final void LJIIJJI(String cardId, String content) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(content, "content");
        ((Map) this.I.getValue()).put(cardId, content);
    }

    public AiCardClientDataHolder(int i, C1197360h9f queryConfig, boolean z, int i2) {
        FoldStatus foldStatus;
        long jCurrentTimeMillis;
        QueryState querySendStatus;
        i = (i2 & 1) != 0 ? C1189270gwc.LIZ.getAndIncrement() : i;
        if ((i2 & 16384) != 0) {
            foldStatus = FoldStatus.UNFOLD;
        } else {
            foldStatus = null;
        }
        if ((32768 & i2) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((65536 & i2) != 0) {
            querySendStatus = QueryState.LOADING;
        } else {
            querySendStatus = null;
        }
        z = (i2 & 1048576) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(queryConfig, "queryConfig");
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        Intrinsics.checkNotNullParameter(querySendStatus, "querySendStatus");
        this.a = i;
        this.b = queryConfig;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = foldStatus;
        this.f12005m = jCurrentTimeMillis;
        this.n = querySendStatus;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = z;
        this.s = null;
        this.f12006t = null;
        this.u = false;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(619));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(818));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(816));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(814));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(817));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(866));
        this.F = -1;
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(815));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(813));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(865));
        this.f12004J = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(618));
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(617));
    }
}

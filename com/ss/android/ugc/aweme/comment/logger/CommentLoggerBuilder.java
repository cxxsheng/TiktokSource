package com.ss.android.ugc.aweme.comment.logger;

import X.C1046230dDu;
import X.C1053010dOq;
import X.InterfaceC1053030dOs;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLoggerBuilder {
    public final String LIZ;
    public final LoggerLevel LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public String LJ;
    public final HashMap<String, String> LJFF;
    public Throwable LJI;

    public final void LIZLLL() {
        ((InterfaceC1053030dOs) this.LIZJ.getValue()).LIZ(this.LIZIZ, this.LIZLLL, this.LIZ, this.LJ, this.LJFF, this.LJI);
    }

    public final CommentLoggerBuilder LIZIZ(C1046230dDu param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJFF.putAll(param.LIZ());
        return this;
    }

    public final CommentLoggerBuilder LIZJ(C1053010dOq idCreator) {
        Intrinsics.checkNotNullParameter(idCreator, "idCreator");
        this.LJ = idCreator.LIZ();
        return this;
    }

    public final CommentLoggerBuilder LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            return this;
        }
        this.LJFF.put(key, str);
        return this;
    }

    public final CommentLoggerBuilder LJ(String clzName, String funcName) {
        Intrinsics.checkNotNullParameter(clzName, "clzName");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(clzName);
        sb.append('-');
        sb.append(funcName);
        this.LIZLLL = StringBuilderCache.release(sb);
        return this;
    }

    public CommentLoggerBuilder(String msg, LoggerLevel level) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(level, "level");
        this.LIZ = msg;
        this.LIZIZ = level;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(185));
        this.LJFF = new HashMap<>();
    }
}

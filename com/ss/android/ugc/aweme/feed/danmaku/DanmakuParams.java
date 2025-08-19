package com.ss.android.ugc.aweme.feed.danmaku;

import X.InterfaceC848430X9y;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuParams {
    public static final /* synthetic */ int LJI = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final InterfaceC848430X9y LIZJ;
    public final Function1<Aweme, Boolean> LIZLLL;
    public final int LJ;
    public final int LJFF;

    /* loaded from: classes28.dex */
    public static final class Builder {
        public final int LIZ;
        public final String LIZIZ;
        public InterfaceC848430X9y LIZJ;
        public Function1<? super Aweme, Boolean> LIZLLL;
        public int LJ;
        public int LJFF;

        public final DanmakuParams LIZ() {
            return new DanmakuParams(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
        }

        public Builder(int i, String eventType, String configKey) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(configKey, "configKey");
            this.LIZ = i;
            this.LIZIZ = configKey;
            DanmakuStyle danmakuStyle = DanmakuStyle.BG;
            this.LIZLLL = AFLambdaS356S0000000_4.get$arr$(287);
        }
    }

    public DanmakuParams(int i, String str, InterfaceC848430X9y interfaceC848430X9y, Function1 function1, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = interfaceC848430X9y;
        this.LIZLLL = function1;
        this.LJ = i2;
        this.LJFF = i3;
    }
}

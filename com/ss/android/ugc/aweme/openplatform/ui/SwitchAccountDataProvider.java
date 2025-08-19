package com.ss.android.ugc.aweme.openplatform.ui;

import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SwitchAccountDataProvider {
    public static final /* synthetic */ int LJ = 0;
    public final Function1<List<SwitchUserInfo>, Unit> LIZ;
    public final List<SwitchUserInfo> LIZIZ;
    public final AtomicBoolean LIZJ;
    public List<String> LIZLLL;

    public static final class Cache {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(784));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchAccountDataProvider(Function1<? super List<SwitchUserInfo>, Unit> onDataUpdate) {
        Intrinsics.checkNotNullParameter(onDataUpdate, "onDataUpdate");
        this.LIZ = onDataUpdate;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(List<SwitchUserInfo> list) {
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(list);
        if (!this.LIZJ.get()) {
            this.LIZ.invoke(this.LIZIZ);
        }
    }
}

package com.ss.android.ugc.aweme.memories.component.bottom;

import X.InterfaceC1374940lm5;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesBottomUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<InterfaceC741680SwN, Aweme> {
    public MemoriesBottomUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InterfaceC1374940lm5.class, "getAwemeByPack", "getAwemeByPack(Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)Lcom/ss/android/ugc/aweme/feed/model/Aweme;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Aweme invoke(InterfaceC741680SwN p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((InterfaceC1374940lm5) this.receiver).mY(p0);
    }
}

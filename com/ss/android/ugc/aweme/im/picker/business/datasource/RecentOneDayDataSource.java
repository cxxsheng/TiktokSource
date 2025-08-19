package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1841970xvM;
import com.bytedance.im.core.model.Conversation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* loaded from: classes31.dex */
public final class RecentOneDayDataSource extends C1841970xvM {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 398));

    @Override // X.C1841970xvM, com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends Conversation>> continuation) {
        return this.LJFF.getValue();
    }
}

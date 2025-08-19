package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.AbstractC19254210Ef;
import X.InterfaceC19255510Es;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public class LearningBookDetailBasePresenter extends AbstractC19254210Ef implements CoroutineScope {
    public InterfaceC19255510Es c;
    public final /* synthetic */ CoroutineScope b = CoroutineScopeKt.MainScope();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 23));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    public final LearningBookDetailViewModel a0() {
        return (LearningBookDetailViewModel) this.d.getValue();
    }

    public LearningBookDetailBasePresenter() {
        TiktokSkinHelper.isNightMode();
    }
}

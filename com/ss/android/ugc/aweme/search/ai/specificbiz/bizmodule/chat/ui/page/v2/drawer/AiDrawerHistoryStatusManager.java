package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer;

import X.C1203740hJx;
import Y.AObserverS251S0100000_21;
import androidx.core.app.ComponentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiDrawerHistoryStatusManager extends DocumentStatusManager {
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDrawerHistoryStatusManager(DynamicDocument document) {
        C1203740hJx c1203740hJx;
        NextLiveData<Boolean> nextLiveData;
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(document, 827));
        this.c = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 828));
        this.d = lazy2;
        AObserverS251S0100000_21 aObserverS251S0100000_21 = new AObserverS251S0100000_21(this, 14);
        ComponentActivity componentActivity = (ComponentActivity) lazy.getValue();
        if (componentActivity != null && (c1203740hJx = (C1203740hJx) lazy2.getValue()) != null && (nextLiveData = c1203740hJx.j) != null) {
            nextLiveData.observe(componentActivity, aObserverS251S0100000_21);
        }
    }
}

package com.ss.android.ugc.aweme.feed.tc21;

import X.C20124213ht;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes36.dex */
public final class Tc21VideoTimerUtils$renderFirstFrame$1 extends Lambda implements Function0<Unit> {
    public Tc21VideoTimerUtils$renderFirstFrame$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        String str = C20124213ht.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderFirstFrame, lastStartPlayTime is ");
        sb.append(C20124213ht.LIZJ);
        CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}

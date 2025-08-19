package com.ss.android.ugc.aweme.challenge.ui;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class ChallengeDetailFragment$performGotoRecord$result$4 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    public ChallengeDetailFragment$performGotoRecord$result$4(Object obj) {
        super(2, obj, ChallengeDetailFragment.class, "moniterCutsameException", "moniterCutsameException(ILjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg:");
        sb.append(p1);
        eventJsonBuilderNewBuilder.addValuePair("errorMsg", StringBuilderCache.release(sb));
        TerminalMonitor.monitorCommonLog("challenge_detail_nav_to_cutsame", eventJsonBuilderNewBuilder.build());
    }
}

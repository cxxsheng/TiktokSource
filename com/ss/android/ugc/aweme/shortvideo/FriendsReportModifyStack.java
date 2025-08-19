package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_create_report_modify_stack")
/* loaded from: classes11.dex */
public final class FriendsReportModifyStack {
    public static final FriendsReportModifyStack INSTANCE = new FriendsReportModifyStack();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(391));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}

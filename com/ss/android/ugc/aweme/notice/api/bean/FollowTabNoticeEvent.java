package com.ss.android.ugc.aweme.notice.api.bean;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes37.dex */
public final class FollowTabNoticeEvent {
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(758));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(774));
    public int LJ = -1;
    public String LJFF = "";

    public final List<NoticeCount> LIZ() {
        return (List) this.LIZ.getValue();
    }
}

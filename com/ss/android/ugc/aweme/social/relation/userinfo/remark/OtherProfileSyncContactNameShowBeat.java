package com.ss.android.ugc.aweme.social.relation.userinfo.remark;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

@BeatId("other_profile_sync_contact_names_show_beat")
/* loaded from: classes44.dex */
public final class OtherProfileSyncContactNameShowBeat extends AbsBeat {
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) this.LJI.getValue();
    }

    public OtherProfileSyncContactNameShowBeat(String str) {
        super(C1D6T.LIZ(true));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(695));
        this.LJ = lazy;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(694));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_count_and_exit_days_for_");
        sb.append(str);
        this.LJI = RuleFactoryKt.LIZ(this, StringBuilderCache.release(sb), new C1D5N(((Number) lazy.getValue()).intValue()), new ALambdaS932S0100000_48(this, 414));
    }
}

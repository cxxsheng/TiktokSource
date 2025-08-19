package com.ss.android.ugc.aweme.bigcard.scene;

import X.AbstractC19338410eR;
import X.C19337810eL;
import X.C19338010eN;
import X.InterfaceC19365210il;
import com.ss.android.ugc.aweme.bigcard.api.RecUserBigCardApiKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsRecUserBigCardScene implements InterfaceC19365210il {
    public int LIZ = -1;
    public Aweme LIZIZ;

    @Override // X.InterfaceC19365210il
    public final void LIZIZ() {
        int i = C19337810eL.LIZ;
        TimeUnit timeUnit = TimeUnit.DAYS;
        long seconds = timeUnit.toSeconds(1L);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long seconds2 = seconds + timeUnit2.toSeconds(System.currentTimeMillis());
        if (C19337810eL.LIZ().getLong("timestamp_of_next_insert", 0L) <= seconds2) {
            C19337810eL.LIZ().storeLong("timestamp_of_next_insert", seconds2);
        }
        C19338010eN c19338010eN = C19338010eN.LIZ;
        long seconds3 = timeUnit.toSeconds(1L) + timeUnit2.toSeconds(System.currentTimeMillis());
        if (C19338010eN.LIZ().getLong("timestamp_of_next_insert", 0L) <= seconds3) {
            C19338010eN.LIZ().storeLong("timestamp_of_next_insert", seconds3);
        }
        RecUserBigCardApiKt.LIZIZ(4);
    }

    @Override // X.InterfaceC19365210il
    public final RelationItemViewMobParams getMobParams() {
        String str;
        HashMap<String, String> mobParams;
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZIZ(((AbstractC19338410eR) this).LIZJ);
        builder.LJJ = 16;
        builder.LJIIJ = 13;
        builder.LJIILLIIL = 2;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null) {
            str = mobParams.get("rec_user_large_card_unique_key");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "push_people")) {
            builder.LJJIIJ = "push_people";
        }
        RelationItemViewMobParams relationItemViewMobParams = new RelationItemViewMobParams(builder);
        relationItemViewMobParams.LJJIJ = new ALambdaS869S0100000_38(this, 110);
        relationItemViewMobParams.LJJII = "big_card";
        return relationItemViewMobParams;
    }
}

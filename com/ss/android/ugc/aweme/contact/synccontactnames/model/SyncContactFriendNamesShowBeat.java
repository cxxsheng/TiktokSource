package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("sync_contact_friend_names_show_beat")
/* loaded from: classes44.dex */
public final class SyncContactFriendNamesShowBeat extends AbsBeat {
    public static final SyncContactFriendNamesShowBeat LJ;
    public static final int LJFF;
    public static final Lazy LJI;

    public SyncContactFriendNamesShowBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJI.getValue();
    }

    static {
        SyncContactFriendNamesShowBeat syncContactFriendNamesShowBeat = new SyncContactFriendNamesShowBeat();
        LJ = syncContactFriendNamesShowBeat;
        int iLJ = FansNoticeSyncContactNameConfigSetting.LIZ().LJ();
        LJFF = FansNoticeSyncContactNameConfigSetting.LIZ().LIZLLL();
        LJI = RuleFactoryKt.LIZ(syncContactFriendNamesShowBeat, "show_rule", new C1D5N(iLJ), AFLambdaS407S0000000_48.get$arr$(15));
    }
}

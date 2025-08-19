package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("sync_contact_friend_names_sync_beat")
/* loaded from: classes44.dex */
public final class SyncContactFriendNamesSyncBeat extends AbsBeat {
    public static final SyncContactFriendNamesSyncBeat LJ;
    public static final int LJFF;
    public static final Lazy LJI;

    public SyncContactFriendNamesSyncBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJI.getValue();
    }

    static {
        SyncContactFriendNamesSyncBeat syncContactFriendNamesSyncBeat = new SyncContactFriendNamesSyncBeat();
        LJ = syncContactFriendNamesSyncBeat;
        LJFF = FansNoticeSyncContactNameConfigSetting.LIZ().LJFF();
        LJI = RuleFactoryKt.LIZ(syncContactFriendNamesSyncBeat, "sync_rule", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(17));
    }
}

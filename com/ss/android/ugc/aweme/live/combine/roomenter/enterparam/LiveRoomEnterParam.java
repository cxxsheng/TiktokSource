package com.ss.android.ugc.aweme.live.combine.roomenter.enterparam;

import X.AbstractC922670a0c;
import X.C280530AsK;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public class LiveRoomEnterParam extends AbstractC922670a0c {
    public Room LJIJ;
    public final Lazy LJIJI;

    @Override // X.AbstractC922680a0d
    public String LIZIZ() {
        Room room = this.LJIJ;
        if (room != null) {
            if (C280530AsK.LIZIZ(room.getOwnerUserIdString())) {
                return room.getOwnerUserIdString();
            }
            User owner = room.getOwner();
            if (owner != null && C280530AsK.LIZIZ(owner.getIdString())) {
                return owner.getIdString();
            }
            return null;
        }
        return null;
    }

    public LiveRoomEnterParam(Room room) {
        long id;
        this.LJIJ = room;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        this.LIZ = id;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(908));
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d3 A[PHI: r0
      0x04d3: PHI (r0v38 X.0ZUV) = (r0v35 X.0ZUV), (r0v43 X.0ZUV) binds: [B:255:0x04d1, B:251:0x04bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04da  */
    @Override // X.AbstractC922670a0c, X.AbstractC922680a0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle LIZ(android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam.LIZ(android.os.Bundle):android.os.Bundle");
    }
}

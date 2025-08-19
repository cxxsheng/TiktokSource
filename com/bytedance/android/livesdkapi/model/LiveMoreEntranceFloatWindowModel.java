package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMoreEntranceFloatWindowModel {
    public final String LIZ;
    public final String LIZIZ;
    public final Room LIZJ;
    public final int LIZLLL;
    public long[] LJ;
    public boolean LJFF;

    public LiveMoreEntranceFloatWindowModel() {
        throw null;
    }

    public final Room getRoom() {
        return this.LIZJ;
    }

    public LiveMoreEntranceFloatWindowModel(String enterFromMerge, String enterMethod, Room room, int i) {
        new HashMap();
        FloatWindowBusinessLine businessLine = FloatWindowBusinessLine.MoreAnchor;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(businessLine, "businessLine");
        this.LIZ = enterFromMerge;
        this.LIZIZ = enterMethod;
        this.LIZJ = room;
        this.LIZLLL = i;
    }
}

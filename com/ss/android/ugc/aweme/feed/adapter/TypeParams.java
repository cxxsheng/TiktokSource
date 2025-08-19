package com.ss.android.ugc.aweme.feed.adapter;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TypeParams {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final List<Aweme> LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final int LJI;

    public final String getEventType() {
        return this.LIZLLL;
    }

    public TypeParams(Aweme aweme, int i, Context context, List items, String eventType, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = items;
        this.LIZLLL = eventType;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = i3;
    }
}

package com.ss.android.ugc.aweme.music.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailAwemeModel {
    public final String _trendsEventTrack;
    public final Aweme aweme;
    public final Lazy trendsEventTrack$delegate;

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final JSONObject LIZIZ() {
        return (JSONObject) this.trendsEventTrack$delegate.getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.aweme);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MusicDetailAwemeModel:%s", this.aweme);
    }

    public MusicDetailAwemeModel(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.aweme = aweme;
        this._trendsEventTrack = aweme.trendsEventTrack;
        this.trendsEventTrack$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 436));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicDetailAwemeModel)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((MusicDetailAwemeModel) obj).aweme}, new Object[]{this.aweme});
    }
}

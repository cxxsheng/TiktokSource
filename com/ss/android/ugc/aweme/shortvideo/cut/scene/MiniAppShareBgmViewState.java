package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.C0SA8;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MiniAppShareBgmViewState implements State {
    public static final C0SA8 Companion = new Object() { // from class: X.0SA8
    };
    public final Pair<AVMusic, String> shareBgm;
    public final int statusCode;

    public final MiniAppShareBgmViewState copy(Pair<? extends AVMusic, String> pair, int i) {
        return new MiniAppShareBgmViewState(pair, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppShareBgmViewState)) {
            return false;
        }
        MiniAppShareBgmViewState miniAppShareBgmViewState = (MiniAppShareBgmViewState) obj;
        return Intrinsics.areEqual(this.shareBgm, miniAppShareBgmViewState.shareBgm) && this.statusCode == miniAppShareBgmViewState.statusCode;
    }

    public int hashCode() {
        Pair<AVMusic, String> pair = this.shareBgm;
        return ((pair == null ? 0 : pair.hashCode()) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppShareBgmViewState(shareBgm=");
        sb.append(this.shareBgm);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<AVMusic, String> getShareBgm() {
        return this.shareBgm;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public MiniAppShareBgmViewState() {
        this(null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MiniAppShareBgmViewState(Pair<? extends AVMusic, String> pair, int i) {
        this.shareBgm = pair;
        this.statusCode = i;
    }
}

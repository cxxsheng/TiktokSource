package com.ss.android.ugc.aweme.shortvideo.edit;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiMusicUriFrameState implements State {
    public String uriFrame;

    public final AiMusicUriFrameState copy(String str) {
        return new AiMusicUriFrameState(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AiMusicUriFrameState) && Intrinsics.areEqual(this.uriFrame, ((AiMusicUriFrameState) obj).uriFrame);
    }

    public int hashCode() {
        String str = this.uriFrame;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiMusicUriFrameState(uriFrame=");
        sb.append(this.uriFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUriFrame() {
        return this.uriFrame;
    }

    public final void setUriFrame(String str) {
        this.uriFrame = str;
    }

    public AiMusicUriFrameState(String str) {
        this.uriFrame = str;
    }
}

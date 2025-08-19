package com.ss.android.ugc.gamora.editor.sticker.read;

import X.C693630R2o;
import X.C963890b56;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReadTextState implements State {
    public final C693630R2o<C963890b56> submitSpeaker;

    public final ReadTextState copy(C693630R2o<C963890b56> c693630R2o) {
        return new ReadTextState(c693630R2o);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReadTextState) && Intrinsics.areEqual(this.submitSpeaker, ((ReadTextState) obj).submitSpeaker);
    }

    public int hashCode() {
        C693630R2o<C963890b56> c693630R2o = this.submitSpeaker;
        if (c693630R2o == null) {
            return 0;
        }
        return c693630R2o.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadTextState(submitSpeaker=");
        sb.append(this.submitSpeaker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<C963890b56> getSubmitSpeaker() {
        return this.submitSpeaker;
    }

    public ReadTextState() {
        this(null);
    }

    public ReadTextState(C693630R2o<C963890b56> c693630R2o) {
        this.submitSpeaker = c693630R2o;
    }
}

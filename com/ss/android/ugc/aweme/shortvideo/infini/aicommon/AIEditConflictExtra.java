package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIEditConflictExtra implements Serializable {

    @CCG(draftName = "conflict_name", owner = "xiongcen")
    public String name;

    public final AIEditConflictExtra copy(String str) {
        return new AIEditConflictExtra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AIEditConflictExtra) && Intrinsics.areEqual(this.name, ((AIEditConflictExtra) obj).name);
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEditConflictExtra(name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public AIEditConflictExtra() {
        this(null);
    }

    public final void setName(String str) {
        this.name = str;
    }

    public AIEditConflictExtra(String str) {
        this.name = str;
    }
}

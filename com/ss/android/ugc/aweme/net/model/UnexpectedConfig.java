package com.ss.android.ugc.aweme.net.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes21.dex */
public final class UnexpectedConfig {
    public final String id;
    public final String pattern;
    public Regex regex;
    public final int scope;
    public List<String> targets;
    public final int type;

    public final UnexpectedConfig copy(String pattern, int i, int i2, String id, Regex regex, List<String> list) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(id, "id");
        return new UnexpectedConfig(pattern, i, i2, id, regex, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnexpectedConfig)) {
            return false;
        }
        UnexpectedConfig unexpectedConfig = (UnexpectedConfig) obj;
        return Intrinsics.areEqual(this.pattern, unexpectedConfig.pattern) && this.scope == unexpectedConfig.scope && this.type == unexpectedConfig.type && Intrinsics.areEqual(this.id, unexpectedConfig.id) && Intrinsics.areEqual(this.regex, unexpectedConfig.regex) && Intrinsics.areEqual(this.targets, unexpectedConfig.targets);
    }

    public int hashCode() {
        int iHashCode = ((((((this.pattern.hashCode() * 31) + this.scope) * 31) + this.type) * 31) + this.id.hashCode()) * 31;
        Regex regex = this.regex;
        int iHashCode2 = (iHashCode + (regex == null ? 0 : regex.hashCode())) * 31;
        List<String> list = this.targets;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnexpectedConfig(pattern=");
        sb.append(this.pattern);
        sb.append(", scope=");
        sb.append(this.scope);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", regex=");
        sb.append(this.regex);
        sb.append(", targets=");
        sb.append(this.targets);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPattern() {
        return this.pattern;
    }

    public final Regex getRegex() {
        return this.regex;
    }

    public final int getScope() {
        return this.scope;
    }

    public final List<String> getTargets() {
        return this.targets;
    }

    public final int getType() {
        return this.type;
    }

    public final void setRegex(Regex regex) {
        this.regex = regex;
    }

    public final void setTargets(List<String> list) {
        this.targets = list;
    }

    public UnexpectedConfig(String pattern, int i, int i2, String id, Regex regex, List<String> list) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(id, "id");
        this.pattern = pattern;
        this.scope = i;
        this.type = i2;
        this.id = id;
        this.regex = regex;
        this.targets = list;
    }
}

package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class XplayExtraInfo {
    public String core;
    public Map<String, ? extends Object> extra2Game;
    public Map<String, ? extends Object> extra2Sever;
    public Map<String, ? extends Object> innerExtra;

    public final XplayExtraInfo copy(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, String str) {
        return new XplayExtraInfo(map, map2, map3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XplayExtraInfo)) {
            return false;
        }
        XplayExtraInfo xplayExtraInfo = (XplayExtraInfo) obj;
        return Intrinsics.areEqual(this.extra2Game, xplayExtraInfo.extra2Game) && Intrinsics.areEqual(this.extra2Sever, xplayExtraInfo.extra2Sever) && Intrinsics.areEqual(this.innerExtra, xplayExtraInfo.innerExtra) && Intrinsics.areEqual(this.core, xplayExtraInfo.core);
    }

    public int hashCode() {
        Map<String, ? extends Object> map = this.extra2Game;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, ? extends Object> map2 = this.extra2Sever;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, ? extends Object> map3 = this.innerExtra;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str = this.core;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XplayExtraInfo(extra2Game=");
        sb.append(this.extra2Game);
        sb.append(", extra2Sever=");
        sb.append(this.extra2Sever);
        sb.append(", innerExtra=");
        sb.append(this.innerExtra);
        sb.append(", core=");
        sb.append(this.core);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCore() {
        return this.core;
    }

    public final Map<String, Object> getExtra2Game() {
        return this.extra2Game;
    }

    public final Map<String, Object> getExtra2Sever() {
        return this.extra2Sever;
    }

    public final Map<String, Object> getInnerExtra() {
        return this.innerExtra;
    }

    public final void setCore(String str) {
        this.core = str;
    }

    public final void setExtra2Game(Map<String, ? extends Object> map) {
        this.extra2Game = map;
    }

    public final void setExtra2Sever(Map<String, ? extends Object> map) {
        this.extra2Sever = map;
    }

    public final void setInnerExtra(Map<String, ? extends Object> map) {
        this.innerExtra = map;
    }

    public XplayExtraInfo(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, String str) {
        this.extra2Game = map;
        this.extra2Sever = map2;
        this.innerExtra = map3;
        this.core = str;
    }
}

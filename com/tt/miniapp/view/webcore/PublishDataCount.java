package com.tt.miniapp.view.webcore;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public final class PublishDataCount {
    public int backgroundCount;
    public int backgroundLcpCount;
    public int foregroundCount;
    public int foregroundLcpCount;
    public int otherDataCount;
    public int otherDataLcpCount;

    public final int component1() {
        return this.foregroundCount;
    }

    public final int component2() {
        return this.otherDataCount;
    }

    public final int component3() {
        return this.backgroundCount;
    }

    public final int component4() {
        return this.foregroundLcpCount;
    }

    public final int component5() {
        return this.otherDataLcpCount;
    }

    public final int component6() {
        return this.backgroundLcpCount;
    }

    public final PublishDataCount copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new PublishDataCount(i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishDataCount)) {
            return false;
        }
        PublishDataCount publishDataCount = (PublishDataCount) obj;
        return this.foregroundCount == publishDataCount.foregroundCount && this.otherDataCount == publishDataCount.otherDataCount && this.backgroundCount == publishDataCount.backgroundCount && this.foregroundLcpCount == publishDataCount.foregroundLcpCount && this.otherDataLcpCount == publishDataCount.otherDataLcpCount && this.backgroundLcpCount == publishDataCount.backgroundLcpCount;
    }

    public int hashCode() {
        return (((((((((this.foregroundCount * 31) + this.otherDataCount) * 31) + this.backgroundCount) * 31) + this.foregroundLcpCount) * 31) + this.otherDataLcpCount) * 31) + this.backgroundLcpCount;
    }

    public PublishDataCount() {
        this(0, 0, 0, 0, 0, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[foregroundCount:");
        sb.append(this.foregroundCount);
        sb.append(",otherDataCount:");
        sb.append(this.otherDataCount);
        sb.append(",backgroundCount:");
        sb.append(this.backgroundCount);
        sb.append(",foregroundLcpCount:");
        sb.append(this.foregroundLcpCount);
        sb.append(",otherDataLcpCount:");
        sb.append(this.otherDataLcpCount);
        sb.append(",backgroundLcpCount:");
        sb.append(this.backgroundLcpCount);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public PublishDataCount(int i, int i2, int i3, int i4, int i5, int i6) {
        this.foregroundCount = i;
        this.otherDataCount = i2;
        this.backgroundCount = i3;
        this.foregroundLcpCount = i4;
        this.otherDataLcpCount = i5;
        this.backgroundLcpCount = i6;
    }
}

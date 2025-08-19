package com.dragon.reader.lib.marking.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes42.dex */
public class TargetTextBlock implements Serializable {
    public String content;
    public int endOffsetInPara;
    public int endOffsetInTitle;
    public int endParaId;
    public MarkingInterval markingInterval;
    public int startOffsetInPara;
    public int startOffsetInTitle;
    public int startParaId;
    public IDragonParagraph.Type textType;

    public int hashCode() {
        int iHashCode;
        IDragonParagraph.Type type = this.textType;
        if (type != null) {
            iHashCode = type.hashCode();
        } else {
            iHashCode = 0;
        }
        MarkingInterval markingInterval = this.markingInterval;
        if (markingInterval != null) {
            iHashCode = (iHashCode * 31) + markingInterval.hashCode();
        }
        return (((((((iHashCode * 31) + this.startParaId) * 31) + this.startOffsetInPara) * 31) + this.endParaId) * 31) + this.endOffsetInPara;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetTextBlock{type=");
        sb.append(this.textType);
        sb.append(", offsets=(");
        sb.append(this.startParaId);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.startOffsetInPara);
        sb.append(", ");
        sb.append(this.endParaId);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.endOffsetInPara);
        sb.append("), interval=");
        sb.append(this.markingInterval);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TargetTextBlock(IDragonParagraph.Type type) {
        this(type, -1, -1, -1, -1, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TargetTextBlock targetTextBlock = (TargetTextBlock) obj;
            if (this.textType == targetTextBlock.textType && this.startParaId == targetTextBlock.startParaId && this.startOffsetInPara == targetTextBlock.startOffsetInPara && this.endParaId == targetTextBlock.endParaId && this.endOffsetInPara == targetTextBlock.endOffsetInPara) {
                MarkingInterval markingInterval = this.markingInterval;
                if (markingInterval != null) {
                    return markingInterval.equals(targetTextBlock.markingInterval);
                }
                if (targetTextBlock.markingInterval == null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public void setTitle(int i, int i2) {
        this.startOffsetInTitle = i;
        this.endOffsetInTitle = i2;
    }

    public void set(int i, int i2, int i3, int i4, MarkingInterval markingInterval) {
        this.startParaId = i;
        this.startOffsetInPara = i2;
        this.endParaId = i3;
        this.endOffsetInPara = i4;
        this.markingInterval = markingInterval;
    }

    public TargetTextBlock(IDragonParagraph.Type type, int i, int i2, int i3, int i4) {
        this(type, i, i2, i3, i4, null);
    }

    public TargetTextBlock(IDragonParagraph.Type type, int i, int i2, int i3, int i4, MarkingInterval markingInterval) {
        this.textType = type;
        this.startParaId = i;
        this.startOffsetInPara = i2;
        this.endParaId = i3;
        this.endOffsetInPara = i4;
        this.markingInterval = markingInterval;
    }
}

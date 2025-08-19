package com.ss.android.socialbase.downloader.segment;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class Segment {
    public int competitor;
    public final AtomicLong currentOffset;
    public volatile long currentOffsetRead;
    public long endOffset;
    public int index;
    public JSONObject jsonObject;
    public volatile SegmentReader owner;
    public final long startOffset;

    public interface JsonKey {
    }

    public int getCompetitor() {
        return this.competitor;
    }

    public long getEndOffset() {
        return this.endOffset;
    }

    public int getIndex() {
        return this.index;
    }

    public long getStartOffset() {
        return this.startOffset;
    }

    public void decreaseCompetitor() {
        this.competitor--;
    }

    public long getReadBytes() {
        return getCurrentOffsetRead() - this.startOffset;
    }

    public void increaseCompetitor() {
        this.competitor++;
    }

    public long getDownloadBytes() {
        return this.currentOffset.get() - this.startOffset;
    }

    public long getCurrentOffset() {
        long j = this.currentOffset.get();
        long j2 = this.endOffset;
        if (j2 > 0) {
            long j3 = j2 + 1;
            if (j > j3) {
                return j3;
            }
        }
        return j;
    }

    public long getCurrentOffsetRead() {
        SegmentReader segmentReader = this.owner;
        if (segmentReader != null) {
            long curSegmentReadOffset = segmentReader.getCurSegmentReadOffset();
            if (curSegmentReadOffset > this.currentOffsetRead) {
                return curSegmentReadOffset;
            }
        }
        return this.currentOffsetRead;
    }

    public long getRemainDownloadBytes() {
        long j = this.endOffset;
        if (j >= this.startOffset) {
            return (j - this.currentOffset.get()) + 1;
        }
        return -1L;
    }

    public long getRemainReadBytes() {
        long j = this.endOffset;
        if (j >= this.startOffset) {
            return (j - getCurrentOffsetRead()) + 1;
        }
        return -1L;
    }

    public boolean isDownloaded() {
        if (this.endOffset >= this.startOffset && this.currentOffset.get() > this.endOffset) {
            return true;
        }
        return false;
    }

    public boolean isReadFinish() {
        if (this.endOffset >= this.startOffset && getCurrentOffsetRead() > this.endOffset) {
            return true;
        }
        return false;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            this.jsonObject = jSONObject;
        }
        jSONObject.put("st", getStartOffset());
        jSONObject.put("cu", getCurrentOffset());
        jSONObject.put("en", getEndOffset());
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Segment{startOffset=");
        sb.append(this.startOffset);
        sb.append(",\t currentOffset=");
        sb.append(this.currentOffset);
        sb.append(",\t currentOffsetRead=");
        sb.append(getCurrentOffsetRead());
        sb.append(",\t endOffset=");
        sb.append(this.endOffset);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCompetitor(int i) {
        this.competitor = i;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public Segment(long j) {
        this(j, -1L);
    }

    public void increaseCurrentOffset(long j) {
        this.currentOffset.addAndGet(j);
    }

    public void setCurrentOffsetRead(long j) {
        if (j >= this.currentOffset.get()) {
            this.currentOffsetRead = j;
        }
    }

    public void setCurrentOffset(long j) {
        long j2 = this.startOffset;
        if (j < j2) {
            j = j2;
        }
        long j3 = this.endOffset;
        if (j3 > 0) {
            long j4 = j3 + 1;
            if (j > j4) {
                j = j4;
            }
        }
        this.currentOffset.set(j);
    }

    public Segment(Segment segment) {
        AtomicLong atomicLong = new AtomicLong();
        this.currentOffset = atomicLong;
        this.competitor = 0;
        this.startOffset = segment.startOffset;
        this.endOffset = segment.endOffset;
        atomicLong.set(segment.currentOffset.get());
        this.currentOffsetRead = atomicLong.get();
        this.index = segment.index;
    }

    public void setEndOffset(long j) {
        if (j >= this.startOffset) {
            this.endOffset = j;
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EndOffset = ");
            sb.append(j);
            sb.append(", segment = ");
            sb.append(this);
            Logger.globalDebug("Segment", "setEndOffset", StringBuilderCache.release(sb));
        }
        if (j != -1) {
            return;
        }
        this.endOffset = j;
    }

    public Segment(JSONObject jSONObject) {
        this.currentOffset = new AtomicLong();
        this.competitor = 0;
        this.startOffset = jSONObject.optLong("st");
        setEndOffset(jSONObject.optLong("en"));
        setCurrentOffset(jSONObject.optLong("cu"));
        setCurrentOffsetRead(getCurrentOffset());
    }

    public static String toString(List<Segment> list) {
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new Comparator<Segment>() { // from class: com.ss.android.socialbase.downloader.segment.Segment.1
                @Override // java.util.Comparator
                public int compare(Segment segment, Segment segment2) {
                    return (int) (segment.getStartOffset() - segment2.getStartOffset());
                }
            });
            StringBuilder sb = new StringBuilder();
            Iterator<Segment> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return null;
    }

    public Segment(long j, long j2) {
        AtomicLong atomicLong = new AtomicLong();
        this.currentOffset = atomicLong;
        this.competitor = 0;
        this.startOffset = j;
        atomicLong.set(j);
        this.currentOffsetRead = j;
        if (j2 >= j) {
            this.endOffset = j2;
        } else {
            this.endOffset = -1L;
        }
    }
}

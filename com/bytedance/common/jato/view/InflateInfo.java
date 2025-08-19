package com.bytedance.common.jato.view;

import android.view.View;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* loaded from: classes49.dex */
public class InflateInfo {
    public String activityName;
    public int count;
    public long end;
    public Object extraInfo;
    public ViewInfoManager.InfoItem firstView;
    public int id;
    public String name;
    public String scene;
    public long start;
    public int threadId;
    public String threadName;
    public InflateType type;

    public String getActivityName() {
        return this.activityName;
    }

    public int getCount() {
        return this.count;
    }

    public long getEnd() {
        return this.end;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public WeakReference<View> getFirstViewRef() {
        return this.firstView;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getScene() {
        return this.scene;
    }

    public long getStart() {
        return this.start;
    }

    public int getThreadId() {
        return this.threadId;
    }

    public String getThreadName() {
        return this.threadName;
    }

    public InflateType getType() {
        return this.type;
    }

    public long duration() {
        return this.end - this.start;
    }

    public View getFirstView() {
        ViewInfoManager.InfoItem infoItem = this.firstView;
        if (infoItem != null) {
            return infoItem.get();
        }
        return null;
    }

    public ViewInfo getFirstViewInfo() {
        ViewInfoManager.InfoItem infoItem = this.firstView;
        if (infoItem != null) {
            return infoItem.viewInfo;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InflateInfo{duration=");
        sb.append(duration());
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", scene='");
        sb.append(this.scene);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", threadName='");
        sb.append(this.threadName);
        sb.append('\'');
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public void setEnd(long j) {
        this.end = j;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setStart(long j) {
        this.start = j;
    }

    public void setThreadId(int i) {
        this.threadId = i;
    }

    public void setThreadName(String str) {
        this.threadName = str;
    }

    public void setType(InflateType inflateType) {
        this.type = inflateType;
    }

    public void addViewRef(ViewInfoManager.InfoItem infoItem) {
        if (infoItem != null && this.firstView == null) {
            this.firstView = infoItem;
        }
        this.count++;
    }
}

package com.bytedance.common.jato.view;

import android.content.Context;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class LeakStatistics implements ViewInfoManager.ViewInfoStatistics {
    public HashSet<InflateInfo> inflateInfos = new HashSet<>();

    /* loaded from: classes2.dex */
    public static class StatisticsInfo {
        public int count;
        public int duration;
        public int id;
        public int viewCount;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StatisticsInfo{id=");
            sb.append(this.id);
            sb.append(", count=");
            sb.append(this.count);
            sb.append(", viewCount=");
            sb.append(this.viewCount);
            sb.append(", leakTime=");
            sb.append(this.duration);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public List<ViewInfo> analysis() {
        ViewInfo firstViewInfo;
        this.inflateInfos.clear();
        ViewInfoManager.getInstance().statistics(this);
        ArrayList arrayList = new ArrayList();
        Iterator<InflateInfo> it = this.inflateInfos.iterator();
        while (it.hasNext()) {
            InflateInfo next = it.next();
            if (next != null && (firstViewInfo = next.getFirstViewInfo()) != null) {
                arrayList.add(firstViewInfo);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.common.jato.view.ViewInfoManager.ViewInfoStatistics
    public void onViewInfo(ViewInfo viewInfo) {
        if (viewInfo.getState() == ViewState.Detached) {
            this.inflateInfos.add(viewInfo.getInflateInfo());
        }
    }

    public void print(String str, Context context, List<StatisticsInfo> list) {
        Iterator<StatisticsInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}

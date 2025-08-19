package com.bytedance.common.jato.memory.LeakRepair.debug;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class LeakReporter {
    public ReportCallback mCallback;
    public List<ReclaimViewRecord> mRecords = new LinkedList();

    public interface ReportCallback {
        void onReclaim(HashMap<String, String> map);
    }

    public static class ReclaimViewRecord {
        public long renderNodeNativePtr;
        public int viewId;
        public String actName = "";
        public String viewName = "";
        public int viewHeight = -1;
        public int viewWidth = -1;
        public int viewTop = -1;
        public int viewLeft = -1;

        public String toString() {
            return String.format("View:%s:%s (%s, %s)x(%s, %s), ActName:%s, RenderNode:%s", this.viewName, Integer.valueOf(this.viewId), Integer.valueOf(this.viewHeight), Integer.valueOf(this.viewWidth), Integer.valueOf(this.viewTop), Integer.valueOf(this.viewLeft), this.actName, Long.valueOf(this.renderNodeNativePtr));
        }
    }

    public void setCallback(ReportCallback reportCallback) {
        this.mCallback = reportCallback;
    }

    public void addReclaimViewRecord(ReclaimViewRecord reclaimViewRecord) {
        this.mRecords.add(reclaimViewRecord);
    }

    public void reportReclaimLeakActivity(String str, int i) {
        if (this.mCallback == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("actName", str);
        map.put("viewCount", String.valueOf(i));
        this.mCallback.onReclaim(map);
    }
}

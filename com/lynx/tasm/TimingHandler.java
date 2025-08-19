package com.lynx.tasm;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class TimingHandler {

    public static class ExtraTimingInfo {
        public long mContainerInitEnd;
        public long mContainerInitStart;
        public long mOpenTime;
        public long mPrepareTemplateEnd;
        public long mPrepareTemplateStart;

        public Map<String, Long> toMap() {
            HashMap map = new HashMap();
            map.put("openTime", Long.valueOf(this.mOpenTime));
            map.put("containerInitStart", Long.valueOf(this.mContainerInitStart));
            map.put("containerInitEnd", Long.valueOf(this.mContainerInitEnd));
            map.put("prepareTemplateStart", Long.valueOf(this.mPrepareTemplateStart));
            map.put("prepareTemplateEnd", Long.valueOf(this.mPrepareTemplateEnd));
            return map;
        }
    }
}

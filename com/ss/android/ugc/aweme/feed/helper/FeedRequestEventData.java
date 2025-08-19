package com.ss.android.ugc.aweme.feed.helper;

import X.AbstractC1020580cYX;
import X.C0G0D;
import X.C1020680cYh;
import X.C2178201A6l;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes17.dex */
public final class FeedRequestEventData implements Serializable {
    public static final C1020680cYh Companion = new C1020680cYh();
    public final transient AbstractC1020580cYX a;
    public int currentIndex;
    public int currentSize;

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final int getCurrentSize() {
        return this.currentSize;
    }

    public final AbstractC1020580cYX getFeedRequestParams() {
        return this.a;
    }

    public FeedRequestEventData() {
        this(null);
    }

    public final int leftSize() {
        return Math.max(0, (this.currentSize - this.currentIndex) - 1);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRequestEventData(feedRequestParams=");
        sb.append(this.a);
        sb.append(", currentSize=");
        sb.append(this.currentSize);
        sb.append(", currentIndex=");
        sb.append(this.currentIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> toExtraMap() {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        HashMap<String, String> map = new HashMap<>();
        map.put("left_size", String.valueOf(leftSize()));
        map.put("current_size", String.valueOf(this.currentSize));
        map.put("current_index", String.valueOf(this.currentIndex));
        if (C2178201A6l.LIZLLL(ApplicationUtil.LIZ())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("net_state", str);
        AbstractC1020580cYX abstractC1020580cYX = this.a;
        Integer numValueOf4 = null;
        if (abstractC1020580cYX != null) {
            numValueOf = Integer.valueOf(abstractC1020580cYX.LIZJ);
        } else {
            numValueOf = null;
        }
        map.put("pull_type", String.valueOf(C0G0D.LJI(numValueOf)));
        AbstractC1020580cYX abstractC1020580cYX2 = this.a;
        if (abstractC1020580cYX2 != null) {
            numValueOf2 = Integer.valueOf(abstractC1020580cYX2.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        map.put("feed_type", String.valueOf(C0G0D.LJI(numValueOf2)));
        AbstractC1020580cYX abstractC1020580cYX3 = this.a;
        if (abstractC1020580cYX3 != null) {
            numValueOf3 = Integer.valueOf(abstractC1020580cYX3.LIZ);
        } else {
            numValueOf3 = null;
        }
        map.put("list_query", String.valueOf(C0G0D.LJI(numValueOf3)));
        AbstractC1020580cYX abstractC1020580cYX4 = this.a;
        if (abstractC1020580cYX4 != null) {
            numValueOf4 = Integer.valueOf(abstractC1020580cYX4.LJFF);
        }
        map.put("smart_client_type", String.valueOf(C0G0D.LJI(numValueOf4)));
        return map;
    }

    public final void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    public final void setCurrentSize(int i) {
        this.currentSize = i;
    }

    public FeedRequestEventData(AbstractC1020580cYX abstractC1020580cYX) {
        this.a = abstractC1020580cYX;
    }
}

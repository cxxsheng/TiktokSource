package com.bytedance.oscar.channel;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class NetFilterData {
    public ArrayList<String> netBlockList;
    public ArrayList<String> netReplayWhiteList;
    public ArrayList<String> netWhiteList;
    public int productId;

    public final ArrayList<String> getNetBlockList() {
        return this.netBlockList;
    }

    public final ArrayList<String> getNetReplayWhiteList() {
        return this.netReplayWhiteList;
    }

    public final ArrayList<String> getNetWhiteList() {
        return this.netWhiteList;
    }

    public final int getProductId() {
        return this.productId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetFilterData(productId=");
        sb.append(this.productId);
        sb.append(',');
        sb.append(" netBlockList=");
        sb.append(this.netBlockList);
        sb.append(", ");
        sb.append("netWhiteList=");
        sb.append(this.netWhiteList);
        sb.append(", ");
        sb.append("netReplayWhiteList=");
        sb.append(this.netReplayWhiteList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setNetBlockList(ArrayList<String> arrayList) {
        this.netBlockList = arrayList;
    }

    public final void setNetReplayWhiteList(ArrayList<String> arrayList) {
        this.netReplayWhiteList = arrayList;
    }

    public final void setNetWhiteList(ArrayList<String> arrayList) {
        this.netWhiteList = arrayList;
    }

    public final void setProductId(int i) {
        this.productId = i;
    }
}

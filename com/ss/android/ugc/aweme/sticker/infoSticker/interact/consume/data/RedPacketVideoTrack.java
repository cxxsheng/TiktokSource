package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes53.dex */
public final class RedPacketVideoTrack implements Serializable {

    @SerializedName("baseTime")
    public float baseTime;

    @SerializedName("paths")
    public List<RedPacketVideoTrackFrame> paths;

    @SerializedName("startTime")
    public float startTime;

    public final float getBaseTime() {
        return this.baseTime;
    }

    public final List<RedPacketVideoTrackFrame> getPaths() {
        return this.paths;
    }

    public final float getStartTime() {
        return this.startTime;
    }

    public final SimpleRedPacketVideoTrack toSimpleRedPacketVideoTrack() {
        ArrayList arrayList;
        SimpleRedPacketVideoTrack simpleRedPacketVideoTrack = new SimpleRedPacketVideoTrack();
        simpleRedPacketVideoTrack.setStartTime(this.startTime);
        simpleRedPacketVideoTrack.setBaseTime(this.baseTime);
        List<RedPacketVideoTrackFrame> list = this.paths;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((RedPacketVideoTrackFrame) it.next()).toSimpleRedPacketVideoTrackFrame());
            }
        } else {
            arrayList = null;
        }
        simpleRedPacketVideoTrack.setPaths(arrayList);
        return simpleRedPacketVideoTrack;
    }

    public final void setBaseTime(float f) {
        this.baseTime = f;
    }

    public final void setPaths(List<RedPacketVideoTrackFrame> list) {
        this.paths = list;
    }

    public final void setStartTime(float f) {
        this.startTime = f;
    }
}

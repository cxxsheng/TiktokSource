package com.bytedance.minigame.merge.appbase.media.chooser.data;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpChooseMediaParam {
    public static final Companion Companion = new Companion();
    public final int count;
    public final long maxDuration;
    public final JSONArray mediaType;
    public final JSONArray sizeType;
    public final JSONArray sourceType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.count), this.mediaType, this.sourceType, Long.valueOf(this.maxDuration), this.sizeType};
    }

    public final BdpChooseMediaParam copy(int i, JSONArray mediaType, JSONArray sourceType, long j, JSONArray sizeType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(sizeType, "sizeType");
        return new BdpChooseMediaParam(i, mediaType, sourceType, j, sizeType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpChooseMediaParam) {
            return CheckNpe.checkEqual(((BdpChooseMediaParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpChooseMediaParam:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final long getMaxDuration() {
        return this.maxDuration;
    }

    public final JSONArray getMediaType() {
        return this.mediaType;
    }

    public final JSONArray getSizeType() {
        return this.sizeType;
    }

    public final JSONArray getSourceType() {
        return this.sourceType;
    }

    public static final class Companion {
        public final BdpChooseMediaParam parse(String param) {
            Intrinsics.checkNotNullParameter(param, "param");
            JSONObject jSONObject = new JSONObject(param);
            int iOptInt = jSONObject.optInt("count", 9);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediaType");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONArrayOptJSONArray.put("image");
                jSONArrayOptJSONArray.put(UGCMonitor.TYPE_VIDEO);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sourceType");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
                jSONArrayOptJSONArray2.put("album");
                jSONArrayOptJSONArray2.put("camera");
            }
            long jOptLong = jSONObject.optLong("maxDuration", 10L);
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("sizeType");
            if (jSONArrayOptJSONArray3 == null) {
                jSONArrayOptJSONArray3 = new JSONArray();
            }
            return new BdpChooseMediaParam(iOptInt, jSONArrayOptJSONArray, jSONArrayOptJSONArray2, jOptLong, jSONArrayOptJSONArray3);
        }
    }

    public BdpChooseMediaParam(int i, JSONArray mediaType, JSONArray sourceType, long j, JSONArray sizeType) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(sizeType, "sizeType");
        this.count = i;
        this.mediaType = mediaType;
        this.sourceType = sourceType;
        this.maxDuration = j;
        this.sizeType = sizeType;
    }
}

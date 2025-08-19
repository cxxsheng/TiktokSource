package com.ss.android.ugc.aweme.minilunaplayer.views.cover;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TrackAnchorShowController {
    public static boolean LIZ;
    public static TrackAnchorShowInfo LIZIZ = new TrackAnchorShowInfo();

    public static final class TrackAnchorShowInfo {

        @SerializedName("media_id_list")
        public List<String> idList = new ArrayList();

        @SerializedName("time")
        public long time;

        public final List<String> getIdList() {
            return this.idList;
        }

        public final long getTime() {
            return this.time;
        }

        public final void setTime(long j) {
            this.time = j;
        }

        public final void setIdList(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.idList = list;
        }
    }
}

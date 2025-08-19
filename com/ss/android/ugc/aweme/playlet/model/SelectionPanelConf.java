package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class SelectionPanelConf implements Serializable {

    @SerializedName("has_segment")
    public boolean hasSegment;

    @SerializedName("segment_num")
    public int segmentNum;

    public int hashCode() {
        return ((this.hasSegment ? 1 : 0) * 31) + this.segmentNum;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SelectionPanelConf selectionPanelConf = (SelectionPanelConf) obj;
        if (this.hasSegment == selectionPanelConf.hasSegment && this.segmentNum == selectionPanelConf.segmentNum) {
            return true;
        }
        return false;
    }
}

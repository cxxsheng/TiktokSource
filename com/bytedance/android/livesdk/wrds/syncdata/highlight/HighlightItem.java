package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C2426109Vw;
import X.C2430809Xr;
import X.C2453209cd;
import X.C2496909jg;
import X.C2497109ji;
import X.C2497309jk;
import X.C2497509jm;
import X.C264100AGn;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.HighlightItem")
/* loaded from: classes51.dex */
public class HighlightItem {

    @SerializedName("answer_data")
    public C2497309jk answerData;

    @SerializedName("appointment_data")
    public C264100AGn appointmentData;

    @SerializedName("buried_point")
    public Map<String, String> buriedPoint;

    @SerializedName("comment_data")
    public C2496909jg commentData;

    @SerializedName("common_picture_text_data")
    public HighlightDataCommonPictureText commonPictureTextData;

    @SerializedName("data_type")
    public int dataType;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("highlight_area_priority_config")
    public C2430809Xr highlightAreaPriorityConfig;

    @SerializedName("im_common_data")
    public C2426109Vw imData;

    @SerializedName("item_id")
    public long itemId;

    @SerializedName("micro_app_data")
    public C2497109ji microAppData;

    @SerializedName("position")
    public C2453209cd position;
    public transient long showTime;

    @SerializedName("version")
    public long version;

    @SerializedName("video_data")
    public C2497509jm videoData;

    public String getUniqueKey() {
        long j = 0;
        if (this.dataType == HighlightDataType.Comment.getDataType()) {
            C2496909jg c2496909jg = this.commentData;
            if (c2496909jg != null) {
                j = c2496909jg.g;
            }
            return String.valueOf(j);
        }
        if (this.dataType == HighlightDataType.Answer.getDataType()) {
            C2497309jk c2497309jk = this.answerData;
            if (c2497309jk != null) {
                j = c2497309jk.b;
            }
            return String.valueOf(j);
        }
        if (this.dataType == HighlightDataType.Video.getDataType()) {
            C2497509jm c2497509jm = this.videoData;
            if (c2497509jm != null) {
                j = c2497509jm.h;
            }
            return String.valueOf(j);
        }
        if (this.dataType == HighlightDataType.MicroApp.getDataType()) {
            C2497109ji c2497109ji = this.microAppData;
            if (c2497109ji != null) {
                j = c2497109ji.c;
            }
            return String.valueOf(j);
        }
        if (this.dataType == HighlightDataType.Im.getDataType()) {
            C2426109Vw c2426109Vw = this.imData;
            if (c2426109Vw != null) {
                j = c2426109Vw.c;
            }
            return String.valueOf(j);
        }
        return String.valueOf(hashCode());
    }
}

package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentGuideInfo implements Serializable {

    @SerializedName("biz")
    public String biz;

    @SerializedName("freq_day")
    public Integer freqDay;

    @SerializedName("freq_num")
    public Integer freqNum;

    @SerializedName("tip_guide")
    public TipCommentUserGuide tipGuide;

    @SerializedName("window_guide")
    public WindowCommentUserGuide windowGuide;

    public final String getBiz() {
        return this.biz;
    }

    public final Integer getFreqDay() {
        return this.freqDay;
    }

    public final Integer getFreqNum() {
        return this.freqNum;
    }

    public final TipCommentUserGuide getTipGuide() {
        return this.tipGuide;
    }

    public final WindowCommentUserGuide getWindowGuide() {
        return this.windowGuide;
    }

    public final void setBiz(String str) {
        this.biz = str;
    }

    public final void setFreqDay(Integer num) {
        this.freqDay = num;
    }

    public final void setFreqNum(Integer num) {
        this.freqNum = num;
    }

    public final void setTipGuide(TipCommentUserGuide tipCommentUserGuide) {
        this.tipGuide = tipCommentUserGuide;
    }

    public final void setWindowGuide(WindowCommentUserGuide windowCommentUserGuide) {
        this.windowGuide = windowCommentUserGuide;
    }
}

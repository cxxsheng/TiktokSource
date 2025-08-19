package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface HotSpotData extends Parcelable, Serializable {
    String getContributionHotSpot();

    String getHotSpotSentence();

    String getHotSpotTag();

    String getSentenceId();

    void setHotSpotSentence(String str);

    void setHotSpotTag(String str);

    void setSentenceId(String str);
}

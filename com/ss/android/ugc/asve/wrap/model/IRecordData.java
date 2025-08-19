package com.ss.android.ugc.asve.wrap.model;

import java.util.List;

/* loaded from: classes9.dex */
public interface IRecordData {
    boolean checkValidator();

    String getConcatAudio();

    String getConcatVideo();

    List<IRecordSegmentData> getSegmentList();

    Boolean getUseMusic();

    void setConcatAudio(String str);

    void setConcatVideo(String str);
}

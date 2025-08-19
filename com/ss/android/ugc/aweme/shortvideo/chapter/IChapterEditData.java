package com.ss.android.ugc.aweme.shortvideo.chapter;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface IChapterEditData extends Serializable {
    String getCreationId();

    Chapter getDraftChapter();

    EditReportModel getEditReportModel();

    String getFirstOriginSoundPath();

    String getFirstVideoPath();

    String getNleData();

    String getOriginalResolution();

    PublishModel getPublishModel();

    String getResolution();

    long getVideoDurationMS();

    boolean hasLegalChapter();

    boolean isFromShoot();

    boolean isSupportPublishType();

    void setDraftChapter(Chapter chapter);

    int videoHeight();

    int videoWidth();
}

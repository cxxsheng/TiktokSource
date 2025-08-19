package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public interface MobData extends Parcelable, Serializable {
    String getContentSource();

    String getContentType();

    EditReportModel getEditReportModel();

    int isMultiContent();
}

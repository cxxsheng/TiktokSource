package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface FromData extends Parcelable, Serializable {
    boolean isFromBindAweme();

    boolean isFromCrash();

    boolean isFromDraft();

    boolean isFromNotes();

    boolean isFromNotesWithoutSkip();

    boolean isFromThirdPartApp();

    void setFromDraft(boolean z);
}

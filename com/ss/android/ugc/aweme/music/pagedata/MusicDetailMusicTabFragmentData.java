package com.ss.android.ugc.aweme.music.pagedata;

import X.C1679040tgZ;
import com.bytedance.android.page_params.base.BasePageData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MusicDetailMusicTabFragmentData extends BasePageData {
    public static final C1679040tgZ Companion = new Object() { // from class: X.0tgZ
    };
    public String awemeId;
    public String detailFrom;
    public String eventLabel;
    public String musicId;
    public String processId = "";

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getDetailFrom() {
        return this.detailFrom;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getProcessId() {
        return this.processId;
    }

    public final String getEventLabel() {
        String str = this.eventLabel;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLabel");
        return null;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setDetailFrom(String str) {
        this.detailFrom = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setEventLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventLabel = str;
    }

    public final void setProcessId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.processId = str;
    }
}

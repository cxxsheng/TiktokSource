package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class LivePhotoLabelState extends C05I4 {
    public final boolean showLivePhotoLabel;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.showLivePhotoLabel)};
    }

    public final LivePhotoLabelState copy(boolean z) {
        return new LivePhotoLabelState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePhotoLabelState) {
            return CheckNpe.checkEqual(((LivePhotoLabelState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePhotoLabelState:%s", getObjects());
    }

    public final boolean getShowLivePhotoLabel() {
        return this.showLivePhotoLabel;
    }

    public LivePhotoLabelState() {
        this(false);
    }

    public LivePhotoLabelState(boolean z) {
        this.showLivePhotoLabel = z;
    }
}

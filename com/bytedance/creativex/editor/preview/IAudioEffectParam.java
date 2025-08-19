package com.bytedance.creativex.editor.preview;

import android.os.Parcelable;

/* loaded from: classes10.dex */
public interface IAudioEffectParam extends Parcelable {
    String getEffectPath();

    String getEffectTag();

    String getPanel();

    String getResId();

    int getSeqIn();

    int getSeqOut();

    int getTrackType();

    String getUploadId();

    void setPreprocessResult(byte[] bArr);

    void setSeqIn(int i);

    void setSeqOut(int i);
}

package com.bytedance.android.shopping.api.playback;

import java.io.Serializable;

/* loaded from: classes7.dex */
public interface IAuthorInfoView {
    void bind(Serializable serializable, IExplainPlaybackLogger iExplainPlaybackLogger);

    void setFollowCallback();

    void unBindView();
}

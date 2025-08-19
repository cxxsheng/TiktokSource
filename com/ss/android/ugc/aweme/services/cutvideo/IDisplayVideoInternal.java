package com.ss.android.ugc.aweme.services.cutvideo;

import android.view.ViewGroup;

/* loaded from: classes14.dex */
public interface IDisplayVideoInternal {
    IDisplayVideo getProxy();

    void init(ViewGroup viewGroup);

    void setCutVideoView(CutVideoView cutVideoView);

    void setProxy(IDisplayVideo iDisplayVideo);
}

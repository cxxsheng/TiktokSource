package com.tt.miniapp.livecast.core.reader;

import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.appbase.chain.Chain;

/* loaded from: classes4.dex */
public interface IFrameReader {
    void release();

    void setFramePerSecond(int i);

    Chain<Surface> start(int i, int i2, int i3, int i4, Rect rect);

    Chain<Throwable> stop();
}

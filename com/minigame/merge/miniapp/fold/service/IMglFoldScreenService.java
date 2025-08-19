package com.minigame.merge.miniapp.fold.service;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IMglFoldScreenService extends IBdpService {
    FrameLayout.LayoutParams getFoldScreenLayout(BdpAppContext bdpAppContext);

    FrameLayout.LayoutParams getMeasureLayout(Context context, int i);

    boolean isFoldDevice();

    void setIsFoldDevice(boolean z);
}

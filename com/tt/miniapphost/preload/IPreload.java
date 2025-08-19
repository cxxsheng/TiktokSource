package com.tt.miniapphost.preload;

import android.content.ContextWrapper;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;

/* loaded from: classes4.dex */
public interface IPreload {
    void cleanPreloadPage();

    void preloadOnProcessInit(ContextWrapper contextWrapper, String str, PreloadEntryType preloadEntryType, ExtraParams extraParams);
}

package com.bytedance.android.livesdk.preview.merge;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.livesdk.preview.merge.MergeDataContext;

/* loaded from: classes16.dex */
public interface IPreviewDynamicWidget {

    /* renamed from: com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isDefaultPreviewClientComponentOpen(IPreviewDynamicWidget iPreviewDynamicWidget, MergeDataContext mergeDataContext, IRoom iRoom) {
            return true;
        }
    }

    String getPreviewClientComponentKey();

    boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom);
}

package com.ss.bytedance.ies.videoclip.api.resource;

import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;

/* loaded from: classes8.dex */
public interface IResource {

    public static final class DefaultImpls {
        public static CMTimeRange getSourceTimeRange(IResource iResource) {
            return null;
        }

        public static ResourceBitmap imageAtTime(IResource iResource, CMTime cMTime, CGSize cGSize) {
            return null;
        }
    }

    IResource clone();

    CMTimeRange getSourceTimeRange();

    ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize);
}

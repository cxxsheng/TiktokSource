package com.ss.android.ugc.aweme.services.publish;

import X.C755690Tds;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;

/* loaded from: classes5.dex */
public interface IShortVideoFutureDelegate {
    C755690Tds<SynthetiseResult> createSingleImageSynthesisFuture(Context context, Object obj);

    C755690Tds<SynthetiseResult> createVideoSynthesisFuture(Object obj, String str);

    long getUploadFileSize(Object obj);

    boolean isSaveToCamera(Object obj);

    public static final class DefaultImpls {
        public static /* synthetic */ C755690Tds createVideoSynthesisFuture$default(IShortVideoFutureDelegate iShortVideoFutureDelegate, Object obj, String str, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                return iShortVideoFutureDelegate.createVideoSynthesisFuture(obj, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createVideoSynthesisFuture");
        }
    }
}

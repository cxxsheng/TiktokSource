package com.ss.android.ugc.aweme.services.audio;

import com.ss.android.ugc.aweme.services.audio.IAudioParams;

/* loaded from: classes10.dex */
public interface IAudioServiceFactory<T extends IAudioParams> {
    IAudioService getAudioService(T t2);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IAudioService getAudioService$default(IAudioServiceFactory iAudioServiceFactory, IAudioParams iAudioParams, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    iAudioParams = null;
                }
                return iAudioServiceFactory.getAudioService(iAudioParams);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAudioService");
        }
    }
}

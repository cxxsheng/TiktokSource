package com.ss.android.ugc.aweme.di;

import com.ss.android.ugc.aweme.feed.service.IAudioSdkService;

/* loaded from: classes12.dex */
public class AudioSdkServiceImpl implements IAudioSdkService {
    public static volatile AudioSdkServiceImpl LIZ;

    public static AudioSdkServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (AudioSdkServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AudioSdkServiceImpl();
                }
            }
        }
        return LIZ;
    }
}

package com.ss.android.ugc.aweme.im.audiorecord;

import X.InterfaceC2385051IIa;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordService;

/* loaded from: classes49.dex */
public final class AudioRecordServiceImpl implements IAudioRecordService {
    public static volatile AudioRecordServiceImpl LIZ;

    public static AudioRecordServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AudioRecordServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AudioRecordServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordService
    public final InterfaceC2385051IIa LIZ() {
        return new AudioKitImpl();
    }
}

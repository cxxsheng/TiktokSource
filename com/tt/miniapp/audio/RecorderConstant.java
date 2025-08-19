package com.tt.miniapp.audio;

import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes30.dex */
public final class RecorderConstant {
    public static final RecorderConstant INSTANCE = new RecorderConstant();
    public static final AudioRecorderConfig DEFAULT_CONFIG = new AudioRecorderConfig(60, 8000, 48000, 2, RecordFormat.AAC.getFormat(), 8000);
    public static final List<Integer> ValidSampleRateList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8000, 11025, 12000, 16000, 22050, 24000, 32000, 44100, 48000});

    public final AudioRecorderConfig getDEFAULT_CONFIG() {
        return DEFAULT_CONFIG;
    }

    public final List<Integer> getValidSampleRateList() {
        return ValidSampleRateList;
    }
}

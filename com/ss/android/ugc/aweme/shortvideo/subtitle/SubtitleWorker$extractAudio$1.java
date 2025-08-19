package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class SubtitleWorker$extractAudio$1 extends FunctionReferenceImpl implements Function2<String, String, Integer> {
    public SubtitleWorker$extractAudio$1(Object obj) {
        super(2, obj, SubtitleWorker.class, "transCodeAudioWarpper", "transCodeAudioWarpper(Ljava/lang/String;Ljava/lang/String;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Integer invoke(String p0, String p1) {
        int iTransCodeAudio;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        SubtitleWorker subtitleWorker = (SubtitleWorker) this.receiver;
        if (subtitleWorker.LJI()) {
            subtitleWorker.j = true;
            iTransCodeAudio = 0;
        } else {
            iTransCodeAudio = VEUtils.transCodeAudio(p0, p1, 1, -1, 16000);
        }
        return Integer.valueOf(iTransCodeAudio);
    }
}

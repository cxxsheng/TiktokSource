package com.bytedance.android.livesdkapi.service.gamecp;

import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public interface ILiveMultiLinkService {
    boolean isAudioLinkType();

    boolean isVideoOrAvatarLinkType();

    void onAudioData(String str, ByteBuffer byteBuffer, int i, int i2, int i3, boolean z);

    void onAudioRelease(String str);

    Disposable onMultiLinkAudiencePreInitRtc(Function0<Unit> function0);
}

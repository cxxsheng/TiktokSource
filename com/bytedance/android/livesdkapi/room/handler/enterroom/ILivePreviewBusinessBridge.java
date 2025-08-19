package com.bytedance.android.livesdkapi.room.handler.enterroom;

import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public interface ILivePreviewBusinessBridge {

    /* loaded from: classes34.dex */
    public interface Provider {
        ILivePreviewBusinessBridge provide();
    }

    boolean enterRoom(ILiveEnterRoomCallback iLiveEnterRoomCallback);

    ILivePreviewBusinessSession getSession();

    Observable<Unit> observeVHSelect();

    void sendLogger(String str, Map<String, String> map);

    void sendLogger(String str, Function1<? super PreviewReportBuilder, Unit> function1);
}

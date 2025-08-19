package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;

/* loaded from: classes34.dex */
public interface IPreviewBridgeHost {
    CompositeDisposable getOnReleaseCd();

    Observable<Unit> getVhSelectObservable();

    Observable<Unit> getVhUnSelectObservable();
}

package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import X.C503050JhM;
import X.C766820Tvp;
import Y.AOSubscribeS196S0300000_18;
import Y.AOSubscribeS69S0400000_18;
import android.content.Context;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniTrackModel extends TrackModel {
    public static final C766820Tvp Companion = new Object() { // from class: X.0Tvp
    };

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel
    public Observable<C503050JhM> getFirstFrame(Context context, PreviewFrameConfig config, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        CanvasClip canvasClip = (CanvasClip) CollectionsKt___CollectionsKt.firstOrNull((List) getTrack().mo982getClipList());
        if (canvasClip != null) {
            int resourceType = canvasClip.getResourceType();
            if (resourceType != 1) {
                if (resourceType != 3) {
                    Observable<C503050JhM> observableEmpty = Observable.empty();
                    if (observableEmpty != null) {
                        return observableEmpty;
                    }
                } else {
                    Observable<C503050JhM> observableCreate = Observable.create(new AOSubscribeS196S0300000_18(config, this, function1, 1));
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    return observableCreate;
                }
            } else {
                Observable<C503050JhM> observableCreate2 = Observable.create(new AOSubscribeS69S0400000_18(this, config, function1, context, 1));
                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                return observableCreate2;
            }
        }
        Observable<C503050JhM> observableEmpty2 = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty2, "empty(...)");
        return observableEmpty2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniTrackModel(CanvasTrack mainTrack, PreviewRenderInfo previewRenderInfo, boolean z, String externalTrackName, MainTrackMode mode) {
        super(mainTrack, previewRenderInfo, z, externalTrackName, mode);
        Intrinsics.checkNotNullParameter(mainTrack, "mainTrack");
        Intrinsics.checkNotNullParameter(previewRenderInfo, "previewRenderInfo");
        Intrinsics.checkNotNullParameter(externalTrackName, "externalTrackName");
        Intrinsics.checkNotNullParameter(mode, "mode");
    }
}

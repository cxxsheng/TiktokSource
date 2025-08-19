package com.ss.android.ugc.aweme.sticker.preset;

import X.C0GDR;
import X.C0GU1;
import X.C0QNI;
import X.C0RG8;
import X.C2317371Fga;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import android.content.Intent;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.RecordEffectIconFetchCount;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.DefaultPanelInfoFetcher;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.observables.ConnectableObservable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectIconLoaderEarlyManager {
    public static ConnectableObservable LIZ;
    public static C0GU1 LIZIZ;
    public static Disposable LIZJ;
    public static volatile boolean LIZLLL;

    public static boolean LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        RecordPresetResource recordPresetResource = shortVideoContext.L1;
        if (!CollectionsKt___CollectionsKt.contains(C0QNI.LIZ, shootWay) || (recordPresetResource != null && recordPresetResource.containsEffect())) {
            return false;
        }
        return true;
    }

    public static Observable LIZ(C0GDR ep) {
        Intrinsics.checkNotNullParameter(ep, "ep");
        IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "start_request", null, 4, null);
        Observable<R> observableFlatMap = new DefaultPanelInfoFetcher("default", ep, null).request(new StickerPanelInfoFetcherRequest("hot", ((Number) RecordEffectIconFetchCount.LIZ.getValue()).intValue(), false, true, true, EnableRecordEffectIconOpti.LJIJ, false, false, false, false, false, false, false, false, 130620)).flatMap(new AFunctionS449S0100000_16((Function1) AFLambdaS362S0000000_9.get$arr$(409), 10));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static void LIZJ(Intent intent, String str) {
        String effectId;
        String stringExtra;
        String stringExtra2;
        Effect effect;
        C2317371Fga.LJ();
        if (intent == null || (effect = (Effect) intent.getParcelableExtra("first_sticker")) == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        if (intent != null) {
            stringExtra = intent.getStringExtra("from_music_id_video");
            stringExtra2 = intent.getStringExtra("creation_id");
        } else {
            stringExtra = null;
            stringExtra2 = null;
        }
        C0GU1 c0gu1LIZIZ = C0RG8.LIZIZ(stringExtra, effectId, str, stringExtra2, null);
        if (EnableRecordEffectIconOpti.LJIILJJIL) {
            LIZIZ = c0gu1LIZIZ;
        }
        ConnectableObservable connectableObservableReplay = LIZ(c0gu1LIZIZ).replay();
        LIZJ = connectableObservableReplay.connect();
        LIZLLL = true;
        if (EnableRecordEffectIconOpti.LJIILL) {
            connectableObservableReplay.subscribe(new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(374), 55), new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(375), 55));
        }
        LIZ = connectableObservableReplay;
    }
}

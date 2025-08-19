package com.ss.android.ugc.aweme.social.util;

import X.C0GU1;
import X.C0T36;
import X.C1G59;
import X.C404550Fms;
import X.C423120Gbj;
import X.C530450KkS;
import Y.AOSubscribeS82S1100000_9;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SourceUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LJ(C0GU1 effectPlatform, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS82S1100000_9(effectPlatform, effectId, 3)).subscribeOn(Schedulers.newThread());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Observable LIZIZ(final Context context, List fonts) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        final ArrayList arrayList = new ArrayList();
        fonts.add("WenYue-HouXianDaiTi-NC-W4-75 2.otf");
        Iterator it = fonts.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            C0T36.LJIIIIZZ().getClass();
            if (C0T36.LJIIJ(str2) == null) {
                z = true;
            } else {
                z = false;
            }
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoComposerAdapter -> fetchFonts: needDownload ");
            sb.append(str2);
            sb.append(' ');
            sb.append(z);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
            if (z && (str = C404550Fms.LIZ.get(str2)) != null) {
                arrayList.add(str);
            }
        }
        Observable observableTimeout = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.util.SourceUtils$fetchFonts$2
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                if (arrayList.isEmpty()) {
                    C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> fetchFonts: Empty");
                    it2.onNext(Unit.INSTANCE);
                    it2.onComplete();
                    return;
                }
                C0T36.LJIIIIZZ().LJIJJLI(context, arrayList, new ALambdaS893S0100000_9(it2, (ObservableEmitter<C423120Gbj>) 628));
            }
        }).timeout(10L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimeout, "timeout(...)");
        return observableTimeout;
    }

    public static void LIZ(C0GU1 effectPlatform, Effect effect, final Function1 callback) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(callback, "callback");
        effectPlatform.LJJIIZI(CollectionsKt__CollectionsKt.arrayListOf(effect), new IFetchEffectListListener() { // from class: X.0G1T
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                callback.invoke(null);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> response = list;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isEmpty()) {
                    callback.invoke(response.get(0));
                } else {
                    callback.invoke(null);
                }
            }
        });
    }

    public static Object LIZJ(final C0GU1 c0gu1, final InfoStickerConfigCompat infoStickerConfigCompat, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        c0gu1.LJIIJJI(infoStickerConfigCompat.getEffectIdentifer(), null, new IFetchEffectListener() { // from class: X.0G96
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (effect2 == null) {
                    Continuation<Unit> continuation2 = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation2.resumeWith(unit);
                    return;
                }
                C0GU1 c0gu12 = c0gu1;
                SourceUtils.LIZ(c0gu12, effect2, new ALambdaS235S0300000_12((Continuation) safeContinuation, (Continuation<? super Unit>) infoStickerConfigCompat, (InfoStickerConfigCompat) c0gu12, (C0GU1) 81));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Continuation<Unit> continuation2 = safeContinuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation2.resumeWith(unit);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }

    public static Object LIZLLL(final C0GU1 c0gu1, final LyricStickerConfigCompat lyricStickerConfigCompat, final String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        c0gu1.LJIIJJI(lyricStickerConfigCompat.getEffectIdentifer(), null, new IFetchEffectListener() { // from class: X.0G97
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (effect2 == null) {
                    Continuation<Unit> continuation2 = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation2.resumeWith(unit);
                    return;
                }
                SourceUtils.LIZ(c0gu1, effect2, new ALambdaS91S1200000_9(lyricStickerConfigCompat, (LyricStickerConfigCompat) str, (String) safeContinuation, (Continuation<? super Unit>) 26));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Continuation<Unit> continuation2 = safeContinuation;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                continuation2.resumeWith(unit);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }
}

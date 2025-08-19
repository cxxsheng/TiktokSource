package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import Y.AConsumerS97S0100000_9;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.setting.MockEffectPlatformOnDraftRestore;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BaseEffectDownloadHandlerKt {
    public static final Map<String, Effect> LIZ(final C0GU1 c0gu1, final Collection<String> effectIds, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(c0gu1, "<this>");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        if (MockEffectPlatformOnDraftRestore.enable()) {
            return MapsKt__MapsKt.emptyMap();
        }
        Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandlerKt$downloadEffectsSync$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Map<String, Effect>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final Disposable disposableLJ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS837S0100000_6(emitter, (SingleEmitter<Map<String, Effect>>) 338));
                c0gu1.LIZJ(CollectionsKt___CollectionsKt.toList(effectIds), true, null, new IFetchEffectListListener() { // from class: X.0GD2
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                    public final void onFail(ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        disposableLJ.dispose();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[downloadEffectsSync] error fetch effects: ");
                        sb.append(e);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        emitter.onSuccess(MapsKt__MapsKt.emptyMap());
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(List<Effect> list) {
                        List<Effect> response = list;
                        Intrinsics.checkNotNullParameter(response, "response");
                        disposableLJ.dispose();
                        HashMap map = new HashMap();
                        for (Effect effect : response) {
                            String original_effect_id = effect.getOriginal_effect_id();
                            if (original_effect_id == null) {
                                original_effect_id = effect.getEffectId();
                            }
                            map.put(original_effect_id, effect);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[downloadEffectsSync] ");
                            sb.append(effect.getEffectId());
                            sb.append(" onSuccess");
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        }
                        emitter.onSuccess(map);
                        DraftMonitorLog.LIZIZ("[downloadEffectsSync] onSuccess");
                    }
                });
            }
        }).doOnSuccess(new AConsumerS97S0100000_9((Function1) AFLambdaS356S0000000_4.get$arr$(607), 81)).blockingGet();
        Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
        return (Map) objBlockingGet;
    }
}

package com.ss.android.ugc.aweme.sticker.download;

import X.C0RQX;
import X.C1339120kqJ;
import X.C1370220leT;
import X.C1G59;
import X.C699860RQn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.PreLoadMaxNumber;
import com.ss.android.ugc.aweme.sticker.download.RecordResourceDownloader;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RecordResourceDownloader {
    public final EffectManager LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public RecordResourceDownloader(EffectManager effectManager) {
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        this.LIZ = effectManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(602));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(603));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(519));
    }

    public final void LIZ(final Effect effect) {
        String parentId;
        if (this.LIZ.isEffectReady(effect)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xmq# effect isDownloaded=");
            sb.append(effect.getName());
            C1G59.LJIILJJIL(c1339120kqJ, "RRDownloader", StringBuilderCache.release(sb));
            return;
        }
        if (C0RQX.LJJIIJZLJL(effect)) {
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xmq# pre start fetch parent effect=");
            sb2.append(effect.getName());
            C1G59.LJIILJJIL(c1339120kqJ2, "RRDownloader", StringBuilderCache.release(sb2));
            this.LIZ.fetchEffectList2(CollectionsKt__CollectionsJVMKt.listOf(effect.getEffectId()), null, new IFetchEffectListByIdsListener() { // from class: X.1DSM
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg;
                    C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("xmq# download onFailed effect=");
                    sb3.append(effect.getName());
                    sb3.append(", error=");
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    } else {
                        msg = null;
                    }
                    sb3.append(msg);
                    C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb3));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> collection;
                    Effect effect2;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    if (effectListResponse2 != null && (collection = effectListResponse2.getCollection()) != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) collection)) != null) {
                        Effect effect3 = effect;
                        RecordResourceDownloader recordResourceDownloader = this;
                        C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("xmq# pre start download parent effect=");
                        sb3.append(effect3.getName());
                        sb3.append('t');
                        C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb3));
                        recordResourceDownloader.LIZ.fetchEffect(effect2, new C1370220leT());
                    }
                }
            });
            return;
        }
        if (!C699860RQn.LJIIJJI(effect) && (parentId = effect.getParentId()) != null && parentId.length() != 0) {
            C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("xmq# pre start fetch parent effect=");
            sb3.append(effect.getName());
            sb3.append(" 2222");
            C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb3));
            EffectManager effectManager = this.LIZ;
            String parentId2 = effect.getParentId();
            Intrinsics.checkNotNull(parentId2);
            effectManager.fetchEffectList2(CollectionsKt__CollectionsJVMKt.listOf(parentId2), null, new IFetchEffectListByIdsListener() { // from class: X.1DSN
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg;
                    C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("xmq# fetchEffectList2 onFailed effect=");
                    sb4.append(effect.getName());
                    sb4.append(", error=");
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    } else {
                        msg = null;
                    }
                    sb4.append(msg);
                    C1G59.LJIILJJIL(c1339120kqJ4, "RRDownloader", StringBuilderCache.release(sb4));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> data;
                    Effect effect2;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null) {
                        Effect effect3 = effect;
                        RecordResourceDownloader recordResourceDownloader = this;
                        C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("xmq# pre start fetchEffectList2 parent effect=");
                        sb4.append(effect3.getName());
                        sb4.append(" 2222");
                        C1G59.LJIILJJIL(c1339120kqJ4, "RRDownloader", StringBuilderCache.release(sb4));
                        recordResourceDownloader.LIZ.fetchEffect(effect2, new C1370220leT());
                    }
                }
            });
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("xmq# pre start download child effect=");
            sb4.append(effect.getName());
            sb4.append(" 2222");
            C1G59.LJIILJJIL(c1339120kqJ3, "RRDownloader", StringBuilderCache.release(sb4));
            this.LIZ.fetchEffect(effect, new C1370220leT());
            return;
        }
        C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("xmq# pre start download  effect=");
        sb5.append(effect.getName());
        C1G59.LJIILJJIL(c1339120kqJ4, "RRDownloader", StringBuilderCache.release(sb5));
        this.LIZ.fetchEffect(effect, new C1370220leT());
    }

    public static void LIZIZ(ConcurrentHashMap concurrentHashMap, Object obj, Object obj2) {
        if (concurrentHashMap.size() >= ((Number) PreLoadMaxNumber.LIZ.getValue()).intValue() && !concurrentHashMap.containsKey(obj)) {
            Set setKeySet = concurrentHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(setKeySet);
            if (objFirstOrNull != null) {
                concurrentHashMap.remove(objFirstOrNull);
            }
        }
        concurrentHashMap.put(obj, obj2);
    }
}

package com.ss.android.ugc.aweme.aicreation;

import X.C0G4A;
import X.C0GU1;
import X.C0RQX;
import X.C1DWT;
import X.C1G59;
import X.C418540GMn;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.property.AICreationSuperPreload;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS5S1010000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationEffectDownloader {
    public static final AICreationEffectDownloader LIZ = new AICreationEffectDownloader();
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static LruCache LIZLLL() {
        return (LruCache) LIZLLL.getValue();
    }

    public static C0GU1 LJFF() {
        return (C0GU1) LJ.getValue();
    }

    static {
        String str;
        String str2;
        if (AICreationSupportMainCamera.LIZ()) {
            str = "default";
        } else {
            str = "chuangzuo";
        }
        LIZIZ = str;
        if (AICreationSupportMainCamera.LIZ()) {
            str2 = "aigc_hot_in_shoot_page";
        } else {
            str2 = "hot";
        }
        LIZJ = str2;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(53));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(54));
    }

    public static Effect LJ(String str) {
        boolean z;
        if (str == null) {
            return null;
        }
        Effect effect = (Effect) LIZLLL().get(str);
        if (effect != null) {
            z = true;
        } else {
            z = false;
        }
        CreativeMonitorExperiment.LJII("ai_creation_album_preload_effectmodel", new ALambdaS5S1010000_9(z, str, 0));
        return effect;
    }

    public final void LJII(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        LIZJ(effectId, AFLambdaS362S0000000_9.get$arr$(52), null);
    }

    public static void LJIIIZ(Effect effect) {
        if (C0RQX.LJIIJ(effect)) {
            final String strLJII = C418540GMn.LJII(effect);
            final String str = "";
            if (strLJII == null) {
                strLJII = "";
            }
            final String strLJIIIIZZ = C418540GMn.LJIIIIZZ(effect);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            String strLJI = C418540GMn.LJI(effect);
            if (strLJI != null) {
                str = strLJI;
            }
            if (C0G4A.LIZJ(strLJIIIIZZ, str) == null) {
                C0G4A.LIZIZ(new IFetchCategoryEffectListener() { // from class: X.0G42
                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(CategoryPageModel categoryPageModel) {
                        if (!C0G4A.LIZLLL(strLJII)) {
                            C0G4A.LIZ(strLJII);
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        C1DWT c1dwt = C1DWT.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pred-download category ");
                        sb.append(str);
                        sb.append(" panel ");
                        sb.append(strLJIIIIZZ);
                        sb.append(" onFail");
                        C1G59.LJII(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
                        if (!C0G4A.LIZLLL(strLJII)) {
                            C0G4A.LIZ(strLJII);
                        }
                    }
                }, strLJIIIIZZ, str);
            }
        }
    }

    public static void LJIIJ(final String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (effectId.length() == 0) {
            C1G59.LJII(C1DWT.LIZIZ, "AICreation-download", "downloadEffect effectId is empty");
        } else {
            if (LIZLLL().get(effectId) != null) {
                return;
            }
            LJFF().LIZ(CollectionsKt__CollectionsKt.arrayListOf(effectId), null, new IFetchEffectListByIdsListener() { // from class: X.0G41
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadEffectModel ");
                    sb.append(effectId);
                    sb.append(" onFail");
                    C1G59.LJII(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> data;
                    Effect effect;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadEffectModel ");
                    sb.append(effectId);
                    sb.append(" onSuccess");
                    C1G59.LJII(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
                    if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect = data.get(0)) != null) {
                        String str = effectId;
                        AICreationEffectDownloader.LIZ.getClass();
                        AICreationEffectDownloader.LIZLLL().put(str, effect);
                        AICreationEffectDownloader.LJIIIZ(effect);
                    }
                }
            });
        }
    }

    public static void LJI(final Effect originEffect) {
        Intrinsics.checkNotNullParameter(originEffect, "originEffect");
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preDownloadEffect ");
        sb.append(originEffect.getEffect_id());
        sb.append(" start...");
        C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
        if (LJFF().LJJ(originEffect, true, false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preDownloadEffect ");
            sb2.append(originEffect.getEffect_id());
            sb2.append(" cache end");
            C1G59.LJII(c1dwt, "AICreation-download", StringBuilderCache.release(sb2));
            return;
        }
        if (LJFF().LJJIIJ(originEffect)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preDownloadEffect ");
            sb3.append(originEffect.getEffect_id());
            sb3.append(" downloading");
            C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb3));
            return;
        }
        LJFF().LJJJLZIJ(originEffect, new IFetchEffectListener() { // from class: X.0G3p
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preDownloadEffect ");
                sb4.append(originEffect.getEffect_id());
                sb4.append(" onSuccess");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb4));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preDownloadEffect ");
                sb4.append(originEffect.getEffect_id());
                sb4.append(" onFail");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb4));
            }
        });
    }

    public static void LJIIIIZZ(final Effect originEffect) {
        Intrinsics.checkNotNullParameter(originEffect, "originEffect");
        if (!AICreationSuperPreload.LIZ()) {
            LJI(originEffect);
            return;
        }
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preDownloadEffectFirst ");
        sb.append(originEffect.getEffect_id());
        sb.append(" start...");
        C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
        if (LJFF().LJJ(originEffect, true, false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preDownloadEffectFirst ");
            sb2.append(originEffect.getEffect_id());
            sb2.append(" cache end");
            C1G59.LJII(c1dwt, "AICreation-download", StringBuilderCache.release(sb2));
            return;
        }
        if (LJFF().LJJIIJ(originEffect)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preDownloadEffectFirst ");
            sb3.append(originEffect.getEffect_id());
            sb3.append(" downloading");
            C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb3));
            return;
        }
        LJFF().LJIILLIIL(originEffect, true, new IFetchEffectListener() { // from class: X.0G3q
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preDownloadEffectFirst ");
                sb4.append(originEffect.getEffect_id());
                sb4.append(" onSuccess");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb4));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preDownloadEffectFirst ");
                sb4.append(originEffect.getEffect_id());
                sb4.append(" onFail");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb4));
            }
        });
    }

    public static void LIZIZ(Effect effect, final IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        LJFF().LJIILLIIL(effect, true, new IEffectDownloadProgressListener() { // from class: X.0G3U
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onStart(effect2);
                }
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffectFirst onStart ");
                sb.append(effect2);
                C1G59.LJIILJJIL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onSuccess(effect2);
                }
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffectFirst onSuccess ");
                sb.append(effect2);
                C1G59.LJIILJJIL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onFail(effect2, e);
                }
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffectFirst onFail ");
                sb.append(effect2);
                C1G59.LJIILJJIL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                IEffectDownloadProgressListener iEffectDownloadProgressListener;
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                    iEffectDownloadProgressListener.onProgress(effect2, i, j);
                }
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadEffectFirst onProgress: ");
                sb.append(i);
                sb.append(' ');
                sb.append(effect2);
                C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
            }
        });
    }

    public static void LIZ(final String effectId, final IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadEffect from effectId ");
        sb.append(effectId);
        sb.append(" start...");
        C1G59.LIZLLL(c1dwt, "AICreation-download", StringBuilderCache.release(sb));
        if (effectId.length() == 0) {
            C1G59.LJII(c1dwt, "AICreation-download", "downloadEffect effectId is empty");
            return;
        }
        if (AICreationSuperPreload.LIZ()) {
            Effect effect = (Effect) LIZLLL().get(effectId);
            if (effect != null && LJFF().LJJ(effect, true, false)) {
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.onSuccess(LIZLLL().get(effectId));
                }
                C1G59.LJII(c1dwt, "AICreation-download", "downloadEffect no need to download");
                return;
            }
            LJFF().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(effectId), false, null, new IFetchEffectListListener() { // from class: X.0G3t
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchEffect from effectId ");
                    sb2.append(effectId);
                    sb2.append(" onFail");
                    C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
                    IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                    if (iFetchEffectListener2 != null) {
                        if (exceptionResult == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("fetchEffect ");
                            sb3.append(effectId);
                            sb3.append(" onFail");
                            exceptionResult = new ExceptionResult(new IllegalStateException(StringBuilderCache.release(sb3)));
                        }
                        iFetchEffectListener2.onFail(null, exceptionResult);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> list2 = list;
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchEffect from effectId ");
                    sb2.append(effectId);
                    sb2.append(" onSuccess");
                    C1G59.LJIILJJIL(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
                    if (list2 != null && CollectionsKt___CollectionsKt.firstOrNull((List) list2) != null) {
                        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
                        Effect effect2 = (Effect) CollectionsKt___CollectionsKt.first((List) list2);
                        IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                        aICreationEffectDownloader.getClass();
                        AICreationEffectDownloader.LIZIZ(effect2, iFetchEffectListener2);
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetchEffect from effectId ");
                    sb3.append(effectId);
                    sb3.append(" onFail");
                    C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        LJFF().downloadEffect(effectId, new IEffectDownloadProgressListener() { // from class: X.0G3s
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onStart(effect2);
                }
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onStart");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onSuccess");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onSuccess(effect2);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onFail");
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onFail(effect2, e);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                IEffectDownloadProgressListener iEffectDownloadProgressListener;
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                String effectId2 = null;
                if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                    iEffectDownloadProgressListener.onProgress(effect2, i, j);
                }
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                if (effect2 != null) {
                    effectId2 = effect2.getEffectId();
                }
                sb2.append(effectId2);
                sb2.append(" onProgress: ");
                sb2.append(i);
                C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb2));
            }
        });
    }

    public final void LIZJ(final String effectId, final Function1<? super Effect, Unit> successCallback, final Function1<? super ExceptionResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        C1DWT c1dwt = C1DWT.LIZIZ;
        C1G59.LJIILJJIL(c1dwt, "AICreation-download", "fetchEffectModelWithCache");
        if (effectId.length() == 0) {
            C1G59.LJII(c1dwt, "AICreation-download", "downloadEffect effectId is empty");
            return;
        }
        Object obj = LIZLLL().get(effectId);
        if (obj != 0) {
            successCallback.invoke(obj);
        } else {
            LJFF().LIZ(CollectionsKt__CollectionsKt.arrayListOf(effectId), null, new IFetchEffectListByIdsListener() { // from class: X.0G40
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchEffectModelWithCache ");
                    sb.append(effectId);
                    sb.append(" onFail");
                    C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb));
                    Function1<ExceptionResult, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(exceptionResult);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> data;
                    Effect effect;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchEffectModelWithCache ");
                    sb.append(effectId);
                    sb.append(" onSuccess");
                    C1G59.LJII(c1dwt2, "AICreation-download", StringBuilderCache.release(sb));
                    if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect = data.get(0)) != null) {
                        AICreationEffectDownloader aICreationEffectDownloader = this;
                        String str = effectId;
                        Function1<Effect, Unit> function12 = successCallback;
                        aICreationEffectDownloader.getClass();
                        AICreationEffectDownloader.LIZLLL().put(str, effect);
                        function12.invoke(effect);
                        AICreationEffectDownloader.LJIIIZ(effect);
                    }
                }
            });
        }
    }
}

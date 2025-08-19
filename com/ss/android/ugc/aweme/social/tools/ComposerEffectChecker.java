package com.ss.android.ugc.aweme.social.tools;

import X.C0GDR;
import X.C1DWT;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ComposerEffectChecker {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(594));

    public final void LIZ(final String effectId, final IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadEffect from effectId ");
        sb.append(effectId);
        sb.append(" start...");
        C1G59.LIZLLL(c1dwt, "ComposerEffectChecker", StringBuilderCache.release(sb));
        ((C0GDR) this.LIZ.getValue()).downloadEffect(effectId, new IEffectDownloadProgressListener() { // from class: X.0G3r
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onStart(effect);
                }
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onStart");
                C1G59.LJII(c1dwt2, "ComposerEffectChecker", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onSuccess");
                C1G59.LJII(c1dwt2, "ComposerEffectChecker", StringBuilderCache.release(sb2));
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onSuccess(effect);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                sb2.append(effectId);
                sb2.append(" onFail");
                C1G59.LJII(c1dwt2, "ComposerEffectChecker", StringBuilderCache.release(sb2));
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onFail(effect, e);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect, int i, long j) {
                IEffectDownloadProgressListener iEffectDownloadProgressListener;
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                String effectId2 = null;
                if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                    iEffectDownloadProgressListener.onProgress(effect, i, j);
                }
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadEffect from effectId ");
                if (effect != null) {
                    effectId2 = effect.getEffectId();
                }
                sb2.append(effectId2);
                sb2.append(" onProgress: ");
                sb2.append(i);
                C1G59.LJII(c1dwt2, "ComposerEffectChecker", StringBuilderCache.release(sb2));
            }
        });
    }
}

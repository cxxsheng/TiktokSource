package com.ss.android.ugc.effectmanager.knadapt;

import X.InterfaceC2316071FeU;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.ModelEventListener;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ModelListenerAdaptKt {
    public static final IEffectPlatformBaseListener<String[]> toKNListener(final IFetchModelListener iFetchModelListener) {
        if (iFetchModelListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<String[]>() { // from class: com.ss.android.ugc.effectmanager.knadapt.ModelListenerAdaptKt.toKNListener.1
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onSuccess(String[] response) {
                Intrinsics.checkNotNullParameter(response, "response");
                iFetchModelListener.onSuccess(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(String[] strArr, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                iFetchModelListener.onFailed(ListenerAdaptExtKt.toOldExceptionResult(exception).getException());
            }
        };
    }

    public static final InterfaceC2316071FeU toKNListener(final ModelEventListener modelEventListener) {
        if (modelEventListener == null) {
            return null;
        }
        return new InterfaceC2316071FeU() { // from class: com.ss.android.ugc.effectmanager.knadapt.ModelListenerAdaptKt.toKNListener.2
            public void onModelDownloadStart(Effect effect, ModelInfo info) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(info, "info");
                modelEventListener.onModelDownloadStart(DataExchangeUtil.INSTANCE.wrap(effect), new com.ss.android.ugc.effectmanager.model.ModelInfo(info));
            }

            @Override // X.InterfaceC2316071FeU
            public void onModelNotFound(Effect effect, Exception e) {
                Effect effectWrap;
                Intrinsics.checkNotNullParameter(e, "e");
                ModelEventListener modelEventListener2 = modelEventListener;
                if (effect == null) {
                    effectWrap = null;
                } else {
                    effectWrap = DataExchangeUtil.INSTANCE.wrap(effect);
                }
                modelEventListener2.onModelNotFound(effectWrap, e);
            }

            public void onModelDownloadError(Effect effect, ModelInfo info, Exception e) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(e, "e");
                modelEventListener.onModelDownloadError(DataExchangeUtil.INSTANCE.wrap(effect), new com.ss.android.ugc.effectmanager.model.ModelInfo(info), e);
            }

            public void onModelDownloadSuccess(Effect effect, ModelInfo info, long j) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(info, "info");
                modelEventListener.onModelDownloadSuccess(DataExchangeUtil.INSTANCE.wrap(effect), new com.ss.android.ugc.effectmanager.model.ModelInfo(info), j);
            }

            public void onFetchModelList(boolean z, String str, long j, String str2) {
                modelEventListener.onFetchModelList(z, str, j, str2);
            }
        };
    }
}

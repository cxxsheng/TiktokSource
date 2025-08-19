package com.ss.android.ugc.effectmanager;

import com.ss.android.ugc.effectmanager.knadapt.ListenerAdaptExtKt;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class IFetchResourceListenerKt {
    public static final IEffectPlatformBaseListener<Long> toKNListener(final IFetchResourceListener iFetchResourceListener) {
        if (iFetchResourceListener == null) {
            return null;
        }
        return new IEffectPlatformBaseListener<Long>() { // from class: com.ss.android.ugc.effectmanager.IFetchResourceListenerKt.toKNListener.1
            public void onSuccess(long j) {
                iFetchResourceListener.onSuccess(j);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* bridge */ /* synthetic */ void onSuccess(Long l) {
                onSuccess(l.longValue());
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public void onFail(Long l, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                IFetchResourceListener iFetchResourceListener2 = iFetchResourceListener;
                Exception exception2 = ListenerAdaptExtKt.toOldExceptionResult(exception).getException();
                Intrinsics.checkNotNullExpressionValue(exception2, "exception.toOldExceptionResult().exception");
                iFetchResourceListener2.onFailure(exception2);
            }
        };
    }
}

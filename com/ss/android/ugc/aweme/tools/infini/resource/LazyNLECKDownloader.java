package com.ss.android.ugc.aweme.tools.infini.resource;

import X.C0GU1;
import X.InterfaceC708840RkV;
import X.InterfaceC708860RkX;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LazyNLECKDownloader implements InterfaceC708860RkX {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(803));

    @Override // X.InterfaceC708860RkX
    public final void LIZ(String str, final InterfaceC708840RkV interfaceC708840RkV) {
        if (str == null) {
            interfaceC708840RkV.onFailure(new RuntimeException("resource id is null"));
        } else {
            ((C0GU1) this.LIZ.getValue()).LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str), true, null, new IFetchEffectListListener() { // from class: X.0RkW
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    InterfaceC708840RkV interfaceC708840RkV2 = interfaceC708840RkV;
                    if (interfaceC708840RkV2 != null) {
                        interfaceC708840RkV2.onFailure(e.getException());
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> response = list;
                    Intrinsics.checkNotNullParameter(response, "response");
                    InterfaceC708840RkV interfaceC708840RkV2 = interfaceC708840RkV;
                    if (interfaceC708840RkV2 != null) {
                        interfaceC708840RkV2.onSuccess(((Effect) CollectionsKt___CollectionsKt.first((List) response)).getUnzipPath(), false);
                    }
                }
            });
        }
    }
}

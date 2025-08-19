package com.ss.android.ugc.aweme.generalpost.loading;

import X.C0LCI;
import X.C2274291DtI;
import X.C505250Jku;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public /* synthetic */ class GeneralPostLoadingComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public GeneralPostLoadingComponent$sceneActions$1$2(Object obj) {
        super(0, obj, GeneralPostLoadingComponent.class, "retry", "retry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        GeneralPostLoadingComponent generalPostLoadingComponent = (GeneralPostLoadingComponent) this.receiver;
        generalPostLoadingComponent.getClass();
        String str = C505250Jku.LIZJ;
        if (str != null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().runSchema(C2274291DtI.LJ(generalPostLoadingComponent), generalPostLoadingComponent.t0().LIZJ, str, true);
            return;
        }
        C0LCI.LIZ("retrySchema is null");
        CreativeStyleToastFactory.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), "出了点问题，请稍后重试");
        C2274291DtI.LJ(generalPostLoadingComponent).finish();
    }
}

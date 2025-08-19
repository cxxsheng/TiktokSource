package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C914700Znl;
import Y.AConsumerS105S0100000_18;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewCoverTextRootComponent$sceneActions$1$3(Object obj) {
        super(0, obj, NewCoverTextRootComponent.class, "requestTextHistoryTemplateList", "requestTextHistoryTemplateList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        newCoverTextRootComponent.getClass();
        Lazy lazy = TemplatePanelApi.LIZ;
        TemplatePanelApi.LIZIZ(true).retryWhen(new C914700Znl()).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS913S0100000_29(newCoverTextRootComponent, 717), 51), new AConsumerS105S0100000_18((Function1) new ALambdaS893S0100000_9(newCoverTextRootComponent, 785), 51));
    }
}

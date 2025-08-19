package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.InterfaceC1374030lkc;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$33 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$33(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "requestSubtitleByLanguage", "requestSubtitleByLanguage(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        final NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.Q0().cs(newInfiniSubtitleViewComponent.getState().LJIJJ, p0, new InterfaceC1374030lkc() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent$requestSubtitleByLanguage$1
            @Override // X.InterfaceC1374030lkc
            public final void LIZIZ() {
                newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(393));
            }

            @Override // X.InterfaceC1374030lkc
            public final void LIZ(ArrayList<UtteranceWithWords> subtitles) {
                Intrinsics.checkNotNullParameter(subtitles, "subtitles");
                NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2 = newInfiniSubtitleViewComponent;
                newInfiniSubtitleViewComponent2.g = true;
                newInfiniSubtitleViewComponent2.setState(new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent2, 1071));
                newInfiniSubtitleViewComponent.d1();
            }

            @Override // X.InterfaceC1374030lkc
            public final void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(392));
            }
        });
    }
}

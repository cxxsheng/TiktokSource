package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C1371710lgs;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$62 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$62(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "recognizeEmptyForPreSelect", "recognizeEmptyForPreSelect()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        if (newInfiniSubtitleViewComponent.getState().LJIJJ == SlotsType.ORIGINAL) {
            str = "没有识别到原声字幕内容";
        } else {
            str = "没有识别到音乐字幕内容";
        }
        CreativeStyleToastFactory.LIZJ(newInfiniSubtitleViewComponent.P0().getActivity(), str);
        newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(376));
        int i = C1371710lgs.LIZ[newInfiniSubtitleViewComponent.getState().LJIJJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (newInfiniSubtitleViewComponent.getState().LJIL) {
                    newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(379));
                    newInfiniSubtitleViewComponent.t0("fail");
                    return;
                } else {
                    newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(380));
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        if (newInfiniSubtitleViewComponent.getState().LJJ) {
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(377));
            newInfiniSubtitleViewComponent.t0("fail");
        } else {
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(378));
        }
    }
}

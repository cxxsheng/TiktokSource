package com.ss.android.ugc.aweme.tools.infini.bottombar;

import X.C2274291DtI;
import X.C680160QfL;
import X.C694510R5y;
import X.C759160TjT;
import X.InterfaceC740260Su5;
import X.InterfaceC762920TpX;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$7(Object obj) {
        super(0, obj, InfiniMomentStyleBottomBarComponent.class, "onBottomSaveLocalClick", "onBottomSaveLocalClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Boolean boolValueOf;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        C680160QfL c680160QfL = infiniMomentStyleBottomBarComponent.p;
        KProperty<?>[] kPropertyArr = InfiniMomentStyleBottomBarComponent.u;
        InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) c680160QfL.getValue(infiniMomentStyleBottomBarComponent, kPropertyArr[9]);
        if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(infiniMomentStyleBottomBarComponent), "模板应用中，此功能不可使用");
        } else {
            ((InterfaceC762920TpX) infiniMomentStyleBottomBarComponent.n.getValue(infiniMomentStyleBottomBarComponent, kPropertyArr[7])).t80(9, null);
        }
    }
}

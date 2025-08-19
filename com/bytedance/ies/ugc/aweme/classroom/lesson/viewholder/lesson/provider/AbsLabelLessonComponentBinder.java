package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider;

import X.C845450WzM;
import X.C845470WzO;
import X.InterfaceC845440WzL;
import X.InterfaceC845500WzR;
import android.widget.ImageView;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public abstract class AbsLabelLessonComponentBinder extends DefaultLessonComponentBinder implements InterfaceC845440WzL {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLabelLessonComponentBinder(LessonState s, C845470WzO c) {
        super(s, c);
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(c, "c");
    }

    @Override // X.InterfaceC845440WzL
    public final void LIZLLL(KProperty1<InterfaceC845500WzR, ? extends ImageView> view, KProperty1<LessonState, ? extends LessonStatus> lessonLabel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lessonLabel, "lessonLabel");
        if (this.LIZIZ.LIZJ()) {
            return;
        }
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS493S0200000_20((KProperty1) lessonLabel, this, 12));
        c845450WzM.LIZ();
    }
}

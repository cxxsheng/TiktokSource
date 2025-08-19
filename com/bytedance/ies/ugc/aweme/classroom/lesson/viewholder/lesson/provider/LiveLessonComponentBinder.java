package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider;

import X.C845450WzM;
import X.C845470WzO;
import X.InterfaceC845420WzJ;
import X.InterfaceC845500WzR;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public final class LiveLessonComponentBinder extends AbsLabelLessonComponentBinder implements InterfaceC845420WzJ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLessonComponentBinder(LessonState s, C845470WzO c) {
        super(s, c);
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(c, "c");
    }

    @Override // X.InterfaceC845420WzJ
    public final void LJIIIZ(KProperty1<InterfaceC845500WzR, ? extends ImageView> view, KProperty1<LessonState, ? extends LessonVideoPlayState> playState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playState, "playState");
        playState.get(this.LIZ).isSelected();
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new Function1<ImageView, Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.LiveLessonComponentBinder$teacherIcon$lambda$3$$inlined$common$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
                ImageView it = imageView;
                Intrinsics.checkNotNullParameter(it, "it");
                ImageView imageView2 = it;
                imageView2.setImageResource(R.drawable.__res_0x7f081022);
                ViewExtensionsKt.LJIIIIZZ(imageView2);
                return Unit.INSTANCE;
            }
        });
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, (KProperty1) playState, 30));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, (KProperty1) playState, 29));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845420WzJ
    public final void LJIIL(KProperty1<InterfaceC845500WzR, ? extends TextView> view, KProperty1<LessonState, UserInfo> teacherInfo, KProperty1<LessonState, ? extends LessonVideoPlayState> playState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(teacherInfo, "teacherInfo");
        Intrinsics.checkNotNullParameter(playState, "playState");
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS493S0200000_20((KProperty1) teacherInfo, this, 26));
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, (KProperty1) playState, 28));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, (KProperty1) playState, 27));
        }
        c845450WzM.LIZ();
    }
}

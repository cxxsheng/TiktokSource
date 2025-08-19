package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider;

import X.C829390WYs;
import X.C842950WvK;
import X.C845450WzM;
import X.C845480WzP;
import X.InterfaceC844280WxT;
import X.InterfaceC845300Wz7;
import X.InterfaceC845510WzS;
import X.InterfaceC845540WzV;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S0010000_4;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public final class DefaultLessonCategoryComponentBinder implements InterfaceC845300Wz7 {
    public LessonCategoryState LIZ;
    public final InterfaceC845540WzV LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC845240Wz1
    public final InterfaceC844280WxT getState() {
        return this.LIZ;
    }

    @Override // X.InterfaceC845240Wz1
    public final void LJFF(InterfaceC844280WxT interfaceC844280WxT) {
        LessonCategoryState lessonCategoryState = (LessonCategoryState) interfaceC844280WxT;
        Intrinsics.checkNotNullParameter(lessonCategoryState, "<set-?>");
        this.LIZ = lessonCategoryState;
    }

    @Override // X.InterfaceC845300Wz7
    public final void LIZ(KProperty1<LessonCategoryState, Boolean> isCurrent) {
        Intrinsics.checkNotNullParameter(isCurrent, "isCurrent");
        boolean zBooleanValue = isCurrent.get(this.LIZ).booleanValue();
        if (!this.LIZIZ.LIZIZ()) {
            C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonCategoryComponentBinder$rootBackground$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC845510WzS) obj).getRootView();
                }
            });
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS904S0100000_20(c845450WzM, 70));
            if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
                c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS90S0110000_20(zBooleanValue, c845450WzM, 0));
            }
            if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
                c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS15S0010000_4(zBooleanValue, 0));
            }
            c845450WzM.LIZ();
        }
    }

    @Override // X.InterfaceC845290Wz6
    public final void LIZIZ(PropertyReference1Impl view, final PropertyReference1Impl content) {
        final float f;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!this.LIZIZ.LJIIJJI() && !this.LIZIZ.LJFF()) {
            f = 1.0f;
        } else {
            f = 0.9f;
        }
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new Function1<DuxTextView, Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonCategoryComponentBinder$title$lambda$5$$inlined$common$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DuxTextView duxTextView) {
                DuxTextView it = duxTextView;
                Intrinsics.checkNotNullParameter(it, "it");
                DuxTextView duxTextView2 = it;
                duxTextView2.setText((CharSequence) content.get(this.LIZ));
                duxTextView2.setTextColor(C842950WvK.LIZ(f, this.LIZJ));
                C829390WYs.LIZ(duxTextView2, true);
                return Unit.INSTANCE;
            }
        });
        c845450WzM.LIZ();
    }

    public DefaultLessonCategoryComponentBinder(LessonCategoryState state, C845480WzP container) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = state;
        this.LIZIZ = container;
        if (container.LIZJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.ConstTextInverse);
        } else if (container.LJ) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.TextReverse);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.ConstBGInverse);
        }
        this.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
    }
}

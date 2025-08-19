package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider;

import X.C845280Wz5;
import X.C845320Wz9;
import X.C845450WzM;
import X.InterfaceC844280WxT;
import X.InterfaceC845340WzB;
import X.InterfaceC845510WzS;
import X.InterfaceC845550WzW;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS366S0000000_13;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public class DefaultNoMoreLessonComponentBinder implements InterfaceC845340WzB {
    public C845280Wz5 LIZ;
    public final InterfaceC845550WzW LIZIZ;
    public final int LIZJ;

    public Integer LJIILLIIL() {
        return null;
    }

    public int LJIIZILJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC845240Wz1
    public final InterfaceC844280WxT getState() {
        return this.LIZ;
    }

    @Override // X.InterfaceC845340WzB
    public final void LJIIJJI() {
        DefaultNoMoreLessonComponentBinder$rootBackground$1 defaultNoMoreLessonComponentBinder$rootBackground$1 = new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultNoMoreLessonComponentBinder$rootBackground$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845510WzS) obj).getRootView();
            }
        };
        Integer numLJIILLIIL = LJIILLIIL();
        if (numLJIILLIIL != null) {
            ((View) defaultNoMoreLessonComponentBinder$rootBackground$1.get(this.LIZIZ)).setBackgroundResource(numLJIILLIIL.intValue());
        }
    }

    @Override // X.InterfaceC845240Wz1
    public final void LJFF(InterfaceC844280WxT interfaceC844280WxT) {
        C845280Wz5 c845280Wz5 = (C845280Wz5) interfaceC844280WxT;
        Intrinsics.checkNotNullParameter(c845280Wz5, "<set-?>");
        this.LIZ = c845280Wz5;
    }

    public DefaultNoMoreLessonComponentBinder(C845280Wz5 state, C845320Wz9 container) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = state;
        this.LIZIZ = container;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.__res_0x7f060750);
    }

    @Override // X.InterfaceC845290Wz6
    public final void LIZIZ(PropertyReference1Impl view, PropertyReference1Impl content) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(content, "content");
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS493S0200000_20(this, content, 25));
        if (c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS904S0100000_20(this, 73));
        }
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS366S0000000_13(1));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS366S0000000_13(0));
        }
        c845450WzM.LIZ();
    }
}

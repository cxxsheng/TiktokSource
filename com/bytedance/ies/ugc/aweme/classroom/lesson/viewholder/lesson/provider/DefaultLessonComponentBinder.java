package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider;

import X.C04C1;
import X.C829390WYs;
import X.C845450WzM;
import X.C845470WzO;
import X.InterfaceC844280WxT;
import X.InterfaceC845410WzI;
import X.InterfaceC845500WzR;
import X.InterfaceC845510WzS;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS15S0010000_4;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS98S0400000_20;
import kotlin.jvm.internal.ALambdaS9S0120000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public class DefaultLessonComponentBinder implements InterfaceC845410WzI {
    public LessonState LIZ;
    public final InterfaceC845500WzR LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;

    public int LJIILLIIL() {
        return this.LIZLLL;
    }

    public String LJIIZILJ() {
        return this.LJII;
    }

    public int LJIJ() {
        return this.LJFF;
    }

    public int LJIJI() {
        return this.LJI;
    }

    public int LJIJJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC845240Wz1
    public final /* bridge */ /* synthetic */ InterfaceC844280WxT getState() {
        return this.LIZ;
    }

    @Override // X.InterfaceC845240Wz1
    public final /* bridge */ /* synthetic */ void LJFF(InterfaceC844280WxT interfaceC844280WxT) {
        this.LIZ = (LessonState) interfaceC844280WxT;
    }

    @Override // X.InterfaceC845410WzI
    public final void LIZ(KProperty1<LessonState, ? extends LessonVideoPlayState> playState) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder$rootBackground$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845510WzS) obj).getRootView();
            }
        });
        if (c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS493S0200000_20(this, playState, 21));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845410WzI
    public final void LJIILJJIL(KProperty1<LessonState, ? extends LessonStatus> lessonStatus) {
        boolean z;
        Intrinsics.checkNotNullParameter(lessonStatus, "lessonStatus");
        if (lessonStatus.get(this.LIZ).getLessonType() == LessonType.LiveLesson) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC845500WzR interfaceC845500WzR = this.LIZIZ;
        ImageView imageViewLJI = interfaceC845500WzR.LJI();
        if (imageViewLJI != null) {
            C829390WYs.LIZIZ(imageViewLJI, z);
        }
        ImageView imageViewLJIIIIZZ = interfaceC845500WzR.LJIIIIZZ();
        if (imageViewLJIIIIZZ != null) {
            C829390WYs.LIZIZ(imageViewLJIIIIZZ, z);
        }
        TextView textViewLJIIL = interfaceC845500WzR.LJIIL();
        if (textViewLJIIL != null) {
            C829390WYs.LIZIZ(textViewLJIIL, z);
        }
    }

    @Override // X.InterfaceC845410WzI
    public final void LIZJ(KProperty1<LessonState, ? extends Number> sequence) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        int iIntValue = sequence.get(this.LIZ).intValue();
        if (this.LIZIZ.LIZJ()) {
            View rootView = this.LIZIZ.getRootView();
            ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iIntValue == 1) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                marginLayoutParams.setMarginStart(iRoundToInt);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // X.InterfaceC845410WzI
    public final void LJ(KProperty1<InterfaceC845500WzR, ? extends View> mask, KProperty1<LessonState, ? extends LessonStatus> lessonStatus) {
        boolean z;
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(lessonStatus, "lessonStatus");
        if (lessonStatus.get(this.LIZ) == LessonStatus.LIVE_FINISH) {
            z = true;
        } else {
            z = false;
        }
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, mask);
        if (!c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS15S0010000_4(z, 1));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845410WzI
    public final void LJIIJ(KProperty1<InterfaceC845500WzR, ? extends LottieAnimationView> view, KProperty1<LessonState, ? extends LessonVideoPlayState> playState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playState, "playState");
        LessonVideoPlayState lessonVideoPlayState = playState.get(this.LIZ);
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS493S0200000_20(lessonVideoPlayState, this, 20));
        c845450WzM.LIZ();
    }

    public DefaultLessonComponentBinder(LessonState state, C845470WzO container) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = state;
        this.LIZIZ = container;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.ConstTextInverse);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.TextReverse);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(container.LIZ.getContext(), R.color.__res_0x7f060156);
        this.LJFF = R.drawable.__res_0x7f080feb;
        this.LJI = R.drawable.__res_0x7f080fed;
        this.LJII = "player_anim/classroom_lesson_video_playing_pink.json";
    }

    public final CharSequence LJJ(int i, String str) {
        if (i == 0) {
            return str;
        }
        String string = this.LIZIZ.getRootView().getContext().getString(R.string.__res_0x7f111450);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int length = string.length();
        int length2 = string.length() + length;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string);
        sb.append(str);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        if (spannableString.length() > string.length()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C04C1(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), length, length2, 33);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(this.LIZIZ.getRootView().getContext(), i), 0, length, 33);
        return spannableString;
    }

    @Override // X.InterfaceC845290Wz6
    public final void LIZIZ(PropertyReference1Impl view, PropertyReference1Impl content) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(content, "content");
        String str = (String) content.get(this.LIZ);
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS145S1100000_20(str, this, 0));
        if (c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS145S1100000_20(this, str, 1));
        }
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS904S0100000_20(this, 72));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS904S0100000_20(this, 71));
        }
        c845450WzM.LIZ();
    }

    public static Object LJIJJLI(LessonVideoPlayState lessonVideoPlayState, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(lessonVideoPlayState, "<this>");
        if (!lessonVideoPlayState.isSelected()) {
            return obj2;
        }
        return obj;
    }

    public final <T> T LJIL(KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty1, T t2, T t3) {
        Intrinsics.checkNotNullParameter(kProperty1, "<this>");
        return (T) LJIJJLI(kProperty1.get(this.LIZ), t2, t3);
    }

    @Override // X.InterfaceC845410WzI
    public final void LJIIIIZZ(KProperty1<InterfaceC845500WzR, ? extends View> view, KProperty1<LessonState, ? extends LessonTrialType> trialType, KProperty1<LessonState, ? extends LessonStatus> lessonStatus) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(trialType, "trialType");
        Intrinsics.checkNotNullParameter(lessonStatus, "lessonStatus");
        LessonTrialType lessonTrialType = trialType.get(this.LIZ);
        boolean z2 = true;
        if (lessonStatus.get(this.LIZ).getLessonType() == LessonType.VideoLesson) {
            z = true;
        } else {
            z = false;
        }
        if (lessonStatus.get(this.LIZ) != LessonStatus.LIVE_FINISH) {
            z2 = false;
        }
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        if (!c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS9S0120000_20(z, lessonTrialType, z2, 1));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845410WzI
    public final void LJIILIIL(KProperty1<InterfaceC845500WzR, ? extends ImageView> view, KProperty1<LessonState, ? extends LessonVideoPlayState> playState, KProperty1<LessonState, ? extends LessonStatus> type) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(type, "type");
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS493S0200000_20((KProperty1) type, this, 15));
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 17));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 16));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845410WzI
    public final void LJII(KProperty1<InterfaceC845500WzR, ? extends TextView> view, final KProperty1<LessonState, ? extends LessonVideoPlayState> playState, KProperty1<LessonState, ? extends Number> sequence) {
        final boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        if (playState.get(this.LIZ).isSelected() && !this.LIZIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        final String string = sequence.get(this.LIZ).toString();
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new Function1<TextView, Unit>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder$sequence$lambda$8$$inlined$common$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
                TextView it = textView;
                Intrinsics.checkNotNullParameter(it, "it");
                TextView textView2 = it;
                textView2.setText(string);
                if (z) {
                    ViewExtensionsKt.LJII(textView2);
                } else {
                    ViewExtensionsKt.LJIIIIZZ(textView2);
                }
                C829390WYs.LIZ(textView2, ((LessonVideoPlayState) playState.get(this.LIZ)).isSelected());
                return Unit.INSTANCE;
            }
        });
        if (c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.MIDDLE, new ALambdaS493S0200000_20(this, playState, 23));
        }
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 24));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 22));
        }
        c845450WzM.LIZ();
    }

    @Override // X.InterfaceC845410WzI
    public final void LJI(KProperty1<InterfaceC845500WzR, ? extends TextView> view, KProperty1<LessonState, ? extends LessonVideoPlayState> playState, KProperty1<LessonState, ? extends Number> timeInfo, KProperty1<LessonState, ? extends LessonStatus> lessonType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
        Intrinsics.checkNotNullParameter(lessonType, "lessonType");
        C845450WzM c845450WzM = new C845450WzM(this.LIZIZ, view);
        c845450WzM.LIZIZ.LIZ(Composer.TaskType.SPECIAL, new ALambdaS98S0400000_20(lessonType, this, timeInfo, playState, 0));
        if (!c845450WzM.LIZ.LIZJ() && !c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LJFF()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 14));
        }
        if (c845450WzM.LIZ.LJIIJJI() && !c845450WzM.LIZ.LIZJ()) {
            c845450WzM.LIZIZ.LIZ(Composer.TaskType.COMMON, new ALambdaS493S0200000_20(this, playState, 13));
        }
        c845450WzM.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007d  */
    @Override // X.InterfaceC845410WzI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(kotlin.reflect.KProperty1<X.InterfaceC845500WzR, ? extends android.widget.TextView> r15, final kotlin.reflect.KProperty1<com.bytedance.ies.ugc.aweme.classroom.model.LessonState, ? extends com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState> r16, final kotlin.reflect.KProperty1<com.bytedance.ies.ugc.aweme.classroom.model.LessonState, ? extends com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus> r17, final kotlin.reflect.KProperty1<com.bytedance.ies.ugc.aweme.classroom.model.LessonState, java.lang.Integer> r18, kotlin.reflect.KProperty1<com.bytedance.ies.ugc.aweme.classroom.model.LessonState, com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo> r19, kotlin.reflect.KProperty1<com.bytedance.ies.ugc.aweme.classroom.model.LessonState, ? extends com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType> r20) {
        /*
            r14 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "playState"
            r6 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "lessonStatus"
            r10 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "studyStatus"
            r13 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "videoInfo"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "trialType"
            r4 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r7 = r14
            com.bytedance.ies.ugc.aweme.classroom.model.LessonState r0 = r7.LIZ
            java.lang.Object r11 = r4.get(r0)
            com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType r11 = (com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType) r11
            com.bytedance.ies.ugc.aweme.classroom.model.LessonState r0 = r7.LIZ
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo r0 = (com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo) r0
            if (r0 == 0) goto Ldd
            double r0 = r0.getDuration()
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 * r2
            long r2 = (long) r0
            java.lang.Long r12 = java.lang.Long.valueOf(r2)
        L48:
            com.bytedance.ies.ugc.aweme.classroom.model.LessonState r0 = r7.LIZ
            java.lang.Object r2 = r4.get(r0)
            com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType r2 = (com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType) r2
            com.bytedance.ies.ugc.aweme.classroom.model.LessonState r0 = r7.LIZ
            java.lang.Object r0 = r10.get(r0)
            com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus r0 = (com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus) r0
            com.bytedance.classroom.classroom_base.tools.constant.LessonType r1 = r0.getLessonType()
            com.bytedance.classroom.classroom_base.tools.constant.LessonType r0 = com.bytedance.classroom.classroom_base.tools.constant.LessonType.LiveLesson
            if (r1 != r0) goto Ld2
            r9 = 1
        L61:
            r8 = 0
        L62:
            X.0WzM r4 = new X.0WzM
            X.0WzR r0 = r7.LIZIZ
            r4.<init>(r0, r15)
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer<CV extends X.0WzS, V extends android.view.View, P extends kotlin.reflect.KProperty1<CV, ? extends V>> r1 = r4.LIZIZ
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer$TaskType r0 = com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer.TaskType.SPECIAL
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder$lessonStatus$lambda$22$$inlined$common$1 r5 = new com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder$lessonStatus$lambda$22$$inlined$common$1
            r5.<init>()
            r1.LIZ(r0, r5)
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L8a
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer<CV extends X.0WzS, V extends android.view.View, P extends kotlin.reflect.KProperty1<CV, ? extends V>> r3 = r4.LIZIZ
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer$TaskType r2 = com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer.TaskType.MIDDLE
            kotlin.jvm.internal.ALambdaS243S0300000_20 r1 = new kotlin.jvm.internal.ALambdaS243S0300000_20
            r0 = 2
            r1.<init>(r7, r6, r11, r0)
            r3.LIZ(r2, r1)
        L8a:
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto Lb0
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LJIIJJI()
            if (r0 != 0) goto Lb0
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LJFF()
            if (r0 != 0) goto Lb0
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer<CV extends X.0WzS, V extends android.view.View, P extends kotlin.reflect.KProperty1<CV, ? extends V>> r3 = r4.LIZIZ
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer$TaskType r2 = com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer.TaskType.COMMON
            kotlin.jvm.internal.ALambdaS493S0200000_20 r1 = new kotlin.jvm.internal.ALambdaS493S0200000_20
            r0 = 19
            r1.<init>(r7, r6, r0)
            r3.LIZ(r2, r1)
        Lb0:
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LJIIJJI()
            if (r0 == 0) goto Lce
            CV extends X.0WzS r0 = r4.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto Lce
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer<CV extends X.0WzS, V extends android.view.View, P extends kotlin.reflect.KProperty1<CV, ? extends V>> r3 = r4.LIZIZ
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer$TaskType r2 = com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.abs.Composer.TaskType.COMMON
            kotlin.jvm.internal.ALambdaS493S0200000_20 r1 = new kotlin.jvm.internal.ALambdaS493S0200000_20
            r0 = 18
            r1.<init>(r7, r6, r0)
            r3.LIZ(r2, r1)
        Lce:
            r4.LIZ()
            return
        Ld2:
            r9 = 0
            if (r2 == 0) goto L61
            boolean r0 = r2.disallowTrial()
            if (r0 == 0) goto L61
            r8 = 1
            goto L62
        Ldd:
            r12 = 0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder.LJIILL(kotlin.reflect.KProperty1, kotlin.reflect.KProperty1, kotlin.reflect.KProperty1, kotlin.reflect.KProperty1, kotlin.reflect.KProperty1, kotlin.reflect.KProperty1):void");
    }
}

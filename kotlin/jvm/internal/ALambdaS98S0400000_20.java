package kotlin.jvm.internal;

import X.C0LWW;
import X.C829390WYs;
import X.C840670Wre;
import X.C841570Wt6;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public class ALambdaS98S0400000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, android.view.View, android.widget.TextView, com.bytedance.dux.text.DuxTextView] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S0400000_20 aLambdaS98S0400000_20, Object obj) {
        String str;
        C840670Wre c840670Wre;
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        ?? duxTextView = new DuxTextView((Context) aLambdaS98S0400000_20.l0, null, 0);
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS98S0400000_20.l2;
        Context context = (Context) aLambdaS98S0400000_20.l0;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS98S0400000_20.l1;
        LPPSubtitleModule lPPSubtitleModule = (LPPSubtitleModule) aLambdaS98S0400000_20.l3;
        objectRef.element = duxTextView;
        duxTextView.setGravity(8388613);
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        C841570Wt6 c841570Wt6 = SubtitleAndTranslationExp.LIZ;
        int i = intRef.element;
        Map map = (Map) SubtitleAndTranslationExp.LIZLLL.getValue();
        if (map != null && (c840670Wre = (C840670Wre) map.get(Integer.valueOf(i))) != null) {
            str = c840670Wre.LIZLLL;
        } else {
            str = null;
        }
        duxTextView.setText(str);
        if (lPPSubtitleModule.LJIL().LIZ() && !lPPSubtitleModule.LJIL().H0.LIZIZ()) {
            LongPressPanelUtils.LIZ.getClass();
            LongPressPanelUtils.LJIILLIIL(duxTextView, null);
        }
        customTail.addView(duxTextView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S0400000_20 aLambdaS98S0400000_20, Object obj) {
        String strLIZ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        if (((LessonStatus) ((KProperty1) aLambdaS98S0400000_20.l0).get(((DefaultLessonComponentBinder) aLambdaS98S0400000_20.l3).LIZ)).getLessonType() == LessonType.LiveLesson) {
            strLIZ = new SimpleDateFormat("yy.MM.dd HH:mm", Locale.CHINA).format(new Date(((Number) ((KProperty1) aLambdaS98S0400000_20.l2).get(((DefaultLessonComponentBinder) aLambdaS98S0400000_20.l3).LIZ)).longValue() * 1000));
            Intrinsics.checkNotNullExpressionValue(strLIZ, "format(...)");
        } else {
            strLIZ = C0LWW.LIZ((long) (((Number) ((KProperty1) aLambdaS98S0400000_20.l2).get(((DefaultLessonComponentBinder) aLambdaS98S0400000_20.l3).LIZ)).doubleValue() * 1000.0d));
        }
        textView.setText(strLIZ);
        C829390WYs.LIZ(textView, ((LessonVideoPlayState) ((KProperty1) aLambdaS98S0400000_20.l1).get(((DefaultLessonComponentBinder) aLambdaS98S0400000_20.l3).LIZ)).isSelected());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0400000_20(KProperty1 kProperty1, DefaultLessonComponentBinder defaultLessonComponentBinder, KProperty1 kProperty12, KProperty1 kProperty13, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l3 = defaultLessonComponentBinder;
        this.l2 = kProperty12;
        this.l1 = kProperty13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S0400000_20(Context context, Context context2, Ref.ObjectRef<DuxTextView> objectRef, Ref.IntRef intRef, LPPSubtitleModule lPPSubtitleModule) {
        super(1);
        this.$t = lPPSubtitleModule;
        this.l0 = context;
        this.l2 = context2;
        this.l1 = objectRef;
        this.l3 = intRef;
    }
}

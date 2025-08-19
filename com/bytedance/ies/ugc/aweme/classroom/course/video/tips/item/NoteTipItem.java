package com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item;

import X.AbstractC843550WwI;
import X.C398440Fd1;
import X.C842540Wuf;
import X.C842950WvK;
import X.C843510WwE;
import X.C843710WwY;
import X.ViewOnClickListenerC843560WwJ;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.NoteForecast;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.VideoTipsViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class NoteTipItem extends AbstractC843550WwI {
    public boolean LJ;
    public final ViewModelLazy LJFF;
    public final ViewModelLazy LJI;
    public final Lazy LJII;

    @Override // X.AbstractC843550WwI
    public final void LJ() {
        LIZIZ().kl1(TipType.FORECAST);
        this.LJ = true;
    }

    @Override // X.AbstractC843550WwI
    public final LongRange LJII(long j) {
        AwemeLessonNoteInfo noteInfo;
        List<NoteForecast> forecasts;
        NoteForecast noteForecast;
        LessonState currentLesson = ((ClassroomPageState) ((BaseStateViewModel) this.LIZJ.getValue()).hl1()).getCurrentLesson();
        if (currentLesson != null && (noteInfo = currentLesson.getNoteInfo()) != null && (forecasts = noteInfo.getForecasts()) != null && (noteForecast = (NoteForecast) CollectionsKt___CollectionsKt.firstOrNull((List) forecasts)) != null) {
            long offset = noteForecast.getOffset() * 1000;
            return new LongRange(offset - 3000, offset);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTipItem(QContext qContext) {
        super(qContext);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LJ = true;
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(62);
        int i = 0;
        this.LJFF = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20((AbstractC843550WwI) this, 126), aFLambdaS318S0000000_20, i);
        this.LJI = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((AbstractC843550WwI) this, 126), aFLambdaS318S0000000_20, i);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 128));
    }

    @Override // X.AbstractC843550WwI
    public final void LJFF(long j, long j2) throws JSONException {
        AwemeLessonNoteInfo noteInfo;
        List<NoteForecast> forecasts;
        NoteForecast noteForecast;
        String strValueOf;
        Object next;
        LessonState currentLesson = ((ClassroomPageState) ((BaseStateViewModel) this.LIZJ.getValue()).hl1()).getCurrentLesson();
        if (currentLesson != null && (noteInfo = currentLesson.getNoteInfo()) != null && (forecasts = noteInfo.getForecasts()) != null && (noteForecast = (NoteForecast) CollectionsKt___CollectionsKt.firstOrNull((List) forecasts)) != null) {
            FragmentActivity activity = this.LIZ.activity();
            Intrinsics.checkNotNullParameter(activity, "activity");
            List<Fragment> fragments = activity.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (!fragments.isEmpty()) {
                Iterator<T> it = fragments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(NoteContainerDialogFragment.class, next.getClass()) || NoteContainerDialogFragment.class.isAssignableFrom(next.getClass())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Fragment fragment = (Fragment) next;
                if (fragment != null) {
                    if (fragment instanceof NoteContainerDialogFragment) {
                        return;
                    }
                } else {
                    for (Fragment fragment2 : fragments) {
                        Intrinsics.checkNotNull(fragment2);
                        if (C842540Wuf.LIZJ(NoteContainerDialogFragment.class, fragment2) != null) {
                            return;
                        }
                    }
                }
            }
            if (this.LJ) {
                C398440Fd1.LIZ("show", ((C843710WwY) this.LIZLLL.getValue()).Zk1());
            }
            long offset = noteForecast.getOffset() * 1000;
            VideoTipsViewModel videoTipsViewModelLIZIZ = LIZIZ();
            long j3 = offset - j;
            if (noteForecast.getNumUsers() >= 100) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(noteForecast.getNumUsers());
            }
            final FragmentActivity fragmentActivityActivity = this.LIZ.activity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("重点片段");
            sb.append((int) Math.ceil(j3 / 1000.0d));
            sb.append("s后到达，");
            sb.append(strValueOf);
            sb.append("人在此记笔记");
            String strRelease = StringBuilderCache.release(sb);
            final ViewOnClickListenerC843560WwJ viewOnClickListenerC843560WwJ = (ViewOnClickListenerC843560WwJ) this.LJII.getValue();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawableLIZLLL = C842950WvK.LIZLLL(fragmentActivityActivity, R.drawable.__res_0x7f081025);
            if (drawableLIZLLL != null) {
                drawableLIZLLL.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("[image]", new CenterImageSpan(drawableLIZLLL)));
            }
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("  ", new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ(strRelease, new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f060095))));
            float f = 10;
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("  ", new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("|", new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("  ", new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
            spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("查看", new AbsoluteSizeSpan(iRoundToInt), new StyleSpan(1), new ClickableSpan() { // from class: X.0Luo
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    viewOnClickListenerC843560WwJ.onClick(widget);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.ConstTextInverse));
                    ds.setUnderlineText(false);
                }
            }));
            videoTipsViewModelLIZIZ.ml1(SpannedString.valueOf(spannableStringBuilder), TipType.FORECAST, null, C843510WwE.LIZ, R.drawable.__res_0x7f081002, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}

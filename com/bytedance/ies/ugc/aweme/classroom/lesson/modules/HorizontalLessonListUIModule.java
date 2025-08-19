package com.bytedance.ies.ugc.aweme.classroom.lesson.modules;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.HorizontalLessonListPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HorizontalLessonListUIModule extends LessonBaseUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HorizontalLessonListUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new SwitchLessonListFragmentPresenter(this.a, R.id.oqf, LessonListSourceType.ONLY_LESSON, OrientationType.HALF_SCREEN, true));
        qGroupPresenter2.add(new HorizontalLessonListPresenter());
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalLessonListUIModule(Fragment attachFragment, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(attachFragment, "attachFragment");
        this.a = attachFragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0699, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

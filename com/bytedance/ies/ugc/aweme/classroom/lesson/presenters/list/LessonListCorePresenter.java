package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C373940Eeb;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LessonListCorePresenter extends AbsLessonListPresenter {
    public final AtomicBoolean v;

    public static Long B0(long j) {
        Long lValueOf = Long.valueOf(j);
        if (lValueOf.longValue() < 0) {
            return null;
        }
        return lValueOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListCorePresenter(LessonListPresenterParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.v = new AtomicBoolean(false);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter, X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new LessonListCorePresenter$doAfterRefreshSuccess$1(this, null), 7);
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new LessonListCorePresenter$doAfterRefreshSuccess$2(this, null), 7);
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new LessonListCorePresenter$observeLoading$1(this, null), 7);
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new LessonListCorePresenter$observeLoadError$1(this, null), 7);
        new ALambdaS904S0100000_20(this, 66).invoke(Boolean.valueOf(NetworkUtils.isNetworkAvailable(getQContext().context())));
    }
}

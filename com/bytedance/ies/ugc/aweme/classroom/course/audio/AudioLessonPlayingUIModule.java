package com.bytedance.ies.ugc.aweme.classroom.course.audio;

import X.AbstractC843410Ww4;
import X.C844640Wy3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.AudioLessonPlayingPresenter$subscribeCourseRequest$1$2;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class AudioLessonPlayingUIModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AudioLessonPlayingUIModule";
    }

    public AudioLessonPlayingUIModule() {
        super(R.id.ht__res_0x7f0a3671);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC843410Ww4() { // from class: X.0WtE
            @Override // X.AbstractC843410Ww4
            public final void s0(QModel qModel) {
                AbstractC374180Eez.dl1(d0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.AudioLessonPlayingPresenter$subscribeCourseRequest$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C844640Wy3) obj).LIZ;
                    }
                }, false, false, null, new AudioLessonPlayingPresenter$subscribeCourseRequest$1$2(this, null), 62);
                DraweeView draweeView = (DraweeView) getQuery().find(R.id.op8).viewNullable();
                if (draweeView != null) {
                    ((GenericDraweeHierarchy) draweeView.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d067d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

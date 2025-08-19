package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import Y.ACListenerS33S0200000_20;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class TitlePresenter extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        String title;
        UserInfo teacherInfo;
        DuxAvatar duxAvatar = (DuxAvatar) getQuery().find(R.id.z13).view();
        duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_24);
        duxAvatar.setAvatarInset(1);
        DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.oqy).view();
        LessonState lessonStateE0 = e0();
        if (lessonStateE0 == null || (title = lessonStateE0.getTitle()) == null) {
            title = "";
        }
        duxTextView.setText(title);
        LessonState lessonStateE02 = e0();
        if (lessonStateE02 != null) {
            teacherInfo = lessonStateE02.getTeacherInfo();
        } else {
            teacherInfo = null;
        }
        v0(teacherInfo);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.TitlePresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new TitlePresenter$initComponent$1$2(duxTextView, this, null), 60);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.TitlePresenter$observerLessonChange$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new TitlePresenter$observerLessonChange$1$2(this, null), 62);
    }

    public final void v0(UserInfo userInfo) {
        String avatarUrl;
        boolean z;
        String avatarUrl2;
        String userName;
        final DuxAvatar duxAvatar = (DuxAvatar) getQuery().find(R.id.z13).view();
        String userName2 = null;
        if (userInfo != null) {
            avatarUrl = userInfo.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        if (avatarUrl != null && !StringsKt__StringsKt.isBlank(avatarUrl)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            duxAvatar.setVisibility(8);
        } else {
            if (userInfo != null) {
                avatarUrl2 = userInfo.getAvatarUrl();
            } else {
                avatarUrl2 = null;
            }
            Lighten.load((Object) avatarUrl2).loadBitmap(new DummyImageLoadListener() { // from class: X.0WuU
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        duxAvatar.setVisibility(0);
                        duxAvatar.setAvatar(bitmap);
                    }
                }
            });
        }
        TextView textView = (TextView) getQuery().find(R.id.z14).viewNullable();
        View view = getQuery().find(R.id._0sd_res_0x7f0aae5c).view();
        if (userInfo != null && (userName = userInfo.getUserName()) != null && !StringsKt__StringsKt.isBlank(userName)) {
            if (textView != null) {
                textView.setVisibility(0);
                if (userInfo != null) {
                    userName2 = userInfo.getUserName();
                }
                textView.setText(userName2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0200000_20(this, userInfo, 17));
            return;
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}

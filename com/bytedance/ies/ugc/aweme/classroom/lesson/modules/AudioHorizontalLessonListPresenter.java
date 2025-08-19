package com.bytedance.ies.ugc.aweme.classroom.lesson.modules;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C842950WvK;
import X.C844640Wy3;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class AudioHorizontalLessonListPresenter extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        Context context = getQContext().context();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082a00);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            ((ImageView) getQuery().find(R.id.sj_).view()).setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        }
        TextView textView = (TextView) getQuery().find(R.id.op__res_0x7f0a6252).viewNullable();
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        }
        TextView textView2 = (TextView) getQuery().find(R.id.skb).viewNullable();
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView3 = (TextView) getQuery().find(R.id.e_u_res_0x7f0a26ab).viewNullable();
        if (textView3 != null) {
            textView3.setTextColor(C842950WvK.LIZJ(getQContext().context(), R.color.__res_0x7f060098));
        }
        AbstractC374180Eez.dl1(d0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter$initComponent$5$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844640Wy3) obj).LIZ;
            }
        }, false, false, null, new AudioHorizontalLessonListPresenter$initComponent$5$2(this, null), 62);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.sj__res_0x7f0a7a9e).view(), new ACListenerS43S0100000_6(this, 337));
    }
}

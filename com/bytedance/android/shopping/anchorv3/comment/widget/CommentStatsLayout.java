package com.bytedance.android.shopping.anchorv3.comment.widget;

import X.C0XNL;
import X.C357840Dtj;
import Y.ACListenerS54S0200000_42;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommentStatsLayout extends FrameLayout {
    public final List<TextView> a;
    public final ViewGroup b;
    public final ImageView c;
    public CommentViewModel d;
    public final VisibilityEventScrollView e;
    public Function2<? super StatTagItem, ? super Integer, Unit> f;
    public Function0<Unit> g;
    public boolean h;

    public final Function2<StatTagItem, Integer, Unit> getOnItemClickListener() {
        return this.f;
    }

    public final void setOnItemClickListener(Function2<? super StatTagItem, ? super Integer, Unit> function2) {
        this.f = function2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentStatsLayout", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentStatsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentStatsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.h = true;
        View.inflate(context, R.layout.__res_0x7f0d340e, this);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e19);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.efs);
        this.c = imageView;
        VisibilityEventScrollView visibilityEventScrollView = (VisibilityEventScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wzf);
        this.e = visibilityEventScrollView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0200000_42(this, context, 8));
        }
        if (visibilityEventScrollView != null) {
            visibilityEventScrollView.setPadding(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(0), C357840Dtj.LIZIZ(0));
        }
    }

    public final void LIZ(TextView textView, StatTagItem statTagItem, boolean z) {
        String name = statTagItem.getName();
        int length = name.length();
        int i = 0;
        while (true) {
            if (i < length) {
                if (Intrinsics.areEqual(String.valueOf(name.charAt(i)), " ")) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            SpannableString spannableString = new SpannableString(statTagItem.getName());
            if (z) {
                TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(getContext(), R.style.__res_0x7f1206b5);
                TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(getContext(), R.style.__res_0x7f1206b3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan, 0, i, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan2, i, statTagItem.getName().length(), 33);
            } else {
                TextAppearanceSpan textAppearanceSpan3 = new TextAppearanceSpan(getContext(), R.style.__res_0x7f1206b6);
                TextAppearanceSpan textAppearanceSpan4 = new TextAppearanceSpan(getContext(), R.style.__res_0x7f1206b4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan3, 0, i, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan4, i, statTagItem.getName().length(), 33);
            }
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
            return;
        }
        textView.setText(statTagItem.getName());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        if (z) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f06199c));
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f06081f));
        }
    }
}

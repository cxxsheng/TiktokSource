package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C08VL;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ImImageView;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GroupTagLayout extends LinearLayout {
    public int a;
    public int b;
    public float c;
    public float d;

    public final void setLeftMargin(float f) {
        this.c = f;
    }

    public final void setRightMargin(float f) {
        this.d = f;
    }

    public final void setTagTextBg(int i) {
        this.b = i;
    }

    public final void setTagTextColor(int i) {
        this.a = i;
    }

    public final void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZIZ(new C08VL(tag, this.a, this.b, 1, -1, null));
    }

    public final void setTags(Collection<C08VL> collection) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                LIZIZ((C08VL) it.next());
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupTagLayout", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTags(List<String> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedList.add(new C08VL((String) it.next(), this.a, this.b, 0, -1, null));
            }
        }
        setTags((Collection<C08VL>) linkedList);
    }

    public final void LIZIZ(C08VL c08vl) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d18bd, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), this.d);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), this.c);
        viewInflate.setPadding((int) UIUtils.dip2Px(getContext(), 4.0f), (int) UIUtils.dip2Px(getContext(), 1.5f), (int) UIUtils.dip2Px(getContext(), 3.0f), (int) UIUtils.dip2Px(getContext(), 1.5f));
        boolean z = false;
        if (c08vl.LIZLLL != null) {
            ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld8)).setVisibility(0);
            ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld8)).setImageResource(c08vl.LIZLLL.intValue());
        } else {
            ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld8)).setVisibility(8);
        }
        if (c08vl.LIZ.length() > 0) {
            z = true;
        }
        if (z) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld9);
            appCompatTextView.setText(c08vl.LIZ);
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), c08vl.LIZIZ));
            appCompatTextView.setTextSize(2, 12.0f);
            appCompatTextView.setTypeface(appCompatTextView.getTypeface(), c08vl.LJ);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld9).setVisibility(8);
            layoutParams.height = (int) UIUtils.dip2Px(getContext(), 20.0f);
        }
        if (c08vl.LJFF != -1) {
            viewInflate.setMinimumWidth((int) UIUtils.dip2Px(getContext(), c08vl.LJFF));
        }
        viewInflate.setBackground(ContextCompat.getDrawable(getContext(), c08vl.LIZJ));
        addView(viewInflate, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTagLayout(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = R.color.__res_0x7f060198;
        this.b = R.drawable.im_bg_group_tag;
        this.c = 4.0f;
        this.d = 4.0f;
        setOrientation(0);
    }
}

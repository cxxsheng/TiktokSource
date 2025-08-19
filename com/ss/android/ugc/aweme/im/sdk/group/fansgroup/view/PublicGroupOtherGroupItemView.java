package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view;

import X.C0XNL;
import X.C872803Ml;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PublicGroupOtherGroupItemView extends ConstraintLayout {
    public final ViewGroup a;
    public final DuxTextView b;
    public final Lazy c;
    public boolean d;

    private final SelfFansGroupViewModel getViewModel() {
        return (SelfFansGroupViewModel) this.c.getValue();
    }

    public final void bind() {
        SelfFansGroupViewModel viewModel;
        MutableLiveData<Integer> mutableLiveData;
        setVisibility(8);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(context);
        if (lifecycleOwner != null && (viewModel = getViewModel()) != null && (mutableLiveData = viewModel.E) != null) {
            mutableLiveData.observe(lifecycleOwner, new C872803Ml(new ALambdaS886S0100000_2(this, 261)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel r0 = r7.getViewModel()
            r4 = 0
            if (r0 == 0) goto L8b
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.E
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8b
            int r0 = r0.intValue()
            if (r0 <= 0) goto L8b
            r7.setVisibility(r4)
            com.bytedance.dux.text.DuxTextView r6 = r7.b
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 40
            r5.append(r0)
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel r0 = r7.getViewModel()
            java.lang.String r3 = "99+"
            r2 = 99
            if (r0 == 0) goto L88
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.E
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L80
            int r1 = r0.intValue()
        L3d:
            X.0xko r0 = X.C1838770xqC.LIZ
            if (r1 <= r2) goto L82
            r0 = r3
        L42:
            r5.append(r0)
            r0 = 41
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r6.setText(r0)
            boolean r0 = r7.d
            if (r0 != 0) goto L7f
            r0 = 1
            r7.d = r0
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel r1 = r7.getViewModel()
            if (r1 == 0) goto L7f
            java.lang.String r0 = X.C1848800y6N.LIZ
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r1.E
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L6e
            int r4 = r0.intValue()
        L6e:
            X.0xko r0 = X.C1838770xqC.LIZ
            if (r4 > r2) goto L76
            java.lang.String r3 = java.lang.String.valueOf(r4)
        L76:
            java.lang.String r2 = "my_group_list"
            java.lang.String r1 = "show"
            java.lang.String r0 = "personal_homepage"
            X.C1848800y6N.LJJLJLI(r0, r2, r1, r3)
        L7f:
            return
        L80:
            r1 = 0
            goto L3d
        L82:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            if (r0 != 0) goto L42
        L88:
            java.lang.String r0 = ""
            goto L42
        L8b:
            r0 = 8
            r7.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.PublicGroupOtherGroupItemView.D1():void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.v.PublicGroupOtherGroupItemView", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_view_PublicGroupOtherGroupItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublicGroupOtherGroupItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupOtherGroupItemView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 301));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1a2f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.count);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        viewGroup.setPadding(0, 0, 0, 0);
    }
}

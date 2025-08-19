package com.ss.android.ugc.aweme.friends.ui;

import X.C0XM9;
import X.C0XMA;
import X.C0XNL;
import X.C10W6;
import X.C19380710lG;
import X.C194870115t;
import X.C838490Wo8;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FindFriendsEmptyView extends LinearLayout {
    public View a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FindFriendsEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final View getQrCodeView() {
        return this.a;
    }

    private final FragmentActivity getActivity() {
        return ObjectExtKt.tryAsFragmentActivity(getContext());
    }

    public final C0XM9 getViewModel() {
        Object objCreateFailure;
        FragmentActivity activity = getActivity();
        Object obj = null;
        if (activity == null) {
            return null;
        }
        try {
            objCreateFailure = (C0XM9) ViewModelProviders.of(activity).get(C0XM9.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.ui.FindFriendsEmptyView", "gvmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C0XM9) obj;
    }

    public final void setQrCodeView(View view) {
        this.a = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.FindFriendsEmptyView", "com_ss_android_ugc_aweme_friends_ui_FindFriendsEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FindFriendsEmptyView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setOrientation(1);
        if (ABManager.getInstance().getBooleanValue(true, "find_friends_empty_show_qr_code", 31744, false)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                IRelationQRCodeService iRelationQRCodeServiceQrService = RelationService.INSTANCE.qrService();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                User curUser = AccountProxyService.userService().getCurUser();
                Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                this.a = iRelationQRCodeServiceQrService.LJFF(new C194870115t(context2, activity, curUser, ABManager.getInstance().getBooleanValue(true, "enable_show_qrCode_vc_when_click_qrCode_in_add_friends", 31744, false)));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.gravity = 1;
                addView(this.a, layoutParams);
            }
        } else {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C838490Wo8 c838490Wo8 = new C838490Wo8(context3);
            User curUser2 = AccountProxyService.userService().getCurUser();
            c838490Wo8.b = "find_friends";
            c838490Wo8.a = curUser2;
            DuxTextView duxTextView = c838490Wo8.c;
            if (duxTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("我的");
                sb.append(RelationService.INSTANCE.getRelationUtils().LJIIIZ());
                sb.append((char) 65306);
                sb.append(C10W6.LIZLLL(c838490Wo8.a));
                duxTextView.setText(StringBuilderCache.release(sb));
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 16;
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            setGravity(1);
            addView(c838490Wo8, marginLayoutParams);
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 215);
        C0XMA c0xma = new C0XMA();
        aLambdaS904S0100000_20.invoke(c0xma);
        C19380710lG c19380710lG = new C19380710lG(context4, 0, c0xma, false, 94);
        c19380710lG.LIZ();
        addView(c19380710lG, new ViewGroup.LayoutParams(-1, -2));
    }
}

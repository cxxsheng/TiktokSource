package com.ss.android.ugc.aweme.mate.matelist.list.ui;

import X.C04HE;
import X.C0XNL;
import X.C19299410Vp;
import X.C19299810Vt;
import X.C19375010kL;
import X.C19375310kO;
import X.C19375510kQ;
import X.C19512111Fk;
import X.C375070EgQ;
import X.InterfaceC19299710Vs;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class MateListItemRightArea extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public C19375010kL c;
    public C375070EgQ d;
    public C19375310kO e;

    private final ImageView getIvMore() {
        return (ImageView) this.b.getValue();
    }

    private final TextView getTvSendMsg() {
        return (TextView) this.a.getValue();
    }

    public final void LIZIZ() {
        User user;
        C19375010kL c19375010kL;
        LifecycleOwner lifecycleOwner;
        ImageView ivMore;
        final C19375310kO c19375310kO;
        DuxPopover duxPopover;
        Fragment fragment;
        C375070EgQ c375070EgQ = this.d;
        if (c375070EgQ != null && (user = c375070EgQ.LIZ) != null && (c19375010kL = this.c) != null && (lifecycleOwner = c19375010kL.LIZ) != null && (ivMore = getIvMore()) != null && (c19375310kO = this.e) != null) {
            Context context = ivMore.getContext();
            if (c19375310kO.b == null && (lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
                c19375310kO.b = C19512111Fk.LIZIZ.getProfileMoreItemViewModel(fragment);
            }
            CloseFriendsDataCompactService.INSTANCE.LIZLLL(user);
            if (user.getUserNotShow() == 0) {
                user.userNotShow = 1;
            }
            InterfaceC19299710Vs interfaceC19299710Vs = c19375310kO.b;
            if (interfaceC19299710Vs != null) {
                interfaceC19299710Vs.setEnterMethod("click_friend_more");
            }
            InterfaceC19299710Vs interfaceC19299710Vs2 = c19375310kO.b;
            if (interfaceC19299710Vs2 != null) {
                interfaceC19299710Vs2.setUser(user);
            }
            C19299410Vp c19299410Vp = c19375310kO.a;
            if (c19299410Vp != null && (duxPopover = c19299410Vp.LJFF) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            Intrinsics.checkNotNull(context);
            C19299410Vp c19299410Vp2 = new C19299410Vp(context, lifecycleOwner, false, true);
            c19375310kO.a = c19299410Vp2;
            PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: X.10kP
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    c19375310kO.a = null;
                }
            };
            c19299410Vp2.LJI = new C19299810Vt(onDismissListener, c19299410Vp2);
            DuxPopover duxPopover2 = c19299410Vp2.LJFF;
            if (duxPopover2 != null) {
                duxPopover2.setOnDismissListener(onDismissListener);
            }
            C19299410Vp c19299410Vp3 = c19375310kO.a;
            if (c19299410Vp3 != null) {
                c19299410Vp3.LIZIZ(ivMore);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "friends_list");
            eventMapBuilderNewBuilder.appendParam("is_friend", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_management_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.matelist.list.logic.MateListMoreOptionVM", "com.ss.android.ugc.aweme.mate.matelist.list.logic.MateListMoreOptionVM", "show", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroidx/lifecycle/LifecycleOwner;Landroid/view/View;)V", "0");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.lis.ui.MateListItemRightArea", "com_ss_android_ugc_aweme_mate_matelist_list_ui_MateListItemRightArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C375070EgQ c375070EgQ, C19375510kQ activeResult) {
        Intrinsics.checkNotNullParameter(activeResult, "activeResult");
        if (c375070EgQ == null) {
            return;
        }
        this.d = c375070EgQ;
        if (activeResult.LIZ) {
            TextView tvSendMsg = getTvSendMsg();
            if (tvSendMsg != null) {
                tvSendMsg.setBackgroundResource(R.drawable.__res_0x7f0820df);
            }
            TextView tvSendMsg2 = getTvSendMsg();
            if (tvSendMsg2 != null) {
                tvSendMsg2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060c5c));
                return;
            }
            return;
        }
        TextView tvSendMsg3 = getTvSendMsg();
        if (tvSendMsg3 != null) {
            tvSendMsg3.setBackgroundResource(R.drawable.__res_0x7f0820aa);
        }
        TextView tvSendMsg4 = getTvSendMsg();
        if (tvSendMsg4 == null) {
            return;
        }
        tvSendMsg4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06028d));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListItemRightArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 435));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 434));
        View.inflate(context, R.layout.__res_0x7f0d1335, this);
        TextView tvSendMsg = getTvSendMsg();
        if (tvSendMsg != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvSendMsg, new ALambdaS922S0100000_38(this, 574));
        }
        ImageView ivMore = getIvMore();
        if (ivMore != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, ivMore, new ALambdaS922S0100000_38(this, 575));
        }
        ImageView ivMore2 = getIvMore();
        if (ivMore2 != null) {
            C04HE.LIZIZ(ivMore2);
            float f = 12;
            C04HE.LIZ(ivMore2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}

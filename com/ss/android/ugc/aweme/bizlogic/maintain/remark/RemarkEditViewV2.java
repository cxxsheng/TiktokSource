package com.ss.android.ugc.aweme.bizlogic.maintain.remark;

import X.C0XNL;
import X.C19319210bL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class RemarkEditViewV2 extends LinearLayout {
    public C19319210bL a;
    public RemarkEditDialogConfig b;
    public User c;
    public final boolean d;
    public final TextView e;
    public final ImageView f;
    public Animator g;
    public boolean h;

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        setClickable(z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.biz1.maintain.rem26.RemarkEditViewV2", "com_ss_android_ugc_aweme_bizlogic_maintain_remark_RemarkEditViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        String uid;
        String nickname;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid=");
        User user = this.c;
        String str2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", nickname=");
        User user2 = this.c;
        if (user2 != null) {
            nickname = user2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", scene=");
        if (this.a != null) {
            str2 = "unknown";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("RemarkLogger", msg);
    }

    public final void LIZ(User user) {
        boolean z;
        final boolean z2;
        boolean zAreEqual;
        boolean zIsVisibile;
        Map<String, Boolean> map;
        float f;
        Map<String, Boolean> map2;
        Map<String, Boolean> map3;
        String uid;
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemarkEditViewV2 bind: mInited=");
        sb.append(this.h);
        LIZJ(StringBuilderCache.release(sb));
        if (!this.h) {
            return;
        }
        this.c = user;
        RemarkEditDialogConfig remarkEditDialogConfig = this.b;
        if (remarkEditDialogConfig != null) {
            remarkEditDialogConfig.setUser(user);
            if (remarkEditDialogConfig.isAutoFillContactName()) {
                remarkEditDialogConfig.setContactName(remarkEditDialogConfig.getAutoFillContactNameSetter().invoke(user));
            }
        }
        if (!RelationService.INSTANCE.remarkNameService().LIZ(this.c)) {
            LIZJ("mustHideRemarkEditView: isEnableRemarkEntrance is false，不展示备注 icon");
        } else {
            C19319210bL c19319210bL = this.a;
            if (c19319210bL != null) {
                if (!c19319210bL.LIZJ) {
                    LIZJ("mustHideRemarkEditView: isRemarkIconVisible 为 true，不展示备注 icon");
                } else if (!c19319210bL.LIZLLL && (map3 = c19319210bL.LIZ) != null) {
                    User user2 = this.c;
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (!map3.containsKey(uid)) {
                        LIZJ("mustHideRemarkEditView: 未对当前用户执行过关注操作，不展示备注 icon");
                    }
                }
            }
            if (user.getFollowStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (!z && user.getFollowStatus() != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            C19319210bL c19319210bL2 = this.a;
            if (c19319210bL2 != null && (map2 = c19319210bL2.LIZ) != null) {
                zAreEqual = Intrinsics.areEqual(map2.get(user.getUid()), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RemarkEditViewV2 showOrHide: isShow=");
            sb2.append(z2);
            sb2.append(", anim=");
            sb2.append(zAreEqual);
            LIZJ(StringBuilderCache.release(sb2));
            if (z2) {
                if (!ViewExtensionsKt.isVisibile(this)) {
                    zIsVisibile = true;
                } else {
                    zIsVisibile = false;
                }
            } else {
                zIsVisibile = ViewExtensionsKt.isVisibile(this);
            }
            float f2 = 1.0f;
            if (zAreEqual && zIsVisibile) {
                Animator animator = this.g;
                if (animator == null || (!animator.isStarted() && !animator.isRunning())) {
                    if (z2) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                        f2 = 0.0f;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", f, f2);
                    objectAnimatorOfFloat.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.10au
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            RemarkEditViewV2 remarkEditViewV2;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            if (z2 && (remarkEditViewV2 = this) != null) {
                                remarkEditViewV2.setVisibility(0);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            RemarkEditViewV2 remarkEditViewV2 = this;
                            remarkEditViewV2.g = null;
                            if (!z2) {
                                remarkEditViewV2.setVisibility(8);
                            } else {
                                if (!C21350018a7.LIZ() && !C21350018a7.LIZIZ()) {
                                    return;
                                }
                                final RemarkEditViewV2 remarkEditViewV22 = this;
                                TimonTransmit.android_view_View_postDelayed(remarkEditViewV22, new Runnable() { // from class: X.10av
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        remarkEditViewV22.sendAccessibilityEvent(8);
                                    }
                                }, 1000L);
                            }
                        }
                    });
                    objectAnimatorOfFloat.start();
                    this.g = objectAnimatorOfFloat;
                }
            } else {
                if (!z2) {
                    f2 = 0.0f;
                }
                setAlpha(f2);
                ViewExtentionKt.LIZIZ(this, z2);
            }
            if (z2) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03dD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RemarkEditViewV2 remarkEditViewV2 = this.a;
                        float f3 = 6;
                        ViewExtensionsKt.LIZIZ(remarkEditViewV2, remarkEditViewV2.getMeasuredWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.a.getMeasuredHeight(), false);
                    }
                });
            }
            C19319210bL c19319210bL3 = this.a;
            if (c19319210bL3 != null && (map = c19319210bL3.LIZ) != null) {
                String uid2 = user.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                map.put(uid2, Boolean.FALSE);
                return;
            }
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemarkEditViewV2(Context context, AttributeSet attributeSet) throws Throwable {
        TextView textView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d20be, this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04085e}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.d = z;
        if (z && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hhf)) != null) {
            float textSize = textView.getTextSize();
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            textView.setTextSize(0, f > 1.15f ? (textSize / f) * 1.15f : textSize);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hhf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hhe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C19319210bL r8, androidx.fragment.app.FragmentManager r9, com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig r10, com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams r11) {
        /*
            r7 = this;
            java.lang.String r0 = "editViewConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "fm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "editDialogConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "editDialogMobParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r7.a = r8
            r7.b = r10
            java.lang.String r0 = "RemarkEditViewV2.init"
            r7.LIZJ(r0)
            X.10bL r0 = r7.a
            if (r0 == 0) goto Ldd
            int r0 = r0.LIZIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L27:
            r5 = 1
            if (r2 == 0) goto Ld8
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto Lcd
            r3 = 2131105622(0x7f061756, float:1.7823772E38)
        L34:
            android.widget.TextView r1 = r7.e
            r0 = 1094713344(0x41400000, float:12.0)
            r1.setTextSize(r0)
            android.content.Context r0 = r1.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r3)
            r1.setTextColor(r0)
            X.10bL r0 = r7.a
            r6 = 0
            if (r0 == 0) goto Lcb
            boolean r0 = r0.LJ
            if (r0 != r5) goto Lcb
            r0 = 1
        L50:
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r1, r0)
            android.widget.ImageView r2 = r7.f
            r0 = 12
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            if (r0 == 0) goto L70
            r0.width = r1
        L70:
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            if (r0 == 0) goto L78
            r0.height = r1
        L78:
            r2.requestLayout()
            android.content.Context r2 = r7.getContext()
            if (r2 == 0) goto L95
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10kx r1 = r0.getRelationUtils()
            r0 = 2131242475(0x7f082deb, float:1.8101343E38)
            android.graphics.drawable.Drawable r1 = r1.LIZIZ(r0, r3, r2)
            if (r1 == 0) goto L95
            android.widget.ImageView r0 = r7.f
            r0.setImageDrawable(r1)
        L95:
            boolean r0 = r7.d
            if (r0 == 0) goto Lb5
            android.widget.TextView r4 = r7.e
            float r3 = r4.getTextSize()
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r2 = r0.fontScale
            r1 = 1066611507(0x3f933333, float:1.15)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            float r3 = r3 / r2
            float r3 = r3 * r1
        Lb2:
            r4.setTextSize(r6, r3)
        Lb5:
            r7.requestFocus()
            com.bytedance.dux.utils.DuxAccessibilityUtil r1 = com.bytedance.dux.utils.DuxAccessibilityUtil.INSTANCE
            java.lang.String r0 = "修改备注"
            r1.setButtonAccessibilityDelegate(r7, r0)
            kotlin.jvm.internal.ALambdaS261S0300000_38 r1 = new kotlin.jvm.internal.ALambdaS261S0300000_38
            r0 = 4
            r1.<init>(r7, r10, r11, r0)
            X.C1259904pe.LIZ(r7, r1)
            r7.h = r5
            return
        Lcb:
            r0 = 0
            goto L50
        Lcd:
            int r0 = r2.intValue()
            if (r0 != r5) goto Ld8
            r3 = 2131100095(0x7f0601bf, float:1.7812562E38)
            goto L34
        Ld8:
            r3 = 2131100056(0x7f060198, float:1.7812483E38)
            goto L34
        Ldd:
            r2 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2.LIZIZ(X.10bL, androidx.fragment.app.FragmentManager, com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig, com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogMobParams):void");
    }
}

package com.ss.android.ugc.aweme.profile.panda.nickname;

import X.C00EJ;
import X.C08CJ;
import X.C10IO;
import X.C10RI;
import X.C10S4;
import X.C10W6;
import X.C10XR;
import X.C10XT;
import X.C10XW;
import X.C1605980rmj;
import X.C1668590tPi;
import X.C19285610Qh;
import X.C19294910Tw;
import X.C19303510Xe;
import X.C19303610Xf;
import X.C19315810an;
import X.C19348710g6;
import X.C618970O9k;
import X.C836400Wkl;
import X.InterfaceC19303210Xb;
import X.InterfaceC19305110Xu;
import Y.AObjectS158S0100000_20;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaNickNameUser extends C10IO {
    public ValueAnimator n;
    public boolean o;
    public C10XR p;
    public boolean s;

    /* renamed from: m, reason: collision with root package name */
    public final String f11832m = "PandaNickNameUser";
    public boolean q = true;
    public final int r = 1;

    /* renamed from: t, reason: collision with root package name */
    public final int f11833t = 255;

    @Override // X.C10IO
    public final int LJJZZIII() {
        return R.layout.__res_0x7f0d2b90;
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.f11832m;
    }

    public final void LJLJJLL() {
        String str;
        InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
        C10XW c10xw = new C10XW();
        c10xw.LIZJ = "show_remarks";
        c10xw.LJII = "friends";
        c10xw.LIZIZ = "others_homepage";
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            str = c19348710g6LJJJJLL.LJIJ;
        } else {
            str = null;
        }
        c10xw.LJ = str;
        interfaceC19305110XuRemarkNameService.LJFF(c10xw.LIZ());
    }

    @Override // X.C10IO
    public final String LJL(User user) {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null && user == null && ProfileNetworkErrorUIOptExp.LIZ()) {
            String string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f116fd0);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return super.LJL(user);
    }

    @Override // X.C10IO, X.C10TV
    public final void LJJJZ(User user) {
        String str;
        HashMap<String, String> mobParams;
        Intrinsics.checkNotNullParameter(user, "user");
        this.s = false;
        super.LJJJZ(user);
        Aweme awemeLJJJJLI = LJJJJLI();
        if (awemeLJJJJLI != null && (mobParams = awemeLJJJJLI.getMobParams()) != null) {
            str = mobParams.get("follow_from_familiar_aweme");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "true")) {
            LJLIL(true);
        }
    }

    @Override // X.C10IO
    public final boolean LJJLJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        boolean zLJJLJ = super.LJJLJ(user);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRemarkEditAnimator");
            valueAnimator = null;
        }
        if (!valueAnimator.isRunning() && !zLJJLJ && LJLJL(user)) {
            LJLIIL(this.f11833t, user);
            return true;
        }
        return zLJJLJ;
    }

    public final void LJLIL(boolean z) {
        if ((this.o || z) && !this.s && !RelationService.INSTANCE.remarkNameService().LIZJ()) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRemarkEditAnimator");
                valueAnimator = null;
            }
            valueAnimator.start();
            this.o = false;
        }
    }

    public final boolean LJLJL(User user) {
        if (user == null || this.g || this.s || UserNameUtils.LIZLLL(user).length() != 0) {
            return false;
        }
        if ((!C19315810an.LIZIZ(user) || TextUtils.isEmpty(C19294910Tw.LJFF(user))) && !C19315810an.LIZJ(user) && user.newFriendType != this.r) {
            return false;
        }
        Keva keva = C08CJ.LIZ;
        if (C08CJ.LIZ(user.getUid()) > C00EJ.LIZ || RelationService.INSTANCE.remarkNameService().LIZJ()) {
            return false;
        }
        Set<String> set = C10XT.j;
        if (C19285610Qh.LIZ(user, false)) {
            return false;
        }
        return true;
    }

    @Override // X.C10IO
    public final void LJLIIIL(User user, String name) {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(name, "name");
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            if (RelationService.INSTANCE.remarkNameService().LIZ(user)) {
                sb = StringBuilderCache.get();
                sb.append(name);
                str = "，复制名字和修改备注";
            } else {
                sb = StringBuilderCache.get();
                sb.append(name);
                str = "，复制名字";
            }
            sb.append(str);
            dmtTextView.setContentDescription(StringBuilderCache.release(sb));
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            ViewCompat.setAccessibilityDelegate(dmtTextView2, new AccessibilityDelegateCompat() { // from class: X.10XZ
            });
        }
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, dmtTextView3, new ALambdaS102S1200000_20(this, user, name, 7));
        }
    }

    @Override // X.C10IO, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJJJJZI = super.LJJJJZI(viewGroup, activity);
        LJJLIIJ(new AObjectS158S0100000_20(this, 78));
        ValueAnimator valueAnimator = new ValueAnimator();
        this.n = valueAnimator;
        valueAnimator.setDuration(200L);
        ValueAnimator valueAnimator2 = this.n;
        ValueAnimator valueAnimator3 = null;
        if (valueAnimator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRemarkEditAnimator");
            valueAnimator2 = null;
        }
        valueAnimator2.setIntValues(0, 255);
        ValueAnimator valueAnimator4 = this.n;
        if (valueAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRemarkEditAnimator");
        } else {
            valueAnimator3 = valueAnimator4;
        }
        valueAnimator3.addUpdateListener(new AUListenerS205S0100000_20(this, 74));
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, this.j));
            }
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null) {
                LayoutParamExtensionsKt.LJII(0, dmtTextView2);
            }
        }
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            if (ProfileLargeFontRefineExp.LIZ()) {
                iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(22, 2, 3);
            } else {
                ProfileLargeFontModeUtil.LIZ.getClass();
                iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(22);
            }
            dmtTextView3.setTextSize(0, iLJIILIIL);
        }
        return viewLJJJJZI;
    }

    public final void LJLIIL(int i, User user) {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null || C10RI.LJIILIIL(fragmentActivityLJJIJIIJI)) {
            return;
        }
        if (i == this.f11833t) {
            this.s = true;
            LJLJJLL();
        }
        Lazy lazy = PandaViewUtils.LIZ;
        String string = fragmentActivityLJJIJIIJI.getString(R.string.__res_0x7f112a40);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ProfileLargeFontModeUtil.LIZ.getClass();
        final C836400Wkl c836400Wkl = new C836400Wkl(string, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.ConstTextInverse), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f06008e), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
        Drawable drawable = new Drawable() { // from class: X.0Wkk
            public final Paint LIZ;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i2) {
                this.LIZ.setAlpha(i2);
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                this.LIZ.setColorFilter(colorFilter);
            }

            {
                Paint paint = new Paint();
                this.LIZ = paint;
                paint.setTextSize(this.LIZIZ.LIZIZ);
                paint.setTextAlign(Paint.Align.CENTER);
                Rect rect = new Rect();
                String str = this.LIZIZ.LIZ;
                paint.getTextBounds(str, 0, str.length(), rect);
                setBounds(0, 0, (rect.right - rect.left) + (this.LIZIZ.LJFF * 2), (rect.bottom - rect.top) + (this.LIZIZ.LJI * 2));
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                this.LIZ.setColor(this.LIZIZ.LIZLLL);
                Rect bounds = getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                RectF rectF = new RectF(bounds);
                float f = this.LIZIZ.LJ;
                canvas.drawRoundRect(rectF, f, f, this.LIZ);
                float fHeight = (getBounds().height() / 2.0f) - ((this.LIZ.descent() + this.LIZ.ascent()) / 2.0f);
                this.LIZ.setColor(this.LIZIZ.LIZJ);
                canvas.drawText(this.LIZIZ.LIZ, getBounds().width() / 2.0f, fHeight, this.LIZ);
            }
        };
        SpannableString spannableString = new SpannableString(" ");
        C1605980rmj c1605980rmj = new C1605980rmj(drawable);
        c1605980rmj.a = UnitUtils.dp2px(6.0d);
        c1605980rmj.e = UnitUtils.dp2px(4.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1605980rmj, 0, 1, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0XZ9
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) throws Throwable {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.a.l.onClick(widget);
                this.a.i = true;
            }
        }, 0, 1, 17);
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setMovementMethod(new LinkMovementMethod() { // from class: X.0hVU
                public static final int LIZIZ = ViewConfiguration.getLongPressTimeout();
                public static long LIZJ;

                @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                public final boolean onTouchEvent(TextView widget, Spannable spannable, MotionEvent event) {
                    ClickableSpan clickableSpan;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int action = event.getAction();
                    if (action == 0 || action == 1) {
                        int x = (int) event.getX();
                        int y = (int) event.getY();
                        int totalPaddingLeft = x - widget.getTotalPaddingLeft();
                        int totalPaddingTop = y - widget.getTotalPaddingTop();
                        int scrollX = totalPaddingLeft + widget.getScrollX();
                        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(widget);
                        Layout layout = widget.getLayout();
                        if (layout != null) {
                            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            Intrinsics.checkNotNull(clickableSpanArr);
                            if (clickableSpanArr.length != 0 && (clickableSpan = clickableSpanArr[0]) != null) {
                                if (action != 0) {
                                    if (LIZJ > 0 && SystemClock.elapsedRealtime() - LIZJ >= LIZIZ) {
                                        LIZJ = 0L;
                                        return true;
                                    }
                                    clickableSpan.onClick(widget);
                                    return true;
                                }
                                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(clickableSpan));
                                LIZJ = SystemClock.elapsedRealtime();
                                return true;
                            }
                        }
                        Selection.removeSelection(spannable);
                    }
                    return super.onTouchEvent(widget, spannable, event);
                }
            });
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            dmtTextView2.setHighlightColor(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(UserNameUtils.LIZIZ(user, ""));
        spannableStringBuilder.append((CharSequence) spannableString);
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(spannableStringBuilder);
        }
    }

    public final void LJLJI(FollowStatus followStatus, User user) {
        String str;
        String str2;
        View view;
        Object parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C10XR c10xr;
        Intrinsics.checkNotNullParameter(user, "user");
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null || followStatus == null) {
            return;
        }
        User user2 = new User();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        C618970O9k c618970O9k = null;
        if (c19348710g6LJJJJLL != null) {
            str = c19348710g6LJJJJLL.LJJIIZI;
        } else {
            str = null;
        }
        user2.setUid(str);
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        if (c19348710g6LJJJJLL2 != null) {
            str2 = c19348710g6LJJJJLL2.LJJIJ;
        } else {
            str2 = null;
        }
        user2.setSecUid(str2);
        user2.setFollowStatus(followStatus.getFollowStatus());
        this.s = false;
        if (TextUtils.isEmpty(user2.getEnterpriseVerifyReason())) {
            if (followStatus.getFollowStatus() == 0) {
                C10XR c10xr2 = this.p;
                if (c10xr2 != null && c10xr2.isShowing() && (c10xr = this.p) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
                }
            } else if (!SharePrefCache.inst().getHasShowRemarkNamePopup().getCache().booleanValue()) {
                if (!C10W6.LJIJJ(user) && (view = this.d) != null && (parent = view.getParent()) != null && (parent instanceof View) && ViewUtils.LJII((View) parent) && RelationService.INSTANCE.remarkNameService().LIZ(user)) {
                    if (this.p == null) {
                        C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivityLJJIJIIJI);
                        c1668590tPi.LJIIJJI = R.string.__res_0x7f115dd9;
                        c1668590tPi.LJ = false;
                        c1668590tPi.LJII = 5000L;
                        c1668590tPi.LJIJI = false;
                        this.p = new C10XR(c1668590tPi);
                    }
                    C10XR c10xr3 = this.p;
                    if (c10xr3 != null) {
                        View view2 = this.d;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uym);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        if (!c10xr3.isShowing() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            c10xr3.LJIIIZ();
                            int screenWidth = ScreenUtils.getScreenWidth(fragmentActivityLJJIJIIJI) - c10xr3.LJI();
                            int iDp2px = UnitUtils.dp2px(70);
                            float f = 396;
                            try {
                                c10xr3.LIZ = 80;
                                c10xr3.LIZJ = f;
                                C618970O9k c618970O9k2 = c10xr3.LJIJI;
                                if (c618970O9k2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                                } else {
                                    c618970O9k = c618970O9k2;
                                }
                                int iLJII = C10XR.LJII(80);
                                c618970O9k.u = c10xr3.LIZIZ + c10xr3.LIZJ;
                                c618970O9k.v = iLJII;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c10xr3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0, screenWidth, iDp2px);
                                if (c10xr3.LJIIJ > 0) {
                                    TimonTransmit.android_view_View_postDelayed(c10xr3.getContentView(), c10xr3.LJJIIZ, c10xr3.LJIIJ);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.bub1.dmt2", "spop1atloc1", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            SharePrefCache.inst().getHasShowRemarkNamePopup().LIZLLL(Boolean.TRUE, false);
                        }
                    }
                } else {
                    C10S4.LIZ("no RemarkName bubble show");
                }
            } else {
                C19303510Xe c19303510Xe = new C19303510Xe();
                c19303510Xe.LIZ = user2;
                c19303510Xe.LIZIZ = followStatus;
                c19303510Xe.LIZJ = "phone_number";
                c19303510Xe.LIZLLL = "others_homepage_follow_btn";
                c19303510Xe.LJFF = new ALambdaS312S0300000_38(this, user, followStatus, 13);
                C19303610Xf c19303610Xf = new C19303610Xf(c19303510Xe);
                RelationService relationService = RelationService.INSTANCE;
                if (relationService.getGuideEditRemarkNameManager().LIZ(c19303610Xf)) {
                    relationService.followService().LIZIZ(c19303610Xf);
                }
            }
        }
        LJJZ(user);
        if (!TextUtils.isEmpty(C19294910Tw.LJFF(user))) {
            if (user.isStar() && user.getStarBillboardRank() > 0 && user.getSprintSupportUserInfo() != null) {
                return;
            }
            if ((user.getFollowStatus() != 2 && user.getFollowStatus() != 1) || UserNameUtils.LIZLLL(user).length() != 0) {
                return;
            }
            InterfaceC19303210Xb guideEditRemarkNameManager = RelationService.INSTANCE.getGuideEditRemarkNameManager();
            C19303510Xe c19303510Xe2 = new C19303510Xe();
            c19303510Xe2.LIZ = user;
            c19303510Xe2.LIZIZ = followStatus;
            c19303510Xe2.LIZLLL = "others_homepage_nickname_append_button";
            c19303510Xe2.LJ = "button";
            if (guideEditRemarkNameManager.LIZ(new C19303610Xf(c19303510Xe2))) {
                return;
            }
            if ((followStatus.getFollowFrom() == 19 || this.q) && followStatus.getFollowFrom() != 18) {
                LJLIL(true);
            } else {
                if (followStatus.getFollowFrom() != 20) {
                    return;
                }
                this.o = true;
            }
        }
    }
}

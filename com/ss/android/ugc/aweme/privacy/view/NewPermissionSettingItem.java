package com.ss.android.ugc.aweme.privacy.view;

import X.AnonymousClass1165;
import X.C00E2;
import X.C01MV;
import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class NewPermissionSettingItem extends ConstraintLayout {
    public boolean a;
    public boolean b;
    public Map<Integer, View> c;
    public Function0<Unit> d;
    public int e;
    public String f;
    public boolean g;
    public DuxImageView h;
    public View i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11780m;
    public boolean n;
    public boolean o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewPermissionSettingItem(Context context, AttributeSet attributeSet) {
        this(28, context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getDefaultContentDescription() {
        return this.f;
    }

    public final boolean getDuxPopoverShowing() {
        return this.j;
    }

    public final boolean getForceShowCloseFriendsEditIcon() {
        return this.a;
    }

    public final DuxImageView getIvTips() {
        return this.h;
    }

    public final View getIvTipsContainer() {
        return this.i;
    }

    public final String getMExcludeUserName() {
        return this.k;
    }

    public final boolean getMIs24Story() {
        return this.f11780m;
    }

    public final boolean getMIsStory() {
        return this.o;
    }

    public final String getMNumberDescription() {
        return this.l;
    }

    public final int getMPermission() {
        return this.e;
    }

    public final boolean getMSelected() {
        return this.g;
    }

    public final Function0<Unit> getOnEditIconClickListener() {
        return this.d;
    }

    public final boolean getShowPermissionPanelForFriendsDaily() {
        return this.b;
    }

    private final PermissionAwemeType getPermissionAwemeType() {
        if (this.o) {
            return PermissionAwemeType.STORY;
        }
        if (this.n) {
            return PermissionAwemeType.MOMENT;
        }
        return PermissionAwemeType.NORMAL;
    }

    public final boolean I1() {
        int i = this.e;
        if (i != 3) {
            if (i != 4) {
                if (i != 146) {
                    if (i != 164) {
                        return false;
                    }
                    return TextUtils.isEmpty(this.l);
                }
                return TextUtils.isEmpty(this.l);
            }
            return TextUtils.isEmpty(this.l);
        }
        return TextUtils.isEmpty(this.k);
    }

    public final void set24Story(boolean z) {
        this.f11780m = z;
    }

    public final void setDuxPopoverShowing(boolean z) {
        this.j = z;
    }

    public final void setForceShowCloseFriendsEditIcon(boolean z) {
        this.a = z;
    }

    public final void setIvTips(DuxImageView duxImageView) {
        this.h = duxImageView;
    }

    public final void setIvTipsContainer(View view) {
        this.i = view;
    }

    public final void setMExcludeUserName(String str) {
        this.k = str;
    }

    public final void setMIs24Story(boolean z) {
        this.f11780m = z;
    }

    public final void setMIsStory(boolean z) {
        this.o = z;
    }

    public final void setMNumberDescription(String str) {
        this.l = str;
    }

    public final void setMPermission(int i) {
        this.e = i;
    }

    public final void setMSelected(boolean z) {
        this.g = z;
    }

    public final void setMoment(boolean z) {
        this.n = z;
    }

    public final void setOnEditIconClickListener(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setShowPermissionPanelForFriendsDaily(boolean z) {
        this.b = z;
    }

    public final void setDefaultContentDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final String E1(int i) {
        String string = getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final View D1(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.v.new99", "com_ss_android_ugc_aweme_privacy_view_NewPermissionSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLeftDesc(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!TextUtils.isEmpty(msg)) {
            D1(R.id.tv_desc).setVisibility(0);
            ((TextView) D1(R.id.tv_desc)).setText(msg);
        } else {
            D1(R.id.tv_desc).setVisibility(8);
        }
    }

    private final void setFriendPermission(StringBuilder sb) {
        String strE1;
        String strLIZ = AnonymousClass1165.LIZ("friends");
        if (this.b) {
            sb.append("互关朋友可见");
        } else if (strLIZ != null && strLIZ.length() != 0) {
            sb.append(strLIZ);
        } else {
            sb.append(C01MV.LIZ());
        }
        ((TextView) D1(R.id.tv_title)).setText(sb.toString());
        this.f = ((DmtTextView) D1(R.id.tv_title)).getText().toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.f);
        if (!this.g || (strE1 = E1(R.string.__res_0x7f116c14)) == null) {
            strE1 = "";
        }
        sb2.append(strE1);
        sb2.append(E1(R.string.__res_0x7f116bd5));
        setContentDescription(StringBuilderCache.release(sb2));
    }

    private final void setMatePermission(StringBuilder sb) {
        String str;
        String strE1;
        Map<String, String> map = AnonymousClass1165.LIZ;
        if (this.n) {
            str = "mate_moment";
        } else {
            str = "mate";
        }
        String strLIZ = AnonymousClass1165.LIZ(str);
        if (strLIZ == null || strLIZ.length() == 0) {
            strLIZ = E1(R.string.__res_0x7f116bec);
        }
        sb.append(strLIZ);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        textView.setText(sb.toString());
        this.f = textView.getText().toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.f);
        if (!this.g || (strE1 = E1(R.string.__res_0x7f116c14)) == null) {
            strE1 = "";
        }
        sb2.append(strE1);
        sb2.append(E1(R.string.__res_0x7f116bd5));
        setContentDescription(StringBuilderCache.release(sb2));
    }

    private final void setPrivatePermission(StringBuilder sb) {
        String strE1;
        String strLIZ = AnonymousClass1165.LIZ("private");
        if (strLIZ != null && strLIZ.length() != 0) {
            sb.append(strLIZ);
        } else {
            sb.append(E1(R.string.__res_0x7f116c9e));
            sb.append(" · ");
            sb.append(E1(R.string.__res_0x7f116c1f));
        }
        ((TextView) D1(R.id.tv_title)).setText(sb.toString());
        this.f = ((DmtTextView) D1(R.id.tv_title)).getText().toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.f);
        String str = "";
        if (this.g && (strE1 = E1(R.string.__res_0x7f116c14)) != null) {
            str = strE1;
        }
        sb2.append(str);
        sb2.append(E1(R.string.__res_0x7f116bd5));
        setContentDescription(StringBuilderCache.release(sb2));
    }

    public final boolean H1(Integer num) {
        if (num == null || num.intValue() <= 0) {
            return false;
        }
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 4, 146, 164}).contains(Integer.valueOf(this.e)) && !PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(this.e))) {
            return false;
        }
        return true;
    }

    public final void setSelect(boolean z) {
        this.g = z;
        int i = 0;
        if (z) {
            ((ImageView) D1(R.id.kbx)).setVisibility(0);
            ((ImageView) D1(R.id.j4j)).setVisibility(8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f);
            sb.append(E1(R.string.__res_0x7f116c14));
            sb.append(E1(R.string.__res_0x7f116bd5));
            setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        ((ImageView) D1(R.id.kbx)).setVisibility(8);
        if (C00E2.LIZ) {
            ImageView imageView = (ImageView) D1(R.id.j4j);
            int i2 = this.e;
            if (i2 != 3 && i2 != 4 && i2 != 146 && i2 != 164) {
                i = 8;
            }
            imageView.setVisibility(i);
        } else {
            ImageView imageView2 = (ImageView) D1(R.id.j4j);
            if (!I1()) {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.f);
        sb2.append(E1(R.string.__res_0x7f116bd5));
        setContentDescription(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewPermissionSettingItem(int i, Context context, AttributeSet attributeSet) throws Throwable {
        View view;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = false;
        this.b = false;
        this.c = new LinkedHashMap();
        this.e = -1;
        this.f = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1081, this, true);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.npz);
        this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.npy);
        View view2 = this.i;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS520S0200000_48(this, context, 98));
        }
        View viewD1 = D1(R.id.mw_);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ACListenerS40S0100000_2(this, 3461));
        }
        View viewD12 = D1(R.id.mw_);
        Object parent = viewD12 != null ? viewD12.getParent() : null;
        if ((parent instanceof View) && (view = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05RJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.D1(R.id.mw_), rect);
                    int iDp2px = UnitUtils.dp2px(14.0d);
                    rect.left -= iDp2px;
                    rect.top -= iDp2px;
                    rect.right += iDp2px;
                    rect.bottom += iDp2px;
                    Object parent2 = this.a.D1(R.id.mw_).getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                    ((View) parent2).setTouchDelegate(new TouchDelegate(rect, this.a.D1(R.id.mw_)));
                }
            });
        }
        TextView textView = (TextView) D1(R.id.tv_title);
        if (textView != null) {
            LargeFontModeService.LIZ().textSpecialDipSize(textView, 15.0f);
        }
    }

    public final void P1(Boolean bool, Integer num, String str) {
        int i;
        User curUser;
        View view;
        String strE1;
        if (str == null) {
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title)).setText(str);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mw_);
        int i2 = 8;
        if (H1(num)) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j4j);
        if (I1()) {
            i2 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        this.f = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        String str2 = "";
        if (this.g && (strE1 = E1(R.string.__res_0x7f116c14)) != null) {
            str2 = strE1;
        }
        sb.append(str2);
        sb.append(E1(R.string.__res_0x7f116bd5));
        setContentDescription(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.FALSE) && this.e == 0 && (curUser = AccountProxyService.userService().getCurUser()) != null && !curUser.isSecret() && (view = this.i) != null) {
            view.setVisibility(0);
        }
        if (this.a && this.e == 5) {
            ((ImageView) D1(R.id.mw_)).setVisibility(0);
        }
        if (this.a && PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(this.e))) {
            ((ImageView) D1(R.id.mw_)).setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void L1(com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem r12, int r13, java.lang.String r14, java.lang.String r15, java.lang.Boolean r16, java.lang.Integer r17, int r18) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem.L1(com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem, int, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, int):void");
    }
}

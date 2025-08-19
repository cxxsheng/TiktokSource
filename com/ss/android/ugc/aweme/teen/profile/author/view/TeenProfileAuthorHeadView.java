package com.ss.android.ugc.aweme.teen.profile.author.view;

import X.C0XNL;
import X.C10K4;
import X.C2226908hE;
import X.C2227108hG;
import X.C874400YBv;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenProfileAuthorHeadView extends LinearLayout {
    public Map<Integer, View> a;
    public C2227108hG b;
    public C2226908hE c;

    public final void setScrollPercent(float f) {
        setAlpha(1.0f - f);
    }

    private final void setSubscribeClick(User user) {
        View viewLIZ = LIZ(R.id.z4x);
        if (viewLIZ != null) {
            UiExtKt.LJIL(viewLIZ, new ALambdaS477S0200000_4(user, this, 114));
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.aut17.v.TeenProfileAuthorHeadView", "com_ss_android_ugc_aweme_teen_profile_author_view_TeenProfileAuthorHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setSubscribeBtnStatus(boolean z) {
        if (z) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) LIZ(R.id.z4v);
            if (appCompatTextView != null) {
                appCompatTextView.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118974));
                appCompatTextView.setTextColor(UiExtKt.LJII(R.color.TextPrimary));
                appCompatTextView.setCompoundDrawables(null, null, null, null);
            }
            View viewLIZ = LIZ(R.id.z4x);
            if (viewLIZ != null) {
                viewLIZ.setBackground(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085e7d));
                return;
            }
            return;
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) LIZ(R.id.z4v);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118973));
            appCompatTextView2.setTextColor(UiExtKt.LJII(R.color.white));
            appCompatTextView2.setCompoundDrawablesWithIntrinsicBounds(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d2c), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        View viewLIZ2 = LIZ(R.id.z4x);
        if (viewLIZ2 == null) {
            return;
        }
        viewLIZ2.setBackground(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085e7b));
    }

    private final void setAvatar(User user) {
        C2226908hE c2226908hE;
        List<String> list;
        List<String> list2;
        int i;
        View viewLIZ = LIZ(R.id.z4m);
        if (viewLIZ != null) {
            UiExtKt.LJIL(viewLIZ, new ALambdaS485S0200000_12(this, user, 326));
        }
        C2226908hE c2226908hELIZIZ = ModelExtKt.LIZIZ(5, user);
        String str = c2226908hELIZIZ.LIZ;
        Object objFirst = null;
        if (str != null) {
            C2226908hE c2226908hE2 = this.c;
            if (c2226908hE2 != null) {
                objFirst = c2226908hE2.LIZ;
            }
            if (Intrinsics.areEqual(str, objFirst)) {
                return;
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(c2226908hELIZIZ.LIZIZ, "getUrls(...)");
            if ((!r0.isEmpty()) && (c2226908hE = this.c) != null && (list = c2226908hE.LIZIZ) != null && (!list.isEmpty())) {
                List<String> list3 = c2226908hELIZIZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(list3, "getUrls(...)");
                Object objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) list3);
                C2226908hE c2226908hE3 = this.c;
                if (c2226908hE3 != null && (list2 = c2226908hE3.LIZIZ) != null) {
                    objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list2);
                }
                if (Intrinsics.areEqual(objFirst2, objFirst)) {
                    return;
                }
            }
        }
        this.c = c2226908hELIZIZ;
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f085d4f;
        } else {
            i = R.drawable.__res_0x7f085d50;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZIZ);
        lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id.z4m));
        lightenImageRequestBuilderLoad.placeholder(i);
        lightenImageRequestBuilderLoad.LJIJI = i;
        lightenImageRequestBuilderLoad.callerId("TeenProfileAuthorHeadView");
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.display();
    }

    public final void LIZIZ(User user) {
        String verifyText;
        Intrinsics.checkNotNullParameter(user, "user");
        UiExtKt.LJJIFFI(this, true);
        setAvatar(user);
        TextView textView = (TextView) LIZ(R.id.z4o);
        if (textView != null) {
            UiExtKt.LJJ(textView, user.getNickname());
        }
        if (user.getAuthorSourceType() == 2) {
            View viewLIZ = LIZ(R.id.z4x);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(8);
            }
            LIZ(R.id.z41).setVisibility(0);
            ((ImageView) LIZ(R.id.z42)).setVisibility(8);
            LIZ(R.id.z43).setVisibility(0);
            ((TextView) LIZ(R.id.z43)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a69));
            LIZ(R.id.z4w).setVisibility(8);
        } else {
            View viewLIZ2 = LIZ(R.id.z4x);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
            LIZ(R.id.z4w).setVisibility(0);
            setSubscribeBtnStatus(ModelExtKt.LJIIIZ(user));
            AccountVerifyInfo userVerifyInfo = ModelExtKt.getUserVerifyInfo(user);
            TextView textView2 = (TextView) LIZ(R.id.z43);
            if (userVerifyInfo != null) {
                verifyText = userVerifyInfo.getVerifyText();
            } else {
                verifyText = null;
            }
            UiExtKt.LJJ(textView2, verifyText);
            if (userVerifyInfo != null && Integer.valueOf(userVerifyInfo.getIcon()) != null) {
                LIZ(R.id.z41).setVisibility(0);
                ((ImageView) LIZ(R.id.z42)).setVisibility(0);
                LIZ(R.id.z42).setBackground(ResourcesCompat.getDrawable(getResources(), userVerifyInfo.getIcon(), null));
            } else {
                LIZ(R.id.z41).setVisibility(8);
            }
        }
        TextView textView3 = (TextView) LIZ(R.id.z4y);
        if (textView3 != null) {
            UiExtKt.LJJ(textView3, C874400YBv.LIZ(user.getMinorSubscribedCount()));
        }
        String strLIZ = C874400YBv.LIZ(user.getMinorAwemeCount());
        TextView textView4 = (TextView) LIZ(R.id.z4p);
        if (textView4 != null) {
            UiExtKt.LJJ(textView4, strLIZ);
        }
        ALambdaS181S1100000_4 aLambdaS181S1100000_4 = new ALambdaS181S1100000_4(this, strLIZ, 20);
        View viewLIZ3 = LIZ(R.id.z4p);
        if (viewLIZ3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS40S0100000_2(aLambdaS181S1100000_4, 4162));
        }
        View viewLIZ4 = LIZ(R.id.z4r);
        if (viewLIZ4 != null) {
            UiExtKt.LJIL(viewLIZ4, new ALambdaS888S0100000_4(aLambdaS181S1100000_4, (Function0<Unit>) 737));
        }
        setSubscribeClick(user);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenProfileAuthorHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d36aa, this);
        setOrientation(1);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary));
        View viewLIZ = LIZ(R.id.z40);
        if (viewLIZ != null) {
            UiExtKt.LIZLLL(viewLIZ, AFLambdaS356S0000000_4.get$arr$(598));
        }
        UiExtKt.LJIILLIIL(this);
    }
}

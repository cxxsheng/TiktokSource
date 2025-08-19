package com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget;

import X.C08CP;
import X.C08CQ;
import X.C0XNL;
import X.C19319210bL;
import X.C19319310bM;
import X.C19323910c6;
import X.C556160Lkp;
import X.C564520LyJ;
import X.C854750XYg;
import X.InterfaceC564700Lyb;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationUsernameLayout extends LinearLayout {
    public C19323910c6 a;
    public RelationItemViewMobParams b;
    public InterfaceC564700Lyb c;
    public User d;
    public final TextView e;
    public final RemarkEditViewV2 f;
    public final TextView g;
    public final AObjectS175S0100000_38 h;
    public final AObjectS175S0100000_38 i;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.ver5.w.RelationUsernameLayout", "com_ss_android_ugc_aweme_recuser_core_item_view_vertical_widget_RelationUsernameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUserNameText(String str) {
        String strRelease;
        TextView textView = this.e;
        if (textView != null) {
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 8237);
                sb.append(str);
                sb.append((char) 8236);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            textView.setText(strRelease);
        }
    }

    public final void LIZ(User user) {
        String nickname;
        boolean z;
        Intrinsics.checkNotNullParameter(user, "user");
        User userM949clone = user.m949clone();
        this.d = userM949clone;
        if (userM949clone != null) {
            if (!TextUtils.isEmpty(userM949clone.getRemarkName())) {
                nickname = userM949clone.getRemarkName();
            } else {
                nickname = userM949clone.getNickname();
            }
            setUserNameText(nickname);
            RemarkEditViewV2 remarkEditViewV2 = this.f;
            if (remarkEditViewV2 != null) {
                remarkEditViewV2.LIZ(userM949clone);
            }
            RemarkEditViewV2 remarkEditViewV22 = this.f;
            if (remarkEditViewV22 != null && remarkEditViewV22.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextView textView = this.g;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            User user2 = this.d;
            if (user2 != null && user2.getRelationClientStruct().getRecommendUserCellType() == 2) {
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.g;
                if (textView3 == null) {
                    return;
                }
                textView3.setText(R.string.__res_0x7f1173c1);
                return;
            }
            TextView textView4 = this.g;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationUsernameLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cd6, this, true);
        setOrientation(0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5gw_res_0x7f0acc2d);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 233));
            C564520LyJ.LIZ(textView);
        } else {
            textView = null;
        }
        this.e = textView;
        this.f = (RemarkEditViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vyi);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._33l_res_0x7f0ac306);
        this.h = new AObjectS175S0100000_38(this, 193);
        this.i = new AObjectS175S0100000_38(this, 194);
    }

    public final void LIZIZ(RelationItemViewMobParams mobParams, C19323910c6 config, InterfaceC564700Lyb clickListener) {
        Integer numValueOf;
        RemarkEditViewV2 remarkEditViewV2;
        String str;
        TextView textView;
        TextView textView2;
        int i;
        TextView textView3;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.b = mobParams;
        this.a = config;
        this.c = clickListener;
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(config, 831));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, this.h);
        iUserService.LJJIIJ(c08cqLIZ, this.i);
        C19323910c6 c19323910c6 = this.a;
        if (c19323910c6 != null && (i = c19323910c6.LIZJ) > 0 && (textView3 = this.e) != null) {
            textView3.setTextSize(i);
        }
        C19323910c6 c19323910c62 = this.a;
        String str2 = null;
        if (c19323910c62 != null) {
            numValueOf = Integer.valueOf(c19323910c62.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 2) {
                TextView textView4 = this.e;
                if (textView4 != null) {
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                }
            } else if (numValueOf.intValue() == 1 && (textView2 = this.e) != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            }
        }
        C19323910c6 c19323910c63 = this.a;
        if (c19323910c63 != null && c19323910c63.LJ && (textView = this.e) != null) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(getContext());
        if (fragmentActivityTryAsFragmentActivity != null && (remarkEditViewV2 = this.f) != null) {
            C19319310bM c19319310bM = new C19319310bM();
            C19323910c6 c19323910c64 = this.a;
            if (c19323910c64 != null) {
                c19319310bM.LIZ = c19323910c64.LIZLLL;
                Map<String, Boolean> map = c19323910c64.LJFF;
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                c19319310bM.LIZJ = map;
                c19319310bM.LJ = c19323910c64.LIZIZ;
            }
            C19319210bL c19319210bL = new C19319210bL(c19319310bM);
            FragmentManager supportFragmentManager = fragmentActivityTryAsFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = new RemarkEditDialogConfig.Builder().LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            RelationItemViewMobParams relationItemViewMobParams = this.b;
            if (relationItemViewMobParams != null) {
                str = relationItemViewMobParams.LIZIZ;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str2 = "find_friends";
            } else {
                RelationItemViewMobParams relationItemViewMobParams2 = this.b;
                if (relationItemViewMobParams2 != null) {
                    str2 = relationItemViewMobParams2.LIZIZ;
                }
            }
            c854750XYg.LIZ = str2;
            remarkEditViewV2.LIZIZ(c19319210bL, supportFragmentManager, remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }
}

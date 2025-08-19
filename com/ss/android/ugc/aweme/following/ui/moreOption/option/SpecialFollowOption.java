package com.ss.android.ugc.aweme.following.ui.moreOption.option;

import X.AbstractViewOnClickListenerC19455010xF;
import X.C08CP;
import X.C0XNL;
import X.C1115400f1T;
import X.C19455710xM;
import X.C19456510xU;
import X.C556160Lkp;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SpecialFollowOption extends AbstractViewOnClickListenerC19455010xF {
    public DuxSwitch b;

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZJ() {
        return R.color.TextReverse;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final String getTag() {
        return ItemType.SPECIAL_FOLLOW.getItem();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialFollowOption(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(view, this);
        } else {
            OperateMonitor.onClick(view, SpecialFollowOption.class.getName());
            LJ(view, this);
        }
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final View LIZ(ViewGroup viewGroup) throws Throwable {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.LIZ), R.layout.__res_0x7f0d11f7, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        textView.setText(C1115400f1T.LIZ());
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ, R.color.TextReverse));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zc_), this);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon)).setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ, R.color.__res_0x7f060192), PorterDuff.Mode.SRC_IN);
        DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch);
        this.b = duxSwitch;
        if (duxSwitch != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch, this);
        }
        DuxSwitch duxSwitch2 = this.b;
        if (duxSwitch2 != null) {
            if (this.a.LIZLLL.specialFollowStatus == 1) {
                z = true;
            } else {
                z = false;
            }
            duxSwitch2.setChecked(z);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(getTag());
        C19456510xU c19456510xU = C19456510xU.LIZIZ;
        C19455710xM c19455710xM = this.a;
        String str = c19455710xM.LIZJ;
        String str2 = c19455710xM.LJFF;
        if (str2.length() == 0) {
            str2 = "following_more";
        }
        String uid = this.a.LIZLLL.getUid();
        if (uid == null) {
            uid = "";
        }
        c19456510xU.LIZ(str, "follow_panel", str2, uid);
        C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS922S0100000_38(this, 422)), new AObjectS175S0100000_38(this, 79));
        ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AccessibilityDelegateCompat() { // from class: X.10xO
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str3;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setClickable(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1115400f1T.LIZ());
                DuxSwitch duxSwitch3 = this.a.b;
                if (duxSwitch3 != null && duxSwitch3.isChecked()) {
                    str3 = "，已勾选，开关";
                } else {
                    str3 = "，未勾选，开关";
                }
                sb.append(str3);
                host.setContentDescription(StringBuilderCache.release(sb));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                String str3;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i == 16) {
                    DuxSwitch duxSwitch3 = this.a.b;
                    if (duxSwitch3 != null) {
                        duxSwitch3.performClick();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1115400f1T.LIZ());
                    DuxSwitch duxSwitch4 = this.a.b;
                    if (duxSwitch4 != null && duxSwitch4.isChecked()) {
                        str3 = "，已勾选，开关";
                    } else {
                        str3 = "，未勾选，开关";
                    }
                    sb.append(str3);
                    host.setContentDescription(StringBuilderCache.release(sb));
                    return true;
                }
                return super.performAccessibilityAction(host, i, bundle);
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void LJ(View view, SpecialFollowOption specialFollowOption) {
        int i;
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivity;
        Integer numValueOf;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager2;
        specialFollowOption.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.zc_) {
            Context context = specialFollowOption.a.LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && (supportFragmentManager2 = fragmentActivity2.getSupportFragmentManager()) != null) {
                C19456510xU c19456510xU = C19456510xU.LIZIZ;
                C19455710xM c19455710xM = specialFollowOption.a;
                c19456510xU.LIZIZ(supportFragmentManager2, c19455710xM.LIZJ, c19455710xM.LIZLLL);
            }
        } else {
            String uid = specialFollowOption.a.LIZLLL.getUid();
            if (uid != null) {
                C19456510xU c19456510xU2 = C19456510xU.LIZIZ;
                String secUid = specialFollowOption.a.LIZLLL.getSecUid();
                C19455710xM c19455710xM2 = specialFollowOption.a;
                if (c19455710xM2.LIZLLL.specialFollowStatus == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                String str = c19455710xM2.LIZJ;
                String str2 = c19455710xM2.LJFF;
                if (str2.length() == 0) {
                    str2 = "following_more";
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("follow_panel_position", str2));
                Context context2 = specialFollowOption.a.LIZ;
                if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                } else {
                    supportFragmentManager = null;
                }
                c19456510xU2.LIZJ(uid, secUid, i, str, "follow_panel", mapMapOf, supportFragmentManager, specialFollowOption.a.LIZIZ, -1, new ALambdaS511S0200000_38(view, specialFollowOption, 51));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(specialFollowOption.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.opt1.SpecialFollowOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_SpecialFollowOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

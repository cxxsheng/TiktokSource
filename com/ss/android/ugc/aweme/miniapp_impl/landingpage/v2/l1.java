package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class l1 implements View.OnLongClickListener {
    public final /* synthetic */ j1 a;
    public final /* synthetic */ LandingPageMiniAppInfo b;

    public l1(j1 j1Var, LandingPageMiniAppInfo landingPageMiniAppInfo) {
        this.a = j1Var;
        this.b = landingPageMiniAppInfo;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, l1.class.getName());
        return LIZ(this, view);
    }

    public static boolean LIZ(l1 l1Var, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(l1Var.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppRecyclerViewAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppRecyclerViewAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        i1 i1Var = l1Var.a.f;
        Intrinsics.checkNotNull(view);
        i1Var.LIZ(view, l1Var.b, l1Var.a.d);
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

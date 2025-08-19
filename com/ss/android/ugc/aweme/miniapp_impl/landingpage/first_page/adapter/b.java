package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter;

import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class b implements View.OnLongClickListener {
    public final /* synthetic */ DraggableMiniAppRecyclerViewAdapter a;
    public final /* synthetic */ DraggableMiniAppRecyclerViewAdapter.b b;
    public final /* synthetic */ LandingPageMiniAppInfo c;

    public b(DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter, DraggableMiniAppRecyclerViewAdapter.b bVar, LandingPageMiniAppInfo landingPageMiniAppInfo) {
        this.a = draggableMiniAppRecyclerViewAdapter;
        this.b = bVar;
        this.c = landingPageMiniAppInfo;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZ(this, view);
        }
        OperateMonitor.onLongClick(view, b.class.getName());
        return LIZ(this, view);
    }

    public static boolean LIZ(b bVar, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(bVar.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.DraggableMiniAppRecyclerViewAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_DraggableMiniAppRecyclerViewAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        DraggableMiniAppRecyclerViewAdapter.c cVar = bVar.a.c;
        if (cVar != null) {
            View itemView = bVar.b.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            cVar.LIZ(itemView, bVar.c, bVar.a.d);
        }
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

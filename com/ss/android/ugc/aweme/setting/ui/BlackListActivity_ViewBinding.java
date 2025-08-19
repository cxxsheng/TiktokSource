package com.ss.android.ugc.aweme.setting.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes33.dex */
public class BlackListActivity_ViewBinding implements Unbinder {
    public BlackListActivity LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        BlackListActivity blackListActivity = this.LIZ;
        if (blackListActivity != null) {
            this.LIZ = null;
            blackListActivity.a = null;
            blackListActivity.b = null;
            blackListActivity.c = null;
            blackListActivity.d = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public BlackListActivity_ViewBinding(final BlackListActivity blackListActivity, View view) {
        this.LIZ = blackListActivity;
        Utils.findRequiredViewAsType(view, R.id.root_view, "field 'mRootView'", LinearLayout.class);
        blackListActivity.getClass();
        Utils.findRequiredViewAsType(view, R.id.zub, "field 'mTitleBar'", ButtonTitleBar.class);
        blackListActivity.a = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'mBack' and method 'back'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'mBack'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.10Wp
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                blackListActivity.onBackPressed();
            }
        });
        blackListActivity.b = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.b0p, "field 'mStatusView'", DmtStatusView.class);
        blackListActivity.c = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.b0o, "field 'mRecyclerView'", RecyclerView.class);
        blackListActivity.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
    }
}

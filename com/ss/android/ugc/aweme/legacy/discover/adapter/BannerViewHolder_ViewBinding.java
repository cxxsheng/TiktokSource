package com.ss.android.ugc.aweme.legacy.discover.adapter;

import X.C427500Gin;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes28.dex */
public class BannerViewHolder_ViewBinding implements Unbinder {
    public C427500Gin LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        if (this.LIZ != null) {
            this.LIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public BannerViewHolder_ViewBinding(final C427500Gin c427500Gin, View view) {
        this.LIZ = c427500Gin;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.wzp, "field 'mSdCover' and method 'clickCover'");
        Utils.castView(viewFindRequiredView, R.id.wzp, "field 'mSdCover'", SmartImageView.class);
        c427500Gin.getClass();
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0t36
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c427500Gin.getClass();
                C10W6.LJIIIZ();
            }
        });
    }
}

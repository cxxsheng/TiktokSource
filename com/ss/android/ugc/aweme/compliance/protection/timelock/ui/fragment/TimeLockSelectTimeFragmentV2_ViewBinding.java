package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.C837170Wm0;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class TimeLockSelectTimeFragmentV2_ViewBinding implements Unbinder {
    public C837170Wm0 LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C837170Wm0 c837170Wm0 = this.LIZ;
        if (c837170Wm0 != null) {
            this.LIZ = null;
            c837170Wm0.c = null;
            c837170Wm0.d = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public TimeLockSelectTimeFragmentV2_ViewBinding(final C837170Wm0 c837170Wm0, View view) {
        this.LIZ = c837170Wm0;
        c837170Wm0.c = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        c837170Wm0.d = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.container, "field 'mContainerLayout'", ViewGroup.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "method 'back'");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Wm5
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c837170Wm0.getActivity().onBackPressed();
            }
        });
    }
}

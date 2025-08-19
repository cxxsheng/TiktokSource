package com.ss.android.ugc.aweme.music.ui;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class EditOriginMusicTitleActivity_ViewBinding implements Unbinder {
    public EditOriginMusicTitleActivity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    @Override // butterknife.Unbinder
    public final void unbind() {
        EditOriginMusicTitleActivity editOriginMusicTitleActivity = this.LIZ;
        if (editOriginMusicTitleActivity != null) {
            this.LIZ = null;
            editOriginMusicTitleActivity.a = null;
            editOriginMusicTitleActivity.b = null;
            editOriginMusicTitleActivity.c = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public EditOriginMusicTitleActivity_ViewBinding(final EditOriginMusicTitleActivity editOriginMusicTitleActivity, View view) {
        this.LIZ = editOriginMusicTitleActivity;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'backBtn' and method 'onViewClicked'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'backBtn'", ImageView.class);
        editOriginMusicTitleActivity.getClass();
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0ky4
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                editOriginMusicTitleActivity.onViewClicked(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.f_7_res_0x7f0a2d06, "field 'doneBtn' and method 'onViewClicked'");
        editOriginMusicTitleActivity.a = (Button) Utils.castView(viewFindRequiredView2, R.id.f_7_res_0x7f0a2d06, "field 'doneBtn'", Button.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0ky5
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                editOriginMusicTitleActivity.onViewClicked(view2);
            }
        });
        editOriginMusicTitleActivity.b = (EditText) Utils.findRequiredViewAsType(view, R.id.ruz, "field 'musicTitleEdt'", EditText.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.dtd, "field 'clearBtn' and method 'onViewClicked'");
        editOriginMusicTitleActivity.c = (ImageButton) Utils.castView(viewFindRequiredView3, R.id.dtd, "field 'clearBtn'", ImageButton.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0ky6
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                editOriginMusicTitleActivity.onViewClicked(view2);
            }
        });
    }
}

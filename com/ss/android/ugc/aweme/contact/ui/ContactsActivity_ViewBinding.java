package com.ss.android.ugc.aweme.contact.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;

/* loaded from: classes33.dex */
public class ContactsActivity_ViewBinding implements Unbinder {
    public ContactsActivity LIZ;
    public View LIZIZ;
    public View LIZJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ContactsActivity contactsActivity = this.LIZ;
        if (contactsActivity != null) {
            this.LIZ = null;
            contactsActivity.k = null;
            contactsActivity.d = null;
            contactsActivity.n = null;
            contactsActivity.l = null;
            contactsActivity.f = null;
            contactsActivity.f9264t = null;
            contactsActivity.u = null;
            contactsActivity.r = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ContactsActivity_ViewBinding(final ContactsActivity contactsActivity, View view) {
        this.LIZ = contactsActivity;
        contactsActivity.k = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.cj, "field 'mListView'", RecyclerView.class);
        contactsActivity.d = (TextTitleBar) Utils.findRequiredViewAsType(view, R.id.title_bar, "field 'mTitleBar'", TextTitleBar.class);
        contactsActivity.n = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        contactsActivity.l = (SwipeRefreshLayout) Utils.findRequiredViewAsType(view, R.id.s73, "field 'mRefreshLayout'", SwipeRefreshLayout.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.dw6, "field 'ivBindPhone' and method 'closeBindPhoneHint'");
        Utils.castView(viewFindRequiredView, R.id.dw6, "field 'ivBindPhone'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.10cw
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                contactsActivity.f.setVisibility(8);
                SharePrefCache.inst().getHasEnterBindPhone().LIZLLL(Boolean.TRUE, false);
            }
        });
        contactsActivity.f = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.hrc, "field 'enterBindRl'", RelativeLayout.class);
        contactsActivity.f9264t = (RoundCornerFrameLayout) Utils.findRequiredViewAsType(view, R.id._3_e_res_0x7f0ac441, "field 'thirdPlatformContainer'", RoundCornerFrameLayout.class);
        contactsActivity.u = (LinearLayout) Utils.findRequiredViewAsType(view, R.id._3_f_res_0x7f0ac442, "field 'thirdPlatformInnerContainer'", LinearLayout.class);
        contactsActivity.r = (ContactFollowTaskView) Utils.findRequiredViewAsType(view, R.id.jek, "field 'followTaskView'", ContactFollowTaskView.class);
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.hrd, "method 'enterBindPhone'");
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.10cx
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                ContactsActivity contactsActivity2 = contactsActivity;
                contactsActivity2.getClass();
                ((C0VMG) AccountProxyService.bindService()).LIZIZ(contactsActivity2, "", null, null);
            }
        });
    }
}

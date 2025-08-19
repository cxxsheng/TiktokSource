package com.ss.android.ugc.aweme.closefriends.dialog;

import X.C1452205fZ;
import X.C831970Wdc;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloseFriendsExplanationPanel extends DuxBasicPanelFragment {
    public static final C1452205fZ Companion = new Object() { // from class: X.05fZ
    };
    public DuxTextView firstSubTextView;
    public DuxTextView firstTextView;
    public DuxButton iKnowButton;
    public DuxTextView secondSubTextView;
    public DuxTextView secondTextView;
    public DuxTextView titleTextView;

    public final void clickDismissPanel() {
        dismissAllowingStateLoss();
    }

    private final void initPanelContent() {
        DuxTextView duxTextView = this.titleTextView;
        if (duxTextView != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxTextView.setText(CloseFriendsExplanationConfig.LIZ().LJFF());
        }
        DuxTextView duxTextView2 = this.firstTextView;
        if (duxTextView2 != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxTextView2.setText(CloseFriendsExplanationConfig.LIZ().LIZIZ());
        }
        DuxTextView duxTextView3 = this.firstSubTextView;
        if (duxTextView3 != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxTextView3.setText(CloseFriendsExplanationConfig.LIZ().LIZJ());
        }
        DuxTextView duxTextView4 = this.secondTextView;
        if (duxTextView4 != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxTextView4.setText(CloseFriendsExplanationConfig.LIZ().LIZLLL());
        }
        DuxTextView duxTextView5 = this.secondSubTextView;
        if (duxTextView5 != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxTextView5.setText(CloseFriendsExplanationConfig.LIZ().LJ());
        }
        DuxButton duxButton = this.iKnowButton;
        if (duxButton != null) {
            CloseFriendsExplanationConfig.LIZ.getClass();
            duxButton.setText(CloseFriendsExplanationConfig.LIZ().LIZ());
        }
        DuxButton duxButton2 = this.iKnowButton;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 1565));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C831970Wdc c831970Wdc;
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            c831970Wdc = new C831970Wdc(context, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c831970Wdc.LJII, new ACListenerS40S0100000_2(this, 1566));
            setUseToneBg(true);
            setAutoSwitchDayNight(true);
        } else {
            c831970Wdc = null;
        }
        setPanelHeader(c831970Wdc);
        setOutsideClickListener(new ACListenerS40S0100000_2(this, 1567));
    }

    private final void initView(View view) {
        this.titleTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e50);
        this.firstTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4e);
        this.firstSubTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4d);
        this.secondTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5p);
        this.secondSubTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5o);
        this.iKnowButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b53);
        initPanelContent();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12e0, viewGroup, false);
    }
}

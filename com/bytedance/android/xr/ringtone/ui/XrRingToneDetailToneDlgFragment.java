package com.bytedance.android.xr.ringtone.ui;

import X.C1305004wv;
import X.C1754270vdu;
import X.C1820090xM4;
import X.C1825860xVN;
import X.C1828160xZ5;
import X.C1828170xZ6;
import X.C438850H2q;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.ui.select.page.enumm.XrRingTonePageState;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneDetailViewModel;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import java.io.Serializable;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class XrRingToneDetailToneDlgFragment extends XrBaseRingToneDlgFragment {
    public static final C1825860xVN Companion = new Object() { // from class: X.0xVN
    };
    public View btnClose;
    public View btnMusicPlay;
    public View btnSetMyRingTone;
    public DuxTextView btnUseSame;
    public RemoteImageView ivMusicCover;
    public XrRingToneMediatorViewModel mediatorViewModel;
    public String musicId;
    public JumpRingToneParams params;
    public boolean showPlayIcon = true;
    public DuxTextView tvDetailDesc;
    public DuxTextView tvDetailTitle;
    public DuxTextView tvMusicAuthor;
    public MarqueeTextView tvMusicTitle;
    public C1828170xZ6 uiViewModel;
    public XrRingToneDetailViewModel viewModel;

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/xr/ringtone/ui/XrRingToneDetailToneDlgFragment";
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "XrRingToneDetailToneDlgFragment";
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment
    public int layoutResId() {
        return R.layout.__res_0x7f0d4563;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneDlgFragment
    public XrBaseRingToneInnerDlg dialog() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new XrRingDetailToneInnerDlg(contextRequireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.mediatorViewModel;
        if (xrRingToneMediatorViewModel != null) {
            xrRingToneMediatorViewModel.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        XrRingToneMediatorViewModel xrRingToneMediatorViewModel;
        super.onResume();
        View view = this.btnMusicPlay;
        if (view != null && view.isSelected() && (xrRingToneMediatorViewModel = this.mediatorViewModel) != null) {
            xrRingToneMediatorViewModel.al1();
        }
    }

    private final void query() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!C438850H2q.LIZ(contextRequireContext)) {
            TuplesKt.to(this.uiViewModel, XrRingTonePageState.EMPTY);
            return;
        }
        TuplesKt.to(this.uiViewModel, XrRingTonePageState.LOADING);
        XrRingToneDetailViewModel xrRingToneDetailViewModel = this.viewModel;
        if (xrRingToneDetailViewModel == null) {
            return;
        }
        xrRingToneDetailViewModel.Yk1(this.musicId);
    }

    public final void showDefaultView() {
        DuxTextView duxTextView = this.tvMusicAuthor;
        if (duxTextView != null) {
            duxTextView.setBackgroundResource(R.drawable.__res_0x7f087591);
        }
        MarqueeTextView marqueeTextView = this.tvMusicTitle;
        if (marqueeTextView != null) {
            marqueeTextView.setBackgroundResource(R.drawable.__res_0x7f087591);
        }
        showOrHidePlayIcon(false);
        DuxTextView duxTextView2 = this.btnUseSame;
        if (duxTextView2 != null) {
            duxTextView2.setEnabled(false);
        }
        DuxTextView duxTextView3 = this.btnUseSame;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f06254b));
        }
        MarqueeTextView marqueeTextView2 = this.tvMusicTitle;
        if (marqueeTextView2 != null) {
            marqueeTextView2.setMarqueeEnable(false);
        }
    }

    public final void showEmpty() {
        String string;
        showDefaultView();
        MarqueeTextView marqueeTextView = this.tvMusicTitle;
        if (marqueeTextView != null) {
            marqueeTextView.setText("");
        }
        DuxTextView duxTextView = this.tvMusicAuthor;
        if (duxTextView != null) {
            duxTextView.setText("");
        }
        DuxTextView duxTextView2 = this.tvDetailTitle;
        String string2 = null;
        if (duxTextView2 != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11bb26);
            } else {
                string = null;
            }
            duxTextView2.setText(string);
        }
        DuxTextView duxTextView3 = this.tvDetailDesc;
        if (duxTextView3 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                string2 = context2.getString(R.string.__res_0x7f11bb23);
            }
            duxTextView3.setText(string2);
        }
    }

    public final void showErrorView() {
        String string;
        showDefaultView();
        DuxTextView duxTextView = this.tvDetailTitle;
        String string2 = null;
        if (duxTextView != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11bb27);
            } else {
                string = null;
            }
            duxTextView.setText(string);
        }
        DuxTextView duxTextView2 = this.tvDetailDesc;
        if (duxTextView2 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                string2 = context2.getString(R.string.__res_0x7f11bb24);
            }
            duxTextView2.setText(string2);
        }
        MarqueeTextView marqueeTextView = this.tvMusicTitle;
        if (marqueeTextView != null) {
            marqueeTextView.setText("");
        }
        DuxTextView duxTextView3 = this.tvMusicAuthor;
        if (duxTextView3 != null) {
            duxTextView3.setText("");
        }
    }

    private final void initViewModels() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(this, "fragment");
        this.viewModel = (XrRingToneDetailViewModel) ViewModelProviders.of(this).get(XrRingToneDetailViewModel.class);
        this.uiViewModel = (C1828170xZ6) ViewModelProviders.of(this).get(C1828170xZ6.class);
        XrRingToneMediatorViewModel xrRingToneMediatorViewModelLIZ = C1828160xZ5.LIZ(this);
        this.mediatorViewModel = xrRingToneMediatorViewModelLIZ;
        if (xrRingToneMediatorViewModelLIZ != null) {
            xrRingToneMediatorViewModelLIZ.b = this.params;
        }
        C1828170xZ6 c1828170xZ6 = this.uiViewModel;
        if (c1828170xZ6 != null && (mutableLiveData2 = c1828170xZ6.d) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C1305004wv(new ALambdaS920S0100000_36(this, 55)));
        }
        XrRingToneDetailViewModel xrRingToneDetailViewModel = this.viewModel;
        if (xrRingToneDetailViewModel != null && (mutableLiveData = xrRingToneDetailViewModel.e) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C1305004wv(new ALambdaS920S0100000_36(this, 56)));
        }
    }

    public final void showNormalView() {
        String string;
        DuxTextView duxTextView = this.tvMusicAuthor;
        if (duxTextView != null) {
            duxTextView.setBackgroundResource(0);
        }
        MarqueeTextView marqueeTextView = this.tvMusicTitle;
        if (marqueeTextView != null) {
            marqueeTextView.setBackgroundResource(0);
        }
        DuxTextView duxTextView2 = this.tvDetailTitle;
        String string2 = null;
        if (duxTextView2 != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11bb26);
            } else {
                string = null;
            }
            duxTextView2.setText(string);
        }
        DuxTextView duxTextView3 = this.tvDetailDesc;
        if (duxTextView3 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                string2 = context2.getString(R.string.__res_0x7f11bb23);
            }
            duxTextView3.setText(string2);
        }
        showOrHidePlayIcon(true);
        DuxTextView duxTextView4 = this.btnUseSame;
        if (duxTextView4 != null) {
            duxTextView4.setEnabled(true);
        }
        DuxTextView duxTextView5 = this.btnUseSame;
        if (duxTextView5 != null) {
            duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse));
        }
        MarqueeTextView marqueeTextView2 = this.tvMusicTitle;
        if (marqueeTextView2 != null) {
            marqueeTextView2.setMarqueeEnable(true);
        }
        MarqueeTextView marqueeTextView3 = this.tvMusicTitle;
        if (marqueeTextView3 != null) {
            marqueeTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.TextReverse));
        }
    }

    private final void showOrHidePlayIcon(boolean z) {
        int i = 8;
        if (!this.showPlayIcon) {
            View view = this.btnMusicPlay;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.btnMusicPlay;
        if (view2 == null) {
            return;
        }
        if (z) {
            i = 0;
        }
        view2.setVisibility(i);
    }

    @Subscribe
    public final void onRingToneRing(C1820090xM4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            View view = this.btnMusicPlay;
            if (view != null) {
                view.setSelected(false);
            }
            XrRingToneMediatorViewModel xrRingToneMediatorViewModel = this.mediatorViewModel;
            if (xrRingToneMediatorViewModel != null) {
                xrRingToneMediatorViewModel.pause();
            }
        }
    }

    public final void bindCover(Music music) {
        int i;
        RemoteImageView remoteImageView = this.ivMusicCover;
        if (remoteImageView == null) {
            return;
        }
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.LJJIJIIJIL = scaleType;
        frescoLoadParams.setUrlModel(music.getCoverMedium());
        frescoLoadParams.LJJIIJZLJL = scaleType;
        frescoLoadParams.LJJIIZI = scaleType;
        ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
        int i2 = 0;
        if (layoutParams != null) {
            i = layoutParams.height;
        } else {
            i = 0;
        }
        frescoLoadParams.LJI = i;
        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
        if (layoutParams2 != null) {
            i2 = layoutParams2.width;
        }
        frescoLoadParams.LJFF = i2;
        frescoLoadParams.setCallerId("XrRingToneDetailToneDlgFragment");
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void logPanelClick(String str) {
        String enterFrom;
        String enterMethod;
        String ringtoneSetPanelEnterMethod;
        String toUserId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        JumpRingToneParams jumpRingToneParams = this.params;
        String str2 = "";
        if (jumpRingToneParams == null || (enterFrom = jumpRingToneParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        JumpRingToneParams jumpRingToneParams2 = this.params;
        if (jumpRingToneParams2 == null || (enterMethod = jumpRingToneParams2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        JumpRingToneParams jumpRingToneParams3 = this.params;
        if (jumpRingToneParams3 != null && (toUserId = jumpRingToneParams3.getToUserId()) != null) {
            str2 = toUserId;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        eventMapBuilderNewBuilder.appendParam("button_name", str);
        JumpRingToneParams jumpRingToneParams4 = this.params;
        String ringtoneSetPanelEnterFrom = null;
        if (jumpRingToneParams4 != null) {
            ringtoneSetPanelEnterMethod = jumpRingToneParams4.getRingtoneSetPanelEnterMethod();
        } else {
            ringtoneSetPanelEnterMethod = null;
        }
        JumpRingToneParams jumpRingToneParams5 = this.params;
        if (jumpRingToneParams5 != null) {
            ringtoneSetPanelEnterFrom = jumpRingToneParams5.getRingtoneSetPanelEnterFrom();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterFrom)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_from", ringtoneSetPanelEnterFrom);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(ringtoneSetPanelEnterMethod)) {
            eventMapBuilderNewBuilder.appendParam("ringtone_set_panel_enter_method", ringtoneSetPanelEnterMethod);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_set_panel_btn_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.ui.XrRingToneDetailToneDlgFragment", "com.bytedance.android.xr.ringtone.ui.XrRingToneDetailToneDlgFragment", "logPanelClick", "(Ljava/lang/String;)V", "0");
    }

    private final void initViews(View view) {
        this.tvDetailTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._144_res_0x7f0ab6a3);
        this.tvDetailDesc = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._140_res_0x7f0ab69f);
        this.tvMusicTitle = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2qi_res_0x7f0abaa6);
        this.tvMusicAuthor = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2p3_res_0x7f0aba93);
        this.btnMusicPlay = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ck7);
        this.ivMusicCover = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_n);
        this.btnClose = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bex);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cqh);
        this.btnUseSame = duxTextView;
        if (duxTextView != null) {
            duxTextView.setEnabled(false);
        }
        this.btnSetMyRingTone = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cn7);
        DuxTextView duxTextView2 = this.btnUseSame;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS73S0100000_36(this, 10));
        }
        View view2 = this.btnSetMyRingTone;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS73S0100000_36(this, 11));
        }
        View view3 = this.btnClose;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 1007));
        }
        View view4 = this.btnMusicPlay;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.btnMusicPlay;
        if (view5 != null) {
            view5.setSelected(false);
        }
        View view6 = this.btnMusicPlay;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2(this, 1008));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        JumpRingToneParams jumpRingToneParams;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        String musicId = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("jump_ring_tone_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof JumpRingToneParams) {
            jumpRingToneParams = (JumpRingToneParams) serializable;
        } else {
            jumpRingToneParams = null;
        }
        this.params = jumpRingToneParams;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("key_show_play_icon");
        } else {
            z = true;
        }
        this.showPlayIcon = z;
        JumpRingToneParams jumpRingToneParams2 = this.params;
        if (jumpRingToneParams2 != null) {
            musicId = jumpRingToneParams2.getMusicId();
        }
        this.musicId = musicId;
        initViews(view);
        initViewModels();
        query();
    }
}

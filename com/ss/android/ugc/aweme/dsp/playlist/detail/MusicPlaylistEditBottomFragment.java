package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.C2190321Ah9;
import X.InterfaceC2191941Ajl;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListPermission;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.publish.PlaylistEditDialogClickArea;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistEditBottomFragment;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistEditBottomFragment extends BottomSheetDialogFragment implements SceneInterface {
    public final InterfaceC2191941Ajl callBack;
    public final String enterMethod;
    public final boolean fromPublish;
    public View mAddPlaylistSongTV;
    public View mAdvanceSettingsContainer;
    public View mBatchManagementBtn;
    public View mDelPlaylistTV;
    public View mEditPlaylistTV;
    public boolean mHasHandleSetting;
    public View mPlaylistEditDialogClose;
    public TextView mPlaylistPrivacyContentTV;
    public View mPlaylistPrivacyTV;
    public TextView mPlaylistTitleTV;
    public final SongListInfo playlistInfo;
    public final String previousPage;
    public final PublishPlaylistAnchorInfo publishPlaylistAnchorInfo;
    public final boolean useMiniLuna;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/detail/MusicPlaylistEditBottomFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicPlaylistEditBottomFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    public final InterfaceC2191941Ajl getCallBack() {
        return this.callBack;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final SongListInfo getPlaylistInfo() {
        return this.playlistInfo;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    private final boolean isBatchManagementDisable() {
        if (this.useMiniLuna) {
            SongListPermission permission = this.playlistInfo.getPermission();
            if (permission != null && !permission.getEditSongEnable()) {
                return true;
            }
            return false;
        }
        if (this.playlistInfo.getCategory() == 4) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!this.mHasHandleSetting) {
            String id = this.playlistInfo.getId();
            if (id == null) {
                id = "";
            }
            MusicLoggerUtil.LJJJZ(id, this.enterMethod, this.previousPage, PlaylistEditDialogClickArea.Exit, this.publishPlaylistAnchorInfo);
        }
    }

    private final void bindData() {
        String string;
        TextView textView = this.mPlaylistTitleTV;
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f11609e, this.playlistInfo.getTitle()));
        }
        int privacyStatus = this.playlistInfo.getPrivacyStatus();
        if (privacyStatus != 0) {
            if (privacyStatus != 2) {
                string = "";
            } else {
                string = getString(R.string.__res_0x7f11609a);
            }
        } else {
            string = getString(R.string.__res_0x7f116098);
        }
        Intrinsics.checkNotNull(string);
        TextView textView2 = this.mPlaylistPrivacyContentTV;
        if (textView2 != null) {
            textView2.setText(string);
        }
    }

    private final void logEnterPlaylistSetting() {
        String id = this.playlistInfo.getId();
        if (id == null) {
            id = "";
        }
        String str = this.enterMethod;
        String previousPage = this.previousPage;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.publishPlaylistAnchorInfo;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", id);
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_playlist_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logEnterPlaylistSetting", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    private final void setListener() {
        View view = this.mEditPlaylistTV;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.1Ajg
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = this.a;
                    musicPlaylistEditBottomFragment.mHasHandleSetting = true;
                    musicPlaylistEditBottomFragment.dismiss();
                    this.a.getCallBack().Ue();
                    String id = this.a.getPlaylistInfo().getId();
                    if (id == null) {
                        id = "";
                    }
                    MusicLoggerUtil.LJJJZ(id, this.a.getEnterMethod(), this.a.getPreviousPage(), PlaylistEditDialogClickArea.Edit, this.a.publishPlaylistAnchorInfo);
                }
            });
        }
        View view2 = this.mAddPlaylistSongTV;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.1Ajh
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = this.a;
                    musicPlaylistEditBottomFragment.mHasHandleSetting = true;
                    musicPlaylistEditBottomFragment.dismiss();
                    this.a.getCallBack().iB();
                    String id = this.a.getPlaylistInfo().getId();
                    if (id == null) {
                        id = "";
                    }
                    MusicLoggerUtil.LJJJZ(id, this.a.getEnterMethod(), this.a.getPreviousPage(), PlaylistEditDialogClickArea.AddSong, this.a.publishPlaylistAnchorInfo);
                }
            });
        }
        View view3 = this.mPlaylistPrivacyTV;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new DebounceOnClickListener() { // from class: X.1Aji
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view4) {
                    MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = this.a;
                    musicPlaylistEditBottomFragment.mHasHandleSetting = true;
                    musicPlaylistEditBottomFragment.dismiss();
                    this.a.getCallBack().dx();
                }
            });
        }
        View view4 = this.mDelPlaylistTV;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new DebounceOnClickListener() { // from class: X.1Ajj
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view5) {
                    MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = this.a;
                    musicPlaylistEditBottomFragment.mHasHandleSetting = true;
                    musicPlaylistEditBottomFragment.dismiss();
                    this.a.getCallBack().Xs();
                }
            });
        }
        View view5 = this.mPlaylistEditDialogClose;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlaylistEditDialogClose");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new DebounceOnClickListener() { // from class: X.1Ajk
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view6) {
                this.a.dismiss();
            }
        });
        View view6 = this.mBatchManagementBtn;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new DebounceOnClickListener() { // from class: X.1Ajf
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view7) {
                    MusicPlaylistEditBottomFragment musicPlaylistEditBottomFragment = this.a;
                    musicPlaylistEditBottomFragment.mHasHandleSetting = true;
                    musicPlaylistEditBottomFragment.dismiss();
                    this.a.getCallBack().Yb();
                    String id = this.a.getPlaylistInfo().getId();
                    String str = "";
                    if (id == null) {
                        id = "";
                    }
                    String previousPage = this.a.getPreviousPage();
                    PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.a.publishPlaylistAnchorInfo;
                    Intrinsics.checkNotNullParameter(previousPage, "previousPage");
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("playlist_id", id);
                    eventMapBuilder.appendParam("enter_from", "playlist_detail");
                    eventMapBuilder.appendParam("previous_page", previousPage);
                    C2190321Ah9.LIZ(eventMapBuilder, publishPlaylistAnchorInfo);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_manage_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistManageClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
                    String id2 = this.a.getPlaylistInfo().getId();
                    if (id2 != null) {
                        str = id2;
                    }
                    MusicLoggerUtil.LJJJZ(str, this.a.getEnterMethod(), this.a.getPreviousPage(), PlaylistEditDialogClickArea.Manage, this.a.publishPlaylistAnchorInfo);
                }
            });
        }
    }

    private final void initView(View view) {
        SongListPermission permission;
        SongListPermission permission2;
        SongListPermission permission3;
        SongListPermission permission4;
        SongListPermission permission5;
        this.mPlaylistTitleTV = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xn_res_0x7f0abbc4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xk_res_0x7f0abbc1);
        this.mEditPlaylistTV = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (permission5 = this.playlistInfo.getPermission()) != null && !permission5.getEditEnable()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.2f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setEnabled(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xh_res_0x7f0abbbe);
        this.mAddPlaylistSongTV = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (permission4 = this.playlistInfo.getPermission()) != null && !permission4.m810getAddSongEnable()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.2f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xl_res_0x7f0abbc2);
        this.mPlaylistPrivacyTV = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (permission3 = this.playlistInfo.getPermission()) != null && !permission3.getPrivacyEnable()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.2f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setEnabled(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tp__res_0x7f0a81a9);
        this.mBatchManagementBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            if (isBatchManagementDisable()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setAlpha(0.2f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setEnabled(false);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.mm__res_0x7f0a5541);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f084571);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xm_res_0x7f0abbc3);
        this.mPlaylistPrivacyContentTV = textView;
        if (textView != null && (permission2 = this.playlistInfo.getPermission()) != null && !permission2.getPrivacyEnable()) {
            textView.setAlpha(0.2f);
            textView.setEnabled(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2xj_res_0x7f0abbc0);
        this.mDelPlaylistTV = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null && (permission = this.playlistInfo.getPermission()) != null && !permission.getDeleteEnable()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setAlpha(0.2f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setEnabled(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nb__res_0x7f0a59d5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mPlaylistEditDialogClose = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._8o_res_0x7f0a05bf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            if (this.fromPublish) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        bindData();
        setListener();
        logEnterPlaylistSetting();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d23f7, viewGroup, false);
    }

    public MusicPlaylistEditBottomFragment(SongListInfo playlistInfo, InterfaceC2191941Ajl callBack, String enterMethod, String previousPage, boolean z, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(playlistInfo, "playlistInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.playlistInfo = playlistInfo;
        this.callBack = callBack;
        this.enterMethod = enterMethod;
        this.previousPage = previousPage;
        this.fromPublish = z;
        this.publishPlaylistAnchorInfo = publishPlaylistAnchorInfo;
        this.useMiniLuna = z2;
    }
}

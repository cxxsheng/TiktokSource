package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.InterfaceC2187691Acu;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistShootBottomFragment extends BottomSheetDialogFragment implements SceneInterface {
    public final InterfaceC2187691Acu callBack;
    public final boolean isShowOnKey;
    public final String playlistId;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/detail/MusicPlaylistShootBottomFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicPlaylistShootBottomFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    public final InterfaceC2187691Acu getCallBack() {
        return this.callBack;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final boolean isShowOnKey() {
        return this.isShowOnKey;
    }

    public MusicPlaylistShootBottomFragment() {
        this("", new InterfaceC2187691Acu() { // from class: X.1Acv
            @Override // X.InterfaceC2187691Acu
            public final void Qa() {
            }

            @Override // X.InterfaceC2187691Acu
            public final void nW0() {
            }

            @Override // X.InterfaceC2187691Acu
            public final void pe() {
            }
        }, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicPlaylistShootBottomFragment(String playlistId) {
        this(playlistId, new InterfaceC2187691Acu() { // from class: X.1Acv
            @Override // X.InterfaceC2187691Acu
            public final void Qa() {
            }

            @Override // X.InterfaceC2187691Acu
            public final void nW0() {
            }

            @Override // X.InterfaceC2187691Acu
            public final void pe() {
            }
        }, true);
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    public final void logSelectPlaylistEvent(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        eventMapBuilderNewBuilder.appendParam("playlist_id", this.playlistId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_playlist_video_shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistShootBottomFragment", "com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistShootBottomFragment", "logSelectPlaylistEvent", "(Ljava/lang/String;)V", "0");
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.siz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.1Acr
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                this.a.logSelectPlaylistEvent("playlist_auto_product_entrance");
                this.a.dismiss();
                this.a.getCallBack().nW0();
            }
        });
        if (!this.isShowOnKey) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3x1_res_0x7f0ac225), new DebounceOnClickListener() { // from class: X.1Acs
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                this.a.logSelectPlaylistEvent("playlist_content_upload_entrance");
                this.a.dismiss();
                this.a.getCallBack().Qa();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x7j), new DebounceOnClickListener() { // from class: X.1Act
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                this.a.logSelectPlaylistEvent("my_playlist_shoot_entrance");
                this.a.dismiss();
                this.a.getCallBack().pe();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b), new DebounceOnClickListener() { // from class: X.1Acq
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                this.a.dismiss();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicPlaylistShootBottomFragment(String playlistId, InterfaceC2187691Acu callBack) {
        this(playlistId, callBack, true);
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d23f8, viewGroup, false);
    }

    public MusicPlaylistShootBottomFragment(String playlistId, InterfaceC2187691Acu callBack, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.playlistId = playlistId;
        this.callBack = callBack;
        this.isShowOnKey = z;
    }
}

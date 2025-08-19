package com.ss.android.ugc.aweme.album.als.search.authority;

import X.C1273304ro;
import X.C1868270ybm;
import X.C2268221DjV;
import X.C2386709Gs;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter$changeAuthorityStatus$1;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchAuthorityChange$$inlined$runOnIOThread$1;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobAlbumSearchAuthorityPageShow$$inlined$runOnIOThread$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class AlbumAuthorityFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C2386709Gs Companion = new C2386709Gs();
    public AvAlbumModel avAlbumModel;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/als/search/authority/AlbumAuthorityFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AlbumAuthorityFragment";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        String str;
        super.onStart();
        AvAlbumModel avAlbumModel = this.avAlbumModel;
        if (AlbumAuthorityDataCenter.LIZ()) {
            str = "on";
        } else {
            str = "off";
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchAuthorityPageShow$$inlined$runOnIOThread$1(null, avAlbumModel, str), 2, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        AvAlbumModel avAlbumModel;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120ccc);
        Bundle arguments = getArguments();
        if (arguments != null) {
            avAlbumModel = (AvAlbumModel) arguments.getParcelable("album_model");
        } else {
            avAlbumModel = null;
        }
        this.avAlbumModel = avAlbumModel;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        AvAlbumModel avAlbumModel = this.avAlbumModel;
        if (avAlbumModel != null) {
            outState.putParcelable("album_model", avAlbumModel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            bottomSheetDialog.findViewById(R.id.ehu);
            Window window = bottomSheetDialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
            }
            Window window2 = bottomSheetDialog.getWindow();
            if (window2 != null) {
                window2.setStatusBarColor(0);
            }
            View view = getView();
            if (view != null) {
                C1273304ro.LIZ(bottomSheetDialog, view);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.aut47.alb10", "s", "java/lang/Exception", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJFF("AlbumAuthorityFragment", "show dialog exception!");
            C1868270ybm.LIZJ.LJI("AlbumAuthorityFragment", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywo);
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setChecked(AlbumAuthorityDataCenter.LIZ());
            dmtSettingSwitch.setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.099F
                @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
                public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch2, boolean z) {
                    String str;
                    ((Keva) AlbumAuthorityDataCenter.LIZIZ.getValue()).storeBoolean("local_authority_granted", z);
                    GlobalScope globalScope = GlobalScope.INSTANCE;
                    BuildersKt__Builders_commonKt.launch$default(globalScope, Dispatchers.getMain().getImmediate(), null, new AlbumAuthorityDataCenter$changeAuthorityStatus$1(z, null), 2, null);
                    if (!z) {
                        this.LIZ.dismiss();
                    }
                    AvAlbumModel avAlbumModel = this.LIZ.avAlbumModel;
                    if (z) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    BuildersKt__Builders_commonKt.launch$default(globalScope, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchAuthorityChange$$inlined$runOnIOThread$1(null, avAlbumModel, str), 2, null);
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zn__res_0x7f0aa757);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(dmtSettingSwitch, 1418));
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode() && (view instanceof ViewGroup)) {
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup((ViewGroup) view, true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ee0, viewGroup, false);
    }
}

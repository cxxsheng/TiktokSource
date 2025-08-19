package com.bytedance.minigame.merge.appbase.media.chooser.view;

import X.C0XNL;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.bdpbase.util.UriUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaCaptureUtils;
import com.bytedance.minigame.merge.appbase.media.chooser.adapter.VideoThumbLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;

/* loaded from: classes30.dex */
public class BdpMediaPreviewItemFragment extends Fragment implements SceneInterface {
    public ImageView mPhotoView;
    public ImageView mPlayerView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/minigame/merge/appbase/media/chooser/view/BdpMediaPreviewItemFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BdpMediaPreviewItemFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setRetainInstance(true);
        super.onCreate(bundle);
    }

    private void initPlayerView(final BdpMediaEntity bdpMediaEntity) throws Throwable {
        final Context applicationContext = getContext().getApplicationContext();
        if (getActivity() == null) {
            return;
        }
        if (bdpMediaEntity.mediaType == 3) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(bdpMediaEntity.path);
                this.mPhotoView.setImageBitmap(mediaMetadataRetriever.getFrameAtTime());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.bdp92", "inplav", "java/lang/Exception", ProfileManager.VERSION);
                String videoThumbPath = BdpMediaCaptureUtils.getVideoThumbPath(applicationContext, bdpMediaEntity.id);
                if (videoThumbPath != null && new File(videoThumbPath).exists()) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(videoThumbPath));
                    bdpLoadImageOptions.centerCrop();
                    bdpLoadImageOptions.resize(UIUtils.getScreenWidth(applicationContext), UIUtils.getScreenHeight(applicationContext));
                    bdpLoadImageOptions.into(this.mPhotoView);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions);
                } else {
                    new VideoThumbLoader().showThumb(bdpMediaEntity.path, this.mPhotoView);
                }
            }
            this.mPlayerView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mPlayerView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.view.BdpMediaPreviewItemFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1__onClick$___twin___(View view) {
                    try {
                        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
                        Uri uriForFile = UriUtil.getUriForFile(applicationContext, new File(bdpMediaEntity.path), hostInfo.getFileProvider());
                        BdpMediaPreviewItemFragment bdpMediaPreviewItemFragment = BdpMediaPreviewItemFragment.this;
                        bdpMediaPreviewItemFragment.startActivity(UriUtil.generateViewFileIntent(bdpMediaPreviewItemFragment.getContext(), uriForFile, "video/*"));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.med.cho3.v.BdpMediaPreviewItemFragment$1", "com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.med.cho3.v.BdpMediaPreviewItemFragment$1", "com_bytedance_minigame_merge_appbase_media_chooser_view_BdpMediaPreviewItemFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(bdpMediaEntity.path));
        bdpLoadImageOptions2.centerCrop();
        bdpLoadImageOptions2.resize(UIUtils.getScreenWidth(applicationContext), UIUtils.getScreenHeight(applicationContext));
        bdpLoadImageOptions2.into(this.mPhotoView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(applicationContext, bdpLoadImageOptions2);
    }

    public static BdpMediaPreviewItemFragment newInstance(BdpMediaEntity bdpMediaEntity, String str) {
        BdpMediaPreviewItemFragment bdpMediaPreviewItemFragment = new BdpMediaPreviewItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("media", bdpMediaEntity);
        bdpMediaPreviewItemFragment.setArguments(bundle);
        return bdpMediaPreviewItemFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        this.mPhotoView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axx);
        this.mPlayerView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axy);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        initPlayerView((BdpMediaEntity) arguments.getParcelable("media"));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d059c, viewGroup, false);
    }
}

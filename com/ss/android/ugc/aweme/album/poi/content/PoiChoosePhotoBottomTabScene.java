package com.ss.android.ugc.aweme.album.poi.content;

import X.C0QLH;
import X.C0QO1;
import X.C1373670lk2;
import X.C673090QLo;
import X.C673320QMl;
import X.C680160QfL;
import X.C680170QfM;
import X.C682030QiM;
import X.InterfaceC672920QKx;
import X.InterfaceC680200QfP;
import X.InterfaceC680210QfQ;
import X.InterfaceC694490R5w;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.poi.content.PoiChoosePhotoBottomTabScene;
import com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.v2.ChooseAlbumFragmentV2;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiRecordConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.AlbumVBoost;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiChoosePhotoBottomTabScene extends MvChoosePhotoScene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final Runnable b;
    public final C680160QfL c;
    public final Lazy d;
    public final C673320QMl e;
    public final PoiChoosePhotoBottomTabScene$videoImageMixedControllerCreator$1 f;

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final boolean enableAlbumSearch() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene, X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final C673090QLo getFragmentCreator() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final C0QLH getVideoImageMixedControllerCreator() {
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiChoosePhotoBottomTabScene.class, "poiCreation", "getPoiCreation()Lcom/ss/android/ugc/aweme/services/external/poi/content/PoiCreation;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    public final void Fp0(boolean z) {
        CreativeMonitorExperiment.LJII("close_album_page", new ALambdaS900S0100000_16(getAvAlbumModel(), 150));
        AlbumVBoost.LIZ();
        Object service = ServiceManager.get().getService(InterfaceC680200QfP.class);
        Intrinsics.checkNotNull(service);
        ((InterfaceC680200QfP) service).LIZIZ(this.a, z);
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene, X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
            if (navigationSceneLIZ != null && navigationSceneLIZ.onBackPressed()) {
                return true;
            }
            AlbumVBoost.LIZ();
            Fp0(true);
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0QMl] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.album.poi.content.PoiChoosePhotoBottomTabScene$videoImageMixedControllerCreator$1] */
    public PoiChoosePhotoBottomTabScene(ObjectContainer diContainer, Runnable runnable) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = runnable;
        this.c = C680170QfM.LIZIZ(diContainer, PoiCreation.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 189));
        final LifecycleOwner lifecycleOwnerLIZ = getHostLifecycleProvider().LIZ();
        final InterfaceC694490R5w delegateLogicActivity = getDelegateLogicActivity();
        this.e = new C673090QLo(lifecycleOwnerLIZ, delegateLogicActivity) { // from class: X.0QMl
            @Override // X.C673090QLo
            public final ChoosePhotoFragment LIZIZ() {
                long startTime;
                PoiRecordConfig poiRecordConfig;
                PoiRecordConfig poiRecordConfig2;
                C673290QMi c673290QMi = new C673290QMi();
                PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene = this.LIZJ;
                C680160QfL c680160QfL = poiChoosePhotoBottomTabScene.c;
                KProperty<?>[] kPropertyArr = PoiChoosePhotoBottomTabScene.g;
                boolean showQuickShoot = false;
                PoiCreation poiCreation = (PoiCreation) c680160QfL.getValue(poiChoosePhotoBottomTabScene, kPropertyArr[0]);
                if (poiCreation != null && (poiRecordConfig2 = poiCreation.getPoiRecordConfig()) != null) {
                    startTime = poiRecordConfig2.getStartTime();
                } else {
                    startTime = 0;
                }
                c673290QMi.B = startTime;
                PoiCreation poiCreation2 = (PoiCreation) poiChoosePhotoBottomTabScene.c.getValue(poiChoosePhotoBottomTabScene, kPropertyArr[0]);
                if (poiCreation2 != null && (poiRecordConfig = poiCreation2.getPoiRecordConfig()) != null) {
                    showQuickShoot = poiRecordConfig.getShowQuickShoot();
                }
                c673290QMi.C = showQuickShoot;
                c673290QMi.D = poiChoosePhotoBottomTabScene.b;
                return c673290QMi;
            }

            @Override // X.C673090QLo
            public final AlbumFolderPage LIZ(AvAlbumModel avAlbumModel) {
                Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
                return new ChooseAlbumFragmentV2() { // from class: X.0QLr
                    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.v2.ChooseAlbumFragmentV2, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/album/ui/fragment/folder/ChooseAlbumBottomTabFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.v2.ChooseAlbumFragmentV2, X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "ChooseAlbumBottomTabFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage
                    public final int zV() {
                        return R.layout.__res_0x7f0d1e60;
                    }

                    @Override // X.C426200Ggh, androidx.fragment.app.Fragment
                    public final void onViewCreated(View view, Bundle bundle) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        Intrinsics.checkNotNullParameter(view, "view");
                        super.onViewCreated(view, bundle);
                        View view2 = this.d;
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.aho)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.color.__res_0x7f061c2c);
                        }
                        View view3 = this.d;
                        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.lfy)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
                        }
                    }
                };
            }
        };
        this.f = new C0QLH() { // from class: com.ss.android.ugc.aweme.album.poi.content.PoiChoosePhotoBottomTabScene$videoImageMixedControllerCreator$1
            @Override // X.C0QLH
            public final Function0<View> LIZ() {
                return new ALambdaS847S0100000_16(this.LIZ, 192);
            }

            @Override // X.C0QLH
            public final InterfaceC672920QKx LIZIZ() {
                PoiImageEditConfig poiImageEditConfig;
                C0QO1 c0qo1 = new C0QO1();
                PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene = this.LIZ;
                PoiCreation poiCreation = (PoiCreation) poiChoosePhotoBottomTabScene.c.getValue(poiChoosePhotoBottomTabScene, PoiChoosePhotoBottomTabScene.g[0]);
                if (poiCreation != null && (poiImageEditConfig = poiCreation.getPoiImageEditConfig()) != null && poiImageEditConfig.getSkipEditPage()) {
                    c0qo1.LJIIZILJ = R.string.__res_0x7f111dca;
                }
                return c0qo1;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = findViewById(R.id.zub);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(android.R.color.transparent);
        }
        View viewFindViewById2 = findViewById(R.id.qo0);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundResource(android.R.color.transparent);
        }
        View viewFindViewById3 = findViewById(R.id._4tw_res_0x7f0ac7cb);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundResource(android.R.color.transparent);
        }
        ImageView imageView = (ImageView) findViewById(R.id.back_btn);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08266f);
            imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f1108d8));
        }
        View viewFindViewById4 = findViewById(R.id.back_btn);
        if (viewFindViewById4 != null) {
            C1373670lk2.LIZLLL(viewFindViewById4, new ALambdaS847S0100000_16(this, BuildConfig.VERSION_CODE));
        }
        View viewFindViewById5 = findViewById(R.id.bj1);
        if (viewFindViewById5 != null) {
            C1373670lk2.LIZLLL(viewFindViewById5, new ALambdaS847S0100000_16(this, 191));
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.nnm);
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f082748);
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061c2e));
        }
        View viewFindViewById6 = findViewById(R.id.pn7);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new View.OnClickListener() { // from class: X.04fe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1197904fe.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197904fe viewOnClickListenerC1197904fe, View view2) {
                    String simpleName;
                    viewOnClickListenerC1197904fe.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197904fe.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.p.con4.PoiChoosePhotoBottomTabScene$resetViewStatus$4$1", "com_ss_android_ugc_aweme_album_poi_content_PoiChoosePhotoBottomTabScene$resetViewStatus$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewFindViewById6.setElevation(0.0f);
            viewFindViewById6.setBackgroundResource(R.color.__res_0x7f061c2c);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById6.getLayoutParams();
            if (layoutParams2 != null && (layoutParams2 instanceof RelativeLayout.LayoutParams)) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams3.addRule(13, 0);
                layoutParams3.bottomMargin = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById6, layoutParams2);
            }
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.lli);
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f084b7d);
        }
        TextView textView2 = (TextView) findViewById(R.id._2v3_res_0x7f0abb84);
        if (textView2 != null) {
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f061c2e));
        }
        TextView textView3 = (TextView) findViewById(R.id._2v1_res_0x7f0abb82);
        if (textView3 != null) {
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity3, R.color.__res_0x7f061c2e));
        }
        View viewFindViewById7 = findViewById(R.id.ehu);
        if (viewFindViewById7 != null && (layoutParams = viewFindViewById7.getLayoutParams()) != null && (layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById7, layoutParams);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.a8u);
        if (viewGroup != null) {
            viewGroup.addView((View) this.d.getValue());
        }
    }
}

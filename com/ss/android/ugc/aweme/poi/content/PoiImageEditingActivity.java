package com.ss.android.ugc.aweme.poi.content;

import X.AbstractActivityC706820RhF;
import X.C01ZR;
import X.C0KNX;
import X.C0S5B;
import X.C0SD1;
import X.C0SD9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G59;
import X.C1IUS;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C697650RIa;
import X.C701690RXo;
import X.C709450RlU;
import X.InterfaceC709770Rm0;
import X.InterfaceC716300RwX;
import Y.ACallableS404S0100000_17;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import dmt.av.video.task.ModelFetcherTask;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class PoiImageEditingActivity extends AbstractActivityC706820RhF {
    public ObjectContainer j;
    public InterfaceC716300RwX k;
    public VideoPublishEditModel l;

    /* renamed from: m, reason: collision with root package name */
    public PoiImageEditingRootScene f11677m;
    public final C709450RlU n = new C709450RlU();
    public final String o;

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    public PoiImageEditingActivity() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.o = string;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Task.call(new ACallableS404S0100000_17(this, 1), ThreadPoolHelper.getBackgroundExecutor());
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.PoiImageEditingActivity", "com_ss_android_ugc_aweme_poi_content_PoiImageEditingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.con4.PoiImageEditingActivity", "com_ss_android_ugc_aweme_poi_content_PoiImageEditingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        VideoPublishEditModel videoPublishEditModel;
        List<ImageEditBean> imageAlbumItems;
        String string;
        String musicId;
        String name = PoiImageEditingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0140);
        String session = this.o;
        Intrinsics.checkNotNullParameter(session, "session");
        ((HashMap) C0SD1.LIZ).put(session, new LinkedList());
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= 4) {
                break;
            }
            if (i != 0) {
                z = false;
            }
            C0SD9 c0sd9LIZ = C0SD1.LIZ(z);
            Object obj = ((HashMap) C0SD1.LIZ).get(session);
            Intrinsics.checkNotNull(obj);
            ((LinkedList) obj).offer(c0sd9LIZ);
            i++;
        }
        C697650RIa.LIZ(this).LIZJ = true;
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("args");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) serializableExtra) != null && videoPublishEditModel.getImageAlbumData() != null && (imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
            C709450RlU c709450RlU = this.n;
            c709450RlU.LIZ = getIntent().getBooleanExtra("extra_need_load_music", this.n.LIZ);
            c709450RlU.LIZIZ = getIntent().getBooleanExtra("extra_auto_play_music", this.n.LIZIZ);
            c709450RlU.LIZJ = getIntent().getBooleanExtra("extra_show_setting", false);
            c709450RlU.LIZLLL = getIntent().getStringArrayListExtra("key.draft.contribute.image.path");
            c709450RlU.LJ = getIntent().getBooleanExtra("extra_poi_hide_edit_toolbar", false);
            c709450RlU.LJFF = getIntent().getIntExtra("extra_music_panel_source", 0);
            String stringExtra = getIntent().getStringExtra("extra_business_scene");
            if (stringExtra == null) {
                stringExtra = "";
            }
            c709450RlU.LJI = stringExtra;
            EditUiConfig editUiConfig = new EditUiConfig();
            editUiConfig.setEnableMusicSelection(getIntent().getBooleanExtra("extra_show_music_controller", false));
            EditContextModel editContextModel = videoPublishEditModel.getEditContextModel();
            if (editContextModel == null || (string = editContextModel.getCreationId()) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            videoPublishEditModel.editUiConfig = C1IUS.LIZ(editUiConfig, string);
            videoPublishEditModel.isMuted = !this.n.LIZIZ;
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                musicId = aVMusic.getMusicId();
            } else {
                musicId = null;
            }
            if (this.n.LIZIZ && aVMusic != null && musicId != null && Intrinsics.areEqual(musicId, videoPublishEditModel.musicId)) {
                videoPublishEditModel.setMusicPath(aVMusic.path);
            }
            this.l = videoPublishEditModel;
            C2317371Fga.LJ();
            C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 100));
            AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 322));
            ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
            if (objectContainerLJFF != null) {
                this.j = objectContainerLJFF;
                Intrinsics.checkNotNull(objectContainerLJFF);
                Object objLJII = objectContainerLJFF.LJII(null, InterfaceC716300RwX.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                this.k = (InterfaceC716300RwX) objLJII;
                C2268221DjV.LIZ().LJJJLIIL().init();
                ObjectContainer objectContainer = this.j;
                Intrinsics.checkNotNull(objectContainer);
                PoiImageEditingRootScene poiImageEditingRootScene = new PoiImageEditingRootScene(objectContainer, this.o);
                poiImageEditingRootScene.y = getIntent().getBooleanExtra("extra_image_auto_play", false);
                poiImageEditingRootScene.A = getIntent().getIntExtra("extra_initial_image_index", 0);
                this.f11677m = poiImageEditingRootScene;
                C2273661DsH c2273661DsH = new C2273661DsH(this, PoiImageEditingRootScene.class);
                c2273661DsH.LIZJ = R.id.t21;
                c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0RlT
                    @Override // X.InterfaceC709770Rm0
                    public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                        Intrinsics.checkNotNullParameter(str, "<unused var>");
                        PoiImageEditingRootScene poiImageEditingRootScene2 = this.LIZ.f11677m;
                        if (poiImageEditingRootScene2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageEditingRootScene");
                            return null;
                        }
                        return poiImageEditingRootScene2;
                    }
                };
                c2273661DsH.LIZLLL = false;
                c2273661DsH.LIZ();
                new ModelFetcherTask().run();
                String stringExtra2 = getIntent().getStringExtra("extra_poi_edit_page_toast");
                if (stringExtra2 != null && (!StringsKt__StringsKt.isBlank(stringExtra2))) {
                    CreativeStyleToastFactory.LIZJ(this, stringExtra2);
                    return;
                }
                return;
            }
            return;
        }
        C1G59.LJI(C0KNX.LIZIZ, "PoiImageEditingActivity's image is empty");
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            InterfaceC716300RwX interfaceC716300RwX = this.k;
            if (interfaceC716300RwX == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreviewApi");
                interfaceC716300RwX = null;
            }
            interfaceC716300RwX.Lq(true, null);
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void r4(int i, int i2) {
        InterfaceC716300RwX interfaceC716300RwX = this.k;
        if (interfaceC716300RwX != null) {
            InterfaceC716300RwX interfaceC716300RwX2 = null;
            interfaceC716300RwX.TX0(i);
            InterfaceC716300RwX interfaceC716300RwX3 = this.k;
            if (interfaceC716300RwX3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreviewApi");
            } else {
                interfaceC716300RwX2 = interfaceC716300RwX3;
            }
            interfaceC716300RwX2.iy(i2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PoiImageEditingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("PoiImageEditingActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10004 && i2 == -1 && intent != null && intent.hasExtra("custom_sticker") && intent.hasExtra("custom_sticker_image_info")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("custom_sticker");
            Intrinsics.checkNotNull(parcelableExtra);
            Effect effect = (Effect) parcelableExtra;
            Parcelable parcelableExtra2 = intent.getParcelableExtra("custom_sticker_image_info");
            Intrinsics.checkNotNull(parcelableExtra2);
            CustomStickerInfo info = (CustomStickerInfo) parcelableExtra2;
            PoiImageEditingRootScene poiImageEditingRootScene = this.f11677m;
            if (poiImageEditingRootScene == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageEditingRootScene");
                poiImageEditingRootScene = null;
            }
            poiImageEditingRootScene.getClass();
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(info, "info");
            C0S5B c0s5b = (C0S5B) poiImageEditingRootScene.r.getValue();
            if (c0s5b != null) {
                String strLIZJ = C01ZR.LIZJ(info.LIZ());
                StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                stickerMobParams.setTabName("热门");
                stickerMobParams.setSelectFrom("custom");
                stickerMobParams.setStickerType("custom");
                stickerMobParams.setPanelPosition(1);
                String creationId = poiImageEditingRootScene.LLJJJIL().getEditContextModel().getCreationId();
                String str = "";
                if (creationId == null) {
                    creationId = "";
                }
                stickerMobParams.setCreationId(creationId);
                String shootWay = poiImageEditingRootScene.LLJJJIL().getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                stickerMobParams.setShootWay(shootWay);
                String str2 = info.a;
                if (str2 != null) {
                    str = str2;
                }
                stickerMobParams.setPropId(str);
                stickerMobParams.setCutout(info.e);
                c0s5b.e4(effect, strLIZJ, stickerMobParams);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}

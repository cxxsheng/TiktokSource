package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractActivityC706820RhF;
import X.C01ZR;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0S5B;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AO0;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C697650RIa;
import X.C719870S5m;
import X.InterfaceC1382770lyi;
import X.InterfaceC709400RlP;
import X.InterfaceC709770Rm0;
import X.InterfaceC716300RwX;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import dmt.av.video.task.ModelFetcherTask;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class SimpleImageEditActivity extends AbstractActivityC706820RhF implements C0GX3, InterfaceC709400RlP {
    public static final /* synthetic */ int q = 0;
    public final List<C0GR3> j;
    public VideoPublishEditModel k;
    public SimpleImageEditRootScene l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectContainer f12405m;
    public InterfaceC716300RwX n;
    public final String o;
    public final Intent p;

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    @Override // X.InterfaceC709400RlP
    public final String R3() {
        return this.o;
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && this.p.getExtras() != null) {
            return this.p;
        }
        Intent intent = super.getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LIZ(this);
        EditorMobHelper.LIZIZ();
        C719870S5m.LIZJ.LJIIJ("leave cover edit page");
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.sim47", "com_ss_android_ugc_aweme_shortvideo_edit_SimpleImageEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.sim47", "com_ss_android_ugc_aweme_shortvideo_edit_SimpleImageEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public SimpleImageEditActivity() {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.sim47", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.j = new ArrayList();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.o = string;
        this.p = new Intent();
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.j).contains(listener)) {
            ((ArrayList) this.j).remove(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.j).contains(listener)) {
            ((ArrayList) this.j).add(listener);
        }
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.j).contains(listener)) {
            ((ArrayList) this.j).add(0, listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intent intent2 = new Intent();
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LIZLLL(this, intent, intent2, null, true);
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
            intent = intent2;
        }
        super.onNewIntent(intent);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SimpleImageEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        Intent intent = super.getIntent();
        Intent intent2 = this.p;
        largeTransaction.getClass();
        LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        C719870S5m.LIZJ.LJIIJ("enter cover edit page");
        System.currentTimeMillis();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0162);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        C2268221DjV.LIZ().LJJJLIIL().init();
        Serializable serializableExtra = getIntent().getSerializableExtra("args");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializableExtra;
        this.k = videoPublishEditModel;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImageEditModel");
            videoPublishEditModel = null;
        }
        videoPublishEditModel.setInCoverEditPage(true);
        VideoPublishEditModel videoPublishEditModel2 = this.k;
        if (videoPublishEditModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImageEditModel");
            videoPublishEditModel2 = null;
        }
        videoPublishEditModel2.setIsImageEditMode(true);
        C1AO0.LIZ(this).LIZ(EditStickerViewModel.class);
        C697650RIa.LIZ(this).LIZJ = true;
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 119));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 469));
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF != null) {
            this.f12405m = objectContainerLJFF;
            ObjectContainer objectContainer = this.f12405m;
            Intrinsics.checkNotNull(objectContainer);
            this.l = new SimpleImageEditRootScene(objectContainer);
            C2273661DsH c2273661DsH = new C2273661DsH(this, SimpleImageEditRootScene.class);
            c2273661DsH.LIZJ = R.id.ycd;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0RlE
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    SimpleImageEditRootScene simpleImageEditRootScene = this.LIZ.l;
                    if (simpleImageEditRootScene == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                        return null;
                    }
                    return simpleImageEditRootScene;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            ObjectContainer objectContainer2 = this.f12405m;
            Intrinsics.checkNotNull(objectContainer2);
            Object objLJII = objectContainer2.LJII(null, InterfaceC716300RwX.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            this.n = (InterfaceC716300RwX) objLJII;
            new ModelFetcherTask().run();
            System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        getIntent();
        largeTransaction.getClass();
        LargeTransaction.LJIIL(this, outState);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void r4(int i, int i2) {
        InterfaceC716300RwX interfaceC716300RwX = this.n;
        if (interfaceC716300RwX != null) {
            InterfaceC716300RwX interfaceC716300RwX2 = null;
            interfaceC716300RwX.TX0(i);
            InterfaceC716300RwX interfaceC716300RwX3 = this.n;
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SimpleImageEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        if (i == 4) {
            InterfaceC716300RwX interfaceC716300RwX = this.n;
            if (interfaceC716300RwX != null) {
                interfaceC716300RwX.Lq(true, null);
            }
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        int iIntValue;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("SimpleImageEditActivity");
        }
        super.onActivityResult(i, i2, intent);
        final SimpleImageEditRootScene simpleImageEditRootScene = null;
        LargeTransaction.LIZ.LJ(this, intent, null);
        if (i == 10004 && i2 == -1 && intent != null && intent.hasExtra("custom_sticker") && intent.hasExtra("custom_sticker_image_info")) {
            Effect effect = (Effect) intent.getParcelableExtra("custom_sticker");
            CustomStickerInfo customStickerInfo = (CustomStickerInfo) intent.getParcelableExtra("custom_sticker_image_info");
            if (effect != null && customStickerInfo != null) {
                SimpleImageEditRootScene simpleImageEditRootScene2 = this.l;
                if (simpleImageEditRootScene2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                } else {
                    simpleImageEditRootScene = simpleImageEditRootScene2;
                }
                simpleImageEditRootScene.getClass();
                C0S5B c0s5bLLJJJ = simpleImageEditRootScene.LLJJJ();
                if (c0s5bLLJJJ != null) {
                    String strLIZJ = C01ZR.LIZJ(customStickerInfo.LIZ());
                    VideoPublishEditModel videoPublishEditModel = null;
                    StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                    stickerMobParams.setTabName("热门");
                    stickerMobParams.setSelectFrom("custom");
                    stickerMobParams.setStickerType("custom");
                    stickerMobParams.setPanelPosition(1);
                    VideoPublishEditModel videoPublishEditModel2 = simpleImageEditRootScene.s;
                    if (videoPublishEditModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel2 = null;
                    }
                    String creationId = videoPublishEditModel2.getEditContextModel().getCreationId();
                    String str = "";
                    if (creationId == null) {
                        creationId = "";
                    }
                    stickerMobParams.setCreationId(creationId);
                    VideoPublishEditModel videoPublishEditModel3 = simpleImageEditRootScene.s;
                    if (videoPublishEditModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel3 = null;
                    }
                    String shootWay = videoPublishEditModel3.getEditReportModel().getShootWay();
                    if (shootWay == null) {
                        shootWay = "";
                    }
                    stickerMobParams.setShootWay(shootWay);
                    String str2 = customStickerInfo.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    stickerMobParams.setPropId(str2);
                    stickerMobParams.setCutout(customStickerInfo.e);
                    stickerMobParams.setCrop(customStickerInfo.f);
                    String str3 = customStickerInfo.g;
                    if (str3 != null) {
                        str = str3;
                    }
                    stickerMobParams.setCustomStickerEntrance(str);
                    Integer num = customStickerInfo.h;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    stickerMobParams.setCustomCutoutModelType(iIntValue);
                    VideoPublishEditModel videoPublishEditModel4 = simpleImageEditRootScene.s;
                    if (videoPublishEditModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel4 = null;
                    }
                    stickerMobParams.setMultiContent(MobUtilsKt.LJJJJLL(videoPublishEditModel4));
                    VideoPublishEditModel videoPublishEditModel5 = simpleImageEditRootScene.s;
                    if (videoPublishEditModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel5 = null;
                    }
                    stickerMobParams.setContentType(VideoPublishEditModelExtKt.LJIL(videoPublishEditModel5));
                    VideoPublishEditModel videoPublishEditModel6 = simpleImageEditRootScene.s;
                    if (videoPublishEditModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    } else {
                        videoPublishEditModel = videoPublishEditModel6;
                    }
                    stickerMobParams.setContentSource(VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
                    c0s5bLLJJJ.e4(effect, strLIZJ, stickerMobParams);
                }
                C0S5B c0s5bLLJJJ2 = simpleImageEditRootScene.LLJJJ();
                if (c0s5bLLJJJ2 != null) {
                    c0s5bLLJJJ2.we(true);
                }
                new InfoStickerRepositoryImpl().LJI(customStickerInfo.b, customStickerInfo.c, customStickerInfo.d, new InterfaceC1382770lyi() { // from class: X.0RlF
                    @Override // X.InterfaceC1382770lyi
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC1382770lyi
                    public final void LIZ(UploadStickerResponse sticker) {
                        Intrinsics.checkNotNullParameter(sticker, "sticker");
                        C0S5B c0s5bLLJJJ3 = simpleImageEditRootScene.LLJJJ();
                        if (c0s5bLLJJJ3 != null) {
                            c0s5bLLJJJ3.lH0();
                        }
                    }
                });
            }
        }
        SceneContextTracker.pop(zPush);
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractActivityC706820RhF;
import X.AbstractC1386510m4k;
import X.C01ZR;
import X.C097A;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0JX1;
import X.C0QZ9;
import X.C0S5B;
import X.C0S5Z;
import X.C0S8H;
import X.C0SDW;
import X.C0SHE;
import X.C0TJT;
import X.C0TKI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AO0;
import X.C1G59;
import X.C1IUS;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2311121FRr;
import X.C2317371Fga;
import X.C418110GKw;
import X.C420420GTt;
import X.C427660Gj3;
import X.C428320Gk7;
import X.C428700Gkj;
import X.C697120RFz;
import X.C697650RIa;
import X.C701690RXo;
import X.C709060Rkr;
import X.C709120Rkx;
import X.C709130Rky;
import X.C709520Rlb;
import X.C715470RvC;
import X.C719980S5x;
import X.C731250SfY;
import X.InterfaceC1382770lyi;
import X.InterfaceC497690JWy;
import X.InterfaceC709400RlP;
import X.InterfaceC709770Rm0;
import X.InterfaceC716300RwX;
import X.InterfaceC720580S8f;
import X.InterfaceC765020Tsv;
import Y.ACallableS404S0100000_17;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.performance.ImagesProcessMonitor;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.EnableImagesRecommendFrame;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.bean.ImageEditingRootViewModel;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.android.ugc.tools.edgeai.EdgeAiWrapper;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.edgeai.EdgeAi;
import com.ss.edgeai.utils.EventParams;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.poi.POIModel;
import dmt.av.video.task.ModelFetcherTask;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class ImageEditingActivity extends AbstractActivityC706820RhF implements C0GX3, InterfaceC709400RlP, InterfaceC720580S8f {
    public static final /* synthetic */ int u = 0;
    public final List<C0GR3> j = new ArrayList();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 171));
    public ImageEditingRootScene l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC716300RwX f12403m;
    public VideoPublishEditModel n;
    public ObjectContainer o;
    public final String p;
    public EditPerfMobHelper.ImageEditPerfMobHelper q;
    public final Intent r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12404t;

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return true;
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
        return this.p;
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        super.finish();
        this.s = false;
    }

    public final VideoPublishEditModel v4() {
        VideoPublishEditModel videoPublishEditModel = this.n;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mImageEditModel");
        return null;
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && this.r.getExtras() != null) {
            return this.r;
        }
        Intent intent = super.getIntent();
        Intrinsics.checkNotNull(intent);
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C2311121FRr.LIZ(v4(), "tool_image_edit", "on_pause");
        AVPerformanceMonitor.LJIL("tool_image_edit");
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    static {
        NLE.LIZ.LIZIZ(false);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.ima85", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public ImageEditingActivity() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.p = string;
        this.r = new Intent();
        this.f12404t = true;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.s = false;
        EditorMobHelper.LIZIZ();
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("image_edit");
        v4().getEditContextModel().getCreationId();
        Task.call(new ACallableS404S0100000_17(this, 2), ThreadPoolHelper.getBackgroundExecutor());
        Keva.getRepo("repo_image_template").erase("key_auto_show_template");
        LargeTransaction.LIZ.getClass();
        LargeTransaction.LIZ(this);
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.ImageEditingActivity", "com_ss_android_ugc_aweme_shortvideo_edit_ImageEditingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.ImageEditingActivity", "com_ss_android_ugc_aweme_shortvideo_edit_ImageEditingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.n != null) {
            EditorMobHelper.LJIIIIZZ(v4());
        }
        if (this.f12404t) {
            this.f12404t = false;
            DraftMonitorLog.LIZJ(getIntent(), null, v4(), "image_edit", "ACTIVITY_RESUME");
        }
        C2311121FRr.LIZ(v4(), "tool_image_edit", "on_resume");
        C2311121FRr.LIZLLL(v4(), "tool_image_edit");
        VideoPublishEditModel videoPublishEditModelV4 = v4();
        if (videoPublishEditModelV4 != null && videoPublishEditModelV4.getEditReportModel() != null) {
            if (v4().getEditReportModel().getDraftId() > 0 || v4().realFromDraft()) {
                DraftMonitorLog.LJIILL(v4().getEditContextModel().getCreationId(), "IE");
            }
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.s = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C697120RFz c697120RFz) {
        finish();
        overridePendingTransition(0, 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0QZ9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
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

    public final void w4(MainBusinessContext mainBusinessContext) {
        List<InteractStickerStruct> listLIZ = C719980S5x.LIZ(mainBusinessContext, v4());
        ImageEditingRootScene imageEditingRootScene = null;
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            ImageEditingRootScene imageEditingRootScene2 = this.l;
            if (imageEditingRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
            } else {
                imageEditingRootScene = imageEditingRootScene2;
            }
            imageEditingRootScene.getClass();
            imageEditingRootScene.LLLILZLLLI().kg0(listLIZ);
            return;
        }
        ImageEditingRootScene imageEditingRootScene3 = this.l;
        if (imageEditingRootScene3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
        } else {
            imageEditingRootScene = imageEditingRootScene3;
        }
        imageEditingRootScene.LLLILZLLLI().tD0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C709130Rky c709130Rky) {
        MutableLiveData mutableLiveDataXf;
        Pair pair;
        if (v4().getDraftPrimaryKey() != null) {
            String draftPrimaryKey = v4().getDraftPrimaryKey();
            Intrinsics.checkNotNull(c709130Rky);
            if (draftPrimaryKey.equals(c709130Rky.LIZ)) {
                ImageEditingRootScene imageEditingRootScene = this.l;
                ImageEditingRootScene imageEditingRootScene2 = null;
                if (imageEditingRootScene == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                    imageEditingRootScene = null;
                }
                long j = imageEditingRootScene.n;
                long j2 = c709130Rky.LIZIZ;
                if (j2 != 0 && j != 0 && j != j2) {
                    return;
                }
                ImageEditingRootScene imageEditingRootScene3 = this.l;
                if (imageEditingRootScene3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                } else {
                    imageEditingRootScene2 = imageEditingRootScene3;
                }
                int i = c709130Rky.LIZJ;
                boolean z = c709130Rky.LIZLLL;
                InterfaceC716300RwX interfaceC716300RwXLLJZIJLIL = imageEditingRootScene2.LLJZIJLIL();
                if (interfaceC716300RwXLLJZIJLIL != null && (mutableLiveDataXf = interfaceC716300RwXLLJZIJLIL.Xf()) != null && (pair = (Pair) mutableLiveDataXf.getValue()) != null && ((Boolean) pair.getFirst()).booleanValue()) {
                    InterfaceC716300RwX interfaceC716300RwXLLJZIJLIL2 = imageEditingRootScene2.LLJZIJLIL();
                    if (interfaceC716300RwXLLJZIJLIL2 != null) {
                        interfaceC716300RwXLLJZIJLIL2.Cp0(i, false);
                    }
                    ((EditSaveLocalHelper) imageEditingRootScene2.S.getValue()).LIZLLL(i, z);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0TJT event) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(event, "event");
        VideoPublishEditModelExt.LJIILL(v4(), event);
        EditPerfMobHelper.ImageEditPerfMobHelper imageEditPerfMobHelper = this.q;
        ImageEditingRootScene imageEditingRootScene = null;
        if (imageEditPerfMobHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("perfMobHelper");
            imageEditPerfMobHelper = null;
        }
        imageEditPerfMobHelper.getClass();
        VideoPublishEditModel videoPublishEditModelV4 = v4();
        Intrinsics.checkNotNullParameter(videoPublishEditModelV4, "<this>");
        if (VideoPublishEditModelExt.LJII(videoPublishEditModelV4.getImageAlbumData(), event.LJIJI) || event.LJJ) {
            v4().setImageAlbumData(new ImageAlbumData(event.LJIJI.getImageAlbumItems(), event.LJIJI.getExtraUploadText(), event.LJIJI.getExtraUploadFrames(), event.LJIJI.getBizModel()));
            ImageEditingRootScene imageEditingRootScene2 = this.l;
            if (imageEditingRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene2 = null;
            }
            imageEditingRootScene2.LLJJIJIIJIL(v4());
            ImageEditingRootScene imageEditingRootScene3 = this.l;
            if (imageEditingRootScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene3 = null;
            }
            ImageEditingRootScene imageEditingRootScene4 = this.l;
            if (imageEditingRootScene4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
            } else {
                imageEditingRootScene = imageEditingRootScene4;
            }
            int i = imageEditingRootScene.C;
            imageEditingRootScene3.getClass();
            SceneExtensionsKt.LIZLLL(imageEditingRootScene3, new C0S5Z(imageEditingRootScene3, false, i), 200L);
            w4(event.LJIJJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Boolean boolValueOf;
        VideoPublishEditModel videoPublishEditModelLIZ;
        Parcelable parcelableExtra;
        Intent intent2 = new Intent();
        LargeTransaction.LIZ.getClass();
        ImageEditingRootScene imageEditingRootScene = null;
        LargeTransaction.LIZLLL(this, intent, intent2, null, true);
        if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
            intent = intent2;
        }
        super.onNewIntent(intent);
        if (AppContextManager.INSTANCE.isPreinstall() && intent != null && intent.hasExtra("target_intent") && (parcelableExtra = intent.getParcelableExtra("target_intent")) != null && (parcelableExtra instanceof Intent)) {
            intent = (Intent) parcelableExtra;
            intent.setExtrasClassLoader(getClassLoader());
        }
        if (intent != null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("extra_photo_page_to_publish_page", false));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || (videoPublishEditModelLIZ = C428320Gk7.LIZ()) == null) {
            return;
        }
        VideoPublishEditModel videoPublishEditModelV4 = v4();
        Intrinsics.checkNotNullParameter(videoPublishEditModelV4, "<this>");
        if (VideoPublishEditModelExt.LJII(videoPublishEditModelV4.getImageAlbumData(), videoPublishEditModelLIZ.getImageAlbumData())) {
            v4().setImageAlbumData(new ImageAlbumData(videoPublishEditModelLIZ.getImageAlbumData().getImageAlbumItems(), videoPublishEditModelLIZ.getImageAlbumData().getExtraUploadText(), videoPublishEditModelLIZ.getImageAlbumData().getExtraUploadFrames(), videoPublishEditModelLIZ.getImageAlbumData().getBizModel()));
            v4().setVideoCoverPath(videoPublishEditModelLIZ.getVideoCoverPath());
            v4().getCoverPublishModel().setImageCurrentIndex(videoPublishEditModelLIZ.getCoverPublishModel().getImageCurrentIndex());
            if (v4().getCoverPublishModel().getImageCurrentIndex() != 0) {
                v4().getCoverPublishModel().getEffectTextModel().reset();
                v4().setVideoCoverPath("");
                v4().getCoverPublishModel().setImageCurrentIndex(0);
            }
            w4(videoPublishEditModelLIZ.getMainBusinessContext());
            ImageEditingRootScene imageEditingRootScene2 = this.l;
            if (imageEditingRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene2 = null;
            }
            ImageEditingRootScene imageEditingRootScene3 = this.l;
            if (imageEditingRootScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene3 = null;
            }
            int i = imageEditingRootScene3.C;
            imageEditingRootScene2.getClass();
            SceneExtensionsKt.LIZLLL(imageEditingRootScene2, new C0S5Z(imageEditingRootScene2, false, i), 200L);
            ImageEditingRootScene imageEditingRootScene4 = this.l;
            if (imageEditingRootScene4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
            } else {
                imageEditingRootScene = imageEditingRootScene4;
            }
            imageEditingRootScene.LLJJIJIIJIL(v4());
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String musicId;
        Music music;
        com.ss.android.ugc.aweme.services.social.composer.slabs.Music music2;
        String str;
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        String creationId;
        Serializable serializableExtra;
        EditUiConfig editUiConfig;
        String string;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        Intent intent = super.getIntent();
        Intent intent2 = this.r;
        largeTransaction.getClass();
        LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        if (C2268221DjV.LIZ() == null) {
            InterfaceC765020Tsv sAPI = C2317371Fga.LJJIII;
            Intrinsics.checkNotNullExpressionValue(sAPI, "sAPI");
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImageEditingActivity Client.getAPI() == null new");
            sb.append(sAPI);
            sb.append("");
            C1G59.LJI(c418110GKw, StringBuilderCache.release(sb));
        }
        Lazy lazy = DraftMonitorLog.LJ;
        DraftMonitorLog.LJIIL(System.currentTimeMillis());
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0104);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        C2268221DjV.LIZ().LJJJLIIL().init();
        if (getIntent().getBooleanExtra("extra_is_from_video_edit_page", false)) {
            C701690RXo.LJ().LJI(null, false);
            VideoPublishEditModel videoPublishEditModelLIZ = C428320Gk7.LIZ();
            if (videoPublishEditModelLIZ == null) {
                C1G59.LJI(C418110GKw.LIZIZ, "imageEditModel popImageEditModel return null");
                finish();
                return;
            } else {
                this.n = videoPublishEditModelLIZ;
                v4().setMusicPath(null);
                C1G59.LJI(C418110GKw.LIZIZ, "videoEditModel popVideoEditModel return null");
                finish();
                return;
            }
        }
        C0S8H c0s8h = C0S8H.LIZ;
        Intent intent3 = getIntent();
        c0s8h.getClass();
        C709060Rkr c709060RkrLIZJ = C0S8H.LIZJ(this, intent3);
        ((ImageEditingRootViewModel) this.k.getValue()).Yk1(c709060RkrLIZJ.LJ);
        C709120Rkx.LIZ = c709060RkrLIZJ.LIZLLL;
        VideoPublishEditModel videoPublishEditModel = c709060RkrLIZJ.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
        this.n = videoPublishEditModel;
        if (!v4().fromDraft()) {
            v4().mMusicStart = 0;
        }
        if (v4().getImageAlbumData() == null) {
            C0SDW.LIZ("ImageEditingActivity");
            finish();
            DraftMonitorLog.LIZJ(getIntent(), "imageDataNull", v4(), "image_edit", "ACTIVITY_CREATE");
            C427660Gj3.LIZ(v4(), "ImageEditingActivity_imageDataNull");
            return;
        }
        Creation creation = v4().getCreation();
        if (creation != null || (creation = IntentExtKt.getComposerCreationData(getIntent())) != null) {
            if (creation.getOldEditor() != null) {
                VideoComposer oldEditor = creation.getOldEditor();
                Intrinsics.checkNotNull(oldEditor);
                ComposerExt.LJIIJJI(oldEditor, v4(), getIntent());
            } else {
                EditComposerCompat editor = creation.getEditor();
                if (editor != null) {
                    ComposerExt.LJIIJ(editor, v4());
                }
            }
            PublishComposer publish = creation.getPublish();
            if (publish != null) {
                ComposerExt.LJIIL(publish, v4());
            }
            if (creation.getBizData() instanceof BizDataCompat) {
                VideoComposer oldEditor2 = creation.getOldEditor();
                if (oldEditor2 == null || (music2 = oldEditor2.getMusic()) == null || (musicId = music2.getId()) == null) {
                    EditComposerCompat editor2 = creation.getEditor();
                    if (editor2 != null && (music = editor2.getMusic()) != null) {
                        musicId = music.getMusicId();
                    } else {
                        musicId = null;
                    }
                }
                BizData bizData = creation.getBizData();
                Intrinsics.checkNotNull(bizData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.BizDataCompat");
                ComposerExt.LJIIIIZZ((BizDataCompat) bizData, v4(), musicId);
            } else {
                BizData bizData2 = creation.getBizData();
                if (bizData2 != null) {
                    ComposerExt.LJIIIZ(bizData2, v4());
                }
            }
        }
        if (v4().editUiConfig == null) {
            Intent intent4 = getIntent();
            if (intent4 != null) {
                serializableExtra = intent4.getSerializableExtra("extra_ui_config");
            } else {
                serializableExtra = null;
            }
            if ((serializableExtra instanceof EditUiConfig) && (editUiConfig = (EditUiConfig) serializableExtra) != null) {
                VideoPublishEditModel videoPublishEditModelV4 = v4();
                EditContextModel editContextModel = v4().getEditContextModel();
                if (editContextModel == null || (string = editContextModel.getCreationId()) == null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                videoPublishEditModelV4.editUiConfig = C1IUS.LIZ(editUiConfig, string);
            }
        }
        v4().isMuted = getIntent().getBooleanExtra("is_music_muted", false);
        v4().setIsImageEditMode(true);
        if (v4().getPOIModel() == null) {
            v4().setPOIModel(new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null));
        }
        POIModel pOIModel = v4().getPOIModel();
        if (pOIModel != null) {
            pOIModel.setPoiId(getIntent().getStringExtra("poi_id"));
            pOIModel.setPoiBackendType(getIntent().getStringExtra("poi_backend_type"));
        }
        v4().getEditReportModel().setCommentEnterFrom(getIntent().getStringExtra("comment_enter_from"));
        v4().getEditReportModel().setCommentEnterMethod(getIntent().getStringExtra("comment_enter_method"));
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().loadPrivacySettingFromKeva(v4());
        C1AO0.LIZ(this).LIZ(EditStickerViewModel.class);
        C697650RIa.LIZ(this).LIZJ = true;
        VideoPublishEditModel model = v4();
        Intrinsics.checkNotNullParameter(model, "model");
        EditPerfMobHelper.ImageEditPerfMobHelper imageEditPerfMobHelper = new EditPerfMobHelper.ImageEditPerfMobHelper(getIntent(), model);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        lifecycle.addObserver(imageEditPerfMobHelper);
        this.q = imageEditPerfMobHelper;
        EditContextModel editContextModel2 = v4().getEditContextModel();
        if (editContextModel2 != null && (creationId = editContextModel2.getCreationId()) != null) {
            VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
            VEImageBufferManager.LJFF(creationId);
        }
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, 118));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 468));
        AbstractC1386510m4k abstractC1386510m4kLIZJ = AlsDSLKt.LIZJ(this);
        if (v4().getImageAlbumData() != null && !v4().getImageAlbumData().getImageAlbumItems().isEmpty()) {
            ObjectContainer objectContainerLJFF = abstractC1386510m4kLIZJ.LJFF();
            if (objectContainerLJFF == null) {
                return;
            }
            this.o = objectContainerLJFF;
            ObjectContainer objectContainer = this.o;
            Intrinsics.checkNotNull(objectContainer);
            ImageEditingRootScene imageEditingRootScene = new ImageEditingRootScene(objectContainer);
            this.l = imageEditingRootScene;
            imageEditingRootScene.D = getIntent().getIntExtra("extra_initial_image_index", 0);
            ImageEditingRootScene imageEditingRootScene2 = this.l;
            if (imageEditingRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene2 = null;
            }
            Boolean boolValueOf = Boolean.valueOf(getIntent().getBooleanExtra("extra_image_auto_play", true));
            imageEditingRootScene2.getClass();
            if (boolValueOf != null) {
                imageEditingRootScene2.E = boolValueOf.booleanValue();
            }
            ImageEditingRootScene imageEditingRootScene3 = this.l;
            if (imageEditingRootScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                imageEditingRootScene3 = null;
            }
            imageEditingRootScene3.f13842m = Integer.valueOf(getIntent().getIntExtra("draft_to_edit_from", 0));
            C2273661DsH c2273661DsH = new C2273661DsH(this, ImageEditingRootScene.class);
            c2273661DsH.LIZJ = R.id.hf9;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0RlQ
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str2, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str2, "<unused var>");
                    ImageEditingRootScene imageEditingRootScene4 = this.LIZ.l;
                    if (imageEditingRootScene4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
                        return null;
                    }
                    return imageEditingRootScene4;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            ObjectContainer objectContainer2 = this.o;
            Intrinsics.checkNotNull(objectContainer2);
            Object objLJII = objectContainer2.LJII(null, InterfaceC716300RwX.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            this.f12403m = (InterfaceC716300RwX) objLJII;
            Keva.getRepo("last_published_aweme_type").storeInt("aweme_type", 68);
            VideoEditPageMobHelper.LJJLIIIJLJLI(BrightnessKt.LJFF(this), v4(), getIntent(), null, null, null);
            new ModelFetcherTask().run();
            if (v4().getAnchorNoteModel().getLastFieldMapIsNullOrEmpty()) {
                str = "add";
            } else {
                str = "lose";
            }
            C0TKI.LIZIZ(v4(), AnchorStage.START_EDIT, str, null);
            ArrayList arrayList = new ArrayList();
            List<ImageEditBean> imageAlbumItems = v4().getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getOriginFilePathBeforeCheck())));
            }
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            new C420420GTt(zIsLogin);
            if (zIsLogin && EnableImagesRecommendFrame.enable()) {
                C0JX1 c0jx1RecommendFrameService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
                List<C715470RvC> listLJJJJZ = C2268221DjV.LIZ().LJIIZILJ().LJJJJZ(v4());
                if (!listLJJJJZ.isEmpty()) {
                    C709520Rlb c709520Rlb = new C709520Rlb(0);
                    c709520Rlb.LIZIZ = VideoPublishEditModelExtKt.LJIJJ(v4());
                    c709520Rlb.LIZ = VideoPublishEditModelExtKt.LJIL(v4());
                    c709520Rlb.LIZLLL = VideoPublishEditModelExtKt.LJIIZILJ(v4());
                    c709520Rlb.LIZJ = v4().getEditReportModel().getEnterFrom();
                    c0jx1RecommendFrameService.init();
                    PublishCheck.LJIIJJI();
                    PublishCheck.LIZLLL = null;
                    c0jx1RecommendFrameService.startUploadFrame(new C0SHE(listLJJJJZ, c709520Rlb, v4().getEditContextModel().getCreationId(), v4().getEditReportModel().getMaterialSource(), 192), new C097A() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity$startUploadFrame$2$1
                        @Override // X.C097A
                        public final void LIZIZ(String str2) {
                        }

                        @Override // X.C097A
                        public final void LIZJ(C428700Gkj c428700Gkj) {
                        }

                        @Override // X.C097A
                        public final void LIZ(C731250SfY c731250SfY) {
                            String str2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("image onResult ");
                            sb2.append(c731250SfY);
                            PublishCheck.LJII(StringBuilderCache.release(sb2));
                            final String creationId2 = this.LIZ.v4().getEditContextModel().getCreationId();
                            if (creationId2 != null) {
                                ImageEditingActivity imageEditingActivity = this.LIZ;
                                final EdgeAiWrapper edgeAiWrapperLIZ = EdgeAiWrapper.Companion.LIZ(imageEditingActivity, creationId2);
                                final String shootWay = imageEditingActivity.v4().getEditReportModel().getShootWay();
                                final ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(imageEditingActivity, 172);
                                if (edgeAiWrapperLIZ.LIZIZ != null && ABManager.getInstance().getBooleanValue(true, "tool_enable_edge_ai_preload_edit_page_music", 31744, false)) {
                                    EdgeAi.Input input = new EdgeAi.Input();
                                    input.name = "edit_music_click";
                                    input.params = new EventParams((Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("creation_id", creationId2)));
                                    edgeAiWrapperLIZ.LIZIZ.run(input, new EdgeAi.Callback() { // from class: com.ss.android.ugc.tools.edgeai.EdgeAiWrapper$preloadEditPageMusicList$1
                                        public final /* synthetic */ String LIZLLL = "video_edit_page";

                                        /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
                                        @Override // com.ss.edgeai.EdgeAi.Callback
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                            To view partially-correct add '--show-bad-code' argument
                                        */
                                        public final void onEdgeAiResult(final com.ss.edgeai.EdgeAi.Result r24) {
                                            /*
                                                Method dump skipped, instructions count: 240
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.edgeai.EdgeAiWrapper$preloadEditPageMusicList$1.onEdgeAiResult(com.ss.edgeai.EdgeAi$Result):void");
                                        }
                                    });
                                }
                            }
                            if (c731250SfY != null && (str2 = c731250SfY.LIZ) != null && str2.length() != 0 && this.LIZ.v4().getEditContextModel().getCreationId() != null) {
                                String creationId3 = this.LIZ.v4().getEditContextModel().getCreationId();
                                Intrinsics.checkNotNull(creationId3);
                                PublishCheck.LJI(creationId3, str2);
                                String creationId4 = this.LIZ.v4().getEditContextModel().getCreationId();
                                Intrinsics.checkNotNull(creationId4);
                                PublishCheck.LIZJ(str2, creationId4, 0.0f, null);
                                PublishCheck.LIZLLL = str2;
                            }
                        }
                    });
                }
            }
            C2268221DjV.LIZ().getPublishService().LIZLLL();
            ImagesProcessMonitor.LJ(v4().getImageAlbumData().getImageAlbumItems().size(), System.currentTimeMillis() - DraftMonitorLog.LIZLLL, "images_edit_process_image_editing_activity_oncreate", false);
            long longExtra = getIntent().getLongExtra("extra_start_enter_edit_page", 0L);
            if (longExtra != 0) {
                ImagesProcessMonitor.LJ(v4().getImageAlbumData().getImageAlbumItems().size(), System.currentTimeMillis() - longExtra, "images_edit_process_photo_selector_to_images_page_all_time", false);
            }
            C2268221DjV.LIZ().LJIIZILJ().LJJJJJL();
            this.s = true;
            AVPerformanceMonitor.a.LJFF("image_edit");
            C427660Gj3.LIZ(v4(), "ImageEditingActivity_onCreate");
            DraftMonitorLog.LIZJ(getIntent(), null, v4(), "image_edit", "ACTIVITY_CREATE");
            Lazy lazy2 = EnterOldEditPageMarker.LIZ;
            EnterOldEditPageMarker.LJ(v4());
            return;
        }
        DraftMonitorLog.LIZJ(getIntent(), "initImagesListCheckFailed", v4(), "image_edit", "ACTIVITY_CREATE");
        C427660Gj3.LIZ(v4(), "ImageEditingActivity_initImagesListCheckFailed");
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
        InterfaceC716300RwX interfaceC716300RwX = this.f12403m;
        if (interfaceC716300RwX != null) {
            InterfaceC716300RwX interfaceC716300RwX2 = null;
            interfaceC716300RwX.TX0(i);
            InterfaceC716300RwX interfaceC716300RwX3 = this.f12403m;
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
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
            InterfaceC716300RwX interfaceC716300RwX = this.f12403m;
            if (interfaceC716300RwX != null) {
                interfaceC716300RwX.Lq(true, null);
            }
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        String str;
        int iIntValue;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        final ImageEditingRootScene imageEditingRootScene = null;
        LargeTransaction.LIZ.LJ(this, intent, null);
        if (i == 10004 && i2 == -1 && intent != null && intent.hasExtra("custom_sticker") && intent.hasExtra("custom_sticker_image_info")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("custom_sticker");
            Intrinsics.checkNotNull(parcelableExtra);
            Effect effect = (Effect) parcelableExtra;
            Parcelable parcelableExtra2 = intent.getParcelableExtra("custom_sticker_image_info");
            Intrinsics.checkNotNull(parcelableExtra2);
            CustomStickerInfo info = (CustomStickerInfo) parcelableExtra2;
            ImageEditingRootScene imageEditingRootScene2 = this.l;
            if (imageEditingRootScene2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImageEditingRootScene");
            } else {
                imageEditingRootScene = imageEditingRootScene2;
            }
            imageEditingRootScene.getClass();
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(info, "info");
            C0S5B c0s5bLLL = imageEditingRootScene.LLL();
            if (c0s5bLLL != null) {
                String strLIZJ = C01ZR.LIZJ(info.LIZ());
                StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                if (Intrinsics.areEqual(info.g, "sticker_panel_hot")) {
                    str = "热门";
                } else {
                    str = "custom_add";
                }
                stickerMobParams.setTabName(str);
                stickerMobParams.setSelectFrom("custom");
                stickerMobParams.setStickerType("custom");
                stickerMobParams.setPanelPosition(1);
                String creationId = imageEditingRootScene.LLLIIL().getEditContextModel().getCreationId();
                String str2 = "";
                if (creationId == null) {
                    creationId = "";
                }
                stickerMobParams.setCreationId(creationId);
                String shootWay = imageEditingRootScene.LLLIIL().getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                stickerMobParams.setShootWay(shootWay);
                String str3 = info.a;
                if (str3 == null) {
                    str3 = "";
                }
                stickerMobParams.setPropId(str3);
                stickerMobParams.setCutout(info.e);
                stickerMobParams.setCrop(info.f);
                String str4 = info.g;
                if (str4 != null) {
                    str2 = str4;
                }
                stickerMobParams.setCustomStickerEntrance(str2);
                Integer num = info.h;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                stickerMobParams.setCustomCutoutModelType(iIntValue);
                c0s5bLLL.e4(effect, strLIZJ, stickerMobParams);
            }
            C0S5B c0s5bLLL2 = imageEditingRootScene.LLL();
            if (c0s5bLLL2 != null) {
                c0s5bLLL2.we(true);
            }
            new InfoStickerRepositoryImpl().LJI(info.b, info.c, info.d, new InterfaceC1382770lyi() { // from class: X.0RlR
                @Override // X.InterfaceC1382770lyi
                public final void onFail() {
                }

                @Override // X.InterfaceC1382770lyi
                public final void LIZ(UploadStickerResponse sticker) {
                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                    C0S5B c0s5bLLL3 = imageEditingRootScene.LLL();
                    if (c0s5bLLL3 != null) {
                        c0s5bLLL3.lH0();
                    }
                }
            });
        }
        SceneContextTracker.pop(zPush);
    }
}

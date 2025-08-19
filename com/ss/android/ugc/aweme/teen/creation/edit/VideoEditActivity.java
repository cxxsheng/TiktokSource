package com.ss.android.ugc.aweme.teen.creation.edit;

import X.AbstractActivityC737460SpZ;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0QRH;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1298460jmj;
import X.C1FEX;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C512590Jwk;
import X.C704300RdB;
import X.C706850RhI;
import X.C717400RyJ;
import X.C722170SEi;
import X.InterfaceC709770Rm0;
import X.InterfaceC716520Rwt;
import X.InterfaceC722110SEc;
import X.InterfaceC722160SEh;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.teen.creation.base.TeenCreationUtil;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.TeenEditStickerMgr;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoEditActivity extends AbstractActivityC737460SpZ implements C0GX3 {
    public InterfaceC716520Rwt h;
    public EditRootScene i;
    public SurfaceView j;
    public Map<Integer, View> g = new LinkedHashMap();
    public final List<C0GR3> k = new ArrayList();

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.AbstractActivityC737460SpZ
    public final void Y3() {
    }

    @Override // X.ActivityC1298470jmk
    public final void X3() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (12345 == getIntent().getIntExtra("extra_request_code", 0)) {
            setResult(-1, getIntent());
        }
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.AbstractActivityC737460SpZ, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC737460SpZ, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        InterfaceC716520Rwt interfaceC716520Rwt = this.h;
        InterfaceC716520Rwt interfaceC716520Rwt2 = null;
        if (interfaceC716520Rwt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
            interfaceC716520Rwt = null;
        }
        VEVideoEditor vEVideoEditorSA = interfaceC716520Rwt.sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJJ().LJIIL(true);
        }
        InterfaceC716520Rwt interfaceC716520Rwt3 = this.h;
        if (interfaceC716520Rwt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
        } else {
            interfaceC716520Rwt2 = interfaceC716520Rwt3;
        }
        VEVideoEditor vEVideoEditorSA2 = interfaceC716520Rwt2.sA();
        if (vEVideoEditorSA2 != null) {
            vEVideoEditorSA2.LJJ().play();
        }
    }

    @Override // X.AbstractActivityC737460SpZ, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.cre2.edi.VideoEditActivity", "com_ss_android_ugc_aweme_teen_creation_edit_VideoEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.cre2.edi.VideoEditActivity", "com_ss_android_ugc_aweme_teen_creation_edit_VideoEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractActivityC737460SpZ
    public final void Z3() {
        C706850RhI c706850RhI = C706850RhI.LIZ;
        c706850RhI.LIZJ(576, 1024, this.j);
        final EditRootScene editRootScene = this.i;
        FrameLayout frameLayout = null;
        if (editRootScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editRootScene");
            editRootScene = null;
        }
        editRootScene.getClass();
        FrameLayout frameLayout2 = editRootScene.n;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grootStickerContainer");
        } else {
            frameLayout = frameLayout2;
        }
        c706850RhI.LIZJ(576, 1024, frameLayout);
        int iG61 = editRootScene.LLJJIJIIJIL().G61();
        int iRF = editRootScene.LLJJIJIIJIL().RF();
        final SurfaceView surfaceView = (SurfaceView) editRootScene.LLJJIJIIJIL().wF0().getValue();
        if ((iG61 <= 0 || iRF <= 0) && surfaceView != null) {
            CrashlyticsWrapper.log(4, "EditRootScene", "updateStickerLayout surface size not get! add listener!");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(surfaceView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0SEY
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    CrashlyticsWrapper.log(4, "EditRootScene", "updateStickerLayout update layout on surface size get!");
                    ((EditStickerScene) editRootScene.p.getValue()).ER(editRootScene.LLJJIJIIJIL().NQ(), editRootScene.LLJJIJIIJIL().G61(), editRootScene.LLJJIJIIJIL().RF());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(surfaceView.getViewTreeObserver(), this);
                }
            });
        } else {
            ((EditStickerScene) editRootScene.p.getValue()).ER(editRootScene.LLJJIJIIJIL().NQ(), editRootScene.LLJJIJIIJIL().G61(), editRootScene.LLJJIJIIJIL().RF());
        }
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.k).remove(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.k).add(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.k).add(0, listener);
    }

    @Override // X.AbstractActivityC737460SpZ
    public final void a4(boolean z) {
        EditRootScene editRootScene = this.i;
        View view = null;
        if (editRootScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editRootScene");
            editRootScene = null;
        }
        View view2 = editRootScene.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C706850RhI.LIZ.LIZLLL() + C1FEX.LIZ;
        View view3 = editRootScene.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
        } else {
            view = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        InterfaceC722110SEc interfaceC722110SEc = (InterfaceC722110SEc) editRootScene.q.getValue();
        if (interfaceC722110SEc != null) {
            interfaceC722110SEc.l5(z);
        }
        C0QRH c0qrh = (C0QRH) editRootScene.r.getValue();
        if (c0qrh != null) {
            c0qrh.l5(z);
        }
    }

    @Override // X.AbstractActivityC737460SpZ, X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        VERecordData vERecordData;
        AVMusic aVMusic;
        ExtractFramesModel extractFramesModel;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        boolean z;
        ROTATE_DEGREE rotate_degree;
        String name = VideoEditActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        C704300RdB.LIZ(application);
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null) {
            DmtToast.makeNeutralToast(this, "初始化异常，请杀应用重试").show();
            finish();
            return;
        }
        MultiEditVideoRecordData multiEditVideoRecordData = null;
        iExternalService.initService().init(6, null);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("record_data");
        if (parcelableExtra instanceof MultiEditVideoStatusRecordData) {
            multiEditVideoStatusRecordData = (MultiEditVideoStatusRecordData) parcelableExtra;
            if (multiEditVideoStatusRecordData != null) {
                multiEditVideoRecordData = multiEditVideoStatusRecordData.originMultiEditRecordData;
            }
        } else {
            multiEditVideoStatusRecordData = null;
        }
        InfoStickerModel infoStickerModel = C717400RyJ.LIZ;
        ArrayList arrayList = new ArrayList();
        if (multiEditVideoRecordData != null) {
            List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : segmentDataList) {
                if (((MultiEditVideoSegmentRecordData) obj).enable) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) it.next();
                Intrinsics.checkNotNull(multiEditVideoSegmentRecordData);
                if (!multiEditVideoRecordData.fromCut && !multiEditVideoRecordData.notSwapAudioAndVideoSpeed) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = multiEditVideoRecordData.needRemoveDraftPathCompare;
                Intrinsics.checkNotNullParameter(multiEditVideoSegmentRecordData, "<this>");
                String strLIZ = C717400RyJ.LIZ(multiEditVideoSegmentRecordData.videoPath, multiEditVideoSegmentRecordData.draftVideoPath, z2);
                String strLIZ2 = C717400RyJ.LIZ(multiEditVideoSegmentRecordData.audioPath, multiEditVideoSegmentRecordData.draftAudioPath, z2);
                if (!z) {
                    float f = multiEditVideoSegmentRecordData.videoSpeed;
                    if (f != 1.0f) {
                        multiEditVideoSegmentRecordData.audioSpeed = f;
                        multiEditVideoSegmentRecordData.videoSpeed = 1.0f;
                    }
                }
                long j = 1000;
                VERecordData.VERecordSegmentData vERecordSegmentData = new VERecordData.VERecordSegmentData(strLIZ, multiEditVideoSegmentRecordData.videoLength, strLIZ2, multiEditVideoSegmentRecordData.audioLength, multiEditVideoSegmentRecordData.audioSpeed, multiEditVideoSegmentRecordData.startTime * j, multiEditVideoSegmentRecordData.endTime * j, multiEditVideoSegmentRecordData.enable);
                int i = (multiEditVideoSegmentRecordData.rotate + 360) % 360;
                if (i != 90) {
                    if (i != 180) {
                        if (i != 270) {
                            rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
                        } else {
                            rotate_degree = ROTATE_DEGREE.ROTATE_270;
                        }
                    } else {
                        rotate_degree = ROTATE_DEGREE.ROTATE_180;
                    }
                } else {
                    rotate_degree = ROTATE_DEGREE.ROTATE_90;
                }
                vERecordSegmentData.mRotate = rotate_degree;
                vERecordSegmentData.mVideoSpeed = multiEditVideoSegmentRecordData.videoSpeed;
                vERecordSegmentData.mWithNoSpeedBoth = multiEditVideoSegmentRecordData.withNoSpeedBoth;
                arrayList.add(vERecordSegmentData);
            }
            vERecordData = new VERecordData(arrayList, multiEditVideoRecordData.useMusic);
            vERecordData.concatVideo = multiEditVideoRecordData.concatVideo;
            vERecordData.concatAudio = multiEditVideoRecordData.concatAudio;
        } else {
            vERecordData = null;
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_auto_edit_music_object");
        if (!(serializableExtra instanceof AVMusic) || (aVMusic = (AVMusic) serializableExtra) == null) {
            if (multiEditVideoStatusRecordData != null) {
                aVMusic = multiEditVideoStatusRecordData.recordMusic;
            } else {
                aVMusic = null;
            }
        }
        String stringExtra5 = getIntent().getStringExtra("record_effect_id");
        Serializable serializableExtra2 = getIntent().getSerializableExtra("extract_model");
        if (serializableExtra2 instanceof ExtractFramesModel) {
            extractFramesModel = (ExtractFramesModel) serializableExtra2;
        } else {
            extractFramesModel = null;
        }
        String stringExtra6 = getIntent().getStringExtra("go_home_after_publish_success");
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("creation_id");
        } else {
            stringExtra = null;
        }
        C722170SEi.LIZLLL = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("from_group_id")) == null) {
            stringExtra2 = C722170SEi.LIZJ;
        }
        C722170SEi.LIZJ = stringExtra2;
        Intent intent3 = getIntent();
        if (intent3 == null || (stringExtra3 = intent3.getStringExtra("enter_from")) == null) {
            stringExtra3 = C722170SEi.LIZ;
        }
        C722170SEi.LIZ = stringExtra3;
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra4 = intent4.getStringExtra("shoot_entrance")) == null) {
            stringExtra4 = C722170SEi.LIZIZ;
        }
        C722170SEi.LIZIZ = stringExtra4;
        InterfaceC722160SEh interfaceC722160SEh = (InterfaceC722160SEh) TeenEditStickerMgr.LIZ.getValue();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Object value = TeenCreationUtil.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C706850RhI c706850RhI = C706850RhI.LIZ;
        interfaceC722160SEh.LIZ((Application) applicationContext, (Gson) value);
        C2274291DtI.LIZ(this, new ALambdaS489S0200000_16(this, vERecordData, 324));
        AlsDSLKt.LIZ(this, new ALambdaS901S0100000_17(vERecordData, 255));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d35f6);
        ObjectContainer objectContainerLJII = AlsDSLKt.LJII(this);
        Intrinsics.checkNotNull(objectContainerLJII);
        Integer numValueOf = null;
        Object objLJII = objectContainerLJII.LJII(null, InterfaceC716520Rwt.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.h = (InterfaceC716520Rwt) objLJII;
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.hes));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.hes);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(R.id.hes), viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        InterfaceC716520Rwt interfaceC716520Rwt = this.h;
        if (interfaceC716520Rwt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
            interfaceC716520Rwt = null;
        }
        viewGroup.addView(interfaceC716520Rwt.Qs());
        InterfaceC716520Rwt interfaceC716520Rwt2 = this.h;
        if (interfaceC716520Rwt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPreviewApi");
            interfaceC716520Rwt2 = null;
        }
        interfaceC716520Rwt2.wF0().observe(this, new C512590Jwk(new ALambdaS901S0100000_17(this, 254)));
        if (multiEditVideoStatusRecordData != null) {
            numValueOf = Integer.valueOf(multiEditVideoStatusRecordData.originalMusicStart);
        }
        this.i = new EditRootScene(objectContainerLJII, vERecordData, aVMusic, numValueOf, stringExtra5, extractFramesModel, stringExtra6);
        C2273661DsH c2273661DsH = new C2273661DsH(this, EditRootScene.class);
        c2273661DsH.LIZJ = R.id.hhk;
        c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0SEg
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                if (TextUtils.equals(EditRootScene.class.getName(), str)) {
                    EditRootScene editRootScene = this.LIZ.i;
                    if (editRootScene == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editRootScene");
                    } else {
                        return editRootScene;
                    }
                }
                return null;
            }
        };
        c2273661DsH.LIZLLL = false;
        c2273661DsH.LIZ();
        CrashlyticsWrapper.log(4, "VideoEditActivity", "enter editor page");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", C722170SEi.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("creation_id", C722170SEi.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("from_group_id", C722170SEi.LIZJ);
        eventMapBuilderNewBuilder.appendParam("prop_id", stringExtra5);
        eventMapBuilderNewBuilder.appendParam("content_source", "shoot");
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilderNewBuilder.appendParam("tab_name", "fast_shoot");
        eventMapBuilderNewBuilder.appendParam("is_multi_content", "0");
        eventMapBuilderNewBuilder.appendParam("mix_type", "none");
        eventMapBuilderNewBuilder.appendParam("music_selected_from", "original");
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", C722170SEi.LIZ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("enter_video_edit_page", mapBuilder);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VideoEditActivity.class.getName(), null);
        }
        List<C0GR3> list = this.k;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                    return true;
                }
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}

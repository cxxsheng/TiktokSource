package com.ss.android.ugc.gamora.editor.text;

import X.AbstractActivityC706820RhF;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0RYO;
import X.C0S8H;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1IUS;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C697650RIa;
import X.InterfaceC709770Rm0;
import X.InterfaceC716300RwX;
import X.InterfaceC716520Rwt;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.sticker.data.HotSpotStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.richtext.RichText;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public final class TextEditingActivity extends AbstractActivityC706820RhF implements C0GX3 {
    public static final /* synthetic */ int p = 0;
    public EditTextRootScene k;
    public VideoPublishEditModel l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC716520Rwt f13883m;
    public final List<C0GR3> j = new ArrayList();
    public final Keva n = Keva.getRepo("keva_edit_text_repo");
    public boolean o = true;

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

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.o) {
            this.o = false;
            Intent intent = getIntent();
            VideoPublishEditModel videoPublishEditModel = this.l;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            DraftMonitorLog.LIZJ(intent, null, videoPublishEditModel, "text_edit", "ACTIVITY_RESUME");
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.tex.TextEditingActivity", "com_ss_android_ugc_gamora_editor_text_TextEditingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.ga.ed.tex.TextEditingActivity", "com_ss_android_ugc_gamora_editor_text_TextEditingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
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

    /* JADX WARN: Type inference failed for: r0v69, types: [T, java.lang.String] */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        InteractStickerStruct interactStickerStruct;
        FlashMobExtraData flashMobExtraData;
        Serializable serializableExtra;
        EditUiConfig editUiConfig;
        String string;
        EditComposerCompat editor;
        RichText richText;
        EditComposerCompat editor2;
        RichText richText2;
        EditComposerCompat editor3;
        RichText richText3;
        EditComposerCompat editor4;
        RichText richText4;
        EditComposerCompat editor5;
        RichText richText5;
        EditComposerCompat editor6;
        RichText richText6;
        EditComposerCompat editor7;
        RichText richText7;
        String musicId;
        Music music;
        com.ss.android.ugc.aweme.services.social.composer.slabs.Music music2;
        Boolean visibleInPostList;
        String shootSameEffectId;
        Boolean resumeMusic;
        Boolean defaultShowKeyboard;
        String signatureContent;
        Boolean enableSetShowInPostList;
        String backgroundColor;
        List<String> hashtagList;
        String name = TextEditingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("tool_performance_open_origin_text_edit", "TextEditingActivity#onCreate");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0104);
        C0S8H c0s8h = C0S8H.LIZ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c0s8h.getClass();
        VideoPublishEditModel videoPublishEditModel = C0S8H.LIZJ(this, intent).LIZ;
        this.l = videoPublishEditModel;
        VideoPublishEditModel videoPublishEditModel2 = null;
        if (videoPublishEditModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel = null;
        }
        if (TextUtils.isEmpty(videoPublishEditModel.getEditContextModel().getCreationId())) {
            VideoPublishEditModel videoPublishEditModel3 = this.l;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            videoPublishEditModel3.getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        VideoPublishEditModel videoPublishEditModel4 = this.l;
        if (videoPublishEditModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel4 = null;
        }
        if (!CreativeRouterBlockManager.LIZ("TextEditingActivity", videoPublishEditModel4.getEditReportModel().getShootWay())) {
            finish();
            return;
        }
        Intent intent2 = getIntent();
        VideoPublishEditModel videoPublishEditModel5 = this.l;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        DraftMonitorLog.LIZJ(intent2, null, videoPublishEditModel5, "text_edit", "ACTIVITY_CREATE");
        VideoPublishEditModel videoPublishEditModel6 = this.l;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel6 = null;
        }
        if (videoPublishEditModel6.getOriginTextModel() == null) {
            VideoPublishEditModel videoPublishEditModel7 = this.l;
            if (videoPublishEditModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel7 = null;
            }
            videoPublishEditModel7.setOriginTextModel(new EditOriginTextModel());
        } else {
            VideoPublishEditModel videoPublishEditModel8 = this.l;
            if (videoPublishEditModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel8 = null;
            }
            EditOriginTextModel originTextModel = videoPublishEditModel8.getOriginTextModel();
            if (originTextModel != null && originTextModel.isFromSaveEdit()) {
                VideoPublishEditModel videoPublishEditModel9 = this.l;
                if (videoPublishEditModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel9 = null;
                }
                videoPublishEditModel9.setFromDraft(false);
            }
        }
        Creation composerCreationData = IntentExtKt.getComposerCreationData(getIntent());
        if (composerCreationData != null) {
            VideoComposer oldEditor = composerCreationData.getOldEditor();
            if (((oldEditor != null && (richText = oldEditor.getRichText()) != null) || ((editor = composerCreationData.getEditor()) != null && (richText = editor.getRichText()) != null)) && (hashtagList = richText.getHashtagList()) != null && (!hashtagList.isEmpty())) {
                VideoPublishEditModel videoPublishEditModel10 = this.l;
                if (videoPublishEditModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel10 = null;
                }
                EditOriginTextModel originTextModel2 = videoPublishEditModel10.getOriginTextModel();
                if (originTextModel2 != null) {
                    Intrinsics.checkNotNull(hashtagList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                    originTextModel2.setHashtagList((ArrayList) hashtagList);
                }
                VideoPublishEditModel videoPublishEditModel11 = this.l;
                if (videoPublishEditModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel11 = null;
                }
                EditOriginTextModel originTextModel3 = videoPublishEditModel11.getOriginTextModel();
                if (originTextModel3 != null) {
                    originTextModel3.setMobHashtagList(hashtagList);
                }
            }
            VideoComposer oldEditor2 = composerCreationData.getOldEditor();
            if (((oldEditor2 != null && (richText2 = oldEditor2.getRichText()) != null) || ((editor2 = composerCreationData.getEditor()) != null && (richText2 = editor2.getRichText()) != null)) && (backgroundColor = richText2.getBackgroundColor()) != null) {
                VideoPublishEditModel videoPublishEditModel12 = this.l;
                if (videoPublishEditModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel12 = null;
                }
                EditOriginTextModel originTextModel4 = videoPublishEditModel12.getOriginTextModel();
                if (originTextModel4 != null) {
                    originTextModel4.setDefaultBgColor(backgroundColor);
                }
            }
            VideoComposer oldEditor3 = composerCreationData.getOldEditor();
            if (((oldEditor3 != null && (richText3 = oldEditor3.getRichText()) != null) || ((editor3 = composerCreationData.getEditor()) != null && (richText3 = editor3.getRichText()) != null)) && (enableSetShowInPostList = richText3.getEnableSetShowInPostList()) != null) {
                boolean zBooleanValue = enableSetShowInPostList.booleanValue();
                VideoPublishEditModel videoPublishEditModel13 = this.l;
                if (videoPublishEditModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel13 = null;
                }
                EditOriginTextModel originTextModel5 = videoPublishEditModel13.getOriginTextModel();
                if (originTextModel5 != null) {
                    originTextModel5.setEnableSetShowInProfile(zBooleanValue);
                }
            }
            VideoComposer oldEditor4 = composerCreationData.getOldEditor();
            if (((oldEditor4 != null && (richText4 = oldEditor4.getRichText()) != null) || ((editor4 = composerCreationData.getEditor()) != null && (richText4 = editor4.getRichText()) != null)) && (signatureContent = richText4.getSignatureContent()) != null) {
                VideoPublishEditModel videoPublishEditModel14 = this.l;
                if (videoPublishEditModel14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel14 = null;
                }
                EditOriginTextModel originTextModel6 = videoPublishEditModel14.getOriginTextModel();
                if (originTextModel6 != null) {
                    originTextModel6.setMentionText(signatureContent);
                }
            }
            VideoComposer oldEditor5 = composerCreationData.getOldEditor();
            if (((oldEditor5 != null && (richText5 = oldEditor5.getRichText()) != null) || ((editor5 = composerCreationData.getEditor()) != null && (richText5 = editor5.getRichText()) != null)) && (defaultShowKeyboard = richText5.getDefaultShowKeyboard()) != null) {
                boolean zBooleanValue2 = defaultShowKeyboard.booleanValue();
                VideoPublishEditModel videoPublishEditModel15 = this.l;
                if (videoPublishEditModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel15 = null;
                }
                EditOriginTextModel originTextModel7 = videoPublishEditModel15.getOriginTextModel();
                if (originTextModel7 != null) {
                    originTextModel7.setDefaultShowKeyBoard(zBooleanValue2);
                }
            }
            VideoComposer oldEditor6 = composerCreationData.getOldEditor();
            if (((oldEditor6 != null && (richText6 = oldEditor6.getRichText()) != null) || ((editor6 = composerCreationData.getEditor()) != null && (richText6 = editor6.getRichText()) != null)) && (resumeMusic = richText6.getResumeMusic()) != null) {
                boolean zBooleanValue3 = resumeMusic.booleanValue();
                VideoPublishEditModel videoPublishEditModel16 = this.l;
                if (videoPublishEditModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel16 = null;
                }
                EditOriginTextModel originTextModel8 = videoPublishEditModel16.getOriginTextModel();
                if (originTextModel8 != null) {
                    originTextModel8.setResumeMusic(zBooleanValue3);
                }
            }
            VideoComposer oldEditor7 = composerCreationData.getOldEditor();
            if (((oldEditor7 != null && (richText7 = oldEditor7.getRichText()) != null) || ((editor7 = composerCreationData.getEditor()) != null && (richText7 = editor7.getRichText()) != null)) && (shootSameEffectId = richText7.getShootSameEffectId()) != null) {
                VideoPublishEditModel videoPublishEditModel17 = this.l;
                if (videoPublishEditModel17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel17 = null;
                }
                EditOriginTextModel originTextModel9 = videoPublishEditModel17.getOriginTextModel();
                if (originTextModel9 != null) {
                    originTextModel9.setShootSameEffectId(shootSameEffectId);
                }
            }
            PublishComposer publish = composerCreationData.getPublish();
            if (publish != null) {
                VideoPublishEditModel videoPublishEditModel18 = this.l;
                if (videoPublishEditModel18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel18 = null;
                }
                ComposerExt.LJIIL(publish, videoPublishEditModel18);
                PublishSettings settings = publish.getSettings();
                if (settings != null && (visibleInPostList = settings.getVisibleInPostList()) != null) {
                    boolean zBooleanValue4 = visibleInPostList.booleanValue();
                    VideoPublishEditModel videoPublishEditModel19 = this.l;
                    if (videoPublishEditModel19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel19 = null;
                    }
                    videoPublishEditModel19.getEditPermissionModel().setShouldHideInMyWorks(!zBooleanValue4);
                }
                Hotspot hotspot = publish.getHotspot();
                if (hotspot != null) {
                    VideoPublishEditModel videoPublishEditModel20 = this.l;
                    if (videoPublishEditModel20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel20 = null;
                    }
                    videoPublishEditModel20.hotSpotTag = hotspot.getKeyword();
                    VideoPublishEditModel videoPublishEditModel21 = this.l;
                    if (videoPublishEditModel21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel21 = null;
                    }
                    videoPublishEditModel21.hotSpotSentence = hotspot.getHotspotId();
                    VideoPublishEditModel videoPublishEditModel22 = this.l;
                    if (videoPublishEditModel22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel22 = null;
                    }
                    videoPublishEditModel22.sentenceId = hotspot.getHotspotId();
                    if (HotSpotLabelAb.LIZ()) {
                        VideoPublishEditModel videoPublishEditModel23 = this.l;
                        if (videoPublishEditModel23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mModel");
                            videoPublishEditModel23 = null;
                        }
                        EditOriginTextModel originTextModel10 = videoPublishEditModel23.getOriginTextModel();
                        if (originTextModel10 != null) {
                            HotSpotStruct hotSpotStruct = new HotSpotStruct(null, null);
                            hotSpotStruct.setHotSpotWord(hotspot.getKeyword());
                            hotSpotStruct.setHotSpotId(hotspot.getHotspotId());
                            originTextModel10.setHotSpotTag(hotSpotStruct);
                        }
                    }
                }
            }
            if (composerCreationData.getBizData() instanceof BizDataCompat) {
                VideoComposer oldEditor8 = composerCreationData.getOldEditor();
                if (oldEditor8 == null || (music2 = oldEditor8.getMusic()) == null || (musicId = music2.getId()) == null) {
                    EditComposerCompat editor8 = composerCreationData.getEditor();
                    if (editor8 != null && (music = editor8.getMusic()) != null) {
                        musicId = music.getMusicId();
                    } else {
                        musicId = null;
                    }
                }
                BizData bizData = composerCreationData.getBizData();
                Intrinsics.checkNotNull(bizData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.BizDataCompat");
                BizDataCompat bizDataCompat = (BizDataCompat) bizData;
                VideoPublishEditModel videoPublishEditModel24 = this.l;
                if (videoPublishEditModel24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel24 = null;
                }
                ComposerExt.LJIIIIZZ(bizDataCompat, videoPublishEditModel24, musicId);
            } else {
                BizData bizData2 = composerCreationData.getBizData();
                if (bizData2 != null) {
                    VideoPublishEditModel videoPublishEditModel25 = this.l;
                    if (videoPublishEditModel25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel25 = null;
                    }
                    ComposerExt.LJIIIZ(bizData2, videoPublishEditModel25);
                }
            }
            if (composerCreationData.getOldEditor() != null) {
                VideoComposer oldEditor9 = composerCreationData.getOldEditor();
                Intrinsics.checkNotNull(oldEditor9);
                VideoPublishEditModel videoPublishEditModel26 = this.l;
                if (videoPublishEditModel26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel26 = null;
                }
                Intent intent3 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                ComposerExt.LJIIJJI(oldEditor9, videoPublishEditModel26, intent3);
            } else {
                EditComposerCompat editor9 = composerCreationData.getEditor();
                if (editor9 != null) {
                    VideoPublishEditModel videoPublishEditModel27 = this.l;
                    if (videoPublishEditModel27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mModel");
                        videoPublishEditModel27 = null;
                    }
                    ComposerExt.LJIIJ(editor9, videoPublishEditModel27);
                }
            }
        }
        VideoPublishEditModel videoPublishEditModel28 = this.l;
        if (videoPublishEditModel28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel28 = null;
        }
        if (videoPublishEditModel28.editUiConfig == null) {
            Intent intent4 = getIntent();
            if (intent4 != null) {
                serializableExtra = intent4.getSerializableExtra("extra_ui_config");
            } else {
                serializableExtra = null;
            }
            if ((serializableExtra instanceof EditUiConfig) && (editUiConfig = (EditUiConfig) serializableExtra) != null) {
                VideoPublishEditModel videoPublishEditModel29 = this.l;
                if (videoPublishEditModel29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel29 = null;
                }
                VideoPublishEditModel videoPublishEditModel30 = this.l;
                if (videoPublishEditModel30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mModel");
                    videoPublishEditModel30 = null;
                }
                EditContextModel editContextModel = videoPublishEditModel30.getEditContextModel();
                if (editContextModel == null || (string = editContextModel.getCreationId()) == null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                videoPublishEditModel29.editUiConfig = C1IUS.LIZ(editUiConfig, string);
            }
        }
        VideoPublishEditModel videoPublishEditModel31 = this.l;
        if (videoPublishEditModel31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel31 = null;
        }
        videoPublishEditModel31.getEditContextModel().setEditPageBottomButtonStyle(getIntent().getIntExtra("edit_page_button_style", 0));
        VideoPublishEditModel videoPublishEditModel32 = this.l;
        if (videoPublishEditModel32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel32 = null;
        }
        EditReportModel editReportModel = videoPublishEditModel32.getEditReportModel();
        Serializable serializableExtra2 = getIntent().getSerializableExtra("flash_mob_model");
        if (serializableExtra2 instanceof InteractStickerStruct) {
            interactStickerStruct = (InteractStickerStruct) serializableExtra2;
        } else {
            interactStickerStruct = null;
        }
        editReportModel.setFlashMobStruct(interactStickerStruct);
        VideoPublishEditModel videoPublishEditModel33 = this.l;
        if (videoPublishEditModel33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel33 = null;
        }
        EditReportModel editReportModel2 = videoPublishEditModel33.getEditReportModel();
        Serializable serializableExtra3 = getIntent().getSerializableExtra("flash_mob_extra_data");
        if (serializableExtra3 instanceof FlashMobExtraData) {
            flashMobExtraData = (FlashMobExtraData) serializableExtra3;
        } else {
            flashMobExtraData = null;
        }
        editReportModel2.setFlashMobExtraData(flashMobExtraData);
        VideoPublishEditModel videoPublishEditModel34 = this.l;
        if (videoPublishEditModel34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel34 = null;
        }
        C0RYO.LIZIZ(videoPublishEditModel34, "shoot");
        VideoPublishEditModel videoPublishEditModel35 = this.l;
        if (videoPublishEditModel35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel35 = null;
        }
        videoPublishEditModel35.setVideoEditorType(11);
        VideoPublishEditModel videoPublishEditModel36 = this.l;
        if (videoPublishEditModel36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel36 = null;
        }
        videoPublishEditModel36.setIsImageEditMode(false);
        VideoPublishEditModel videoPublishEditModel37 = this.l;
        if (videoPublishEditModel37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel37 = null;
        }
        videoPublishEditModel37.getPublishSafeModel().setEnterEditPageTime(Long.valueOf(System.currentTimeMillis()));
        aVPerformance.step("tool_performance_open_origin_text_edit", "TextEditingActivity#bindComponentsStart");
        C697650RIa.LIZ(this).LIZJ = true;
        C2274291DtI.LIZ(this, new ALambdaS900S0100000_16(this, 1195));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 1196));
        aVPerformance.step("tool_performance_open_origin_text_edit", "TextEditingActivity#bindComponentsEnd");
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ(this).LJFF();
        if (objectContainerLJFF == null) {
            return;
        }
        this.k = new EditTextRootScene(objectContainerLJFF);
        C2273661DsH c2273661DsH = new C2273661DsH(this, EditTextRootScene.class);
        c2273661DsH.LIZJ = R.id.hf9;
        c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0RlW
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                EditTextRootScene editTextRootScene = this.LIZ.k;
                if (editTextRootScene == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootScene");
                    return null;
                }
                return editTextRootScene;
            }
        };
        c2273661DsH.LIZLLL = false;
        c2273661DsH.LIZ();
        Object objLJII = objectContainerLJFF.LJII(null, InterfaceC716300RwX.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.f13883m = (InterfaceC716520Rwt) objLJII;
        int iLJFF = BrightnessKt.LJFF(this);
        VideoPublishEditModel videoPublishEditModel38 = this.l;
        if (videoPublishEditModel38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel38 = null;
        }
        VideoEditPageMobHelper.LJJLIIIJLJLI(iLJFF, videoPublishEditModel38, getIntent(), null, null, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        VideoPublishEditModel videoPublishEditModel39 = this.l;
        if (videoPublishEditModel39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel39 = null;
        }
        objectRef.element = videoPublishEditModel39.getEditReportModel().getShootWay();
        VideoPublishEditModel videoPublishEditModel40 = this.l;
        if (videoPublishEditModel40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel2 = videoPublishEditModel40;
        }
        if (videoPublishEditModel2.fromDraft() || Intrinsics.areEqual(objectRef.element, "direct_shoot")) {
            return;
        }
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS489S0200000_16(objectRef, (Ref.ObjectRef<String>) this, (TextEditingActivity) 401));
    }

    @Override // X.AbstractActivityC706820RhF
    public final void r4(int i, int i2) {
        InterfaceC716520Rwt interfaceC716520Rwt = this.f13883m;
        if (interfaceC716520Rwt != null) {
            InterfaceC716520Rwt interfaceC716520Rwt2 = null;
            interfaceC716520Rwt.TX0(i);
            InterfaceC716520Rwt interfaceC716520Rwt3 = this.f13883m;
            if (interfaceC716520Rwt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreviewApi");
            } else {
                interfaceC716520Rwt2 = interfaceC716520Rwt3;
            }
            interfaceC716520Rwt2.iy(i2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TextEditingActivity.class.getName(), null);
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
            InterfaceC716520Rwt interfaceC716520Rwt = this.f13883m;
            if (interfaceC716520Rwt != null) {
                interfaceC716520Rwt.Lq(true, null);
            }
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }
}

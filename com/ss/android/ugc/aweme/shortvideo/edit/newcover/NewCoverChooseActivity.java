package com.ss.android.ugc.aweme.shortvideo.edit.newcover;

import X.AbstractActivityC765790TuA;
import X.AbstractC765770Tu8;
import X.C0G9S;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2268221DjV;
import X.C765780Tu9;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CoverTemplateRecommendExperience;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.TextTemplatePreloadUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NewCoverChooseActivity extends AbstractActivityC765790TuA {
    @Override // X.AbstractActivityC765790TuA
    public final AbstractC765770Tu8 v4() {
        return C765780Tu9.LIZ;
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

    @Override // X.AbstractActivityC765790TuA, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.NewCoverChooseActivity", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_NewCoverChooseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.new4.NewCoverChooseActivity", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_NewCoverChooseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC765790TuA, X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = NewCoverChooseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        TextTemplatePreloadUtils.LIZ();
        if (CoverTemplateRecommendExperience.INSTANCE.enable()) {
            C2268221DjV.LIZ().LJIIJ();
            AppCoverGenericTemplateService.LIZ.LJIILL();
            ((LinkedHashMap) C0G9S.LIZIZ).clear();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NewCoverChooseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractActivityC765790TuA, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        InfiniPackData coverPackData;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        ICoverEditData iCoverEditData;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("NewCoverChooseActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 0 && intent != null) {
            if (i2 != -1) {
                if (i2 == 0) {
                    Serializable serializableExtra = intent.getSerializableExtra("intent_draft_cover_edit_model");
                    if (serializableExtra instanceof NleCoverEditDraftModel) {
                        nleCoverEditDraftModel = (NleCoverEditDraftModel) serializableExtra;
                    } else {
                        nleCoverEditDraftModel = null;
                    }
                    boolean booleanExtra = intent.getBooleanExtra("intent_has_edited", false);
                    if (nleCoverEditDraftModel != null && (iCoverEditData = this.l) != null) {
                        iCoverEditData.setNleCoverEditDraftModel(nleCoverEditDraftModel);
                    }
                    if (booleanExtra) {
                        this.f2292m.LIZIZ = true;
                    }
                }
            } else {
                Intent intent2 = new Intent(intent);
                if (EnableLargeTransaction.LIZ()) {
                    LargeTransaction.LIZ.getClass();
                    LargeTransaction.LJII(this, i2, intent2);
                } else {
                    setResult(i2, intent2);
                }
                finish();
            }
        } else {
            RequestToken requestToken = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW;
            if (i == requestToken.getUniqueCode() && intent != null) {
                if (i2 != -1) {
                    if (i2 == 0) {
                        CreationData creationData = (CreationData) intent.getParcelableExtra("KEY_IMAGE_COVER_CHOOSE_RESULT");
                        if (creationData != null && (coverPackData = creationData.getEditorData().getCoverPackData()) != null) {
                            ICoverEditData iCoverEditData2 = this.l;
                            if (iCoverEditData2 instanceof InfiniCoverEditData) {
                                Intrinsics.checkNotNull(iCoverEditData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData");
                                CreationData creationData2 = ((InfiniCoverEditData) iCoverEditData2).getCreationData();
                                creationData2.getEditorData().saveCoverPackData(coverPackData);
                                creationData2.getEditReportModel().setRequestCode(Integer.valueOf(requestToken.getUniqueCode()));
                            }
                        }
                        B4().setHasSticker(intent.getBooleanExtra("has_sticker", false));
                        this.f2292m.LJIIJJI = false;
                    }
                } else {
                    Intent intent3 = new Intent(intent);
                    if (EnableLargeTransaction.LIZ()) {
                        LargeTransaction.LIZ.getClass();
                        LargeTransaction.LJII(this, i2, intent3);
                    } else {
                        setResult(i2, intent3);
                    }
                    finish();
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}

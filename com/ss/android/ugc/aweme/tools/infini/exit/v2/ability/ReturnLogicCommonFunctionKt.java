package com.ss.android.ugc.aweme.tools.infini.exit.v2.ability;

import X.AbstractC2274071Dsw;
import X.C0R65;
import X.C0RIJ;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C701580RXd;
import X.C701690RXo;
import X.C702560RaN;
import X.C702680RaZ;
import X.C709540Rld;
import X.C756900Tfp;
import X.C759160TjT;
import X.InterfaceC2273981Dsn;
import X.InterfaceC704170Rcy;
import X.InterfaceC720530S8a;
import X.InterfaceC720540S8b;
import X.InterfaceC720580S8f;
import X.InterfaceC744940T3x;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.property.FixComposerRetakeRecreateRecordActivity;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.RecordModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS136S0400000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public final class ReturnLogicCommonFunctionKt {
    public static final ShareContext LJFF(CreationData creation) {
        boolean z;
        Intrinsics.checkNotNullParameter(creation, "creation");
        if (!creation.isFromCrash() && creation.fromDraft()) {
            z = true;
        } else {
            z = false;
        }
        creation.setMainBusinessData(MainBusinessContext.updateSDKShareContextWhenSaveOrPost(z, creation.getMainBusinessData()));
        return (ShareContext) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, MainBusinessContext.getShareContext(creation.getMainBusinessContext()), ShareContext.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic) {
        List<AVChallenge> recordStickerChallengeList;
        boolean z;
        RecordModel recordModelHq;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        onPreLogic.LIZLLL();
        onPreLogic.LJ();
        CreationData creationData2 = (CreationData) diContainer.LJII(null, CreationData.class);
        InterfaceC744940T3x dataProvider = C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, (CreationData) diContainer.LJII(null, CreationData.class));
        FragmentActivity activity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        Boolean bool = Boolean.FALSE;
        StickerChallenge stickerChallenge = creationData2.getEditChallengeModel().getStickerChallenge();
        if (stickerChallenge != null) {
            recordStickerChallengeList = stickerChallenge.getRecordStickerChallengeList();
        } else {
            recordStickerChallengeList = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intent intent = new Intent();
        Lazy lazy = SCreationConfig.LIZ;
        boolean z2 = true;
        if (SCreationConfig.LJIIIZ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C756900Tfp.LIZ().LJIL(activity, intent);
            callResult.setValue(Unit.INSTANCE);
        }
        singleCreativeCallScope.getCallResult().getValue();
        intent.putExtra("draft_to_edit_from", 0);
        intent.putExtra("restore", 1);
        intent.putExtra("translation_type", 3);
        intent.putExtra("video_edit_model_creation_data", (Serializable) creationData2);
        intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, dataProvider.Cl());
        intent.putExtra("extra_publish_stage", dataProvider.Go());
        C702680RaZ.LJIIIIZZ(intent, dataProvider.getEditReportModel());
        C702560RaN.LJIL(intent, dataProvider.getEditContextModel());
        C702560RaN.LJIJJLI(intent, dataProvider.Pq());
        C702560RaN.LJJIII(intent, dataProvider.getEditPermissionModel());
        C702560RaN.LJIJI(intent, dataProvider.getBeautyModel());
        C702560RaN.LJJII(intent, dataProvider.Dr());
        BaseShortVideoContext baseShortVideoContextRi = dataProvider.Ri();
        if ((baseShortVideoContextRi instanceof CreationData) && (creationData = (CreationData) baseShortVideoContextRi) != null) {
            ChallengeCenter challengeCenter = creationData.getEditChallengeModel().getChallengeCenter();
            if (challengeCenter != null) {
                C709540Rld.LIZJ(creationData, challengeCenter, IChallengeCenter.Status.EDIT);
                C709540Rld.LIZJ(creationData, challengeCenter, IChallengeCenter.Status.SHOOT);
            }
            if (recordStickerChallengeList != null) {
                Iterator<T> it = recordStickerChallengeList.iterator();
                while (it.hasNext()) {
                    CreationReviewerExtKt.a0(creationData, (AVChallenge) it.next());
                }
            }
        }
        C702560RaN.LJIJJ(intent, dataProvider.getEditChallengeModel());
        C702560RaN.LJJIIJ(intent, dataProvider.getPublishModel());
        IntentExtKt.putComposerCreationData(intent, dataProvider.sr());
        if (bool != null && (recordModelHq = dataProvider.Hq()) != null && Intrinsics.areEqual(recordModelHq.isTimeChangedByHandsFree(), Boolean.TRUE)) {
            intent.putExtra("EXTRA_QUICK_SHOOT_RECOVER_RECORD_TIME", true);
        }
        activity.overridePendingTransition(0, 0);
        intent.putExtra("translation_type", 0);
        Lazy lazy2 = SCreationConfig.LIZ;
        if (!SCreationConfig.LJIIIZ() || !(activity instanceof C0R65) || !((C0R65) activity).LJJJJZI()) {
            z2 = false;
        }
        SingleCreativeCallScope singleCreativeCallScope2 = new SingleCreativeCallScope(z2);
        if (singleCreativeCallScope2.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope2.getCallResult();
            C756900Tfp.LIZ().LJIIJJI(activity, intent);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope2.getEnable()) {
            CallResult callResult3 = singleCreativeCallScope2.getCallResult();
            C756900Tfp.LIZ().LJJIJIIJI(activity, intent);
            callResult3.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope2.getCallResult().getValue() != null) {
            C701580RXd.LIZ = dataProvider.getRecordChallenge();
            C701690RXo.LJ().LIZLLL = null;
            C701690RXo.LJ().LJ = null;
            C701690RXo.LJ().LJFF = null;
            if (activity instanceof InterfaceC720580S8f) {
                ((InterfaceC720580S8f) activity).LJLLLL(false);
                return;
            }
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    public static final void LJ(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(onPreLogic, onPostLogic, 69);
        onPreLogic.LIZIZ(DraftSaveFrom.QUIT_TASK, aLambdaS542S0200000_17, aLambdaS542S0200000_17);
    }

    public static final void LIZIZ(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        FragmentActivity fragmentActivity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        onPreLogic.LIZIZ(DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT, new ALambdaS136S0400000_17(creationData, fragmentActivity, onPostLogic, (InterfaceC704170Rcy) diContainer.LJIILIIL(null, InterfaceC704170Rcy.class), 4), new ALambdaS843S0100000_12(fragmentActivity, 353));
    }

    public static final void LIZJ(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        AVServiceImpl.LIZIZ().draftBoxService().LIZ();
        onPreLogic.LIZLLL();
        onPreLogic.Ub(false);
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        if (FixComposerRetakeRecreateRecordActivity.LIZ() && CreationReviewerExtKt.LLIIIZ(creationData)) {
            creationData.getShootModel().setHasRetakeRestartShootPage(true);
            EventBus.getDefault().post(new C0RIJ(true));
        }
        C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
        onPostLogic.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZLLL(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        FragmentActivity fragmentActivity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        onPreLogic.LIZLLL();
        boolean z = false;
        onPreLogic.Ub(false);
        C701580RXd.LIZ = C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, (CreationData) diContainer.LJII(null, CreationData.class)).getRecordChallenge();
        Intent intent = new Intent();
        intent.putExtra("edit_to_record_time", System.currentTimeMillis());
        if (C759160TjT.LIZLLL(creationData.getRecordModel().isTimeChangedByHandsFree())) {
            intent.putExtra("EXTRA_QUICK_SHOOT_RECOVER_RECORD_TIME", true);
        }
        if (FixComposerRetakeRecreateRecordActivity.LIZ() && creationData.getShootModel().getHasRetakeRestartShootPage()) {
            creationData.getShootModel().setHasRetakeRestartShootPage(true);
            EventBus.getDefault().post(new C0RIJ(true));
        } else {
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LJIIIZ() && (fragmentActivity instanceof C0R65) && ((C0R65) fragmentActivity).LJJJJZI()) {
                z = true;
            }
            SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
            if (singleCreativeCallScope.getEnable()) {
                CallResult callResult = singleCreativeCallScope.getCallResult();
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.adaptation.singlecreation.ISCreationActivity");
                AbstractC2274071Dsw abstractC2274071DswLLZLL = ((InterfaceC2273981Dsn) fragmentActivity).LLZLL();
                if (abstractC2274071DswLLZLL != null) {
                    abstractC2274071DswLLZLL.LLLFF(-1, intent);
                }
                callResult.setValue(Unit.INSTANCE);
            }
            if (!singleCreativeCallScope.getEnable()) {
                CallResult callResult2 = singleCreativeCallScope.getCallResult();
                fragmentActivity.setResult(-1, intent);
                callResult2.setValue(Unit.INSTANCE);
            }
            if (singleCreativeCallScope.getCallResult().getValue() == null) {
                "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
            }
        }
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(onPostLogic, 580);
        onPostLogic.LIZIZ(aLambdaS848S0100000_17, aLambdaS848S0100000_17);
    }
}

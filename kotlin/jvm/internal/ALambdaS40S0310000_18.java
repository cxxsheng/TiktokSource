package kotlin.jvm.internal;

import X.AbstractC747520TDv;
import X.C2268221DjV;
import X.C748050TFw;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishAdvancedSettingsSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.PublishPageSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DouPlusSettingItem;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS40S0310000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0310000_18 aLambdaS40S0310000_18) {
        PublishData publishData = (PublishData) aLambdaS40S0310000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS40S0310000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS40S0310000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        final boolean z = aLambdaS40S0310000_18.z3;
        return new DouPlusSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDa
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                if (z) {
                    return DisplayPosition.PUBLISH_EXTEND_AREA;
                }
                if (((Boolean) DouPlusPublishAdvancedSettingsSwitch.LIZ.getValue()).booleanValue()) {
                    return DisplayPosition.ADVANCE_SETTINGS_PANEL;
                }
                return DisplayPosition.NONE;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0310000_18 aLambdaS40S0310000_18) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        AutoRetryInfo autoRetryInfoLIZ = AutoRetryController.LIZIZ().LIZ(null);
        if (autoRetryInfoLIZ != null && !Intrinsics.areEqual(autoRetryInfoLIZ.getUid(), currentUserID)) {
            AutoRetryController.LIZIZ().LIZJ(null);
            C748050TFw.LJIILLIIL("");
        }
        if (AutoRetryController.LIZIZ().LIZ(((AutoRetryInfo) aLambdaS40S0310000_18.l2).getCreationId()) != null) {
            AutoRetryController.LJIIJJI((AutoRetryInfo) aLambdaS40S0310000_18.l2, (AwemeDraft) aLambdaS40S0310000_18.l1, aLambdaS40S0310000_18.z3, (FragmentActivity) aLambdaS40S0310000_18.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0310000_18 aLambdaS40S0310000_18) {
        if (((InfiniPackData) aLambdaS40S0310000_18.l1).getMode() != InfiniPackMode.SINGLE_IMAGE && !aLambdaS40S0310000_18.z3) {
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            CreationData creationData = (CreationData) aLambdaS40S0310000_18.l0;
            InfiniPackData infiniPackData = (InfiniPackData) aLambdaS40S0310000_18.l1;
            VideoQualityWatchDog.LJIJJ(creationData, infiniPackData, infiniPackData.getSyntheticData().getSaveLocalOutputPath(), ((AbsInfiniEditSceneSaveLocalTask) aLambdaS40S0310000_18.l2).r);
            InfiniImageQualityMobUtil.LJII((CreationData) aLambdaS40S0310000_18.l0, (InfiniPackData) aLambdaS40S0310000_18.l1, "scene_edit", null);
        } else {
            ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
            CreationData creationData2 = (CreationData) aLambdaS40S0310000_18.l0;
            InfiniPackData infiniPackData2 = (InfiniPackData) aLambdaS40S0310000_18.l1;
            VideoQualityWatchDog.LJIJI(creationData2, infiniPackData2, infiniPackData2.getSyntheticData().getSaveLocalOutputPath(), ((AbsInfiniEditSceneSaveLocalTask) aLambdaS40S0310000_18.l2).r);
            InfiniImageQualityMobUtil.LJI((CreationData) aLambdaS40S0310000_18.l0, "scene_edit", null, null, (InfiniPackData) aLambdaS40S0310000_18.l1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0310000_18(InfiniPackData infiniPackData, boolean z, CreationData creationData, AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniPackData;
        this.z3 = z;
        this.l0 = creationData;
        this.l2 = absInfiniEditSceneSaveLocalTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0310000_18(PublishPageSettingsManager publishPageSettingsManager, boolean z, PublishData publishData, PageApi pageApi, int i) {
        super(0);
        this.$t = i;
        this.l2 = publishPageSettingsManager;
        this.z3 = z;
        this.l1 = publishData;
        this.l0 = pageApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0310000_18(AutoRetryInfo autoRetryInfo, AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l2 = autoRetryInfo;
        this.l1 = awemeDraft;
        this.z3 = z;
        this.l0 = fragmentActivity;
    }
}

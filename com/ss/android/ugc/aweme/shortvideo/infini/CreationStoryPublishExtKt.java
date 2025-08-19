package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C017S;
import X.C1G59;
import X.C2268221DjV;
import X.C701690RXo;
import X.C756860Tfl;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishShootWayBlackList;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditorBottomConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreationStoryPublishExtKt {
    public static final void LIZIZ(String str) {
        C1G59.LJIILJJIL(C756860Tfl.LIZIZ, "disable_story_publish", str);
        CreativeMonitorExperiment.LJII("story_publish_disable", new ALambdaS69S1000000_18(str, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.lang.Boolean] */
    public static final boolean LIZ(CreationData creationData, boolean z) {
        String defaultCircleId;
        boolean zLIZ;
        PublishComposer publish;
        Anchor anchor;
        com.ss.ugc.aweme.commerce.Anchor nonCommerceAnchor;
        EditorComposer infiniEditor;
        EditorBottomConfig bottomConfig;
        Integer visibility;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            LIZIZ("filter_business_account");
            return true;
        }
        if (CreationReviewerExtKt.LLLLZLLIL(creationData)) {
            LIZIZ("note_model");
            return true;
        }
        if (CreationReviewerExtKt.LLLZ(creationData)) {
            LIZIZ("note_model_without_skip");
            return true;
        }
        QuickPublishBtnConfig quickPublishBtnConfig = creationData.getUiConfigData().getQuickPublishBtnConfig();
        if (quickPublishBtnConfig != null && (visibility = quickPublishBtnConfig.getVisibility()) != null && visibility.intValue() == 8) {
            LIZIZ("visibility_config");
            return true;
        }
        Creation creation = creationData.getCreation();
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (bottomConfig = infiniEditor.getBottomConfig()) != null && Intrinsics.areEqual(bottomConfig.getDisableQuickPublish(), Boolean.TRUE)) {
            LIZIZ("bottom_config");
            return true;
        }
        List list = (List) CreationEditQuickPublishShootWayBlackList.LIZIZ.getValue();
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "null";
        }
        if (list.contains(shootWay)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shootway_");
            sb.append(creationData.getEditReportModel().getShootWay());
            LIZIZ(StringBuilderCache.release(sb));
            return true;
        }
        if (CreationReviewerExtKt.LLLZZ(creationData)) {
            LIZIZ("not_disable_redpacket");
            return false;
        }
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null && (nonCommerceAnchor = editReportModel.getNonCommerceAnchor()) != null && nonCommerceAnchor.getType() == 13009) {
            LIZIZ("music_list_anchor");
            return true;
        }
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (editContextModel != null && editContextModel.getEditPageBottomButtonStyle() == 2) {
            LIZIZ("only_next_step");
            return true;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            LIZIZ("dylite_redpacket");
            return true;
        }
        if (C701690RXo.LJ().LIZLLL != null) {
            LIZIZ("national_task");
            return true;
        }
        if (creationData.isDynamicRecorder()) {
            LIZIZ("dynamic_recorder");
            return true;
        }
        if (C017S.LIZ(creationData.getEditReportModel().getShootWay())) {
            LIZIZ("activity_poi_task");
            return true;
        }
        if (creationData.getMiddleVideoModel().isFromAppletPublish()) {
            LIZIZ("applet_publish");
            return true;
        }
        NearbyModel nearbyModel = creationData.nearbyModel;
        if (nearbyModel != null) {
            defaultCircleId = nearbyModel.getDefaultCircleId();
        } else {
            defaultCircleId = null;
        }
        if (!TextUtils.isEmpty(defaultCircleId)) {
            LIZIZ("nearby_circle");
            return true;
        }
        Creation creation2 = creationData.getCreation();
        if (creation2 != null && (publish = creation2.getPublish()) != null && (anchor = publish.getAnchor()) != null && anchor.isCommerceAnchor()) {
            new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null).setAnchor(ComposerExt.LJFF(anchor));
            if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(r5)) {
                LIZIZ("has_commerce_data");
                return true;
            }
        }
        if (z) {
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
            FamiliarToolsToolsServiceImpl.LJIIIZ().LJI();
            zLIZ = FamiliarGlobalState.LIZ.LIZ(creationData.getEditContextModel().getCreationId(), creationData.fromDraft());
            LIZIZ("last_draft_state:" + zLIZ);
        } else {
            zLIZ = false;
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(creationData.getCommerceModel()) && !zLIZ) {
            LIZIZ("no_commerce_data_last_draft_state");
            return true;
        }
        C1G59.LJIILJJIL(C756860Tfl.LIZIZ, "disable_story_publish", "not_disable");
        return false;
    }
}

package com.tt.miniapp.guide.judgment;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.guide.entity.GuideCondition;
import com.tt.miniapp.guide.entity.GuideConditionStore;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SpecificSceneExitJudgement implements IConditionJudgment {
    @Override // com.tt.miniapp.guide.judgment.IConditionJudgment
    public int type() {
        return 5;
    }

    @Override // com.tt.miniapp.guide.judgment.IConditionJudgment
    public boolean alreadyMatched(GuideCondition.TriggerConditionStruct triggerCheck, BdpAppContext appContext, GuideConditionStore conditionStore) {
        long jOptLong;
        Intrinsics.checkNotNullParameter(triggerCheck, "triggerCheck");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conditionStore, "conditionStore");
        if (triggerCheck.getTriggerStatus() == 2) {
            return false;
        }
        if (triggerCheck.getTriggerStatus() == 1) {
            return true;
        }
        GuideCondition.TriggerData triggerPath = triggerCheck.getTriggerPath();
        List<GuideCondition.TriggerData.AllowPageInfo> allowPage = triggerPath.getAllowPage();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allowPage, 10));
        Iterator<T> it = allowPage.iterator();
        while (it.hasNext()) {
            arrayList.add(((GuideCondition.TriggerData.AllowPageInfo) it.next()).getPath());
        }
        if (!CollectionsKt___CollectionsKt.contains(arrayList, ((MiniAppViewService) appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath())) {
            return false;
        }
        if (!triggerPath.getNeedPhoneAuthority()) {
            return true;
        }
        JSONArray appPermissionAccessRecords = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager().getAppPermissionAccessRecords(Integer.valueOf(MiniAppPermissions.PHONE_NUMBER.getPermissionId()), true);
        int length = appPermissionAccessRecords.length();
        if (length > 0) {
            JSONObject jSONObjectOptJSONObject = appPermissionAccessRecords.optJSONObject(length - 1);
            if (jSONObjectOptJSONObject != null) {
                jOptLong = jSONObjectOptJSONObject.optLong("timestamp");
            } else {
                jOptLong = 0;
            }
            if (jOptLong > conditionStore.getColdLaunchTimestamp().get()) {
                return true;
            }
        }
        return false;
    }
}

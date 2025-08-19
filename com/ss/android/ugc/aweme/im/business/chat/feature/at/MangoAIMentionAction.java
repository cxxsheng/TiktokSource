package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.C1710550uVO;
import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantAI;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.GroupAIAbilitySettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class MangoAIMentionAction extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (((C1710550uVO) GroupAIAbilitySettings.LIZIZ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Integer numValueOf;
        ArrayList arrayList;
        GroupAtApi groupAtApi;
        Context contextLJ = context;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (contextLJ == null) {
            contextLJ = C1740710vI2.LJ();
        }
        String param = getParam("conversation_id");
        String param2 = getParam("type");
        if (param2 == null || (numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(param2)) == null || !IMGroupEnableAssistantAI.LIZ()) {
            numValueOf = Integer.valueOf(GroupAtMemberListViewModel.GroupAtType.AI_DOUBLE_MANGO.getValue());
        }
        String param3 = getParam("source");
        String param4 = getParam("solid_ai_tip");
        boolean zAreEqual = Intrinsics.areEqual(getParam("need_add_invite"), ProfileManager.VERSION);
        String param5 = getParam("roleIds");
        if (param5 != null) {
            arrayList = new ArrayList();
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) param5, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next());
                if (longOrNull != null) {
                    arrayList.add(Long.valueOf(longOrNull.longValue()));
                }
            }
        } else {
            arrayList = null;
        }
        if (contextLJ != null && (groupAtApi = (GroupAtApi) RipsDslKt.getRipsService(contextLJ, GroupAtApi.class, RipsScene.ChatRoom)) != null) {
            groupAtApi.showMangoAIAt(numValueOf.intValue(), param, param4, zAreEqual, param3, arrayList);
        }
        return Boolean.TRUE;
    }
}

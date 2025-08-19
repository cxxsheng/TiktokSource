package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1724720usF;
import X.C1724730usG;
import X.C1740330vHQ;
import X.C1740940vIP;
import android.content.Context;
import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CreateCloneXEmojiRoute extends BaseActionbarRoute {
    public static final C1724720usF Companion = new Object() { // from class: X.0usF
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo == null || sessionInfo.isEnterpriseChat() || sessionInfo.isConsultChat()) {
            return false;
        }
        int i = C1724730usG.LIZ;
        if (!ImCloneXEmojiExperiment.LIZ()) {
            return false;
        }
        if (PlatformAbility.LIZIZ.getProfile().LJJIJLIJ(C1740940vIP.LIZIZ())) {
            return false;
        }
        EmojiServiceProxy.get().LIZLLL();
        if (!C1740330vHQ.LIZ.LIZLLL() || C1724730usG.LIZ >= C1724730usG.LIZIZ) {
            return false;
        }
        C1724730usG.LIZJ = true;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("enter_from");
        String str = "";
        if (param == null) {
            param = "";
        }
        String param2 = getParam("enter_method");
        if (param2 == null) {
            param2 = "";
        }
        String param3 = getParam("enter_scene");
        if (param3 != null) {
            str = param3;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getInteraction().LIZ(context, param, param2, str, platformAbility.getAccount().getCurUser(), false);
        return Boolean.TRUE;
    }
}

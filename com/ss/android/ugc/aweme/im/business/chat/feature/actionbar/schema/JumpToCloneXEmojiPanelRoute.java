package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1734780v8T;
import X.C535780Kt3;
import android.content.Context;
import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.ImCloneXEmojiExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class JumpToCloneXEmojiPanelRoute extends BaseActionbarRoute {
    public static final C1734780v8T Companion = new Object() { // from class: X.0v8T
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo == null || sessionInfo.isEnterpriseChat() || sessionInfo.isConsultChat() || !ImCloneXEmojiExperiment.LIZ() || !PlatformAbility.LIZIZ.getProfile().LJJJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        EventBusWrapper.post(new C535780Kt3(17, "click_action_bar", false, null, null, null, 60));
        return Boolean.TRUE;
    }
}

package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1754270vdu;
import X.C572840MRz;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatFuncDescriptionRoute extends BaseActionbarRoute {
    public static final C572840MRz Companion = new Object() { // from class: X.0MRz
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsJVMKt.listOf("creator_uid");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("creator_uid");
        if (param == null) {
            return Boolean.FALSE;
        }
        if (StringExtKt.isNotNullOrEmpty(param)) {
            C1754270vdu.LJ().launchFormatFucDesc(context, param);
        }
        return Boolean.TRUE;
    }
}

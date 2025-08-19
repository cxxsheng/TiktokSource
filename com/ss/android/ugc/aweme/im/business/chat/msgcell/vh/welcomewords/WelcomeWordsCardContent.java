package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.welcomewords;

import X.C1740710vI2;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class WelcomeWordsCardContent extends BaseContent {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114534);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}

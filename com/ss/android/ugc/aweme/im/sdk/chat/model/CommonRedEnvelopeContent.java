package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.C1754270vdu;
import X.C2401341Isj;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommonRedEnvelopeContent extends BaseRedEnvelopeContent {
    public CommonRedEnvelopeContent() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d46);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setRedEnvelopeTitle(string);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        String string;
        C2401341Isj c2401341Isj = C1754270vdu.LIZ().getProxy().getIMSetting().LIZJ;
        if (c2401341Isj != null && !TextUtils.isEmpty(c2401341Isj.LIZ())) {
            string = c2401341Isj.LIZ();
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d74);
        }
        this.msgHint = string;
    }
}

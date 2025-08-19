package com.ss.android.ugc.aweme.lancet;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class NLEEditorLancet {
    public void setResourceFile(String str) {
        if (TextUtils.isEmpty(str)) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().abTestService().fixResourcePathIsNullOptimized()) {
                companion.getOrDefault().infoService().lancetService().fixResourcePathIsNullOptimized(str, This.get());
            }
        }
        Origin.callVoid();
    }
}

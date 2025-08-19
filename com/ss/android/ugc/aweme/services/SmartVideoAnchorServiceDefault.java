package com.ss.android.ugc.aweme.services;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SmartVideoAnchorServiceDefault implements ISmartVideoAnchorService {
    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void startPreloadGuideImage(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void stopPreloadGuideImage() {
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void clickAnchor(Activity activity, Aweme aweme, String str, String entranceFrom, Function0<Unit> jumpCutSame) {
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(jumpCutSame, "jumpCutSame");
        jumpCutSame.invoke();
    }
}

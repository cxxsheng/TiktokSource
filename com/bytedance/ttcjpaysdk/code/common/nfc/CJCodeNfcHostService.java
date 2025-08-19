package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJCodeNfcHostService extends ICJService {
    INfcPreloadAbility getNfcPreloadAbility();

    Drawable getSplashDrawable(Context context);
}

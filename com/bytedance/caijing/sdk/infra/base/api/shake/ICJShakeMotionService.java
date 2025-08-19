package com.bytedance.caijing.sdk.infra.base.api.shake;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface ICJShakeMotionService extends ICJService {
    IShakeMotionKit createShakeMotionKit(Context context, String str, int i, String str2);
}

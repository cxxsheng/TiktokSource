package com.bytedance.ies.safemode.awemepaasadapt.service;

import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class SafeModeFlavorServiceForDefault implements ISafeModeFlavorService {
    public static volatile SafeModeFlavorServiceForDefault LIZ;

    public static SafeModeFlavorServiceForDefault LIZ() {
        if (LIZ == null) {
            synchronized (SafeModeFlavorServiceForDefault.class) {
                if (LIZ == null) {
                    LIZ = new SafeModeFlavorServiceForDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.safemode.awemepaasadapt.service.ISafeModeFlavorService
    public final int alertTextResId() {
        return R.string.__res_0x7f11055c;
    }

    @Override // com.bytedance.ies.safemode.awemepaasadapt.service.ISafeModeFlavorService
    public final int alertTitleResId() {
        return R.string.__res_0x7f110561;
    }
}

package com.ss.android.ugc.aweme.payment.service;

import X.C1691750u14;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil;
import com.ss.android.ugc.aweme.payment.api.INewIAAClickFreeUtilService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NewIAAClickFreeUtilService implements INewIAAClickFreeUtilService {
    public static volatile NewIAAClickFreeUtilService LIZ;

    public static NewIAAClickFreeUtilService LIZIZ() {
        if (LIZ == null) {
            synchronized (NewIAAClickFreeUtilService.class) {
                if (LIZ == null) {
                    LIZ = new NewIAAClickFreeUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.INewIAAClickFreeUtilService
    public final void LIZ(String str, Context context, LifecycleOwner lifecycleOwner, Aweme aweme, String str2, C1691750u14 c1691750u14, ViewModel viewModel, String fromEntry, String str3) {
        Intrinsics.checkNotNullParameter(fromEntry, "fromEntry");
        NewIAAClickFreeUtil.LIZIZ(str, context, lifecycleOwner, aweme, str2, c1691750u14, viewModel, fromEntry, str3);
    }
}

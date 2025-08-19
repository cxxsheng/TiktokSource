package com.ss.android.ugc.aweme.pad_impl.empty_service;

import X.InterfaceC553750Lgw;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class DetailPageOperatorServiceEmpty implements IDetailPageOperatorService {
    public static volatile DetailPageOperatorServiceEmpty LIZ;

    public static DetailPageOperatorServiceEmpty LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailPageOperatorServiceEmpty.class) {
                if (LIZ == null) {
                    LIZ = new DetailPageOperatorServiceEmpty();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        return new HashMap<>();
    }
}

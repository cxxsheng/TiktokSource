package com.ss.android.ugc.aweme.grass;

import X.C1700100uEX;
import android.content.Context;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.JvmStatic;

/* loaded from: classes28.dex */
public interface ILegouInterestCollectionService {
    public static final C1700100uEX Companion = C1700100uEX.LIZ;

    boolean inCollectionDetailPage(String str);

    void openCollectionFeedDetailPage(Context context, InterestVideoDetailParams interestVideoDetailParams);

    /* renamed from: com.ss.android.ugc.aweme.grass.ILegouInterestCollectionService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ILegouInterestCollectionService get() {
            ILegouInterestCollectionService.Companion.getClass();
            return (ILegouInterestCollectionService) ServiceManager.get().getService(ILegouInterestCollectionService.class);
        }
    }
}

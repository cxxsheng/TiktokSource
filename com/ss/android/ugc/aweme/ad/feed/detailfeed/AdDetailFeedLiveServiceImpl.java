package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import X.C929060aAv;
import X.C951690alQ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AdDetailFeedLiveServiceImpl implements IAdDetailFeedLiveService {
    public static volatile AdDetailFeedLiveServiceImpl LIZIZ;
    public boolean LIZ;

    public static AdDetailFeedLiveServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (AdDetailFeedLiveServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdDetailFeedLiveServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedLiveService
    public final void LIZ(Fragment fragment, Aweme aweme) {
        C929060aAv c929060aAv;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = false;
        new WeakReference(aweme);
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null && (c929060aAv = (C929060aAv) viewModelProviderLIZ.get(C929060aAv.class)) != null) {
            c929060aAv.a.postValue(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedLiveService
    public final void LIZIZ(Fragment fragment, Aweme aweme) {
        C929060aAv c929060aAv;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null && (c929060aAv = (C929060aAv) viewModelProviderLIZ.get(C929060aAv.class)) != null) {
            c929060aAv.b.postValue(aweme);
        }
    }
}

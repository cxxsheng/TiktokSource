package com.ss.android.ugc.aweme.playlet.service;

import X.C1229490hzU;
import X.C1695870u7i;
import X.C8238033p;
import X.C857520Xdj;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletPocketService implements IPlayletPocketService {
    public static volatile PlayletPocketService LIZ;

    public static PlayletPocketService LIZJ() {
        if (LIZ == null) {
            synchronized (PlayletPocketService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletPocketService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPocketService
    public final C1229490hzU LIZ(Context context) {
        if (context == null) {
            return null;
        }
        return new C1229490hzU(context);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletPocketService
    public final boolean LIZIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        if (fragmentActivity == null) {
            return false;
        }
        C857520Xdj c857520Xdj = C857520Xdj.LIZ;
        boolean zEquals = TextUtils.equals(str, "playlet_detail");
        c857520Xdj.getClass();
        String str2 = null;
        SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class);
        if (C8238033p.LIZ == 0) {
            return false;
        }
        String str3 = seriesViewModel.B;
        if (aweme != null) {
            Set<String> set = C1695870u7i.LIZ;
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 == null || (str2 = seriesStructV2.seriesId) == null) {
                str2 = "";
            }
        }
        if (Intrinsics.areEqual(str3, str2)) {
            return false;
        }
        return true;
    }
}

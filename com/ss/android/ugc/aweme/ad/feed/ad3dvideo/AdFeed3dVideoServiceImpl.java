package com.ss.android.ugc.aweme.ad.feed.ad3dvideo;

import X.C12EN;
import X.C21393618h9;
import X.C21410718ju;
import X.C399730Ff6;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes40.dex */
public final class AdFeed3dVideoServiceImpl implements IAdFeed3dVideoService {
    public static volatile AdFeed3dVideoServiceImpl LIZIZ;

    public static AdFeed3dVideoServiceImpl LJI() {
        if (LIZIZ == null) {
            synchronized (AdFeed3dVideoServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdFeed3dVideoServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IAdFeed3dVideoService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeed3dVideoService.class, false);
        if (serviceFromMap != null) {
            return (IAdFeed3dVideoService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService
    public final DataSource LIZIZ(List list) {
        return C21410718ju.LIZIZ(list, false);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService
    public final String LIZLLL(List<String> list) {
        return C21410718ju.LIZLLL(list);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService
    public final boolean LJ(Aweme aweme) {
        if (C399730Ff6.LIZ(aweme) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService
    public final void LIZ(String str, List<String> list) {
        C21410718ju.LJFF(list, MapsKt__MapsJVMKt.mapOf(new Pair("GROUP_ID", str)), C12EN.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService
    public final C21393618h9 LIZJ(Context context, Fragment fragment, ViewGroup viewGroup) {
        return new C21393618h9(context, fragment, viewGroup, null, true, true, false);
    }
}

package com.ss.android.ugc.aweme.feed.service;

import X.C1656390t62;
import X.C1671890tV2;
import X.C1671900tV3;
import X.C1671910tV4;
import X.C1671920tV5;
import X.C1698990uCk;
import X.C781220Udx;
import X.InterfaceC1669460tR7;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.PlaySpeedInheritExperienceOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoSpeedService implements IVideoSpeedService {
    public static volatile VideoSpeedService LIZ;

    public static VideoSpeedService LJIILIIL() {
        if (LIZ == null) {
            synchronized (VideoSpeedService.class) {
                if (LIZ == null) {
                    LIZ = new VideoSpeedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final int LJ(boolean z) {
        return z ? R.drawable.__res_0x7f0815a4 : R.drawable.__res_0x7f0815a2;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final List<Float> LIZ() {
        return LongPressPanelSpeedOptimize.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final void LJIIJ() {
        C781220Udx c781220Udx = C1671920tV5.LIZ;
        if (c781220Udx != null) {
            c781220Udx.LIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final C781220Udx LIZLLL() {
        C781220Udx c781220Udx = C1671920tV5.LIZ;
        if (c781220Udx == null) {
            return new C781220Udx(null, 0L, null, 1.0f);
        }
        return c781220Udx;
    }

    public static IVideoSpeedService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoSpeedService.class, false);
        if (serviceFromMap != null) {
            return (IVideoSpeedService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final List LJIIJJI() {
        int i;
        List listLIZ = LongPressPanelSpeedOptimize.LIZ();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = listLIZ.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue == 0.5f) {
                i = R.drawable.__res_0x7f0815b3;
            } else if (fFloatValue == 0.75f) {
                i = R.drawable.__res_0x7f0815b6;
            } else if (fFloatValue == 1.25f) {
                i = R.drawable.__res_0x7f0815a7;
            } else if (fFloatValue == 1.5f) {
                i = R.drawable.__res_0x7f0815aa;
            } else if (fFloatValue == 2.0f) {
                i = R.drawable.__res_0x7f0815ad;
            } else if (fFloatValue == 3.0f) {
                i = R.drawable.__res_0x7f0815b0;
            } else {
                i = R.drawable.__res_0x7f0815a4;
            }
            arrayList2.add(Boolean.valueOf(arrayList.add(Integer.valueOf(i))));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final void LJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LJIILL(1.0f, 1.0f);
        LJIIIZ(true, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final boolean LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isAd() && !aweme.isMeteor() && !aweme.isMultiImage() && !aweme.isImage()) {
            return true;
        }
        return false;
    }

    public static void LJIILL(float f, float f2) {
        C1671900tV3.LIZ.getClass();
        C1671900tV3.LIZIZ = f;
        C1671910tV4.LIZ.getClass();
        C1671910tV4.LIZIZ = f2;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final void LJIIIZ(boolean z, boolean z2) {
        C1671900tV3.LIZ.getClass();
        C1671900tV3.LIZJ = z;
        C1671910tV4.LIZ.getClass();
        C1671910tV4.LIZJ = z2;
    }

    public static boolean LJIILJJIL(String str, String str2) {
        if ("output".equals(str2)) {
            if ("from_profile_other".equals(str) || "from_profile_self".equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final boolean LIZJ(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((C1698990uCk.LIZ().LIZ(activity) && ((C1671890tV2) PlaySpeedInheritExperienceOpt.LIZIZ.getValue()).LIZ()) || PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIL(activity)) {
            return true;
        }
        if (((C1671890tV2) PlaySpeedInheritExperienceOpt.LIZIZ.getValue()).LIZJ() && LJIILJJIL(str, str2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final boolean LJFF(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1698990uCk.LIZ().LIZ(activity)) {
            C1671900tV3.LIZ.getClass();
            if (C1671900tV3.LIZJ) {
                return true;
            }
        }
        if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJIL(activity)) {
            return true;
        }
        if (((C1671890tV2) PlaySpeedInheritExperienceOpt.LIZIZ.getValue()).LIZJ()) {
            C1671910tV4.LIZ.getClass();
            if (C1671910tV4.LIZJ && LJIILJJIL(str, str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final void LJIIIIZZ(Activity activity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        float f = 1.0f;
        if (C1698990uCk.LIZ().LIZ(activity) && "compilation_detail".equals(str)) {
            C1671910tV4.LIZ.getClass();
            C1671910tV4.LIZIZ = 1.0f;
            C1671900tV3.LIZ.getClass();
            f = C1671900tV3.LIZIZ;
        } else if (LJIILJJIL(str2, str3)) {
            C1671900tV3.LIZ.getClass();
            C1671900tV3.LIZIZ = 1.0f;
            C1671910tV4.LIZ.getClass();
            f = C1671910tV4.LIZIZ;
        } else {
            LJIILL(1.0f, 1.0f);
        }
        LJIIIZ(true, true);
        ((C1656390t62) ViewModelProviders.of((FragmentActivity) activity).get(C1656390t62.class)).a.setValue(new Triple<>("", "", Float.valueOf(f)));
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IVideoSpeedService
    public final void LIZIZ(FragmentActivity activity, Aweme aweme, String str, String str2, String str3, String str4, float f) {
        String aid;
        String aid2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1698990uCk.LIZ().LIZ(activity) && "compilation_detail".equals(str2)) {
            LJIILL(f, 1.0f);
            LJIIIZ(true, false);
        } else if (LJIILJJIL(str3, str4)) {
            LJIILL(1.0f, f);
            LJIIIZ(false, true);
        } else {
            LJIILL(1.0f, 1.0f);
            if (!C1698990uCk.LIZ().LIZ(activity)) {
                C1671900tV3.LIZ.getClass();
                C1671900tV3.LIZJ = false;
            } else {
                C1671900tV3.LIZ.getClass();
                C1671900tV3.LIZJ = true;
            }
            if (!LJIILJJIL(str3, str4)) {
                C1671910tV4.LIZ.getClass();
                C1671910tV4.LIZJ = false;
            } else {
                C1671910tV4.LIZ.getClass();
                C1671910tV4.LIZJ = true;
            }
        }
        C781220Udx c781220Udx = new C781220Udx(str, System.currentTimeMillis(), aweme, f);
        C781220Udx c781220Udx2 = C1671920tV5.LIZ;
        if (c781220Udx2 != null && (aweme2 = c781220Udx2.LIZJ) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            InterfaceC1669460tR7 speedService = FeedPinchService.INSTANCE.getSpeedService();
            if (!(activity instanceof FragmentActivity)) {
                activity = null;
            }
            speedService.LJI(activity, str, C1671920tV5.LIZ, c781220Udx);
        }
        C1671920tV5.LIZ = c781220Udx;
    }
}

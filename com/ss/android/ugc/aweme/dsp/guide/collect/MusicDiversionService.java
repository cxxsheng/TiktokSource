package com.ss.android.ugc.aweme.dsp.guide.collect;

import X.C2191851Ajc;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MusicDiversionService implements IMusicDiversionBannerService {
    public static volatile MusicDiversionService LIZ;

    public static MusicDiversionService LJFF() {
        if (LIZ == null) {
            synchronized (MusicDiversionService.class) {
                if (LIZ == null) {
                    LIZ = new MusicDiversionService();
                }
            }
        }
        return LIZ;
    }

    public static IMusicDiversionBannerService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDiversionBannerService.class, false);
        if (serviceFromMap != null) {
            return (IMusicDiversionBannerService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService
    public final boolean LIZ(CollectDiversion diversionData) {
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        if (diversionData.getDiversionCount() >= RangesKt___RangesKt.coerceAtLeast(0, DspMusicSettings.LJIIJ().LIZIZ().LJI())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService
    public final boolean LIZLLL(boolean z, CollectDiversion diversionData) {
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        C2191851Ajc c2191851AjcLIZIZ = DspMusicSettings.LJIIJ().LIZIZ();
        if (z && diversionData.getDiversionCount() < c2191851AjcLIZIZ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService
    public final boolean LIZJ(boolean z, CollectDiversion diversionData) {
        Intrinsics.checkNotNullParameter(diversionData, "diversionData");
        C2191851Ajc c2191851AjcLIZIZ = DspMusicSettings.LJIIJ().LIZIZ();
        if (z) {
            if (diversionData.getDiversionCount() >= RangesKt___RangesKt.coerceAtLeast(0, c2191851AjcLIZIZ.LJIIIIZZ())) {
                return false;
            }
        } else if (diversionData.getDiversionCount() >= RangesKt___RangesKt.coerceAtLeast(0, c2191851AjcLIZIZ.LIZLLL())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.guide.collect.IMusicDiversionBannerService
    public final CollectMusicDiversionBanner LIZIZ(ViewStub viewStub, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        AppCompatTextView appCompatTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AppCompatTextView appCompatTextView2;
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        CollectMusicDiversionBanner collectMusicDiversionBanner = new CollectMusicDiversionBanner();
        if (viewStub.getParent() != null) {
            viewStub.setInflatedId(R.id.d6o);
            if (z) {
                i = R.layout.__res_0x7f0d06fc;
            } else {
                i = R.layout.__res_0x7f0d06fb;
            }
            viewStub.setLayoutResource(i);
            collectMusicDiversionBanner.LIZJ = z;
            collectMusicDiversionBanner.LIZLLL = true;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = viewStub.inflate();
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.bo7);
                collectMusicDiversionBanner.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                if (collectMusicDiversionBanner.LIZLLL) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        LayoutParamExtensionsKt.LJII(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    }
                    View view = collectMusicDiversionBanner.LIZIZ;
                    if (view != null && (appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2er_res_0x7f0ab8c8)) != null) {
                        ViewExKt.LJFF(0, appCompatTextView2);
                        appCompatTextView2.setTextSize(2, 12.0f);
                    }
                    View view2 = collectMusicDiversionBanner.LIZIZ;
                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p_h_res_0x7f0a6c45)) != null) {
                        ViewExKt.LJFF(0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    }
                    View view3 = collectMusicDiversionBanner.LIZIZ;
                    if (view3 != null && (appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._2eq_res_0x7f0ab8c7)) != null) {
                        appCompatTextView.setTextSize(2, 11.0f);
                    }
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewStub, R.id.d6o);
        }
        collectMusicDiversionBanner.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return collectMusicDiversionBanner;
    }
}

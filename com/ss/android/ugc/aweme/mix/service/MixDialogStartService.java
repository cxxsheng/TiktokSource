package com.ss.android.ugc.aweme.mix.service;

import X.C0YCM;
import X.C0YCN;
import X.C0YCO;
import X.C1699570uDg;
import X.C556810Lls;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixDialogStartService implements IMixDialogStartService {
    public static volatile MixDialogStartService LIZ;

    public static MixDialogStartService LJFF() {
        if (LIZ == null) {
            synchronized (MixDialogStartService.class) {
                if (LIZ == null) {
                    LIZ = new MixDialogStartService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDialogStartService
    public final List LIZIZ(SearchResultFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C556810Lls c556810Lls = ((C1699570uDg) ViewModelProviders.of(fragment).get(C1699570uDg.class)).a;
        if (c556810Lls != null) {
            return c556810Lls.nl1();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDialogStartService
    public final void LIZ(SearchResultFragment fragment, C0YCN observer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((C1699570uDg) ViewModelProviders.of(fragment).get(C1699570uDg.class)).e.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDialogStartService
    public final void LIZLLL(SearchResultFragment fragment, C0YCM observer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((C1699570uDg) ViewModelProviders.of(fragment).get(C1699570uDg.class)).b.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDialogStartService
    public final void LJ(SearchResultFragment fragment, C0YCO observer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((C1699570uDg) ViewModelProviders.of(fragment).get(C1699570uDg.class)).f.observe(fragment, observer);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDialogStartService
    public final void LIZJ(FragmentActivity activity, SearchResultFragment fragment, MixListDialogParam param) {
        MixStruct mixInfo;
        long j;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(param, "param");
        C1699570uDg c1699570uDg = (C1699570uDg) ViewModelProviders.of(fragment).get(C1699570uDg.class);
        Aweme aweme = param.LJ;
        if (aweme != null) {
            c1699570uDg.c.setValue(aweme);
        }
        Aweme aweme2 = param.LIZLLL;
        if (aweme2 != null && (mixInfo = aweme2.getMixInfo()) != null) {
            mixInfo.author = aweme2.getAuthor();
            String str = mixInfo.mixId;
            if (str == null) {
                str = "";
            }
            C556810Lls c556810Lls = new C556810Lls(str, aweme2);
            MixStatisStruct mixStatisStruct = mixInfo.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.currentEpisode;
            } else {
                j = 1;
            }
            c556810Lls.w = j;
            C556810Lls c556810Lls2 = c1699570uDg.a;
            if (c556810Lls2 != null) {
                c556810Lls2.onCleared();
            }
            c1699570uDg.a = c556810Lls;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MixListDialog(activity, fragment, param));
        }
    }
}

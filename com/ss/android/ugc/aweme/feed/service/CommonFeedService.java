package com.ss.android.ugc.aweme.feed.service;

import X.C08FO;
import X.C1105340elF;
import X.C13E4;
import X.C1693360u3f;
import X.C20846016b1;
import X.C20846816b9;
import X.C765490Ttg;
import X.InterfaceC1240890iHs;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.experiment.SeekBarWeakenAB;
import com.ss.android.ugc.aweme.feed.experiment.DoubleLikeRenderNodeAnimationExp;
import com.ss.android.ugc.aweme.feed.fakeicon.MALauncherInfoComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.feed.tetris.dislike.MRDislikeComponent;
import com.ss.android.ugc.aweme.feed.tetris.feed.MAAwemeRelationLabelComponent;
import com.ss.android.ugc.aweme.feed.tetris.screen.MRScreenAdaptionComponent;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarChapterEnhanceAB;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CommonFeedService implements ICommonFeedService {
    public static volatile CommonFeedService LIZ;

    public static CommonFeedService LIZIZ() {
        if (LIZ == null) {
            synchronized (CommonFeedService.class) {
                if (LIZ == null) {
                    LIZ = new CommonFeedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final InterfaceC1240890iHs LJIIIIZZ() {
        return FeedCommonLogger.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final BaseComponentGroup<ViewModel> LJIIIZ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034s
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MRCommonFeedComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MRDislikeComponent());
                LIZ(new MRScreenAdaptionComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final BaseComponentGroup<ViewModel> LJIIL() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0351
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MACommonFeedComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MAAwemeRelationLabelComponent());
                LIZ(new MALauncherInfoComponent());
                LIZIZ(ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIII());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIILIIL() {
        return SeekBarChapterEnhanceAB.LIZ();
    }

    public static ICommonFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonFeedService.class, false);
        if (serviceFromMap != null) {
            return (ICommonFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIIJJI() {
        if (((Number) SeekBarWeakenAB.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJ(String str) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final long LJIIJ(Aweme aweme) {
        return C1693360u3f.LIZLLL(aweme, "", "");
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final String LJIILLIIL(String str) {
        return C13E4.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final String LIZJ(String str) {
        return ToolsExternalBusinessServiceImpl.LJJJJZI().LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIILL(String str) {
        Lazy lazy = DoubleLikeRenderNodeAnimationExp.LIZ;
        return ((Boolean) DoubleLikeRenderNodeAnimationExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJIILJJIL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        IStarListApi iStarListApi = StarListHelper.LIZ;
        C20846816b9 c20846816b9 = C1105340elF.LIZIZ;
        if (c20846816b9 != null) {
            c20846816b9.LIZ(aid);
            ((ArrayList) C1105340elF.LIZ).add(c20846816b9);
        }
        C1105340elF.LIZIZ = null;
        StarListHelper.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final View LJII(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        Iterator<Map.Entry<String, WeakReference<View>>> it = C08FO.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<View> value = it.next().getValue();
            if (value == null || value.get() == null) {
                it.remove();
            }
        }
        WeakReference<View> weakReference = C08FO.LIZ.get(hash);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJI(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        C20846016b1.LIZIZ.LJII(itemSignature, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJFF(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        C20846016b1.LIZIZ.LIZJ(itemSignature, zipUri, c765490Ttg);
    }
}

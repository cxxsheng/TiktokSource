package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import X.C09EF;
import X.C13IA;
import X.C20035813Kv;
import X.C20191113sg;
import X.C787702vg;
import X.C938403et;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandModuleExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideBackHotSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TabLandGuideFeedVHConfigExt implements FeedConfigExt {
    public TabLandGuideType a = TabLandGuideType.Unknown;
    public C20035813Kv b;

    public static TabLandGuideFeedVHConfigExt LJJIIJ() {
        return new TabLandGuideFeedVHConfigExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return FeedTypeConfigKt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TabLandGuideVideoViewHolder(it, this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        IMFPageAbility iMFPageAbility;
        Boolean bool;
        int iLJI;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (((Boolean) FeedTabLandModuleExp.LIZ.getValue()).booleanValue() || C09EF.LIZIZ(typeParams.getEventType()) || aweme.isCopyRightLongVideo() || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return false;
        }
        if (iMFPageAbility.XP0() == 0) {
            this.a = TabLandGuideType.Recomment2OtherTab;
            if (!C20191113sg.LJ(aweme)) {
                return false;
            }
            boolean zLIZLLL = C20191113sg.LIZLLL(aweme);
            Lazy lazy = TabLandGuideStrategy.LIZ;
            Pair pairLIZ = TabLandGuideStrategy.LIZ();
            if (!((Boolean) pairLIZ.getFirst()).booleanValue()) {
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                String strLIZIZ = C20191113sg.LIZIZ(aweme);
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                EventBusWrapper.post(new C13IA(aid, str, (TabLandNotShowReason) pairLIZ.getSecond()));
            }
            if (!((Boolean) pairLIZ.getFirst()).booleanValue() || !zLIZLLL) {
                return false;
            }
            return true;
        }
        this.a = TabLandGuideType.OtherTab2RecommendTab;
        Lazy lazy2 = TabLandGuideStrategy.LIZ;
        String str2 = TabLandGuideStrategy.LIZIZ;
        if (str2 == null) {
            return false;
        }
        C20035813Kv c20035813KvLIZ = TabLandGuideBackHotSettings.LIZ(str2);
        this.b = c20035813KvLIZ;
        if (c20035813KvLIZ != null) {
            int i = typeParams.LIZIZ;
            if (AccountProxyService.userService().isLogin() && FeedTabLandingExperiment.LIZ(str2) && TabLandGuideStrategy.LIZIZ != null && ((bool = (Boolean) ((HashMap) TabLandGuideStrategy.LJ.getValue()).get(str2)) == null || !bool.booleanValue())) {
                C20035813Kv c20035813KvLIZ2 = TabLandGuideBackHotSettings.LIZ(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tabLandBackHotSetting for ");
                sb.append(str2);
                sb.append(" is ");
                sb.append(c20035813KvLIZ2);
                TabLandGuideStrategy.LJIILLIIL(StringBuilderCache.release(sb));
                if (c20035813KvLIZ2 != null && c20035813KvLIZ2.LJ() != 0 && (iLJI = c20035813KvLIZ2.LJI()) != -1 && i >= iLJI) {
                    return true;
                }
            }
        }
        return false;
    }
}

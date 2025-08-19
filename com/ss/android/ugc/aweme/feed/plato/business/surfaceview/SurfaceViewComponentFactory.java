package com.ss.android.ugc.aweme.feed.plato.business.surfaceview;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SurfaceViewComponentFactory implements IBaseListFragmentComponentFactory {
    public static SurfaceViewComponentFactory LJJIIJ() {
        return new SurfaceViewComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.surfaceview.SurfaceViewComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SurfaceViewComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (PlayerSettingCenter.isEnableSurfaceviewForHeJiNeiLiu() && "compilation_play".equals(feedParam.getEventType())) {
            z = true;
        } else {
            z = false;
        }
        if (EnableSurfaceViewExp.LIZ(feedParam.getEventType()) || EnableOneSurfaceViewPhase1PagesExp.LIZ(feedParam.getEventType()) || z) {
            return true;
        }
        return false;
    }
}

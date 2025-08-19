package com.ss.android.ugc.aweme.feed.pause_mode.framework.demo;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.demo.FeedPauseModeDemoPresenter;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FeedPauseModeDemoModuleFactory implements IFeedPauseModeBizModuleFactory {
    public static FeedPauseModeDemoModuleFactory LJJIIJ() {
        return new FeedPauseModeDemoModuleFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final boolean LJJII(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory
    public final IFeedPauseModeBizModule createModule() {
        return new IFeedPauseModeBizModule() { // from class: X.03bl
            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final boolean LIZIZ(VideoItemParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final InterfaceC904903Yu LIZLLL() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.ModuleName name() {
                return IFeedPauseModeBizModule.ModuleName.DEMO;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final IFeedPauseModeBizModule.PositionType position() {
                return IFeedPauseModeBizModule.PositionType.INTRO;
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final C03XX LIZJ() {
                return new FeedPauseModeDemoPresenter();
            }

            @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule
            public final View createView(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                duxImageView.setBackgroundColor(-1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                return duxImageView;
            }
        };
    }
}

package com.ss.android.ugc.aweme.feed.bottombtn.framework.manager;

import X.C1221200hm7;
import X.C18EI;
import X.C814860Vr7;
import X.C814870Vr8;
import X.C819040Vxr;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class FeedBottomBtnManagerModule extends FeedEntryModule {
    public final FeedParam b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean asyncUIOperated() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomBtnManagerModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 100000;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.ENTRY_ACTION_BUTTON;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return "FeedBottomBtnManagerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return LJJIIZI();
    }

    public final FeedBottomBtnManagerPresenter LJJIIZI() {
        return (FeedBottomBtnManagerPresenter) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final List<String> LJIJJLI(QModel videoItemParams) {
        IFeedBottomBtnBizModule iFeedBottomBtnBizModule;
        if (!(videoItemParams instanceof VideoItemParams)) {
            return null;
        }
        FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenterLJJIIZI = LJJIIZI();
        feedBottomBtnManagerPresenterLJJIIZI.getClass();
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = feedBottomBtnManagerPresenterLJJIIZI.f9805m;
        if (feedBottomBtnBizModuleContainer == null || (iFeedBottomBtnBizModule = feedBottomBtnBizModuleContainer.LIZ) == null) {
            return null;
        }
        return iFeedBottomBtnBizModule.LIZ(videoItemParams);
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        int i;
        C18EI c18ei;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenterLJJIIZI = LJJIIZI();
            feedBottomBtnManagerPresenterLJJIIZI.getClass();
            feedBottomBtnManagerPresenterLJJIIZI.U(videoItemParams);
            FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM = feedBottomBtnManagerPresenterLJJIIZI.k;
            if (feedBottomBtnManagerStateVM != null && (c18ei = feedBottomBtnManagerStateVM.b) != null) {
                i = (int) c18ei.LIZJ;
            } else {
                i = Integer.MIN_VALUE;
            }
            return new C819040Vxr(i);
        }
        return new C819040Vxr(1);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJIII(QModel qModel) {
        C18EI c18ei;
        if (!(qModel instanceof VideoItemParams)) {
            return null;
        }
        FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenterLJJIIZI = LJJIIZI();
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        feedBottomBtnManagerPresenterLJJIIZI.getClass();
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        feedBottomBtnManagerPresenterLJJIIZI.U(videoItemParams);
        FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM = feedBottomBtnManagerPresenterLJJIIZI.k;
        if (feedBottomBtnManagerStateVM == null || (c18ei = feedBottomBtnManagerStateVM.b) == null) {
            return null;
        }
        return c18ei.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        String str;
        C18EI c18ei;
        VideoItemParams videoItemParams = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        }
        int i = 8;
        if (videoItemParams != null) {
            FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenterLJJIIZI = LJJIIZI();
            feedBottomBtnManagerPresenterLJJIIZI.getClass();
            feedBottomBtnManagerPresenterLJJIIZI.U(videoItemParams);
            FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM = feedBottomBtnManagerPresenterLJJIIZI.k;
            if (feedBottomBtnManagerStateVM != null && feedBottomBtnManagerStateVM.b != null) {
                i = 0;
                VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
                FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenterLJJIIZI2 = LJJIIZI();
                feedBottomBtnManagerPresenterLJJIIZI2.getClass();
                feedBottomBtnManagerPresenterLJJIIZI2.U(videoItemParams);
                FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM2 = feedBottomBtnManagerPresenterLJJIIZI2.k;
                if (feedBottomBtnManagerStateVM2 == null || (c18ei = feedBottomBtnManagerStateVM2.b) == null || (str = c18ei.LIZIZ) == null) {
                    str = "";
                }
                videoItemParams2.LJZ(new C1221200hm7(str, this, LIZ(qModel).LIZ));
            }
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBottomBtnManagerModule(int i, FeedParam feedParam) {
        super(i);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.b = feedParam;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 426));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setVisibility(8);
        if (FeedLargeScreenAdaption.LIZIZ()) {
            C814870Vr8.LIZ(new BreakPointConfig(C814860Vr7.LIZ(getUiManager())), new ALambdaS903S0100000_19(frameLayout, 450));
        } else if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
            LayoutParamExtensionsKt.LJ(frameLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return frameLayout;
        }
        return frameLayout;
    }
}

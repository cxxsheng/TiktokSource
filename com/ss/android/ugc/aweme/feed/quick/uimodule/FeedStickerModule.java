package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC795450V2e;
import X.C03HC;
import X.C1093580eSH;
import X.C1318760kJT;
import X.C14L0;
import X.C19QG;
import X.C21337418Vl;
import X.C21621719cq;
import X.C795470V2g;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.StickerWidgetDegradeExpr;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedStickerModule extends QUIModule implements C19QG {
    public static final /* synthetic */ int d = 0;
    public final FeedStickerPresenter a;
    public final QAvoidModuleType b;
    public final C795470V2g c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedStickerModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.c;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        boolean z;
        int iLIZ = Companion.LIZ(qModel);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            if (iLIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            c1318760kJT.bl1(Boolean.valueOf(z), "key_sticker_show_or_hide");
        }
        return iLIZ;
    }

    public static final class Companion {
        public static boolean LIZIZ(VideoItemParams model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(model, 289);
            if (LIZ(model) == 0 && !((Boolean) aLambdaS835S0100000_4.invoke()).booleanValue()) {
                return true;
            }
            return false;
        }

        public static int LIZ(QModel qModel) {
            String eventType;
            boolean z;
            boolean z2;
            List<InteractStickerStruct> interactStickerStructs;
            VideoItemParams videoItemParams;
            boolean z3 = qModel instanceof VideoItemParams;
            IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
            Aweme aweme = null;
            if (z3 && (videoItemParams = (VideoItemParams) qModel) != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            if (playletHelper.LJIJJLI(eventType)) {
                return 8;
            }
            boolean z4 = true;
            if (ABManager.getInstance().getBooleanValue(true, "interact_sticker_feed_switch", 31744, true)) {
                if (z3) {
                    VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
                    if (videoItemParams2 != null) {
                        aweme = videoItemParams2.getAweme();
                    }
                    if (z3 && (!StickerWidgetDegradeExpr.LIZ() || !C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(aweme, ((VideoItemParams) qModel).getEventType()))) {
                        VideoItemParams videoItemParams3 = (VideoItemParams) qModel;
                        if (!C21621719cq.LJIL(videoItemParams3.LJJJIL()) && !C21621719cq.LJIIL(videoItemParams3.LJJJIL())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (aweme != null && aweme.hasBusinessProp == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Aweme aweme2 = videoItemParams3.getAweme();
                        if ((aweme2 == null || (interactStickerStructs = aweme2.getInteractStickerStructs()) == null || !(!interactStickerStructs.isEmpty())) && !z2) {
                            z4 = false;
                        }
                        if (z || !z4) {
                            return 8;
                        }
                    }
                }
                return 0;
            }
            if (z3) {
                VideoItemParams videoItemParams4 = (VideoItemParams) qModel;
                if (C21621719cq.LJIL(videoItemParams4.LJJJIL()) || C21621719cq.LJIIL(videoItemParams4.LJJJIL())) {
                    return 8;
                }
            }
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        FeedStickerPresenter feedStickerPresenter = this.a;
        View view = getView();
        if (i == 0 && CommonAdDataBaseUtils.LJJJ(feedStickerPresenter.f)) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
            if (value != null && value.LIZ && view != null) {
                view.setVisibility(4);
            }
        } else if (view != null) {
            feedStickerPresenter.getClass();
            view.setVisibility(i);
        }
        feedStickerPresenter.c0();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d08bb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStickerModule(int i, LegacyParams legacyParams, View mRootView) {
        super(i);
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.a = new FeedStickerPresenter(mRootView, legacyParams);
        this.b = QAvoidModuleType.Component;
        this.c = C795470V2g.LIZIZ;
    }
}

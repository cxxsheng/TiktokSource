package com.ss.android.ugc.aweme.slides.viewholder;

import X.C1653180t0r;
import X.C1654400t2p;
import X.C1IUN;
import X.InterfaceC1655880t5D;
import X.InterfaceC2223508gg;
import X.InterfaceC867220XtN;
import X.ViewTreeObserverOnGlobalLayoutListenerC1655870t5C;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.slides.uimodule.CommonHorizonRootModule;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class CommonHorizonViewHolder extends VideoViewHolder {
    public Aweme k4;
    public QUIManager l4;
    public InterfaceC1655880t5D m4;
    public View n4;
    public ViewTreeObserverOnGlobalLayoutListenerC1655870t5C o4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean stopSamplePlayProgressWhenPlayCompleted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.k4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final boolean LJJLIIIJL() {
        return this.H1.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            qUIManager.unbind(CommonHorizonRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            qUIManager.bind(CommonHorizonRootModule.class, this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePageResume() {
        super.handlePageResume();
        this.H0.A.postValue(1);
    }

    public final void LJLJI() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserverOnGlobalLayoutListenerC1655870t5C viewTreeObserverOnGlobalLayoutListenerC1655870t5C = this.o4;
        if (viewTreeObserverOnGlobalLayoutListenerC1655870t5C != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.w9l);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1655870t5C);
            }
            this.o4 = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        if (this.l4 == null) {
            this.l4 = new QUIManager();
        }
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.H1;
            C1653180t0r c1653180t0r = videoViewHolderProducerParams.LJIIJJI;
            CommonHorizonRootModule commonHorizonRootModule = new CommonHorizonRootModule(mRootView, new C1654400t2p(c1653180t0r.LIZJ, c1653180t0r.LJ, Intrinsics.areEqual(videoViewHolderProducerParams.LJIIIIZZ, "inside_flashback"), 24));
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(commonHorizonRootModule, mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        if (this.l4 == null) {
            this.l4 = new QUIManager();
        }
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.H1;
            C1653180t0r c1653180t0r = videoViewHolderProducerParams.LJIIJJI;
            CommonHorizonRootModule commonHorizonRootModule = new CommonHorizonRootModule(mRootView, new C1654400t2p(c1653180t0r.LIZJ, c1653180t0r.LJ, Intrinsics.areEqual(videoViewHolderProducerParams.LJIIIIZZ, "inside_flashback"), 24));
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(commonHorizonRootModule, mContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJZ() {
        if (this.H1.LJIILL && this.mAweme != null) {
            openCleanMode(true);
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
            if (penetrateTouchRelativeLayout != null) {
                penetrateTouchRelativeLayout.setVisibility(8);
            }
            View view = this.n4;
            if (view != 0) {
                view.setVisibility(0);
                if (view instanceof InterfaceC2223508gg) {
                    ((InterfaceC2223508gg) view).setupContent(this.mAweme);
                    return;
                }
                return;
            }
            return;
        }
        View view2 = this.n4;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        SearchTextCopyParams searchTextCopyParams;
        super.onViewHolderUnSelected();
        Aweme aweme = this.mAweme;
        if (aweme != null && (searchTextCopyParams = aweme.textCopyParams) != null && Intrinsics.areEqual(searchTextCopyParams.getHasTextCopy(), Boolean.TRUE)) {
            InterfaceC1655880t5D interfaceC1655880t5D = this.m4;
            if (interfaceC1655880t5D != null) {
                interfaceC1655880t5D.LIZ(true);
            }
            LJLJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJL(Video video) {
        this.H2.mIsCoverEnabled = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHorizonViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJJ(ViewGroup viewGroup) {
        if (this.H1.LJIILL && this.n4 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeedParam feedParamLJ = this.U.LJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
            this.n4 = iPoiCreateInstanceServiceLJJJJIZL.LJJIJL(context, feedParamLJ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            if (viewGroup != null) {
                viewGroup.addView(this.n4, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        String operatorClzName;
        FeedParam feedParamLJ;
        Aweme forwardItem = null;
        if (aweme != null && aweme.getForwardItem() != null && Intrinsics.areEqual("chat", this.eventType)) {
            BaseFeedPageParams baseFeedPageParams = this.U;
            if (baseFeedPageParams != null && (feedParamLJ = baseFeedPageParams.LJ()) != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                if (aweme != null) {
                    forwardItem = aweme.getForwardItem();
                }
                super.bind(forwardItem);
                return;
            }
        }
        super.bind(aweme);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0t5C, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        Aweme aweme;
        SearchTextCopyParams searchTextCopyParams;
        final ViewGroup viewGroup;
        LinkedHashMap<String, String> linkedHashMap;
        super.onViewHolderSelected(i);
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.P0;
        if (iFeedSlidesPhotosVM != null) {
            iFeedSlidesPhotosVM.Fi0();
        }
        if (this.C != null && (aweme = this.mAweme) != null && (searchTextCopyParams = aweme.textCopyParams) != null && Intrinsics.areEqual(searchTextCopyParams.getHasTextCopy(), Boolean.TRUE) && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.w9l)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            if (this.m4 == null) {
                this.m4 = C1IUN.LIZJ.LLLLLLLZIL();
            }
            InterfaceC1655880t5D interfaceC1655880t5D = this.m4;
            if (interfaceC1655880t5D != null) {
                Object objFromJson = GsonUtil.fromJson(this.U.LJ().getSearchParams(), (Class<Object>) LinkedHashMap.class);
                if (objFromJson instanceof LinkedHashMap) {
                    linkedHashMap = (LinkedHashMap) objFromJson;
                } else {
                    linkedHashMap = null;
                }
                interfaceC1655880t5D.LIZJ(this.eventType, linkedHashMap);
                interfaceC1655880t5D.LIZIZ(viewGroup, null, this.mAweme, this.eventType, new InterfaceC867220XtN() { // from class: X.0t57
                    @Override // X.InterfaceC867220XtN
                    public final Bitmap LIZ() {
                        Function0<Bitmap> function0;
                        C1655810t56 c1655810t56 = this.LIZ.L0;
                        if (c1655810t56 != null && (function0 = c1655810t56.D) != null) {
                            return function0.invoke();
                        }
                        return null;
                    }
                });
                ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                ?? r0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0t5C
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        boolean z;
                        if (viewGroup.getChildCount() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.P0;
                        if (iFeedSlidesPhotosVM2 != null) {
                            iFeedSlidesPhotosVM2.Fi0();
                        }
                        if (z) {
                            this.LJLJI();
                        }
                    }
                };
                this.o4 = r0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, r0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        this.k4 = aweme;
        super.bind(aweme, i);
    }
}

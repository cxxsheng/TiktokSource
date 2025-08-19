package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C21639619fj;
import X.C807160Veh;
import X.C819040Vxr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.AnchorDescTextView;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.AnchorIconInfo;
import com.ss.ugc.aweme.AnchorPreSeparator;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class DPPAnchorFrameworkModule extends FeedAnchorFrameworkModule {
    public final C21639619fj f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPAnchorFrameworkModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule, X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule, X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.LAYER_MASK_ANCHOR;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED_LAYER_MASK;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.19fj] */
    public DPPAnchorFrameworkModule() {
        final QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.FEED_LAYER_MASK;
        this.f = new FeedAnchorFrameworkPresenter(qUIModuleBusinessScene) { // from class: X.19fj
            public final QUIModuleBusinessScene Q;

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter, X.C818150VwQ
            public final void unBindSafe() {
                super.unBindSafe();
                EventBusWrapper.unregister(this);
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter
            public final void Z() {
                String str;
                Integer numValueOf;
                String str2;
                AnchorIconInfo anchorIconInfo;
                AnchorTextInfo anchorTextInfo;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                IFeedAnchorFrameworkService iFeedAnchorFrameworkService;
                AnchorTextInfo anchorTextInfo2;
                if (this.f == null) {
                    return;
                }
                e0();
                RemoteImageView remoteImageView = this.o;
                AnchorTextInfo anchorTextInfo3 = null;
                if (remoteImageView != null && (remoteImageView.getLayoutParams().width > 0 || remoteImageView.getLayoutParams().height > 0)) {
                    float value = c0().getValue();
                    if (Integer.valueOf(remoteImageView.getLayoutParams().width).intValue() > 0) {
                        remoteImageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(RangesKt___RangesKt.coerceAtLeast(r1.intValue(), 0) * value);
                    }
                    if (Integer.valueOf(remoteImageView.getLayoutParams().height).intValue() > 0) {
                        remoteImageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(RangesKt___RangesKt.coerceAtLeast(r1.intValue(), 0) * value);
                    }
                }
                DuxTextView duxTextView = this.p;
                if (duxTextView != null) {
                    F0(this, duxTextView);
                }
                DuxTextView duxTextView2 = this.r;
                if (duxTextView2 != null) {
                    F0(this, duxTextView2);
                }
                AnchorDescTextView anchorDescTextView = this.s;
                if (anchorDescTextView != null) {
                    F0(this, anchorDescTextView);
                }
                DuxTextView duxTextView3 = this.u;
                if (duxTextView3 != null) {
                    F0(this, duxTextView3);
                }
                DuxTextView duxTextView4 = this.w;
                if (duxTextView4 != null) {
                    F0(this, duxTextView4);
                }
                DuxTextView duxTextView5 = this.x;
                if (duxTextView5 != null) {
                    F0(this, duxTextView5);
                }
                DuxTextView duxTextView6 = this.z;
                if (duxTextView6 != null) {
                    F0(this, duxTextView6);
                }
                View view = this.l;
                if (view != null) {
                    view.setVisibility(0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[anchor v2 bindUI]anchor name = ");
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
                    if (commonAnchorBasicInfoStruct2 != null) {
                        str = commonAnchorBasicInfoStruct2.name;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(",type = ");
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = this.f;
                    if (commonAnchorBasicInfoStruct3 != null) {
                        numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct3.type);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",title = ");
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4 = this.f;
                    if (commonAnchorBasicInfoStruct4 != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct4.title) != null) {
                        str2 = anchorTextInfo2.content;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append('@');
                    sb.append(System.identityHashCode(this));
                    C21641219fz.LJ(StringBuilderCache.release(sb));
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct5 = this.f;
                    if (commonAnchorBasicInfoStruct5 != null) {
                        anchorIconInfo = commonAnchorBasicInfoStruct5.icon;
                    } else {
                        anchorIconInfo = null;
                    }
                    x0(anchorIconInfo);
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct6 = this.f;
                    if (commonAnchorBasicInfoStruct6 != null) {
                        anchorTextInfo = commonAnchorBasicInfoStruct6.title;
                    } else {
                        anchorTextInfo = null;
                    }
                    B0(anchorTextInfo);
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct7 = this.f;
                    if (commonAnchorBasicInfoStruct7 != null) {
                        anchorTextInfo3 = commonAnchorBasicInfoStruct7.desc;
                    }
                    w0(anchorTextInfo3);
                    View view2 = this.l;
                    if (view2 != null && (commonAnchorBasicInfoStruct = this.f) != null && (iFeedAnchorFrameworkService = this.e) != null) {
                        VideoItemParams videoItemParams = this.videoItemParams;
                        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
                        iFeedAnchorFrameworkService.LJIIZILJ(view2, videoItemParams, this.Q, commonAnchorBasicInfoStruct);
                    }
                    MapModeKtxKt.runOnUiThread(getQuery(), 0L, new ALambdaS875S0100000_44(this, 306));
                    Y(this.l, this.f, false);
                    C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    m0(feedItemFragment);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter, X.C818150VwQ
            public final void onBindSafe(QModel qModel) {
                EventBusWrapper.register(this);
                super.onBindSafe(qModel);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(qUIModuleBusinessScene);
                Intrinsics.checkNotNullParameter(qUIModuleBusinessScene, "mUiModuleBusinessScene");
                this.Q = qUIModuleBusinessScene;
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter
            public final void x0(AnchorIconInfo anchorIconInfo) {
                UrlModel urlModel;
                RemoteImageView remoteImageView;
                if (anchorIconInfo != null && (urlModel = anchorIconInfo.iconUrl) != null && (remoteImageView = this.o) != null) {
                    FrescoHelper.LJIIJJI(urlModel, remoteImageView);
                    Y(remoteImageView, this.f, false);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter
            public final void B0(AnchorTextInfo anchorTextInfo) {
                String str;
                DuxTextView duxTextView = this.p;
                if (duxTextView != null) {
                    if (anchorTextInfo == null || (str = anchorTextInfo.content) == null) {
                        str = "";
                    }
                    duxTextView.setText(str);
                }
                if (FeedAnchorFrameworkPresenter.E0(anchorTextInfo)) {
                    DuxTextView duxTextView2 = this.p;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                } else {
                    DuxTextView duxTextView3 = this.p;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                }
                Y(this.p, this.f, false);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C083E event) {
                View view;
                Intrinsics.checkNotNullParameter(event, "event");
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = this.f;
                if (commonAnchorBasicInfoStruct == null) {
                    return;
                }
                Integer numValueOf = null;
                if (Intrinsics.areEqual(commonAnchorBasicInfoStruct.id, event.LIZ)) {
                    CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = this.f;
                    if (commonAnchorBasicInfoStruct2 != null) {
                        numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct2.type);
                    }
                    if (Intrinsics.areEqual(numValueOf, event.LIZIZ) && (view = this.l) != null && view.getVisibility() == 0) {
                        k0();
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter
            public final void w0(AnchorTextInfo anchorTextInfo) {
                String str;
                AnchorDescTextView anchorDescTextView = this.s;
                if (anchorDescTextView != null) {
                    if (anchorTextInfo == null || (str = anchorTextInfo.content) == null) {
                        str = "";
                    }
                    anchorDescTextView.setText(str);
                }
                DuxTextView duxTextView = this.r;
                if (duxTextView != null) {
                    C21640219fp.LIZIZ(duxTextView, null, new AnchorPreSeparator(1, ""), null);
                }
                if (FeedAnchorFrameworkPresenter.E0(anchorTextInfo)) {
                    View view = this.q;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    AnchorDescTextView anchorDescTextView2 = this.s;
                    if (anchorDescTextView2 != null) {
                        anchorDescTextView2.setVisibility(0);
                    }
                    DuxTextView duxTextView2 = this.r;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                } else {
                    View view2 = this.q;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    AnchorDescTextView anchorDescTextView3 = this.s;
                    if (anchorDescTextView3 != null) {
                        anchorDescTextView3.setVisibility(8);
                    }
                    DuxTextView duxTextView3 = this.r;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(8);
                    }
                }
                Y(this.q, this.f, false);
            }

            public static void F0(C21639619fj c21639619fj, DuxTextView duxTextView) {
                c21639619fj.getClass();
                duxTextView.setTextSize(0, duxTextView.getTextSize() * c21639619fj.c0().getValue());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule, X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return new C819040Vxr(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C807160Veh.LIZIZ(context, R.layout.__res_0x7f0d1f4e, viewGroup, false);
    }
}

package com.ss.android.ugc.aweme.search.videosummary.detailbutton;

import X.C1076170e0C;
import X.C1181120gjT;
import X.C1200930hFQ;
import X.C1200950hFS;
import X.C1200960hFT;
import X.C1201090hFg;
import X.C1211210hW0;
import X.C1211300hW9;
import X.C1IUN;
import X.C860300XiD;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummaryPrefix;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import com.ss.android.ugc.aweme.search.videoabstract.VideoAbstractBottomSupportLargeText;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.AbstractSize;
import com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.videosummary.detaildialog.VideoSummaryDialogFragment;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class VideoSummaryBottomBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public Runnable r;
    public final Lazy s;

    public IFeedBottomBtnAbility LJJJJZ() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return LJJJJLL(LJJIZ());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        ((C1076170e0C) this.s.getValue()).LIZIZ();
        if (C1211300hW9.LIZJ() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJ(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public VideoSummaryBottomBtnPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 963));
    }

    public VideoSummary LJJJLIIL(VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            return searchExtraStruct.getVideoSummary();
        }
        return null;
    }

    public static Map LJJJJLL(VideoItemParams videoItemParams) {
        String searchParams;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("author_id", videoItemParams.getAweme().getAuthorUid());
        String eventType = videoItemParams.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", eventType);
        String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[2] = TuplesKt.to("group_id", aid);
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null && (searchParams = feedParamLJJ.getSearchParams()) != null) {
            str = searchParams;
        }
        pairArr[3] = TuplesKt.to("search_params", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        VideoSummary videoSummaryLJJJLIIL;
        String buttonIcon;
        String title = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (videoSummaryLJJJLIIL = LJJJLIIL(videoItemParams)) != null) {
            AbstractSize abstractSizeLIZ = C1211210hW0.LIZ(AbstractSize.Companion);
            if (VideoAbstractBottomSupportLargeText.LIZ()) {
                View view = getView();
                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                layoutParams.height = (int) abstractSizeLIZ.getData().LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xhz);
            VideoSummaryPrefix prefix = videoSummaryLJJJLIIL.getPrefix();
            if (prefix != null) {
                buttonIcon = prefix.getButtonIcon();
            } else {
                buttonIcon = null;
            }
            if (buttonIcon != null && buttonIcon.length() != 0) {
                imageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(buttonIcon);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
                if (VideoAbstractBottomSupportLargeText.LIZ()) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    layoutParams2.width = (int) abstractSizeLIZ.getData().LIZ;
                    layoutParams2.height = (int) abstractSizeLIZ.getData().LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                }
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xh1);
            if (textView != null) {
                if (VideoAbstractBottomSupportLargeText.LIZ()) {
                    textView.setTextSize(0, abstractSizeLIZ.getData().LIZJ);
                }
                VideoSummaryPrefix prefix2 = videoSummaryLJJJLIIL.getPrefix();
                if (prefix2 != null) {
                    title = prefix2.getTitle();
                }
                textView.setText(title);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xh0);
            if (textView2 != null) {
                if (VideoAbstractBottomSupportLargeText.LIZ()) {
                    textView2.setTextSize(0, abstractSizeLIZ.getData().LIZJ);
                }
                textView2.setText(videoSummaryLJJJLIIL.getContent());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS32S0200000_19(this, videoItemParams, 43));
            if (!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_show")) {
                QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter$showBtn$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Handler handlerMain = QExecutor.INSTANCE.main();
                        final VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = this.a;
                        handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videosummary.detailbutton.VideoSummaryBottomBtnPresenter$showBtn$1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                videoSummaryBottomBtnPresenter.LJJJJZ().showBtn(new ALambdaS910S0100000_26(videoSummaryBottomBtnPresenter, 553));
                            }
                        });
                    }
                });
            } else {
                LJJJJZ().showBtn(new ALambdaS910S0100000_26(this, 554));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, final QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.k = videoItemParams;
        }
        ((C1076170e0C) this.s.getValue()).LIZ(qModel);
        if (qUIManager != null) {
            qUIManager.addBindFinishListener(new QIManagerBindListener() { // from class: X.0hVz
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    qUIManager.removeBindFinishListener(this);
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = this;
                    final QModel qModel2 = qModel;
                    final QUIManager qUIManager2 = qUIManager;
                    handlerMain.post(new Runnable() { // from class: X.0hW1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            videoSummaryBottomBtnPresenter.LJJJJLI(qModel2, qUIManager2);
                        }
                    });
                }
            });
        }
    }

    public void LJJJJLI(QModel qModel, QUIManager qUIManager) {
        Context context;
        final FragmentActivity fragmentActivity;
        final VideoItemParams videoItemParams;
        Boolean boolValueOf = null;
        if (qUIManager != null) {
            context = qUIManager.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (C1IUN.LIZJ.G(videoItemParams.getAweme()) && C860300XiD.LIZ(videoItemParams.getAweme())) {
                Intent intent = fragmentActivity.getIntent();
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("autoOpenAiRefinePanel: ");
                sb.append(boolValueOf);
                C1181120gjT.LIZ("VideoSummaryBottomBtnPresenter", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Intent intent2 = fragmentActivity.getIntent();
                    if (intent2 != null) {
                        intent2.removeExtra("key_auto_open_ai_refine_panel");
                    }
                    String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
                    if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                        final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_outer"), TuplesKt.to("content_type", "summary"));
                        this.r = new Runnable() { // from class: X.0385
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1IUN.LIZJ.LLLZZIL(fragmentActivity, videoItemParams, mapMapOf);
                            }
                        };
                        return;
                    } else {
                        if (!Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                            return;
                        }
                        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0YB3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Handler handlerMain = QExecutor.INSTANCE.main();
                                final VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = this.a;
                                final FragmentActivity fragmentActivity2 = fragmentActivity;
                                final VideoItemParams videoItemParams2 = videoItemParams;
                                handlerMain.post(new Runnable() { // from class: X.0YB2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1181120gjT.LIZ("VideoSummaryBottomBtnPr", "[autoOpenPanel] panelSearch");
                                        VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter2 = videoSummaryBottomBtnPresenter;
                                        FragmentActivity fragmentActivity3 = fragmentActivity2;
                                        VideoItemParams videoItemParams3 = videoItemParams2;
                                        videoSummaryBottomBtnPresenter2.getClass();
                                        VideoSummaryBottomBtnPresenter.LJJJLL(fragmentActivity3, videoItemParams3, true);
                                    }
                                });
                            }
                        });
                        return;
                    }
                }
            }
            Intent intent3 = fragmentActivity.getIntent();
            if (intent3 != null && intent3.getBooleanExtra("auto_open_video_summary_panel", false)) {
                Intent intent4 = fragmentActivity.getIntent();
                if (intent4 != null) {
                    intent4.removeExtra("auto_open_video_summary_panel");
                }
                QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0VkP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Handler handlerMain = QExecutor.INSTANCE.main();
                        final VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter = this.a;
                        final FragmentActivity fragmentActivity2 = fragmentActivity;
                        final VideoItemParams videoItemParams2 = videoItemParams;
                        handlerMain.post(new Runnable() { // from class: X.0VkO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoSummaryBottomBtnPresenter videoSummaryBottomBtnPresenter2 = videoSummaryBottomBtnPresenter;
                                FragmentActivity fragmentActivity3 = fragmentActivity2;
                                VideoItemParams videoItemParams3 = videoItemParams2;
                                videoSummaryBottomBtnPresenter2.getClass();
                                VideoSummaryBottomBtnPresenter.LJJJLL(fragmentActivity3, videoItemParams3, true);
                            }
                        });
                    }
                });
            }
        }
    }

    public static void LJJJLL(FragmentActivity activity, VideoItemParams videoItemParams, boolean z) {
        SearchExtraStruct searchExtraStruct;
        C1IUN c1iun = C1IUN.LIZJ;
        String stringExtra = "ai_video_abstract_icon_inner_ai_desc";
        if (c1iun.G(videoItemParams.getAweme())) {
            String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                c1iun.LLIIJLIL(activity, videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_ai_desc"), TuplesKt.to("content_type", "summary")));
                c1iun.LLLJL(videoItemParams);
                return;
            } else if (Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                C1181120gjT.LIZ("VideoSummaryBottomBtnPr", "[openVideoSummaryPanel] panelSearch");
            }
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            if (z) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    stringExtra = intent.getStringExtra("auto_abstract_panel_enter_from");
                } else {
                    stringExtra = null;
                }
                Intent intent2 = activity.getIntent();
                if (intent2 != null) {
                    intent2.removeExtra("auto_abstract_panel_enter_from");
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    Intrinsics.checkNotNull(stringExtra);
                } else {
                    stringExtra = "ai_video_abstract_icon_outer";
                }
            }
            C1200930hFQ c1200930hFQ = SearchGeneralAbstractDialogFragment.Companion;
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            C1200960hFT c1200960hFT = new C1200960hFT(activity, videoItemParams, new C1201090hFg(eventType, stringExtra), null, null, null, 992);
            c1200930hFQ.getClass();
            C1200930hFQ.LIZIZ(c1200960hFT);
            return;
        }
        IFeedViewHolder currentViewHolderP = videoItemParams.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(fApplyDimension, true, currentViewHolderP, photoScaleScene);
        }
        VideoSummaryDialogFragment.Companion.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        VideoSummaryDialogFragment videoSummaryDialogFragment = new VideoSummaryDialogFragment();
        videoSummaryDialogFragment.setVideoItemParams(videoItemParams);
        C1200950hFS.LIZ("VideoSummaryDialogFragment", activity, videoSummaryDialogFragment);
    }
}

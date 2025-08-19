package com.ss.android.ugc.aweme.search.videoabstract;

import X.C0VXJ;
import X.C0Z8X;
import X.C1076150e0A;
import X.C1201020hFZ;
import X.C1201060hFd;
import X.C1201080hFf;
import X.C1211300hW9;
import X.C1397520mMV;
import X.C812630VnW;
import X.InterfaceC1057950dWo;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videoabstract.mob.SearchVideoAbstractEvent;
import com.ss.android.ugc.aweme.search.videonotes.RightGestureConstraintLayout;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchVideoDetailAbstracDialogFragment extends SearchBottomDialogFragment {
    public static final C1201080hFf Companion = new Object() { // from class: X.0hFf
    };
    public final C1201020hFZ bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hFZ
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View bottomSheet, int i) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View bottomSheet, float f) {
            InterfaceC1659530tB6 interfaceC1659530tB6;
            IFeedViewHolder currentViewHolderP;
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (f < 0.0f) {
                VideoItemParams videoItemParams = this.LIZ.getVideoItemParams();
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                    float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
                    PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
                    videoScalingPanelUtil.getClass();
                    VideoScalingPanelUtil.LIZLLL((1 + f) * fApplyDimension, fApplyDimension, currentViewHolderP, photoScaleScene);
                }
                if (f <= -0.95d) {
                    this.LIZ.dismissAllowingStateLoss();
                }
            }
        }
    };
    public C812630VnW params;
    public C1201060hFd videoAbstractSectionsComponent;

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/videoabstract/SearchVideoDetailAbstracDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchVideoDetailAbstracDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onClose() {
    }

    public final C812630VnW getParams() {
        return this.params;
    }

    public final VideoItemParams getVideoItemParams() {
        C812630VnW c812630VnW = this.params;
        if (c812630VnW != null) {
            return c812630VnW.LIZ;
        }
        return null;
    }

    private final VideoAbstract getVideoAbstract() {
        Aweme aweme;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            return aweme.videoAbstract;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        bottomSheetBehaviorFrom.setBottomSheetCallback(this.bottomSheetCallback);
        bottomSheetBehaviorFrom.setPeekHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
    }

    private final void addSearchButton() {
        FragmentActivity activity;
        Window window;
        ViewGroup viewGroup;
        if (!C1211300hW9.LIZJ() && (activity = getActivity()) != null) {
            InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility(activity);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.container)) != null) {
                FrameLayout frameLayout = new FrameLayout(activity);
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.__res_0x7f0808cb);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                float f = 32;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.gravity = 17;
                frameLayout.addView(imageView, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(searchEntranceAbility, 509));
                float f2 = 44;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.gravity = 8388613;
                viewGroup.addView(frameLayout, layoutParams2);
            }
        }
    }

    private final void mobShow() {
        String searchParams;
        String str;
        String eventType;
        Aweme aweme;
        FeedParam feedParamLJJ;
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams = getVideoItemParams();
        String authorUid = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        C812630VnW c812630VnW = this.params;
        if (c812630VnW != null && c812630VnW.LIZIZ) {
            str = "video_text";
        } else {
            str = "inner_video_abstract";
        }
        SearchVideoAbstractEvent searchVideoAbstractEvent = new SearchVideoAbstractEvent("video_abstract_page_show");
        VideoItemParams videoItemParams2 = getVideoItemParams();
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        searchVideoAbstractEvent.enterFrom(eventType);
        SearchVideoAbstractEvent searchVideoAbstractEvent2 = searchVideoAbstractEvent;
        VideoItemParams videoItemParams3 = getVideoItemParams();
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        }
        searchVideoAbstractEvent2.appendCustomParams("author_id", authorUid);
        searchVideoAbstractEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoAbstractEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoAbstractEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoAbstractEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoAbstractEvent2.appendCustomParams("source", str);
        searchVideoAbstractEvent2.post();
    }

    public final void setParams(C812630VnW c812630VnW) {
        this.params = c812630VnW;
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initListeners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS40S0100000_2(this, 3701));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0hFe
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.closeDialog("click_video");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RightGestureConstraintLayout rightGestureConstraintLayout = (RightGestureConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4es_res_0x7f0ac569);
        if (rightGestureConstraintLayout != null) {
            rightGestureConstraintLayout.setOnRightDragging(new ALambdaS910S0100000_26(this, 546));
        }
        bindTitle(view);
        bindVideoAbstract(view);
        addSearchButton();
        mobShow();
    }

    private final void bindTitle(View view) {
        String text;
        Prefix prefix;
        Prefix prefix2;
        Prefix prefix3;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kgt);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xok);
        VideoAbstract videoAbstract = getVideoAbstract();
        String panelIconUrl = null;
        if (videoAbstract != null && (prefix3 = videoAbstract.getPrefix()) != null) {
            text = prefix3.getText();
        } else {
            text = null;
        }
        textView.setText(text);
        if (C0Z8X.LIZ(smartImageView.getContext())) {
            if (videoAbstract != null && (prefix2 = videoAbstract.getPrefix()) != null) {
                panelIconUrl = prefix2.getPanelIconUrlDark();
            }
        } else if (videoAbstract != null && (prefix = videoAbstract.getPrefix()) != null) {
            panelIconUrl = prefix.getPanelIconUrl();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) panelIconUrl);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0mMV] */
    private final void bindVideoAbstract(View view) {
        VideoAbstract videoAbstract;
        C812630VnW c812630VnW;
        final List<VideoAbstractSections> sections;
        Fragment fragment;
        FragmentActivity activity;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        String contentText;
        VideoItemParams videoItemParams2 = getVideoItemParams();
        if (videoItemParams2 == null || videoItemParams2.getAweme() == null || (videoAbstract = getVideoAbstract()) == null || (c812630VnW = this.params) == null || videoAbstract.getSections() == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bindVideoAbstract] : ");
        sb.append(videoAbstract.getContentText());
        C1076150e0A.LIZ(StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._10z_res_0x7f0ab5fe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final C1201060hFd c1201060hFd = new C1201060hFd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.videoAbstractSectionsComponent = c1201060hFd;
        final Aweme aweme = c812630VnW.LIZ.getAweme();
        c1201060hFd.LIZJ = c812630VnW.LIZ;
        c1201060hFd.LJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1201060hFd.LIZ, R.id.wq__res_0x7f0a94d4);
        TextView textView = c1201060hFd.LIZIZ;
        if (textView != null) {
            VideoAbstract videoAbstract2 = aweme.videoAbstract;
            if (videoAbstract2 != null) {
                contentText = videoAbstract2.getContentText();
            } else {
                contentText = null;
            }
            textView.setText(contentText);
            CharSequence text = textView.getText();
            if (text != null && text.length() != 0) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        VideoAbstract videoAbstract3 = aweme.videoAbstract;
        if (videoAbstract3 != null && (sections = videoAbstract3.getSections()) != null) {
            C0VXJ c0vxj = c1201060hFd.LJI;
            c0vxj.c = c812630VnW;
            RecyclerView recyclerView = c1201060hFd.LJ;
            if (recyclerView != null) {
                recyclerView.setAdapter(c0vxj);
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
                recyclerView.setAdapter(c1201060hFd.LJI);
                C0VXJ c0vxj2 = c1201060hFd.LJI;
                ((ArrayList) c0vxj2.b).clear();
                if (!sections.isEmpty()) {
                    ((ArrayList) c0vxj2.b).addAll(sections);
                }
            }
            c1201060hFd.LIZLLL.setValue(-1);
            if (c1201060hFd.LJFF == null) {
                c1201060hFd.LJFF = new FeedPlayContextObserver() { // from class: X.0mMV
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.C0 | FeedPlayContextObserver.D0;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void LI(FeedPausePlayParam feedPausePlayParam) {
                        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Na(FeedResumePlayParam feedResumePlayParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void eN(FeedPlayingParam feedPlayingParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                        FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void wm(FeedResumeParam feedResumeParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yF(boolean z) {
                        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void I1(FeedTryPreRenderParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void In(FeedPlayReadyParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Ks(FeedSeekStartParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void OG(FeedPlayReadyParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void PJ(FeedSeekEndParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void SL(FeedSubtitleInfoParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void a4(FeedPlayStopParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yD(FeedResumePlayParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam param, String str) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
                        if (Intrinsics.areEqual(aweme.getAid(), str)) {
                            int size = sections.size();
                            for (int i = 0; i < size; i++) {
                                VideoAbstractSections videoAbstractSections = sections.get(i);
                                if (param.LJ() >= videoAbstractSections.getJumpTime() && param.LJ() < videoAbstractSections.getEndTime()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[onPlayProgressChanged] ");
                                    sb2.append(param.LJ());
                                    sb2.append(" jumpTime: ");
                                    sb2.append(videoAbstractSections.getJumpTime());
                                    sb2.append(" endTime: ");
                                    sb2.append(videoAbstractSections.getEndTime());
                                    C1076150e0A.LIZ(StringBuilderCache.release(sb2));
                                    int i2 = i + 1;
                                    if (i2 > CollectionsKt__CollectionsKt.getLastIndex(sections) || param.LJ() < sections.get(i2).getJumpTime()) {
                                        Integer value = c1201060hFd.LIZLLL.getValue();
                                        if (value == null || value.intValue() != i) {
                                            c1201060hFd.LIZLLL.setValue(Integer.valueOf(i));
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            Integer value2 = c1201060hFd.LIZLLL.getValue();
                            if (value2 == null || value2.intValue() != -1) {
                                c1201060hFd.LIZLLL.setValue(-1);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                };
            }
            VideoItemParams videoItemParams3 = c1201060hFd.LIZJ;
            if (videoItemParams3 != null && (fragment = videoItemParams3.fragment) != null && (activity = fragment.getActivity()) != null && (videoItemParams = c1201060hFd.LIZJ) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                C1397520mMV c1397520mMV = c1201060hFd.LJFF;
                Intrinsics.checkNotNull(c1397520mMV);
                feedPlayerContext.observer(activity, c1397520mMV);
            }
        }
    }

    public final void closeDialog(String str) {
        String searchParams;
        String str2;
        String eventType;
        Aweme aweme;
        FeedParam feedParamLJJ;
        C1397520mMV c1397520mMV;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams2 = getVideoItemParams();
        if (videoItemParams2 != null && (interfaceC1659530tB62 = videoItemParams2.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB62.getCurrentViewHolderP()) != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(fApplyDimension, false, currentViewHolderP, photoScaleScene);
        }
        C1201060hFd c1201060hFd = this.videoAbstractSectionsComponent;
        if (c1201060hFd != null && (c1397520mMV = c1201060hFd.LJFF) != null && (videoItemParams = c1201060hFd.LIZJ) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(c1397520mMV);
        }
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams3 = getVideoItemParams();
        String authorUid = null;
        if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        C812630VnW c812630VnW = this.params;
        if (c812630VnW != null && c812630VnW.LIZIZ) {
            str2 = "video_text";
        } else {
            str2 = "inner_video_abstract";
        }
        SearchVideoAbstractEvent searchVideoAbstractEvent = new SearchVideoAbstractEvent("video_abstract_page_click");
        searchVideoAbstractEvent.appendCustomParams("button_type", str);
        VideoItemParams videoItemParams4 = getVideoItemParams();
        if (videoItemParams4 != null) {
            eventType = videoItemParams4.getEventType();
        } else {
            eventType = null;
        }
        searchVideoAbstractEvent.enterFrom(eventType);
        SearchVideoAbstractEvent searchVideoAbstractEvent2 = searchVideoAbstractEvent;
        VideoItemParams videoItemParams5 = getVideoItemParams();
        if (videoItemParams5 != null && (aweme = videoItemParams5.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        }
        searchVideoAbstractEvent2.appendCustomParams("author_id", authorUid);
        searchVideoAbstractEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoAbstractEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoAbstractEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoAbstractEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoAbstractEvent2.appendCustomParams("source", str2);
        searchVideoAbstractEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2f9c, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

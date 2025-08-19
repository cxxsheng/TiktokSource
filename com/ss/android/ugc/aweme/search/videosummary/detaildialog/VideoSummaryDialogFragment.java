package com.ss.android.ugc.aweme.search.videosummary.detaildialog;

import X.C0Z8X;
import X.C1201040hFb;
import X.C1201050hFc;
import X.C1211300hW9;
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
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummaryPrefix;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment;
import com.ss.android.ugc.aweme.search.videoabstract.mob.SearchVideoAbstractEvent;
import com.ss.android.ugc.aweme.search.videonotes.RightGestureConstraintLayout;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VideoSummaryDialogFragment extends SearchBottomDialogFragment {
    public static final C1201050hFc Companion = new Object() { // from class: X.0hFc
    };
    public VideoItemParams videoItemParams;
    public long panelShowTime = -1;
    public final C1201040hFb bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hFb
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
                    this.LIZ.mobClick("slide");
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/videosummary/detaildialog/VideoSummaryDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VideoSummaryDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onClose() {
    }

    public final VideoItemParams getVideoItemParams() {
        return this.videoItemParams;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.panelShowTime = -1L;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.panelShowTime = System.currentTimeMillis();
    }

    private final VideoSummary getVideoSummary() {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            return searchExtraStruct.getVideoSummary();
        }
        return null;
    }

    private final void mobShow() {
        String searchParams;
        String authorUid;
        Aweme aweme;
        FeedParam feedParamLJJ;
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        String eventType = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        SearchVideoAbstractEvent searchVideoAbstractEvent = new SearchVideoAbstractEvent("video_abstract_page_show");
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchVideoAbstractEvent.appendCustomParams("author_id", authorUid);
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        searchVideoAbstractEvent.enterFrom(eventType);
        SearchVideoAbstractEvent searchVideoAbstractEvent2 = searchVideoAbstractEvent;
        searchVideoAbstractEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoAbstractEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoAbstractEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoAbstractEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoAbstractEvent2.appendCustomParams("source", "inner_video_summary");
        searchVideoAbstractEvent2.post();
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(searchEntranceAbility, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                float f2 = 44;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.gravity = 8388613;
                viewGroup.addView(frameLayout, layoutParams2);
            }
        }
    }

    public final void setVideoItemParams(VideoItemParams videoItemParams) {
        this.videoItemParams = videoItemParams;
    }

    private final void bindContent(View view) {
        String content;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3j1_res_0x7f0abfef);
        VideoSummary videoSummary = getVideoSummary();
        if (videoSummary != null) {
            content = videoSummary.getContent();
        } else {
            content = null;
        }
        textView.setText(content);
    }

    public final void closeDialog(String str) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(fApplyDimension, false, currentViewHolderP, photoScaleScene);
        }
        mobClick(str);
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initListeners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS40S0100000_2(this, 3703));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.05CT
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.closeDialog("click_blank");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RightGestureConstraintLayout rightGestureConstraintLayout = (RightGestureConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dialog_container);
        if (rightGestureConstraintLayout != null) {
            rightGestureConstraintLayout.setOnRightDragging(new ALambdaS886S0100000_2(this, 338));
        }
        bindTitle(view);
        bindContent(view);
        addSearchButton();
        mobShow();
    }

    private final void bindTitle(View view) {
        String title;
        VideoSummaryPrefix prefix;
        VideoSummaryPrefix prefix2;
        VideoSummaryPrefix prefix3;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kgt);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        VideoSummary videoSummary = getVideoSummary();
        String panelIcon = null;
        if (videoSummary != null && (prefix3 = videoSummary.getPrefix()) != null) {
            title = prefix3.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        if (C0Z8X.LIZ(view.getContext())) {
            VideoSummary videoSummary2 = getVideoSummary();
            if (videoSummary2 != null && (prefix2 = videoSummary2.getPrefix()) != null) {
                panelIcon = prefix2.getPanelIconDark();
            }
        } else {
            VideoSummary videoSummary3 = getVideoSummary();
            if (videoSummary3 != null && (prefix = videoSummary3.getPrefix()) != null) {
                panelIcon = prefix.getPanelIcon();
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) panelIcon);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public final void mobClick(String str) {
        String searchParams;
        String authorUid;
        Aweme aweme;
        FeedParam feedParamLJJ;
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        String eventType = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        SearchVideoAbstractEvent searchVideoAbstractEvent = new SearchVideoAbstractEvent("video_abstract_page_click");
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchVideoAbstractEvent.appendCustomParams("author_id", authorUid);
        searchVideoAbstractEvent.appendCustomParams("button_type", str);
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        searchVideoAbstractEvent.enterFrom(eventType);
        SearchVideoAbstractEvent searchVideoAbstractEvent2 = searchVideoAbstractEvent;
        searchVideoAbstractEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoAbstractEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoAbstractEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoAbstractEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoAbstractEvent2.appendCustomParams("source", "inner_video_summary");
        searchVideoAbstractEvent2.appendCustomParams("duration", String.valueOf(System.currentTimeMillis() - this.panelShowTime));
        searchVideoAbstractEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fa1, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

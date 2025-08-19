package com.ss.android.ugc.aweme.search.videonotes;

import X.C10747042c;
import X.C1201030hFa;
import X.C1211270hW6;
import X.C2300131Ets;
import X.C812650VnY;
import X.InterfaceC1057950dWo;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Spanned;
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
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.larus.business.markdown.api.MarkdownService;
import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.depend.IMarkdownConfig;
import com.larus.business.markdown.api.depend.IMarkdownSettings;
import com.larus.business.markdown.api.depend.OnLatexUrlCallBack;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import com.larus.business.markdown.api.extplugin.image.ICustomImgHandler;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.impl.markwon.MarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotes;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment;
import com.ss.android.ugc.aweme.search.videonotes.customdatahandler.HorizontalImagesWidget;
import com.ss.android.ugc.aweme.search.videonotes.customdatahandler.TimeStampWidget;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.ttm.player.MediaPlayer;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchVideoNotesDialogFragment extends SearchBottomDialogFragment {
    public static final C1211270hW6 Companion = new Object() { // from class: X.0hW6
    };
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 549));
    public final C1201030hFa bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hFa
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

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/videonotes/SearchVideoNotesDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchVideoNotesDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void onClose() {
    }

    private final C812650VnY getViewModel() {
        return (C812650VnY) this.viewModel$delegate.getValue();
    }

    public final VideoItemParams getVideoItemParams() {
        C812650VnY viewModel = getViewModel();
        if (viewModel != null) {
            return viewModel.a;
        }
        return null;
    }

    private final Aweme getAweme() {
        VideoItemParams videoItemParams;
        C812650VnY viewModel = getViewModel();
        if (viewModel != null && (videoItemParams = viewModel.a) != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    private final VideoNotes getVideoNotes() {
        SearchExtraStruct searchExtraStruct;
        Aweme aweme = getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            return searchExtraStruct.getVideoNotes();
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
        Window window;
        ViewGroup viewGroup;
        FragmentActivity activity = getActivity();
        if (activity != null) {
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(searchEntranceAbility, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
                float f2 = 44;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.gravity = 8388613;
                viewGroup.addView(frameLayout, layoutParams2);
            }
        }
    }

    private final void bindTitle(View view) {
        String title;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kgt);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        VideoNotes videoNotes = getVideoNotes();
        String icon = null;
        if (videoNotes != null) {
            title = videoNotes.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        VideoNotes videoNotes2 = getVideoNotes();
        if (videoNotes2 != null) {
            icon = videoNotes2.getIcon();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) icon);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment
    public void initListeners(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close), new ACListenerS40S0100000_2(this, 3702));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0hW5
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
        RightGestureConstraintLayout rightGestureConstraintLayout = (RightGestureConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sbi);
        if (rightGestureConstraintLayout != null) {
            rightGestureConstraintLayout.setOnRightDragging(new ALambdaS910S0100000_26(this, 549));
        }
        bindTitle(view);
        bindVideoNotes(view);
        addSearchButton();
    }

    private final void bindVideoNotes(View view) {
        String notes;
        MarkdownTextView markdownTextView = (MarkdownTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_content);
        VideoNotes videoNotes = getVideoNotes();
        if (videoNotes != null && (notes = videoNotes.getNotes()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[bindVideoNotes] : ");
            sb.append(notes);
            C10747042c.LIZ(StringBuilderCache.release(sb));
            C2300131Ets c2300131Ets = C2300131Ets.LIZIZ;
            c2300131Ets.getClass();
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            c2300131Ets.init(application, new IMarkdownConfig() { // from class: X.0hW7
                @Override // com.larus.business.markdown.api.depend.IMarkdownConfig
                public final IMarkdownSettings getMarkdownSettings() {
                    return new IMarkdownSettings() { // from class: X.1IMK
                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean clearDrawablePoolAfterRender() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean enableCMarkParser() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean enableMarkdownLatexOpt() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean enablePreheatMarkdown() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final Integer getAutoLinkMaxLimit() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean getBlockLatexEnable() {
                            return true;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final ICitationHandler getCitationHandler() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final ICustomImgHandler getCustomImgHandler() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final Map<String, HtmlCssStyle> getHtmlStyleClass() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final Function2<String, OnLatexUrlCallBack, Unit> getLatexFallbackAbility() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final int getMarkdownLatexPatternStrategy() {
                            return 0;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean getMarkdownStructRenderCache() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean getTexIconReuseEnable() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final List<String> getUnSupportLatexCommandList() {
                            return null;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean isDisableLatex() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean isDisableLatexSplit() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean isLatexFallbackEnable() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean isMarkdownStreamOptimized() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final int markdownDrawableLruCacheSize() {
                            return 20;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean removeSynchronized() {
                            return false;
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final String getCustomizedSingleDollarLatexPattern() {
                            return IMarkdownSettings.DefaultImpls.getCustomizedSingleDollarLatexPattern(this);
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final boolean isMarkdownListBlockOptimized() {
                            return IMarkdownSettings.DefaultImpls.isMarkdownListBlockOptimized(this);
                        }

                        @Override // com.larus.business.markdown.api.depend.IMarkdownSettings
                        public final List<ICustomDataHandler> getCustomDataHandlers() {
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new ICustomDataHandler[]{new ICustomDataHandler() { // from class: X.0XIg
                                @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
                                public final boolean accept(String dataType) {
                                    Intrinsics.checkNotNullParameter(dataType, "dataType");
                                    return Intrinsics.areEqual(dataType, "timestamp");
                                }

                                @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
                                public final ICustomDataWidget getWidget(FrameLayout container, TextView textView, Spanned text, ICustomDataSpan span, Map<String, ? extends Object> map) {
                                    Intrinsics.checkNotNullParameter(container, "container");
                                    Intrinsics.checkNotNullParameter(textView, "textView");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    Intrinsics.checkNotNullParameter(span, "span");
                                    Context context = container.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    return new TimeStampWidget(context);
                                }
                            }, new ICustomDataHandler() { // from class: X.0XIi
                                @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
                                public final boolean accept(String dataType) {
                                    Intrinsics.checkNotNullParameter(dataType, "dataType");
                                    return Intrinsics.areEqual(dataType, "horizontal-images");
                                }

                                @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
                                public final ICustomDataWidget getWidget(FrameLayout container, TextView textView, Spanned text, ICustomDataSpan span, Map<String, ? extends Object> map) {
                                    Intrinsics.checkNotNullParameter(container, "container");
                                    Intrinsics.checkNotNullParameter(textView, "textView");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    Intrinsics.checkNotNullParameter(span, "span");
                                    return new HorizontalImagesWidget(container);
                                }
                            }});
                        }
                    };
                }
            });
            markdownTextView.setMarkdown(MarkdownService.DefaultImpls.createMarkdownContent$default(c2300131Ets, markdownTextView, notes, true, new CustomMarkDownInfo(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, null, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null), null, 16, null));
        }
    }

    public final void closeDialog(String str) {
        String searchParams;
        FeedParam feedParamLJJ;
        IDuxToastOperation iDuxToastOperation;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams = getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(fApplyDimension, false, currentViewHolderP, photoScaleScene);
        }
        C812650VnY viewModel = getViewModel();
        if (viewModel != null && (iDuxToastOperation = viewModel.b) != null) {
            iDuxToastOperation.dismiss();
        }
        SearchJson searchJson = SearchJson.LIZ;
        VideoItemParams videoItemParams2 = getVideoItemParams();
        String authorUid = null;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
        SearchVideoNoteEvent searchVideoNoteEvent = new SearchVideoNoteEvent("video_note_page_click");
        searchVideoNoteEvent.appendCustomParams("button_type", str);
        searchVideoNoteEvent.enterFrom("general_search");
        SearchVideoNoteEvent searchVideoNoteEvent2 = searchVideoNoteEvent;
        Aweme aweme = getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        searchVideoNoteEvent2.appendCustomParams("author_id", authorUid);
        searchVideoNoteEvent2.LJIL(jSONObjectLJ.optString("search_id"));
        searchVideoNoteEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
        searchVideoNoteEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
        searchVideoNoteEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
        searchVideoNoteEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.videoabstract.SearchBottomDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fa0, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package com.ss.android.ugc.aweme.search.videoabstract.detailbutton;

import X.AnonymousClass0389;
import X.C1076150e0A;
import X.C1076170e0C;
import X.C1181120gjT;
import X.C1200930hFQ;
import X.C1200950hFS;
import X.C1200960hFT;
import X.C1201080hFf;
import X.C1201090hFg;
import X.C1211210hW0;
import X.C1IUN;
import X.C812630VnW;
import X.InterfaceC1211230hW2;
import Y.ACListenerS56S0100000_19;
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
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videoabstract.AutoOpenAbstractUseNewParam;
import com.ss.android.ugc.aweme.search.videoabstract.SearchVideoDetailAbstracDialogFragment;
import com.ss.android.ugc.aweme.search.videoabstract.VideoAbstractBottomSupportLargeText;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractBottomBtnPresenter;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchVideoAbstractBottomBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public final InterfaceC1211230hW2 r;
    public AnonymousClass0389 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12150t;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        ((C1076170e0C) this.f12150t.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null && aweme.videoAbstract != null) {
            return LJJJJLI(LJJIZ(), "show");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        final VideoItemParams videoItemParams;
        String iconUrl;
        String iconUrl2;
        String text = null;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || !this.r.LIZ(videoItemParams)) {
            return;
        }
        AbstractSize abstractSizeLIZ = C1211210hW0.LIZ(AbstractSize.Companion);
        CharSequence charSequenceLIZIZ = this.r.LIZIZ(videoItemParams);
        if (charSequenceLIZIZ != null) {
            if (VideoAbstractBottomSupportLargeText.LIZ()) {
                View view = getView();
                ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
                layoutParams.height = (int) abstractSizeLIZ.getData().LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xhz);
            Prefix prefixLIZJ = this.r.LIZJ(videoItemParams);
            if (prefixLIZJ != null) {
                iconUrl = prefixLIZJ.getIconUrl();
            } else {
                iconUrl = null;
            }
            if (iconUrl != null && iconUrl.length() != 0) {
                imageView.setVisibility(0);
                if (prefixLIZJ != null) {
                    iconUrl2 = prefixLIZJ.getIconUrl();
                } else {
                    iconUrl2 = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) iconUrl2);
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
                if (prefixLIZJ != null) {
                    text = prefixLIZJ.getText();
                }
                textView.setText(text);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xh0);
            if (textView2 != null) {
                if (VideoAbstractBottomSupportLargeText.LIZ()) {
                    textView2.setTextSize(0, abstractSizeLIZ.getData().LIZJ);
                }
                textView2.setText(charSequenceLIZIZ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS56S0100000_19(this, 70));
        }
        if (!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_show")) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractBottomBtnPresenter$onSyncBind$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter = this.a;
                    final VideoItemParams videoItemParams2 = videoItemParams;
                    handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractBottomBtnPresenter$onSyncBind$1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchVideoAbstractBottomBtnPresenter.q.showBtn(new ALambdaS910S0100000_26(videoItemParams2, 547));
                        }
                    });
                }
            });
        } else {
            this.q.showBtn(new ALambdaS910S0100000_26(videoItemParams, 548));
        }
    }

    public SearchVideoAbstractBottomBtnPresenter(IFeedBottomBtnAbility ability, InterfaceC1211230hW2 dataProvider) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.q = ability;
        this.r = dataProvider;
        this.f12150t = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 702));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(final QModel qModel, final QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.k = videoItemParams;
        }
        ((C1076170e0C) this.f12150t.getValue()).LIZ(qModel);
        if (qUIManager != null) {
            qUIManager.addBindFinishListener(new QIManagerBindListener() { // from class: X.0e0B
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    qUIManager.removeBindFinishListener(this);
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter = this;
                    final QModel qModel2 = qModel;
                    final QUIManager qUIManager2 = qUIManager;
                    handlerMain.post(new Runnable() { // from class: X.0e07
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context;
                            final FragmentActivity fragmentActivity;
                            final VideoItemParams videoItemParams2;
                            int intExtra;
                            VideoAbstract videoAbstract;
                            String generalAbstract;
                            final SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter2 = searchVideoAbstractBottomBtnPresenter;
                            QModel qModel3 = qModel2;
                            QUIManager qUIManager3 = qUIManager2;
                            searchVideoAbstractBottomBtnPresenter2.getClass();
                            Boolean boolValueOf = null;
                            if (qUIManager3 != null) {
                                context = qUIManager3.getContext();
                            } else {
                                context = null;
                            }
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (qModel3 instanceof VideoItemParams) && (videoItemParams2 = (VideoItemParams) qModel3) != null) {
                                Lazy lazy = AutoOpenAbstractUseNewParam.LIZ;
                                if (((Boolean) lazy.getValue()).booleanValue()) {
                                    SearchExtraStruct searchExtraStruct = videoItemParams2.getAweme().getSearchExtraStruct();
                                    if (searchExtraStruct == null || searchExtraStruct.getGeneralAbstract() == null) {
                                        return;
                                    }
                                } else {
                                    VideoAbstract videoAbstract2 = videoItemParams2.getAweme().videoAbstract;
                                    if (videoAbstract2 == null || videoAbstract2.getSections() == null) {
                                        return;
                                    }
                                }
                                Intent intent = fragmentActivity.getIntent();
                                if (intent != null) {
                                    intExtra = intent.getIntExtra("showInnerCommentStyle", (int) intent.getDoubleExtra("showInnerCommentStyle", 0.0d));
                                } else {
                                    intExtra = 0;
                                }
                                if (intExtra == 1) {
                                    if (intent != null) {
                                        intent.removeExtra("showInnerCommentStyle");
                                    }
                                    QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0VkN
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Handler handlerMain2 = QExecutor.INSTANCE.main();
                                            final SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter3 = searchVideoAbstractBottomBtnPresenter2;
                                            final FragmentActivity fragmentActivity2 = fragmentActivity;
                                            final VideoItemParams videoItemParams3 = videoItemParams2;
                                            handlerMain2.post(new Runnable() { // from class: X.0VkM
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter4 = searchVideoAbstractBottomBtnPresenter3;
                                                    FragmentActivity fragmentActivity3 = fragmentActivity2;
                                                    VideoItemParams videoItemParams4 = videoItemParams3;
                                                    searchVideoAbstractBottomBtnPresenter4.getClass();
                                                    SearchVideoAbstractBottomBtnPresenter.LJJJJLL(fragmentActivity3, videoItemParams4, true);
                                                }
                                            });
                                        }
                                    });
                                }
                                if (((Boolean) lazy.getValue()).booleanValue()) {
                                    SearchExtraStruct searchExtraStruct2 = videoItemParams2.getAweme().getSearchExtraStruct();
                                    if (searchExtraStruct2 == null || (generalAbstract = searchExtraStruct2.getGeneralAbstract()) == null || !AwemeRawAdExtensions.LJIIZILJ(generalAbstract)) {
                                        return;
                                    }
                                } else if (!C1IUN.LIZJ.G(videoItemParams2.getAweme()) || (videoAbstract = videoItemParams2.getAweme().videoAbstract) == null || videoAbstract.getSections() == null) {
                                    return;
                                }
                                if (intent != null) {
                                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[autoOpenPanel] autoOpenAiRefinePanel: ");
                                sb.append(boolValueOf);
                                C1076150e0A.LIZ(StringBuilderCache.release(sb));
                                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                    return;
                                }
                                intent.removeExtra("key_auto_open_ai_refine_panel");
                                String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
                                if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                                    searchVideoAbstractBottomBtnPresenter2.s = new AnonymousClass0389(fragmentActivity, videoItemParams2, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_outer"), TuplesKt.to("content_type", "abstract")));
                                } else {
                                    if (!Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                                        return;
                                    }
                                    QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0e08
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Handler handlerMain2 = QExecutor.INSTANCE.main();
                                            final SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter3 = searchVideoAbstractBottomBtnPresenter2;
                                            final FragmentActivity fragmentActivity2 = fragmentActivity;
                                            final VideoItemParams videoItemParams3 = videoItemParams2;
                                            handlerMain2.post(new Runnable() { // from class: X.0e09
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C1181120gjT.LIZ("SearchVideoAbstractBott", "[autoOpenPanel] panelSearch");
                                                    SearchVideoAbstractBottomBtnPresenter searchVideoAbstractBottomBtnPresenter4 = searchVideoAbstractBottomBtnPresenter3;
                                                    FragmentActivity fragmentActivity3 = fragmentActivity2;
                                                    VideoItemParams videoItemParams4 = videoItemParams3;
                                                    searchVideoAbstractBottomBtnPresenter4.getClass();
                                                    SearchVideoAbstractBottomBtnPresenter.LJJJJLL(fragmentActivity3, videoItemParams4, true);
                                                }
                                            });
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public final Map<String, String> LJJJJLI(VideoItemParams videoItemParams, String str) {
        String searchParams;
        String searchParams2 = null;
        if (!this.r.LIZ(videoItemParams)) {
            return null;
        }
        SearchJson searchJson = SearchJson.LIZ;
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null) {
            searchParams2 = feedParamLJJ.getSearchParams();
        }
        searchJson.getClass();
        JSONObject jSONObjectLJ = SearchJson.LJ(searchParams2);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("action_type", str);
        pairArr[1] = TuplesKt.to("aweme_type", "video_abstract");
        String eventType = videoItemParams.getEventType();
        String str2 = "";
        if (eventType == null) {
            eventType = "";
        }
        pairArr[2] = TuplesKt.to("enter_from", eventType);
        String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[3] = TuplesKt.to("group_id", aid);
        String strOptString = jSONObjectLJ.optString("search_id");
        if (strOptString == null) {
            strOptString = "";
        }
        pairArr[4] = TuplesKt.to("search_id", strOptString);
        String strOptString2 = jSONObjectLJ.optString("search_result_id");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        pairArr[5] = TuplesKt.to("search_result_id", strOptString2);
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null && (searchParams = feedParamLJJ2.getSearchParams()) != null) {
            str2 = searchParams;
        }
        pairArr[6] = TuplesKt.to("search_params", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static void LJJJJLL(FragmentActivity activity, VideoItemParams videoItemParams, boolean z) {
        SearchExtraStruct searchExtraStruct;
        C1076150e0A.LIZ("[openVideoAbstractPanel]");
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.G(videoItemParams.getAweme())) {
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_ai_desc"), TuplesKt.to("content_type", "abstract"));
            String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                c1iun.LLIIJLIL(activity, videoItemParams, mapMapOf);
                c1iun.LLLJL(videoItemParams);
                return;
            } else if (Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                C1181120gjT.LIZ("SearchVideoAbstractBott", "[openVideoAbstractPanel] panelSearch");
            }
        }
        Aweme aweme = videoItemParams.getAweme();
        String stringExtra = null;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getGeneralAbstract() != null) {
            if (z) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    stringExtra = intent.getStringExtra("auto_abstract_panel_enter_from");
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
            } else {
                stringExtra = "ai_video_abstract_icon_inner_video_abstract";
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
        C1201080hFf c1201080hFf = SearchVideoDetailAbstracDialogFragment.Companion;
        C812630VnW c812630VnW = new C812630VnW(videoItemParams, z);
        c1201080hFf.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        VideoAbstract videoAbstract = c812630VnW.LIZ.getAweme().videoAbstract;
        if (videoAbstract != null && videoAbstract.getSections() != null) {
            SearchVideoDetailAbstracDialogFragment searchVideoDetailAbstracDialogFragment = new SearchVideoDetailAbstracDialogFragment();
            searchVideoDetailAbstracDialogFragment.setParams(c812630VnW);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Fragment open]: aweme: ");
            sb.append(c812630VnW.LIZ.getAweme().getDesc());
            C1076150e0A.LIZ(StringBuilderCache.release(sb));
            C1200950hFS.LIZ("SearchVideoDetailAbstract", activity, searchVideoDetailAbstracDialogFragment);
            return;
        }
        C1076150e0A.LIZ("[Fragment open] videoAbstract?.sections is null");
    }
}

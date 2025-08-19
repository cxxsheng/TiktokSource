package com.ss.android.ugc.aweme.search.videonotes.detailbutton;

import X.AnonymousClass0388;
import X.C10747042c;
import X.C1076170e0C;
import X.C1181120gjT;
import X.C1211270hW6;
import X.C1IUN;
import X.C812640VnX;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotes;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.VideoNotesAutoPanelOpenFixSettings;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNotesDialogFragment;
import com.ss.android.ugc.aweme.search.videonotes.detailbutton.SearchVideoNotesBottomBtnPresenter;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchVideoNotesBottomBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public AnonymousClass0388 r;
    public final Lazy s;

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return IFeedBottomBtnPresenter.DefaultImpls.provideShowTrackParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        ((C1076170e0C) this.s.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public SearchVideoNotesBottomBtnPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 960));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        final VideoItemParams videoItemParams;
        final VideoNotes videoNotes;
        SearchExtraStruct searchExtraStruct;
        String icon = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
                videoNotes = searchExtraStruct.getVideoNotes();
                if (videoNotes != null) {
                    icon = videoNotes.getIcon();
                }
            } else {
                videoNotes = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) icon);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.with(getQContext().context());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Y0o
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("name", videoNotes);
                        Result.m1866constructorimpl(jSONObject.put("error", String.valueOf(th)));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.videonotes.det34.SearchVideoNotesBottomBtnPresenter$onSyncBind$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    C1185030gpm.LIZJ("search_detail_video_notes_icon_load_failed", jSONObject, null, null);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    String title;
                    String desc;
                    String title2;
                    TextView textView;
                    String title3;
                    if (bitmap != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(' ');
                        VideoNotes videoNotes2 = videoNotes;
                        Integer numValueOf = null;
                        if (videoNotes2 != null) {
                            title = videoNotes2.getTitle();
                        } else {
                            title = null;
                        }
                        sb.append(title);
                        VideoNotes videoNotes3 = videoNotes;
                        if (videoNotes3 != null) {
                            desc = videoNotes3.getDesc();
                        } else {
                            desc = null;
                        }
                        sb.append(desc);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                        C2190508bM c2190508bM = new C2190508bM(new BitmapDrawable(this.getQContext().context().getResources(), bitmap), 2);
                        float f = 16;
                        c2190508bM.getDrawable().setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        spannableStringBuilder.setSpan(c2190508bM, 0, 1, 17);
                        Context context = this.getQContext().context();
                        VideoNotes videoNotes4 = videoNotes;
                        if (videoNotes4 != null) {
                            title2 = videoNotes4.getTitle();
                        } else {
                            title2 = null;
                        }
                        C838300Wnp c838300Wnp = new C838300Wnp(context, "#00000000", title2, "#BFFFFFFF");
                        float f2 = c838300Wnp.i;
                        c838300Wnp.g = 2.0f * f2;
                        c838300Wnp.f = 10.0f * f2;
                        c838300Wnp.h = f2 * 14.0f;
                        c838300Wnp.LIZ();
                        c838300Wnp.n = true;
                        VideoNotes videoNotes5 = videoNotes;
                        if (videoNotes5 != null && (title3 = videoNotes5.getTitle()) != null) {
                            numValueOf = Integer.valueOf(title3.length());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        spannableStringBuilder.setSpan(c838300Wnp, 1, numValueOf.intValue() + 1, 17);
                        View view = this.getView();
                        if ((view instanceof MaxLinesEllipsizeEndTextView) && (textView = (TextView) view) != null) {
                            SearchVideoNotesBottomBtnPresenter searchVideoNotesBottomBtnPresenter = this;
                            VideoItemParams videoItemParams2 = videoItemParams;
                            textView.setText(spannableStringBuilder);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS32S0200000_19(searchVideoNotesBottomBtnPresenter, videoItemParams2, 42));
                        }
                    }
                }
            });
            if (!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_show")) {
                QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videonotes.detailbutton.SearchVideoNotesBottomBtnPresenter$onSyncBind$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Handler handlerMain = QExecutor.INSTANCE.main();
                        final SearchVideoNotesBottomBtnPresenter searchVideoNotesBottomBtnPresenter = this.a;
                        final VideoItemParams videoItemParams2 = videoItemParams;
                        handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.videonotes.detailbutton.SearchVideoNotesBottomBtnPresenter$onSyncBind$2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                searchVideoNotesBottomBtnPresenter.q.showBtn(new ALambdaS910S0100000_26(videoItemParams2, 551));
                            }
                        });
                    }
                });
            } else {
                this.q.showBtn(new ALambdaS910S0100000_26(videoItemParams, 552));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.k = videoItemParams;
        }
        ((C1076170e0C) this.s.getValue()).LIZ(qModel);
        if (((Boolean) VideoNotesAutoPanelOpenFixSettings.LIZ.getValue()).booleanValue()) {
            LJJJJLI(qModel, qUIManager, this);
        } else {
            this.q.showBtn(new ALambdaS249S0300000_26(qModel, qUIManager, this, 22));
        }
    }

    public static void LJJJJLL(VideoItemParams videoItemParams, FragmentActivity activity) {
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.G(videoItemParams.getAweme())) {
            String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                c1iun.LLIIJLIL(activity, videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_inner_ai_desc"), TuplesKt.to("content_type", "note")));
                c1iun.LLLJL(videoItemParams);
                return;
            } else if (Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                C1181120gjT.LIZ("SearchVideoNotesBottomB", "[openVideoNotesPanel] panelSearch");
            }
        }
        IFeedViewHolder currentViewHolderP = videoItemParams.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            float fApplyDimension = TypedValue.applyDimension(1, 534, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(fApplyDimension, true, currentViewHolderP, photoScaleScene);
        }
        C812640VnX.LIZ(activity).a = videoItemParams;
        C1211270hW6 c1211270hW6 = SearchVideoNotesDialogFragment.Companion;
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c1211270hW6.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
        if (searchExtraStruct != null && searchExtraStruct.getVideoNotes() != null) {
            SearchVideoNotesDialogFragment searchVideoNotesDialogFragment = new SearchVideoNotesDialogFragment();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Fragment open]: aweme: ");
            sb.append(aweme.getDesc());
            C10747042c.LIZ(StringBuilderCache.release(sb));
            searchVideoNotesDialogFragment.show(activity.getSupportFragmentManager(), "SearchVideoNotesDialog");
            return;
        }
        C10747042c.LIZ("[Fragment open] videonotes is null");
    }

    public static final void LJJJJLI(QModel qModel, QUIManager qUIManager, SearchVideoNotesBottomBtnPresenter searchVideoNotesBottomBtnPresenter) {
        VideoItemParams videoItemParams;
        Context context;
        FragmentActivity fragmentActivity;
        SearchExtraStruct searchExtraStruct;
        SearchExtraStruct searchExtraStruct2;
        Integer numValueOf = null;
        Boolean boolValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (qUIManager != null) {
                context = qUIManager.getContext();
            } else {
                context = null;
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
                if (C1IUN.LIZJ.G(videoItemParams2.getAweme()) && (searchExtraStruct2 = videoItemParams2.getAweme().getSearchExtraStruct()) != null && searchExtraStruct2.getVideoNotes() != null) {
                    Intent intent = fragmentActivity.getIntent();
                    if (intent != null) {
                        boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("autoOpenAiRefinePanel: ");
                    sb.append(boolValueOf);
                    C1181120gjT.LIZ("SearchVideoNotesBottomBtnPresenter", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        intent.removeExtra("key_auto_open_ai_refine_panel");
                        String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
                        if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                            searchVideoNotesBottomBtnPresenter.r = new AnonymousClass0388(fragmentActivity, videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_outer"), TuplesKt.to("content_type", "note")));
                            return;
                        } else {
                            if (!Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                                return;
                            }
                            C1181120gjT.LIZ("SearchVideoNotesBottomB", "[mustBind][autoOpenPanel] panelSearch");
                            searchVideoNotesBottomBtnPresenter.getClass();
                            LJJJJLL(videoItemParams, fragmentActivity);
                            return;
                        }
                    }
                    return;
                }
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getVideoNotes() != null) {
                    Intent intent2 = fragmentActivity.getIntent();
                    if (intent2 != null) {
                        numValueOf = Integer.valueOf(intent2.getIntExtra("auto_open_video_notes_panel", 0));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[autoOpenPanel] : ");
                    sb2.append(numValueOf);
                    C10747042c.LIZ(StringBuilderCache.release(sb2));
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        if (intent2 != null) {
                            intent2.removeExtra("auto_open_video_notes_panel");
                        }
                        searchVideoNotesBottomBtnPresenter.getClass();
                        LJJJJLL(videoItemParams, fragmentActivity);
                    }
                }
            }
        }
    }
}

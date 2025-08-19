package com.bytedance.ies.ugc.aweme.book.book.detail;

import X.C098S;
import X.C1031890cqm;
import X.C10EW;
import X.C2076007xz;
import Y.ACListenerS36S0300000_38;
import Y.ATListenerS450S0200000_28;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailFeedParam;
import com.bytedance.ies.ugc.aweme.book.model.BookStruct;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class VideoBookDetailBottomPresenter implements QIPresenter {
    public final IDetailFeedContext<VideoBookDetailFeedParam> a;
    public boolean b;
    public Aweme c;
    public Triple<BookStruct, String, String> d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void unbind() {
        this.b = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final boolean hasBind() {
        return this.b;
    }

    public VideoBookDetailBottomPresenter(IDetailFeedContext<VideoBookDetailFeedParam> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.e = true;
    }

    public final String LIZ(String str, VideoBookDetailFeedParam videoBookDetailFeedParam) {
        String logExtra;
        String bookId;
        BookStruct first;
        String authorUid;
        String aid;
        String aid2;
        String enterFrom;
        String previousEnterFrom;
        String logExtra2 = null;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = "";
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "previous_enter_from", false, 2, (Object) null)) {
            BookDetailParams bookDetailFeedParam = ((VideoBookDetailFeedParam) this.a.LJJIL()).getBookDetailFeedParam();
            if (bookDetailFeedParam == null || (previousEnterFrom = bookDetailFeedParam.getPreviousEnterFrom()) == null) {
                previousEnterFrom = "";
            }
            arrayList.add(new Pair("previous_enter_from", previousEnterFrom));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "enter_from", false, 2, (Object) null)) {
            if (videoBookDetailFeedParam == null || (enterFrom = videoBookDetailFeedParam.getEnterFrom()) == null) {
                enterFrom = "book_detail";
            }
            arrayList.add(new Pair("enter_from", enterFrom));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "from_group_id", false, 2, (Object) null)) {
            Aweme aweme = this.c;
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            arrayList.add(new Pair("from_group_id", aid2));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "from_group_id", false, 2, (Object) null)) {
            Aweme aweme2 = this.c;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            arrayList.add(new Pair("from_group_id", aid));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "from_author_id", false, 2, (Object) null)) {
            Aweme aweme3 = this.c;
            if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                authorUid = "";
            }
            arrayList.add(new Pair("from_author_id", authorUid));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "enter_method", false, 2, (Object) null)) {
            arrayList.add(new Pair("enter_method", "bottom_bar"));
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "book_id", false, 2, (Object) null)) {
            Triple<BookStruct, String, String> triple = this.d;
            if (triple == null || (first = triple.getFirst()) == null || (bookId = first.getBookId()) == null) {
                bookId = "";
            }
            arrayList.add(new Pair("book_id", bookId));
        }
        arrayList.add(new Pair("show_type", ProfileManager.VERSION));
        BookDetailParams bookDetailFeedParam2 = ((VideoBookDetailFeedParam) this.a.LJJIL()).getBookDetailFeedParam();
        if (bookDetailFeedParam2 != null) {
            logExtra2 = bookDetailFeedParam2.getLogExtra();
        }
        if (!TextUtils.isEmpty(logExtra2)) {
            BookDetailParams bookDetailFeedParam3 = ((VideoBookDetailFeedParam) this.a.LJJIL()).getBookDetailFeedParam();
            if (bookDetailFeedParam3 != null && (logExtra = bookDetailFeedParam3.getLogExtra()) != null) {
                str2 = logExtra;
            }
            arrayList.add(new Pair("log_extra", str2));
        }
        return C2076007xz.LIZIZ(str, arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter
    public final void bind(QModel qModel, View view, QUIManager qUIManager) {
        Aweme aweme;
        String coverUrl;
        String title;
        String third;
        String aid;
        BookStruct first;
        String aid2;
        String bookId;
        BookStruct first2;
        BookStruct first3;
        BookStruct first4;
        DetailAwemeQModel detailAwemeQModel;
        Intrinsics.checkNotNullParameter(view, "view");
        String bookId2 = null;
        if ((qModel instanceof DetailAwemeQModel) && (detailAwemeQModel = (DetailAwemeQModel) qModel) != null) {
            aweme = detailAwemeQModel.getAweme();
        } else {
            aweme = null;
        }
        this.c = aweme;
        LearningBookDetailDataExtension.Companion.getClass();
        this.d = LearningBookDetailDataExtension.awemeToBookMap.get(this.c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oku);
        if (this.d == null) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return;
        }
        final ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oj__res_0x7f0a6167);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok_);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ok__res_0x7f0a618f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.okh);
        Intrinsics.checkNotNull(constraintLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS36S0300000_38(constraintLayout, this, constraintLayout, 0));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.0csR
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view2) {
            }
        };
        Triple<BookStruct, String, String> triple = this.d;
        if (triple != null && (first4 = triple.getFirst()) != null) {
            coverUrl = first4.getCoverUrl();
        } else {
            coverUrl = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(coverUrl));
        lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(UnitUtils.dp2px(2.0d));
        lightenImageRequestBuilderLIZJ.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLIZJ.intoImageView(imageView);
        lightenImageRequestBuilderLIZJ.display(dummyImageDisplayListener);
        Triple<BookStruct, String, String> triple2 = this.d;
        if (triple2 != null && (first3 = triple2.getFirst()) != null) {
            title = first3.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS36S0300000_38(duxButton, this, view, 1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxButton, new ATListenerS450S0200000_28(view, duxButton, 1));
        }
        Triple<BookStruct, String, String> triple3 = this.d;
        if (triple3 != null) {
            third = triple3.getThird();
        } else {
            third = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(third)) {
            Intrinsics.checkNotNull(duxButton);
            ViewExtensionsKt.LJIIIIZZ(duxButton);
            Aweme aweme2 = this.c;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            Triple<BookStruct, String, String> triple4 = this.d;
            if (triple4 != null && (first2 = triple4.getFirst()) != null) {
                bookId = first2.getBookId();
            } else {
                bookId = null;
            }
            BookDetailParams bookDetailFeedParam = ((VideoBookDetailFeedParam) this.a.LJJIL()).getBookDetailFeedParam();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "book_bottom_bar_related_video");
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            eventMapBuilderNewBuilder.appendParam("book_id", bookId);
            C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailFeedParam);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("book_bottom_bar_shoot_entrance_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "mobDetailBookBottomShootShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
        } else if (duxButton != null) {
            ViewExtensionsKt.makeGone(duxButton);
        }
        Fragment fragmentP = this.a.getFeedContext().getFragmentP();
        if (fragmentP == null) {
            return;
        }
        this.a.getFeedContext().feedPlayerContext().observer(fragmentP, new FeedPlayContextObserver() { // from class: com.bytedance.ies.ugc.aweme.book.book.detail.VideoBookDetailBottomPresenter.bind.3
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
            public final void j9(FeedFirstFrameParam param) {
                Boolean showBookDetail;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                VideoBookDetailBottomPresenter videoBookDetailBottomPresenter = VideoBookDetailBottomPresenter.this;
                if (videoBookDetailBottomPresenter.e) {
                    BookDetailParams bookDetailFeedParam2 = ((VideoBookDetailFeedParam) videoBookDetailBottomPresenter.a.LJJIL()).getBookDetailFeedParam();
                    String second = null;
                    if (bookDetailFeedParam2 != null) {
                        showBookDetail = bookDetailFeedParam2.getShowBookDetail();
                    } else {
                        showBookDetail = null;
                    }
                    if (C098S.LIZIZ(showBookDetail)) {
                        VideoBookDetailBottomPresenter videoBookDetailBottomPresenter2 = VideoBookDetailBottomPresenter.this;
                        videoBookDetailBottomPresenter2.e = false;
                        Triple<BookStruct, String, String> triple5 = videoBookDetailBottomPresenter2.d;
                        if (triple5 != null) {
                            second = triple5.getSecond();
                        }
                        String strLIZ = videoBookDetailBottomPresenter2.LIZ(second, (VideoBookDetailFeedParam) VideoBookDetailBottomPresenter.this.a.LJJIL());
                        if (strLIZ == null) {
                            return;
                        }
                        C1031890cqm c1031890cqm = C1031890cqm.LIZIZ;
                        Context context = constraintLayout.getContext();
                        VideoBookDetailBottomPresenter videoBookDetailBottomPresenter3 = VideoBookDetailBottomPresenter.this;
                        c1031890cqm.openBookDetail(context, strLIZ, videoBookDetailBottomPresenter3.c, "book_detail", false, new ALambdaS922S0100000_38(videoBookDetailBottomPresenter3, 25));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Aweme aweme3 = this.c;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        Triple<BookStruct, String, String> triple5 = this.d;
        if (triple5 != null && (first = triple5.getFirst()) != null) {
            bookId2 = first.getBookId();
        }
        BookDetailParams bookDetailFeedParam2 = ((VideoBookDetailFeedParam) this.a.LJJIL()).getBookDetailFeedParam();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "book_bottom_bar_related_video");
        eventMapBuilderNewBuilder2.appendParam("group_id", aid);
        eventMapBuilderNewBuilder2.appendParam("book_id", bookId2);
        C10EW.LIZ(eventMapBuilderNewBuilder2, bookDetailFeedParam2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("book_detail_page_entrance_show", eventMapBuilderNewBuilder2.builder(), "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.book.book.utils.mob.LearningMob", "mobDetailBookBottomBarShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
        this.b = true;
    }
}

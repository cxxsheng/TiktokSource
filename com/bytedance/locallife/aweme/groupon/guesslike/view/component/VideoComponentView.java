package com.bytedance.locallife.aweme.groupon.guesslike.view.component;

import X.AbstractC997640bxX;
import X.C0XNL;
import X.C991430bnW;
import X.C992170boi;
import X.C997650bxY;
import X.C997700bxd;
import X.C997720bxf;
import android.content.Context;
import android.net.Uri;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.view.C2TextStyleLoader;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAuthorInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeInfoArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeMixedLayoutItem;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeTitleArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUiData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserArea;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.video.GuessLikeVideoCoverAreaPresenter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoComponentView extends BaseComponentView<VideoViewModel> {
    public static final /* synthetic */ int C = 0;
    public volatile boolean A;
    public C997700bxd B;

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIJIL() {
        return true;
    }

    public final C997700bxd getGuessLikeVideoPreviewPresent() {
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[Catch: Exception -> 0x0080, all -> 0x0093, TryCatch #0 {Exception -> 0x0080, blocks: (B:8:0x0008, B:10:0x0010, B:14:0x001b, B:17:0x0036, B:21:0x0056, B:23:0x0072, B:24:0x007a, B:16:0x002a), top: B:32:0x0008, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJJIJLIJ() {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.A     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L7
            monitor-exit(r8)
            return
        L7:
            r5 = 0
            X.0bnW r0 = r8.getGuessLikeContext()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            X.0bQY r0 = r0.u     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            if (r0 == 0) goto L15
            X.0bxQ r3 = r0.LIZIZ()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            goto L16
        L15:
            r3 = 0
        L16:
            r2 = 2131563769(0x7f0d14f9, float:1.8753004E38)
            if (r3 == 0) goto L2a
            android.content.Context r1 = r8.getContext()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            android.view.View r6 = r3.LJI(r1, r2, r8)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            if (r6 != 0) goto L36
        L2a:
            android.content.Context r0 = r8.getContext()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            android.view.View r6 = r0.inflate(r2, r8)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
        L36:
            r0 = 2131371386(0x7f0a257a, float:1.8362805E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r0 = 2131367714(0x7f0a1722, float:1.8355358E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            kotlin.Lazy r0 = com.bytedance.locallife.aweme.groupon.guesslike.exp.LifeGuessLikeVideoJumpExp.LIZ     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r3 = 1
            if (r0 != r3) goto L55
            r2 = 1
            goto L56
        L55:
            r2 = 0
        L56:
            Y.ACListenerS8S0110000_4 r1 = new Y.ACListenerS8S0110000_4     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r0 = 0
            r1.<init>(r8, r2, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r7, r1)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            Y.ACListenerS8S0110000_4 r1 = new Y.ACListenerS8S0110000_4     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r0 = 1
            r1.<init>(r8, r2, r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, r1)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            X.0bnW r0 = r8.getGuessLikeContext()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            boolean r0 = r0.LIZLLL()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            if (r0 == 0) goto L7a
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.VideoComponentView$initView$3 r0 = new com.bytedance.locallife.aweme.groupon.guesslike.view.component.VideoComponentView$initView$3     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r0.<init>()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r8.setOnLongClickListener(r0)     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
        L7a:
            X.C1007370cDE.LIZIZ()     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            r8.A = r3     // Catch: java.lang.Exception -> L80 java.lang.Throwable -> L93
            goto L91
        L80:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.gue.v.com3.vid177"
            java.lang.String r2 = "inv"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L93
            r8.A = r5     // Catch: java.lang.Throwable -> L93
            com.bytedance.crash.Ensure.ensureNotReachHere(r4)     // Catch: java.lang.Throwable -> L93
        L91:
            monitor-exit(r8)
            return
        L93:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.VideoComponentView.LJJIJLIJ():void");
    }

    public final void setGuessLikeVideoPreviewPresent(C997700bxd c997700bxd) {
        this.B = c997700bxd;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJ(List<Object> list) {
        if (!this.A) {
            LJJIJLIJ();
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIIZ(final C992170boi viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bwt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoViewModel videoViewModel;
                GuessLikeCardData guessLikeCardDataLJJJJ;
                GuessLikeUiData uiData;
                GuessLikeCoverArea coverArea;
                UrlModel cover;
                if (!this.a.A) {
                    this.a.LJJIJLIJ();
                }
                C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(this.a.getGuessLikeContext().f2771m);
                if (lifeMallPreloadCoverExpLIZ != null && lifeMallPreloadCoverExpLIZ.LIZ()) {
                    C992170boi c992170boi = viewModel;
                    if ((c992170boi instanceof VideoViewModel) && (videoViewModel = (VideoViewModel) c992170boi) != null && (guessLikeCardDataLJJJJ = videoViewModel.LJJJJ()) != null && (uiData = guessLikeCardDataLJJJJ.getUiData()) != null && (coverArea = uiData.getCoverArea()) != null && (cover = coverArea.getCover()) != null) {
                        Lighten.load(C2227308hI.LIZ(cover)).LIZIZ();
                    }
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIJ(C997650bxY group) {
        Intrinsics.checkNotNullParameter(group, "group");
        final C991430bnW guessLikeContext = getGuessLikeContext();
        group.add(new AbstractC997640bxX(guessLikeContext) { // from class: X.0bxs
            public View e;
            public DuxTextView f;
            public SmartImageView g;
            public DuxTextView h;

            public final GuessLikeUserArea U() {
                GuessLikeUiData uiData;
                GuessLikeInfoArea infoArea;
                GuessLikeCardData guessLikeCardData = this.d;
                if (guessLikeCardData != null && (uiData = guessLikeCardData.getUiData()) != null && (infoArea = uiData.getInfoArea()) != null) {
                    return infoArea.getUser();
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(guessLikeContext);
                Intrinsics.checkNotNullParameter(guessLikeContext, "context");
            }

            @Override // X.AbstractC997640bxX
            public final void initView(View view) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(view, "view");
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwt);
                this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxk);
                this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cv6);
                this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwq);
                if (NearbyLargeFontModeCompat.LIZ()) {
                    SmartImageView smartImageView = this.g;
                    if (smartImageView != null) {
                        C1111104Gc.LIZ(16, 16, smartImageView);
                    }
                    View view2 = this.e;
                    if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                        layoutParams.height = C1111104Gc.LIZIZ(16);
                    }
                }
            }

            @Override // X.AbstractC997640bxX
            public final void T(C996410bvY model) {
                String str;
                GuessLikeAuthorInfo author;
                GuessLikeAuthorInfo author2;
                NearbyVideoAttribute.GrouponTextStruct nickname;
                GuessLikeAuthorInfo author3;
                UrlModel avatar;
                GuessLikeUiData uiData;
                GuessLikeInfoArea infoArea;
                GuessLikeTitleArea title;
                List<GuessLikeMixedLayoutItem> items;
                String str2;
                NearbyVideoAttribute.GrouponTextStruct textInfo;
                GuessLikeControlInfo controlInfo;
                GuessLikeControlInfo controlInfo2;
                NearbyVideoAttribute.GrouponTextStruct textInfo2;
                Intrinsics.checkNotNullParameter(model, "model");
                DuxTextView duxTextView = this.f;
                NearbyVideoAttribute.GrouponTextStruct nickname2 = null;
                if (duxTextView != null) {
                    GuessLikeCardData guessLikeCardData = this.d;
                    if (guessLikeCardData != null && (uiData = guessLikeCardData.getUiData()) != null && (infoArea = uiData.getInfoArea()) != null && (title = infoArea.getTitle()) != null && (items = title.getItems()) != null) {
                        Iterator<T> it = items.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            GuessLikeMixedLayoutItem guessLikeMixedLayoutItem = (GuessLikeMixedLayoutItem) it.next();
                            if (guessLikeMixedLayoutItem != null && (textInfo2 = guessLikeMixedLayoutItem.getTextInfo()) != null) {
                                str2 = textInfo2.a;
                            } else {
                                str2 = null;
                            }
                            if (C1009520cGh.LIZ(str2)) {
                                if (guessLikeMixedLayoutItem == null || (textInfo = guessLikeMixedLayoutItem.getTextInfo()) == null) {
                                    break;
                                }
                                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                                duxTextView.setText(textInfo.a);
                                GuessLikeCardData guessLikeCardData2 = this.d;
                                if (guessLikeCardData2 != null && (controlInfo2 = guessLikeCardData2.getControlInfo()) != null) {
                                    duxTextView.setMaxLines(controlInfo2.getTitleLimitLine());
                                }
                                GuessLikeCardData guessLikeCardData3 = this.d;
                                if (guessLikeCardData3 != null && (controlInfo = guessLikeCardData3.getControlInfo()) != null && controlInfo.getTitleOverLengthTruncation() == 1) {
                                    duxTextView.setEllipsize(null);
                                }
                                C2TextStyleLoader.LIZ(duxTextView, textInfo, C2TextStyleLoader.LIZJ(R.color.TextReverse, false, Integer.valueOf(R.dimen.__res_0x7f0708a2), NearbyLargeFontModeCompat.LIZ()), true, NearbyLargeFontModeCompat.LIZ());
                            }
                        }
                    } else {
                        ViewExtensionsKt.makeGone(duxTextView);
                    }
                }
                final SmartImageView smartImageView = this.g;
                if (smartImageView != null) {
                    GuessLikeUserArea guessLikeUserAreaU = U();
                    if (guessLikeUserAreaU != null && (author3 = guessLikeUserAreaU.getAuthor()) != null && (avatar = author3.getAvatar()) != null) {
                        ViewExtensionsKt.LJIIIIZZ(smartImageView);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatar));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.callerId("guess_like_avatar");
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.roundAsCircle(true);
                        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                        lightenImageRequestBuilderLoad.display(new C997980by5() { // from class: X.0by1
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                ViewExtensionsKt.makeGone(smartImageView);
                            }
                        });
                    } else {
                        ViewExtensionsKt.makeGone(smartImageView);
                    }
                }
                DuxTextView duxTextView2 = this.h;
                if (duxTextView2 != null) {
                    GuessLikeUserArea guessLikeUserAreaU2 = U();
                    if (guessLikeUserAreaU2 != null && (author2 = guessLikeUserAreaU2.getAuthor()) != null && (nickname = author2.getNickname()) != null) {
                        str = nickname.a;
                    } else {
                        str = null;
                    }
                    duxTextView2.setText(str);
                    GuessLikeUserArea guessLikeUserAreaU3 = U();
                    if (guessLikeUserAreaU3 != null && (author = guessLikeUserAreaU3.getAuthor()) != null) {
                        nickname2 = author.getNickname();
                    }
                    C2TextStyleLoader.LIZ(duxTextView2, nickname2, C2TextStyleLoader.LIZLLL(R.color.__res_0x7f0614a4, NearbyLargeFontModeCompat.LIZ(), 4), false, NearbyLargeFontModeCompat.LIZ());
                }
            }
        });
        group.add(new GuessLikeVideoCoverAreaPresenter(getGuessLikeContext()));
        C997700bxd c997700bxd = new C997700bxd(getGuessLikeContext());
        this.B = c997700bxd;
        group.add(c997700bxd);
        group.add(new C997720bxf(getGuessLikeContext()));
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView, X.C835220Wir, com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.vid177", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_VideoComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoComponentView(Context context, C991430bnW guessLikeContext) {
        super(context, guessLikeContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIFFI(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        super.LJJIFFI(contextState, range);
        C997700bxd c997700bxd = this.B;
        if (c997700bxd != null) {
            getGuessLikeContext().d.LJI(c997700bxd, range);
        }
    }
}

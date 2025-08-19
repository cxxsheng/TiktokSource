package com.bytedance.locallife.aweme.groupon.guesslike.view.component;

import X.AbstractC997640bxX;
import X.C0XNL;
import X.C991430bnW;
import X.C992170boi;
import X.C997250bwu;
import X.C997650bxY;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAuthorInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCoverArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeInfoArea;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUiData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeUserArea;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveCoverAreaPresenter;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveProductInfoPresent;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LiveComponentView extends BaseComponentView<LiveViewModel> {
    public static final /* synthetic */ int F = 0;
    public GuessLikeLivePreviewBasePresent A;
    public ViewStub B;
    public ViewStub C;
    public View D;
    public volatile boolean E;

    public final GuessLikeLivePreviewBasePresent getGuessLikeLivePreviewPresent() {
        return this.A;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[Catch: Exception -> 0x00a2, all -> 0x00b6, TryCatch #1 {Exception -> 0x00a2, blocks: (B:7:0x0007, B:9:0x000f, B:13:0x001a, B:16:0x0035, B:18:0x0096, B:19:0x009e, B:15:0x0029), top: B:28:0x0007, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJJIJLIJ() {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.E     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto L7
            monitor-exit(r5)
            return
        L7:
            X.0bnW r0 = r5.getGuessLikeContext()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            X.0bQY r0 = r0.u     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            if (r0 == 0) goto L14
            X.0bxQ r3 = r0.LIZIZ()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            goto L15
        L14:
            r3 = 0
        L15:
            r2 = 2131563765(0x7f0d14f5, float:1.8752996E38)
            if (r3 == 0) goto L29
            android.content.Context r1 = r5.getContext()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            android.view.View r3 = r3.LJI(r1, r2, r5)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            if (r3 != 0) goto L35
        L29:
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            android.view.View r3 = r0.inflate(r2, r5)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
        L35:
            r0 = 2131365943(0x7f0a1037, float:1.8351766E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout r1 = (com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout) r1     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            int r0 = X.C987640bhP.LIZ(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r1.setRadius(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 2131371386(0x7f0a257a, float:1.8362805E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 2131367714(0x7f0a1722, float:1.8355358E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 2131379733(0x7f0a4615, float:1.8379735E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r5.D = r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 2131379738(0x7f0a461a, float:1.8379745E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            android.view.ViewStub r0 = (android.view.ViewStub) r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r5.B = r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 2131379739(0x7f0a461b, float:1.8379747E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            android.view.ViewStub r0 = (android.view.ViewStub) r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r5.C = r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 84
            r1.<init>(r5, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, r1)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0 = 85
            r1.<init>(r5, r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            X.0bnW r0 = r5.getGuessLikeContext()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            boolean r0 = r0.LIZLLL()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            if (r0 == 0) goto L9e
            com.bytedance.locallife.aweme.groupon.guesslike.view.component.LiveComponentView$initView$3 r0 = new com.bytedance.locallife.aweme.groupon.guesslike.view.component.LiveComponentView$initView$3     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r0.<init>()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            r5.setOnLongClickListener(r0)     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
        L9e:
            r0 = 1
            r5.E = r0     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> Lb6
            goto Lb4
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.gue.v.com3.liv693"
            java.lang.String r2 = "inv"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb6
            r0 = 0
            r5.E = r0     // Catch: java.lang.Throwable -> Lb6
            com.bytedance.crash.Ensure.ensureNotReachHere(r4)     // Catch: java.lang.Throwable -> Lb6
        Lb4:
            monitor-exit(r5)
            return
        Lb6:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.LiveComponentView.LJJIJLIJ():void");
    }

    public final void setGuessLikeLivePreviewPresent(GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent) {
        this.A = guessLikeLivePreviewBasePresent;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIIZ(final C992170boi viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bws
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveViewModel liveViewModel;
                GuessLikeCardData guessLikeCardDataLJJJJ;
                GuessLikeUiData uiData;
                GuessLikeCoverArea coverArea;
                UrlModel cover;
                if (!this.a.E) {
                    this.a.LJJIJLIJ();
                }
                C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(this.a.getGuessLikeContext().f2771m);
                if (lifeMallPreloadCoverExpLIZ != null && lifeMallPreloadCoverExpLIZ.LIZ()) {
                    C992170boi c992170boi = viewModel;
                    if ((c992170boi instanceof LiveViewModel) && (liveViewModel = (LiveViewModel) c992170boi) != null && (guessLikeCardDataLJJJJ = liveViewModel.LJJJJ()) != null && (uiData = guessLikeCardDataLJJJJ.getUiData()) != null && (coverArea = uiData.getCoverArea()) != null && (cover = coverArea.getCover()) != null) {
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
        group.add(new AbstractC997640bxX(guessLikeContext) { // from class: X.0bxr
            public SmartImageView e;
            public DuxTextView f;
            public View g;
            public DuxTextView h;
            public DuxTextView i;

            public final GuessLikeAuthorInfo U() {
                GuessLikeUiData uiData;
                GuessLikeInfoArea infoArea;
                GuessLikeUserArea user;
                GuessLikeCardData guessLikeCardData = this.d;
                if (guessLikeCardData != null && (uiData = guessLikeCardData.getUiData()) != null && (infoArea = uiData.getInfoArea()) != null && (user = infoArea.getUser()) != null) {
                    return user.getAuthor();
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
                this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwt);
                this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxk);
                this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxi);
                this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_iv);
                this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zmn);
                if (NearbyLargeFontModeCompat.LIZ()) {
                    SmartImageView smartImageView = this.e;
                    if (smartImageView != null) {
                        C1111104Gc.LIZ(16, 16, smartImageView);
                    }
                    View view2 = this.g;
                    if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                        layoutParams.height = C1111104Gc.LIZIZ(16);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:109:0x01a0  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0115  */
            @Override // X.AbstractC997640bxX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void T(X.C996410bvY r12) {
                /*
                    Method dump skipped, instructions count: 444
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C997840bxr.T(X.0bvY):void");
            }
        });
        group.add(new GuessLikeLiveCoverAreaPresenter(getGuessLikeContext()));
        group.add(new GuessLikeLiveProductInfoPresent(getGuessLikeContext()));
        final C991430bnW guessLikeContext2 = getGuessLikeContext();
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = new GuessLikeLivePreviewBasePresent(guessLikeContext2) { // from class: X.0byA
            public C998050byC i;
            public final C998040byB j;

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent
            public final void V() {
                Y(false);
            }

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent
            public final ILivePlayerClient X() {
                C998050byC c998050byC = this.i;
                if (c998050byC != null) {
                    return c998050byC.LIZ.getClient();
                }
                return null;
            }

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent
            public final void W() {
                C998050byC c998050byC = this.i;
                if (c998050byC != null) {
                    c998050byC.LJ = false;
                    LivePlayerView livePlayerView = c998050byC.LIZ;
                    if (livePlayerView != null) {
                        livePlayerView.stop();
                    }
                }
                Y(true);
            }

            @Override // X.InterfaceC991150bn4
            public final boolean isPlaying() {
                C998050byC c998050byC = this.i;
                if (c998050byC != null) {
                    return c998050byC.LIZ.getClient().isPlaying();
                }
                return false;
            }

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent, X.AbstractC997640bxX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                C998050byC c998050byC = this.i;
                if (c998050byC != null) {
                    c998050byC.LIZIZ = null;
                    c998050byC.LIZJ = false;
                    c998050byC.LIZLLL = null;
                    c998050byC.LJ = false;
                }
            }

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent, X.InterfaceC991150bn4
            public final void stop() {
                C992170boi c992170boi;
                FrameLayout frameLayout;
                ILivePlayerClient client;
                C996410bvY c996410bvY = this.b;
                if (c996410bvY != null) {
                    c992170boi = c996410bvY.a;
                } else {
                    c992170boi = null;
                }
                if (c992170boi instanceof LiveViewModel) {
                    LiveViewModel liveViewModel = (LiveViewModel) c992170boi;
                    if (liveViewModel.LJJ) {
                        liveViewModel.LJJ = false;
                        C998050byC c998050byC = this.i;
                        if (c998050byC != null && (client = c998050byC.LIZ.getClient()) != null) {
                            client.setShouldDestroy(false);
                            return;
                        }
                        return;
                    }
                }
                C998050byC c998050byC2 = this.i;
                if (c998050byC2 != null) {
                    c998050byC2.LJ = false;
                    LivePlayerView livePlayerView = c998050byC2.LIZ;
                    if (livePlayerView != null) {
                        livePlayerView.stop();
                    }
                }
                Y(true);
                C998050byC c998050byC3 = this.i;
                if (c998050byC3 != null && (frameLayout = this.e) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c998050byC3.LIZ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(guessLikeContext2);
                Intrinsics.checkNotNullParameter(guessLikeContext2, "context");
                Context context = guessLikeContext2.a.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                this.j = (C998040byB) ViewModelProviders.of((FragmentActivity) context).get(C998040byB.class);
            }

            public final void Y(boolean z) {
                String string;
                MutableLiveData<Pair<String, Boolean>> mutableLiveData = ((C997690bxc) new ViewModelProvider(this.a.a).get(C997690bxc.class)).g;
                Room roomU = U();
                if (roomU != null) {
                    string = Long.valueOf(roomU.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.valueOf(z)));
            }

            @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent, X.InterfaceC991150bn4
            public final void play(boolean z) {
                String idStr;
                Room room;
                LiveNearbyTVInfo liveNearbyTVInfo;
                ILivePlayerClient client;
                boolean z2;
                Room roomU = U();
                if (roomU == null) {
                    return;
                }
                C998040byB c998040byB = this.j;
                Context context = this.a.a.getContext();
                C0ZP5 c0zp5 = C0ZP4.LIZ;
                C0ZP5 c0zp5LIZ = C0ZP6.LIZ("nearby_feed_preview");
                Room roomU2 = U();
                if (roomU2 == null || (idStr = roomU2.getIdStr()) == null) {
                    idStr = "";
                }
                c998040byB.Yk1(context, new C903750ZQs(c0zp5LIZ, idStr, null, false, false, false, null, false, 2044));
                C998050byC c998050byC = this.j.a;
                this.i = c998050byC;
                if (c998050byC != null) {
                    FrameLayout frameLayout = this.e;
                    ViewExtensionsKt.LJIIIZ(c998050byC.LIZ);
                    if (frameLayout != null) {
                        frameLayout.addView(c998050byC.LIZ);
                    }
                }
                C998050byC c998050byC2 = this.i;
                if (c998050byC2 != null) {
                    c998050byC2.LIZJ = false;
                    c998050byC2.LIZLLL = null;
                    c998050byC2.LJ = false;
                    c998050byC2.LIZIZ = roomU;
                    if (roomU.getStreamUrl() != null && roomU.getId() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c998050byC2.LIZJ = z2;
                    LiveRequest.Builder builder = new LiveRequest.Builder();
                    String multiStreamData = roomU.getMultiStreamData();
                    if (multiStreamData == null) {
                        multiStreamData = "";
                    }
                    builder.streamData(multiStreamData);
                    builder.getClass();
                    builder.LIZIZ = "";
                    LiveMode streamType = roomU.getStreamType();
                    Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                    builder.LIZJ(C0ZTC.LIZ(streamType));
                    builder.LJIIIIZZ = false;
                    builder.LJI = true;
                    builder.mute(true);
                    c998050byC2.LIZLLL = builder.build();
                }
                C998050byC c998050byC3 = this.i;
                if (c998050byC3 != null && (client = c998050byC3.LIZ.getClient()) != null) {
                    client.mute("GuessLikeLivePreviewPlayer.changeMuteState");
                }
                C998050byC c998050byC4 = this.i;
                if (c998050byC4 != null && c998050byC4.LIZJ && !c998050byC4.LJ && ((room = c998050byC4.LIZIZ) == null || (liveNearbyTVInfo = room.tvInfo) == null || !liveNearbyTVInfo.isIsIdle())) {
                    c998050byC4.LJ = true;
                    LiveRequest liveRequest = c998050byC4.LIZLLL;
                    if (liveRequest != null) {
                        c998050byC4.LIZ.start(liveRequest);
                    }
                }
                super.play(z);
            }
        };
        this.A = guessLikeLivePreviewBasePresent;
        group.add(guessLikeLivePreviewBasePresent);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.liv693", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_LiveComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJ(List<Object> list) {
        if (!this.E) {
            LJJIJLIJ();
        }
        if (C997250bwu.LIZ(getTempModel().LJJJJ())) {
            if (C997250bwu.LIZIZ(getTempModel().LJJJJ())) {
                ViewStub viewStub = this.B;
                if (viewStub != null) {
                    viewStub.setVisibility(0);
                }
                ViewStub viewStub2 = this.C;
                if (viewStub2 != null) {
                    viewStub2.setVisibility(8);
                }
                ViewStub viewStub3 = this.B;
                if (viewStub3 != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), viewStub3.getInflatedId());
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 86));
                    }
                }
                View view = this.D;
                if (view != null) {
                    view.setBackground(getContext().getDrawable(R.drawable.__res_0x7f0849f0));
                }
            } else {
                ViewStub viewStub4 = this.C;
                if (viewStub4 != null) {
                    viewStub4.setVisibility(0);
                }
                ViewStub viewStub5 = this.B;
                if (viewStub5 != null) {
                    viewStub5.setVisibility(8);
                }
                ViewStub viewStub6 = this.C;
                if (viewStub6 != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), viewStub6.getInflatedId());
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 87));
                    }
                }
                View view2 = this.D;
                if (view2 != null) {
                    view2.setBackground(null);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.cwq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.cwq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
        }
        ViewStub viewStub7 = this.B;
        if (viewStub7 != null) {
            viewStub7.setVisibility(8);
        }
        ViewStub viewStub8 = this.C;
        if (viewStub8 != null) {
            viewStub8.setVisibility(8);
        }
        View view3 = this.D;
        if (view3 == null) {
            return;
        }
        view3.setBackground(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveComponentView(Context context, C991430bnW guessLikeContext) {
        super(context, guessLikeContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIFFI(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        super.LJJIFFI(contextState, range);
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = this.A;
        if (guessLikeLivePreviewBasePresent != null) {
            getGuessLikeContext().d.LJI(guessLikeLivePreviewBasePresent, range);
        }
    }
}

package com.ss.android.ugc.aweme.dsp.playpage.playerview.common;

import X.AbstractC2194381Anh;
import X.C03ZF;
import X.C0XNL;
import X.C1335550kkY;
import X.C1341480ku7;
import X.C19883912kE;
import X.C2188241Adn;
import X.C2188411Ae4;
import X.C2189241AfP;
import X.C2190491AhQ;
import X.C2191621AjF;
import X.C2193201Aln;
import X.C2193281Alv;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195781Apx;
import X.InterfaceC1348060l4j;
import X.InterfaceC2193541AmL;
import X.InterfaceC2195991AqI;
import X.RunnableC2194841AoR;
import Y.AConsumerS133S0100000_46;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectScene;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.eventbus.CollectStatusChanged;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class MDMusicInfoView extends FrameLayout {
    public C2194581Ao1 a;
    public InterfaceC2193541AmL b;
    public int c;
    public LinearLayout d;
    public MDMarqueeView e;
    public TextView f;
    public TextView g;
    public ViewGroup h;
    public ViewGroup i;
    public LottieAnimationView j;
    public boolean k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public MDMusicInfoView$collectBtnClick$1$1$1 f9634m;
    public ImageView n;
    public TextView o;
    public ConstraintLayout p;
    public TransmitHandler q;
    public ViewGroup r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC2194841AoR f9635t;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    private final MDMusicFeedGuideUseLunaController getGuideUseLunaController() {
        return (MDMusicFeedGuideUseLunaController) this.s.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        EventBusWrapper.unregister(this);
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDetachedFromWindow();
    }

    public final String getQueueName() {
        C2194521Anv c2194521Anv;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        String strLIZLLL;
        String strLIZLLL2;
        C2189241AfP c2189241AfPLJIIJJI;
        DspPlaylist dspPlaylistLJIILIIL;
        C2189241AfP c2189241AfPLJIIJJI2;
        DspPlaylist dspPlaylistLJIILIIL2;
        C2194581Ao1 c2194581Ao1 = this.a;
        DspPlaylist dspPlaylistLJIILIIL3 = null;
        if (c2194581Ao1 instanceof C2194521Anv) {
            c2194521Anv = (C2194521Anv) c2194581Ao1;
        } else {
            c2194521Anv = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null) {
            abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL();
        } else {
            abstractC2194381AnhLJLLLL = null;
        }
        if (c2194521Anv != null) {
            strLIZLLL = C2193201Aln.LIZLLL(c2194521Anv);
        } else {
            strLIZLLL = null;
        }
        if (TextUtils.isEmpty(strLIZLLL)) {
            if (abstractC2194381AnhLJLLLL != null && (dspPlaylistLJIILIIL2 = abstractC2194381AnhLJLLLL.LJIILIIL()) != null) {
                c2189241AfPLJIIJJI = dspPlaylistLJIILIIL2.LJIIJJI();
            } else {
                c2189241AfPLJIIJJI = null;
            }
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            if (Intrinsics.areEqual(c2189241AfPLJIIJJI, C2189241AfP.LJI)) {
                if (abstractC2194381AnhLJLLLL != null) {
                    dspPlaylistLJIILIIL3 = abstractC2194381AnhLJLLLL.LJIILIIL();
                }
                Intrinsics.checkNotNull(dspPlaylistLJIILIIL3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist");
                return ((SongListPlaylist) dspPlaylistLJIILIIL3).LJIILLIIL;
            }
            if (abstractC2194381AnhLJLLLL == null || (dspPlaylistLJIILIIL = abstractC2194381AnhLJLLLL.LJIILIIL()) == null || (c2189241AfPLJIIJJI2 = dspPlaylistLJIILIIL.LJIIJJI()) == null || (strLIZLLL2 = c2189241AfPLJIIJJI2.LIZIZ) == null) {
                return "";
            }
        } else if (c2194521Anv == null || (strLIZLLL2 = C2193201Aln.LIZLLL(c2194521Anv)) == null) {
            return "";
        }
        return strLIZLLL2;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView$collectBtnClick$1$1$1] */
    public final void LIZ() {
        C2194521Anv c2194521Anv;
        MusicPermission musicPermission;
        InterfaceC2193541AmL interfaceC2193541AmL;
        final C2194521Anv c2194521Anv2;
        WeakReference weakReference;
        MDMusic music;
        PageContext pageContextLJIILIIL;
        MDPageKey mDPageKey;
        InterfaceC2195991AqI interfaceC2195991AqI;
        String id;
        C2194581Ao1 c2194581Ao1 = this.a;
        String mid = null;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null && (musicPermission = c2194521Anv.LJIJJ) != null && Intrinsics.areEqual(musicPermission.getCollectAvailable(), Boolean.TRUE) && (interfaceC2193541AmL = this.b) != null && interfaceC2193541AmL.getPlayListType() != null) {
            C2188411Ae4 c2188411Ae4 = DspScene.Companion;
            CollectScene collectScene = CollectScene.MULTIPLE;
            if (collectScene != null) {
                SecApiImpl.LIZ().reportData("douyin_collect_music");
                C2194581Ao1 c2194581Ao12 = this.a;
                if ((c2194581Ao12 instanceof C2194521Anv) && (c2194521Anv2 = (C2194521Anv) c2194581Ao12) != null) {
                    C2195781Apx c2195781Apx = CollectStatus.Companion;
                    CollectStatus status = c2194521Anv2.LJIILJJIL;
                    if (status == null) {
                        status = CollectStatus.UNCOLLECTED;
                    }
                    c2195781Apx.getClass();
                    Intrinsics.checkNotNullParameter(status, "status");
                    final CollectStatus targetStatus = CollectStatus.UNCOLLECTED;
                    if (status == targetStatus) {
                        targetStatus = CollectStatus.COLLECTED;
                    }
                    LJIIIIZZ(targetStatus);
                    InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
                    if (interfaceC2193541AmL2 != null) {
                        interfaceC2193541AmL2.uO(targetStatus);
                    }
                    InterfaceC2193541AmL interfaceC2193541AmL3 = this.b;
                    if (interfaceC2193541AmL3 != null && interfaceC2193541AmL3.getPlayListType() != null) {
                        this.f9634m = new InterfaceC1348060l4j() { // from class: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView$collectBtnClick$1$1$1
                            @Override // X.InterfaceC1348060l4j
                            public final void onFail() {
                                RxJavaExtensionKt.LIZLLL(new ALambdaS877S0100000_46(this.LIZ, 390));
                            }

                            @Override // X.InterfaceC1348060l4j
                            public final void onSuccess() {
                                CollectStatusChanged collectStatusChanged;
                                MDMusic music2;
                                Integer numValueOf;
                                this.LIZ.LJIIIZ(targetStatus);
                                this.LIZ.LJIIJ(targetStatus);
                                this.LIZ.LIZJ(c2194521Anv2, targetStatus);
                                C2194581Ao1 c2194581Ao13 = this.LIZ.a;
                                Intrinsics.checkNotNull(c2194581Ao13, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                                MDMediaStruct mDMediaStruct = ((C2194521Anv) c2194581Ao13).LIZ;
                                MusicModel musicModelConvertToMusicModel = null;
                                if (mDMediaStruct != null) {
                                    MDMusicInfoView mDMusicInfoView = this.LIZ;
                                    collectStatusChanged = new CollectStatusChanged(mDMediaStruct);
                                    collectStatusChanged.LIZIZ = "SEND_FROM_NATIVE_PLAY_PAGE";
                                    if (mDMusicInfoView != null) {
                                        numValueOf = Integer.valueOf(mDMusicInfoView.hashCode());
                                    } else {
                                        numValueOf = null;
                                    }
                                    collectStatusChanged.LIZ = numValueOf;
                                } else {
                                    collectStatusChanged = null;
                                }
                                EventBusWrapper.post(collectStatusChanged);
                                int statusValue = targetStatus.getStatusValue();
                                C2194581Ao1 c2194581Ao14 = this.LIZ.a;
                                Intrinsics.checkNotNull(c2194581Ao14, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                                MDMediaStruct mDMediaStruct2 = ((C2194521Anv) c2194581Ao14).LIZ;
                                if (mDMediaStruct2 != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                                    musicModelConvertToMusicModel = music2.convertToMusicModel();
                                }
                                C1335550kkY c1335550kkY = new C1335550kkY(statusValue, musicModelConvertToMusicModel);
                                c1335550kkY.LIZJ = String.valueOf(this.LIZ.hashCode());
                                EventBusWrapper.post(c1335550kkY);
                                EventBusWrapper.post(new C1341480ku7());
                            }
                        };
                        MDMusicInfoView$collectBtnClick$1$1$1 mDMusicInfoView$collectBtnClick$1$1$1 = this.f9634m;
                        if (mDMusicInfoView$collectBtnClick$1$1$1 != null) {
                            weakReference = new WeakReference(mDMusicInfoView$collectBtnClick$1$1$1);
                        } else {
                            weakReference = null;
                        }
                        InterfaceC2193541AmL interfaceC2193541AmL4 = this.b;
                        if (interfaceC2193541AmL4 != null && (pageContextLJIILIIL = interfaceC2193541AmL4.LJIILIIL()) != null && (mDPageKey = pageContextLJIILIIL.b) != null && (interfaceC2195991AqI = C2191621AjF.LIZ(mDPageKey).LIZJ) != null) {
                            C2194581Ao1 c2194581Ao13 = this.a;
                            if (c2194581Ao13 != null) {
                                id = c2194581Ao13.getId();
                            } else {
                                id = null;
                            }
                            if (interfaceC2195991AqI.rq0(targetStatus.getStatusValue(), id, weakReference)) {
                                return;
                            }
                        }
                        MDMediaStruct mDMediaStruct = c2194521Anv2.LIZ;
                        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
                            mid = music.getMid();
                        }
                        String str = c2194521Anv2.LJI;
                        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
                        this.l = C19883912kE.LIZ.musicCollect(mid, str, targetStatus.getStatusValue(), collectScene.getValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(this, targetStatus, c2194521Anv2, 17), 61), new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(c2194521Anv2, this, 96), 61));
                    }
                }
            }
        }
    }

    public final String getEnterFrom() {
        String pageName;
        PageContext pageContextLJIILIIL;
        PageContext pageContextLJIILIIL2;
        PageContext pageContextLJIILIIL3;
        PageContext pageContextLJIILIIL4;
        PageContext pageContextLJIILIIL5;
        PageContext pageContextLJIILIIL6;
        PageContext pageContextLJIILIIL7;
        MobParam mobParam;
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        String str = null;
        if (interfaceC2193541AmL != null && (pageContextLJIILIIL7 = interfaceC2193541AmL.LJIILIIL()) != null && (mobParam = pageContextLJIILIIL7.c) != null) {
            pageName = mobParam.getPageName();
        } else {
            pageName = null;
        }
        String strValueOf = String.valueOf(pageName);
        String strLJJLJLI = "playlist_detail";
        if (Intrinsics.areEqual(strValueOf, "playlist_detail")) {
            InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
            if (interfaceC2193541AmL2 != null) {
                pageContextLJIILIIL5 = interfaceC2193541AmL2.LJIILIIL();
            } else {
                pageContextLJIILIIL5 = null;
            }
            String strLJJLJLI2 = MusicLoggerUtil.LJJLJLI(pageContextLJIILIIL5);
            if (!Intrinsics.areEqual(strLJJLJLI2, "my_music")) {
                if (Intrinsics.areEqual(strLJJLJLI2, "others_music")) {
                    strLJJLJLI = "others_playlist_detail";
                } else {
                    InterfaceC2193541AmL interfaceC2193541AmL3 = this.b;
                    if (interfaceC2193541AmL3 != null) {
                        pageContextLJIILIIL6 = interfaceC2193541AmL3.LJIILIIL();
                    } else {
                        pageContextLJIILIIL6 = null;
                    }
                    strLJJLJLI = MusicLoggerUtil.LJJLJLI(pageContextLJIILIIL6);
                }
            }
        } else if (Intrinsics.areEqual(strValueOf, "playlist_collection")) {
            InterfaceC2193541AmL interfaceC2193541AmL4 = this.b;
            if (interfaceC2193541AmL4 != null) {
                pageContextLJIILIIL2 = interfaceC2193541AmL4.LJIILIIL();
            } else {
                pageContextLJIILIIL2 = null;
            }
            String strLJJLJLI3 = MusicLoggerUtil.LJJLJLI(pageContextLJIILIIL2);
            if (Intrinsics.areEqual(strLJJLJLI3, "my_music")) {
                strLJJLJLI = "my_playlist";
            } else if (Intrinsics.areEqual(strLJJLJLI3, "others_music")) {
                strLJJLJLI = "others_playlist";
            } else {
                InterfaceC2193541AmL interfaceC2193541AmL5 = this.b;
                if (interfaceC2193541AmL5 != null) {
                    pageContextLJIILIIL3 = interfaceC2193541AmL5.LJIILIIL();
                } else {
                    pageContextLJIILIIL3 = null;
                }
                strLJJLJLI = MusicLoggerUtil.LJJLJLI(pageContextLJIILIIL3);
            }
        } else {
            InterfaceC2193541AmL interfaceC2193541AmL6 = this.b;
            if (interfaceC2193541AmL6 != null) {
                pageContextLJIILIIL = interfaceC2193541AmL6.LJIILIIL();
            } else {
                pageContextLJIILIIL = null;
            }
            strLJJLJLI = MusicLoggerUtil.LJJLJLI(pageContextLJIILIIL);
        }
        if (Intrinsics.areEqual(strLJJLJLI, "")) {
            InterfaceC2193541AmL interfaceC2193541AmL7 = this.b;
            if (interfaceC2193541AmL7 != null && (pageContextLJIILIIL4 = interfaceC2193541AmL7.LJIILIIL()) != null) {
                str = pageContextLJIILIIL4.a;
            }
            return String.valueOf(str);
        }
        return strLJJLJLI;
    }

    public void setPageIndex(int i) {
        this.c = i;
    }

    public final void LJIIJ(CollectStatus collectStatus) {
        C2194521Anv c2194521Anv;
        C2194581Ao1 c2194581Ao1 = this.a;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            c2194521Anv.LIZIZ(collectStatus);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String str) {
        Object second;
        Context context = getContext();
        C2194581Ao1 c2194581Ao1 = this.a;
        if (!(c2194581Ao1 instanceof C2194521Anv)) {
            c2194581Ao1 = null;
        }
        Pair pair = new Pair(context, c2194581Ao1);
        Object first = pair.getFirst();
        if (first != null && (second = pair.getSecond()) != null) {
            C2190491AhQ.LIZ((Context) first, CollectionsKt__CollectionsKt.arrayListOf(second), this.b, str, getQueueName(), null, null, false, null);
        }
    }

    public final void LIZLLL(C2194581Ao1 c2194581Ao1) {
        float f = 0.0f;
        int i = R.string.__res_0x7f11573f;
        if (c2194581Ao1 != null) {
            boolean zLIZ = ((C2194521Anv) c2194581Ao1).LIZ();
            this.k = zLIZ;
            if (zLIZ) {
                f = 0.65f;
                i = R.string.__res_0x7f1156ed;
            }
        }
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.setMinAndMaxProgress(f, f);
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(i));
        }
    }

    public final boolean LJ(C2194521Anv c2194521Anv) {
        String id;
        int i;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
            id = current.getId();
        } else {
            id = null;
        }
        if (!Intrinsics.areEqual(id, c2194521Anv.getId()) || (((i = this.c) != -1 && i != 1) || ((interfaceC2193541AmL = this.b) != null && !interfaceC2193541AmL.oh()))) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ(CollectStatus collectStatus) {
        float f;
        int i;
        boolean z;
        CollectStatus collectStatus2 = CollectStatus.COLLECTED;
        float f2 = 0.65f;
        if (collectStatus == collectStatus2) {
            i = R.string.__res_0x7f1156ed;
            f = 0.65f;
            f2 = 0.0f;
        } else {
            f = 1.0f;
            i = R.string.__res_0x7f11573f;
        }
        if (collectStatus == collectStatus2) {
            z = true;
        } else {
            z = false;
        }
        if (this.k == z) {
            return;
        }
        this.k = z;
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.setMinAndMaxProgress(f2, f);
            lottieAnimationView.playAnimation();
            lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(i));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.MDMusicInfoView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_MDMusicInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(Boolean bool) {
        C2194521Anv c2194521Anv;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C2194581Ao1 c2194581Ao1 = this.a;
            if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
                MDMusicFeedGuideUseLunaController guideUseLunaController = getGuideUseLunaController();
                View view = guideUseLunaController.LJI;
                if (view != null) {
                    view.setVisibility(8);
                }
                guideUseLunaController.LIZIZ(false);
                QmiHandler.removeCallbacksAndMessages2(guideUseLunaController.LIZLLL, null);
                MusicDiversion musicDiversion = c2194521Anv.getMusicDiversion();
                if (musicDiversion != null && musicDiversion.getLunaSongId() != null) {
                    getGuideUseLunaController().LJII(c2194521Anv, LJ(c2194521Anv));
                }
            }
        }
    }

    public final void LJIIIZ(CollectStatus collectStatus) {
        C2194521Anv c2194521Anv;
        MusicPermission musicPermission;
        C2194581Ao1 c2194581Ao1 = this.a;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null && (musicPermission = c2194521Anv.LJIJJ) != null && Intrinsics.areEqual(musicPermission.getCollectAvailable(), Boolean.TRUE) && collectStatus == CollectStatus.COLLECTED) {
            ConstraintLayout constraintLayout = this.p;
            if (constraintLayout != null && constraintLayout.getVisibility() == 8) {
                LJI("favourite", getQueueName());
                ConstraintLayout constraintLayout2 = this.p;
                Intrinsics.checkNotNull(constraintLayout2, "null cannot be cast to non-null type android.view.View");
                constraintLayout2.setAlpha(0.0f);
                constraintLayout2.setVisibility(0);
                C03ZF.LIZ(constraintLayout2, false, 250L, false, Float.valueOf(1.0f), null, 16);
            }
            TransmitHandler transmitHandler = this.q;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            TransmitHandler transmitHandler2 = this.q;
            if (transmitHandler2 != null) {
                transmitHandler2.postDelayed(this.f9635t, 5000L);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectStatusChanged(CollectStatusChanged collectStatusChanged) {
        boolean z;
        String id;
        if (collectStatusChanged != null) {
            if (Intrinsics.areEqual(collectStatusChanged.LIZIZ, "SEND_FROM_NATIVE_PLAY_PAGE") && Intrinsics.areEqual(collectStatusChanged.LIZ, Integer.valueOf(hashCode()))) {
                z = true;
            } else {
                z = false;
            }
            Object value = collectStatusChanged.LJ.getValue();
            C2194581Ao1 c2194581Ao1 = this.a;
            if (c2194581Ao1 != null) {
                id = c2194581Ao1.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(value, id) && !z) {
                LJIIJ(collectStatusChanged.LIZIZ());
                LIZLLL(this.a);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        MusicModel musicModel;
        C2194521Anv c2194521Anv;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        Music music2;
        CollectStatus collectStatus;
        String str = null;
        if (c1335550kkY != null) {
            str = c1335550kkY.LIZJ;
        }
        if (!Intrinsics.areEqual(str, String.valueOf(hashCode())) && c1335550kkY != null && (musicModel = c1335550kkY.LIZIZ) != null) {
            C2194581Ao1 c2194581Ao1 = this.a;
            if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null && (mDMediaStruct = c2194521Anv.LIZ) != null && (music = mDMediaStruct.getMusic()) != null && music.getId() == musicModel.getId() && (music2 = musicModel.getMusic()) != null) {
                int collectStatus2 = music2.getCollectStatus();
                CollectStatus collectStatus3 = c2194521Anv.LJIILJJIL;
                if (collectStatus3 != null && collectStatus3.getStatusValue() == collectStatus2) {
                    return;
                }
                CollectStatus.Companion.getClass();
                if (collectStatus2 == 0) {
                    collectStatus = CollectStatus.UNCOLLECTED;
                } else {
                    collectStatus = CollectStatus.COLLECTED;
                }
                if (collectStatus == null) {
                    return;
                }
                LJIIIIZZ(collectStatus);
                LJIIJ(collectStatus);
            }
        }
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.b = playPage;
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cvb);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ek_res_0x7f0aac1c);
        this.p = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_y_res_0x7f0acaa7);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MDMusicInfoView_initToastView_mHandler");
        this.q = transmitHandler;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gkl);
        this.r = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView$initToastView$1
                /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00bc  */
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void doClick(android.view.View r9) {
                    /*
                        r8 = this;
                        com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView r3 = r8.a
                        java.lang.String r2 = r3.getEnterFrom()
                        com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView r0 = r8.a
                        java.lang.String r1 = r0.getQueueName()
                        X.1Ao1 r7 = r3.a
                        boolean r0 = r7 instanceof X.C2194521Anv
                        r4 = 0
                        if (r0 == 0) goto L75
                        X.1Anv r7 = (X.C2194521Anv) r7
                        if (r7 == 0) goto L75
                        java.lang.String r0 = "enterFrom"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        java.lang.String r0 = "queueName"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        java.lang.String r0 = "enter_from"
                        r3.appendParam(r0, r2)
                        java.lang.String r0 = "queue_name"
                        r3.appendParam(r0, r1)
                        boolean r6 = r7 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
                        java.lang.String r5 = "Src is Dsp, but Dsp original src is null"
                        java.lang.String r2 = "Src is luna, but luna src is null"
                        if (r6 == 0) goto Ld8
                        r0 = r7
                        com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
                        r0.getLunaOriginData()
                        java.lang.String r1 = X.C2193201Aln.LIZJ(r7)
                        if (r1 != 0) goto L47
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2)
                    L46:
                        r1 = r4
                    L47:
                        java.lang.String r0 = "music_id"
                        r3.appendParam(r0, r1)
                        if (r6 == 0) goto Lbc
                        r0 = r7
                        com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
                        r0.getLunaOriginData()
                        java.lang.String r0 = X.C2193201Aln.LIZ(r7)
                        if (r0 != 0) goto Lba
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2)
                    L5d:
                        java.lang.String r0 = "meta_song_id"
                        r3.appendParam(r0, r4)
                        java.util.Map r1 = r3.builder()
                        java.lang.String r0 = "click_dsp_more"
                        java.lang.String r2 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
                        java.lang.String r3 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
                        java.lang.String r4 = "logClickDspMore"
                        java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Ljava/lang/String;Ljava/lang/String;)V"
                        java.lang.String r6 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
                    L75:
                        X.0Kzx r4 = new X.0Kzx
                        com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView r0 = r8.a
                        android.content.Context r1 = r0.getContext()
                        java.lang.String r0 = "getContext(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        r4.<init>(r1)
                        X.08VJ r3 = new X.08VJ
                        kotlin.jvm.internal.ALambdaS877S0100000_46 r2 = new kotlin.jvm.internal.ALambdaS877S0100000_46
                        com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView r1 = r8.a
                        r0 = 392(0x188, float:5.5E-43)
                        r2.<init>(r1, r0)
                        java.lang.String r0 = "添加到歌单"
                        r3.<init>(r0, r2)
                        r4.LIZ(r3)
                        r0 = 244(0xf4, float:3.42E-43)
                        kotlin.jvm.internal.AFLambdaS344S0000000_46 r1 = kotlin.jvm.internal.AFLambdaS344S0000000_46.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS344S0000000_46 r1 = (kotlin.jvm.internal.AFLambdaS344S0000000_46) r1
                        java.lang.String r0 = "取消"
                        r4.LIZLLL = r0
                        r4.LJ = r1
                        r0 = 2131886869(0x7f120315, float:1.940833E38)
                        r4.LIZIZ = r0
                        r4.LIZIZ()
                        com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView r2 = r8.a
                        java.lang.String r1 = r2.getQueueName()
                        java.lang.String r0 = "dsp_more"
                        r2.LJI(r0, r1)
                        return
                    Lba:
                        r4 = r0
                        goto L5d
                    Lbc:
                        com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r7.LIZ
                        if (r0 == 0) goto Lce
                        com.ss.android.ugc.aweme.musicdsp.SongInfo r0 = r0.getSongInfo()
                        if (r0 == 0) goto Lce
                        java.lang.String r0 = r0.getSongId()
                        if (r0 == 0) goto Lce
                        r4 = r0
                        goto L5d
                    Lce:
                        boolean r0 = r7.getReallyPlayable()
                        if (r0 == 0) goto L5d
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)
                        goto L5d
                    Ld8:
                        com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r7.LIZ
                        if (r0 == 0) goto Le2
                        java.lang.String r1 = X.C2193201Aln.LIZIZ(r0)
                        if (r1 != 0) goto L47
                    Le2:
                        boolean r0 = r7.getReallyPlayable()
                        if (r0 == 0) goto L46
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)
                        goto L46
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView$initToastView$1.doClick(android.view.View):void");
                }
            });
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new DebounceOnClickListener() { // from class: X.1Aok
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    MDMusicInfoView mDMusicInfoView = this.a;
                    mDMusicInfoView.LJFF(mDMusicInfoView.getEnterFrom(), this.a.getQueueName(), "favourite");
                    this.a.LIZIZ("favourite");
                }
            });
        }
    }

    public void setDataSource(C2194581Ao1 c2194581Ao1) {
        C2194521Anv c2194521Anv;
        CharSequence text;
        boolean z;
        MDMusic music;
        MusicPermission permission;
        String collectionSucceedToastString;
        PageContext pageContextLJIILIIL;
        PageParam pageParam;
        String id;
        String id2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        MDMusic music2;
        MusicPermission permission2;
        MDMusic music3;
        MusicPermission permission3;
        String id3;
        int i;
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null) {
            interfaceC2193541AmL.LJIILIIL();
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        TransmitHandler transmitHandler = this.q;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_c_res_0x7f0a9188);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (c2194581Ao1 == null) {
                i = 8;
            } else {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        C2194581Ao1 c2194581Ao12 = this.a;
        if (c2194581Ao12 != null) {
            String id4 = c2194581Ao12.getId();
            if (c2194581Ao1 != null) {
                id3 = c2194581Ao1.getId();
            } else {
                id3 = null;
            }
            if (Intrinsics.areEqual(id4, id3)) {
                return;
            }
        }
        this.a = c2194581Ao1;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
            if (mDMediaStruct != null && (music3 = mDMediaStruct.getMusic()) != null && (permission3 = music3.getPermission()) != null && Intrinsics.areEqual(permission3.getShareEnable(), Boolean.TRUE)) {
                ViewGroup viewGroup = this.h;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            } else {
                ViewGroup viewGroup2 = this.h;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
            MDMediaStruct mDMediaStruct2 = c2194521Anv.LIZ;
            if (mDMediaStruct2 != null && (music2 = mDMediaStruct2.getMusic()) != null && (permission2 = music2.getPermission()) != null && Intrinsics.areEqual(permission2.getCollectAvailable(), Boolean.TRUE)) {
                ViewGroup viewGroup3 = this.i;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
            } else {
                ViewGroup viewGroup4 = this.i;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
            }
            MDMarqueeView mDMarqueeView = this.e;
            if (mDMarqueeView != null) {
                mDMarqueeView.setText(c2194521Anv.getSongName());
            }
            MDMarqueeView mDMarqueeView2 = this.e;
            if (mDMarqueeView2 != null) {
                C2194581Ao1 c2194581Ao13 = this.a;
                if (c2194581Ao13 != null) {
                    id = c2194581Ao13.getId();
                } else {
                    id = null;
                }
                InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
                if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
                    id2 = current.getId();
                } else {
                    id2 = null;
                }
                mDMarqueeView2.setMarqueeEnable(Intrinsics.areEqual(id, id2));
            }
            String str = c2194521Anv.LIZLLL;
            if (!Intrinsics.areEqual(str, "4") && !Intrinsics.areEqual(str, "3")) {
                MDMarqueeView mDMarqueeView3 = this.e;
                if (mDMarqueeView3 != null) {
                    mDMarqueeView3.setTextSize(UIUtils.sp2px(getContext(), 18.0f));
                }
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextSize(14.0f);
                }
            } else {
                MDMarqueeView mDMarqueeView4 = this.e;
                if (mDMarqueeView4 != null) {
                    mDMarqueeView4.setTextSize(UIUtils.sp2px(getContext(), 22.0f));
                }
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setTextSize(15.0f);
                }
            }
            boolean zLIZ = C2188241Adn.LIZ(c2194521Anv);
            ConstraintLayout constraintLayout2 = this.p;
            if (constraintLayout2 != null) {
                if (zLIZ) {
                    TextView textView3 = this.o;
                    if (textView3 != null) {
                        InterfaceC2193541AmL interfaceC2193541AmL3 = this.b;
                        if (interfaceC2193541AmL3 != null && (pageContextLJIILIIL = interfaceC2193541AmL3.LJIILIIL()) != null && (pageParam = pageContextLJIILIIL.d) != null) {
                            collectionSucceedToastString = pageParam.getCollectionSucceedToastString();
                        } else {
                            collectionSucceedToastString = null;
                        }
                        textView3.setText(collectionSucceedToastString);
                    }
                    ImageView imageView = this.n;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    constraintLayout2.setClickable(true);
                    ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.leftMargin = (int) UIUtils.dip2Px(getContext(), 62.0f);
                    layoutParams2.rightMargin = (int) UIUtils.dip2Px(getContext(), 78.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
                } else {
                    TextView textView4 = this.o;
                    if (textView4 != null) {
                        textView4.setText(getResources().getText(R.string.__res_0x7f115fb7));
                    }
                    ImageView imageView2 = this.n;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    constraintLayout2.setClickable(false);
                    ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    layoutParams4.leftMargin = (int) UIUtils.dip2Px(getContext(), 120.0f);
                    layoutParams4.rightMargin = (int) UIUtils.dip2Px(getContext(), 132.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams4);
                }
            }
            ViewGroup viewGroup5 = this.r;
            if (viewGroup5 != null) {
                if (C2188241Adn.LIZ(c2194521Anv)) {
                    MDMediaStruct mDMediaStruct3 = c2194521Anv.LIZ;
                    if (mDMediaStruct3 != null && (music = mDMediaStruct3.getMusic()) != null && (permission = music.getPermission()) != null && Intrinsics.areEqual(permission.getPlaylistAvailable(), Boolean.TRUE) && !C2193281Alv.LIZJ(c2194521Anv)) {
                        ViewGroup viewGroup6 = this.r;
                        if (viewGroup6 != null) {
                            viewGroup6.setVisibility(0);
                        }
                    } else {
                        ViewGroup viewGroup7 = this.r;
                        if (viewGroup7 != null) {
                            viewGroup7.setVisibility(8);
                        }
                    }
                } else {
                    viewGroup5.setVisibility(8);
                }
            }
            String str2 = c2194521Anv.LIZLLL;
            String str3 = "";
            if (!Intrinsics.areEqual(str2, "4") && !Intrinsics.areEqual(str2, "3")) {
                String str4 = c2194521Anv.LJIIIIZZ;
                if (str4 != null) {
                    str3 = str4;
                }
                if (str3.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextView textView5 = this.f;
                    if (textView5 != null) {
                        String string = getContext().getString(R.string.__res_0x7f115769);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str5 = String.format(string, Arrays.copyOf(new Object[]{str3}, 1));
                        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                        textView5.setText(str5);
                    }
                    TextView textView6 = this.f;
                    if (textView6 != null) {
                        textView6.setVisibility(0);
                    }
                } else {
                    TextView textView7 = this.f;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                }
                String str6 = c2194521Anv.LJIIJ;
                if (str6 != null) {
                    TextView textView8 = this.g;
                    if (textView8 != null) {
                        String string2 = getContext().getString(R.string.__res_0x7f115777);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String str7 = String.format(string2, Arrays.copyOf(new Object[]{str6}, 1));
                        Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                        textView8.setText(str7);
                    }
                    TextView textView9 = this.g;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                    }
                } else {
                    TextView textView10 = this.g;
                    if (textView10 != null) {
                        textView10.setVisibility(8);
                    }
                }
            } else {
                String str8 = c2194521Anv.LJIIIIZZ;
                if (str8 != null) {
                    str3 = str8;
                }
                if (str3.length() > 0) {
                    TextView textView11 = this.f;
                    if (textView11 != null) {
                        textView11.setText(str3);
                    }
                    TextView textView12 = this.f;
                    if (textView12 != null) {
                        textView12.setVisibility(0);
                    }
                } else {
                    TextView textView13 = this.f;
                    if (textView13 != null) {
                        textView13.setVisibility(8);
                    }
                }
                TextView textView14 = this.g;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
            }
            LinearLayout linearLayout = this.d;
            if (linearLayout != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2194521Anv.getSongName());
                sb.append(' ');
                TextView textView15 = this.f;
                if (textView15 != null) {
                    text = textView15.getText();
                } else {
                    text = null;
                }
                sb.append((Object) text);
                linearLayout.setContentDescription(StringBuilderCache.release(sb));
            }
            MDMusicFeedGuideUseLunaController guideUseLunaController = getGuideUseLunaController();
            View view = guideUseLunaController.LJI;
            if (view != null) {
                view.setVisibility(8);
            }
            guideUseLunaController.LIZIZ(false);
            QmiHandler.removeCallbacksAndMessages2(guideUseLunaController.LIZLLL, null);
            MusicDiversion musicDiversion = c2194521Anv.getMusicDiversion();
            if (musicDiversion != null && musicDiversion.getLunaSongId() != null) {
                getGuideUseLunaController().LJII(c2194521Anv, LJ(c2194521Anv));
            }
        }
        LIZLLL(c2194581Ao1);
    }

    public final void LIZJ(C2194521Anv c2194521Anv, CollectStatus collectStatus) {
        InterfaceC2193541AmL interfaceC2193541AmL = this.b;
        if (interfaceC2193541AmL != null && interfaceC2193541AmL.getPlayListType() != null) {
            PageContext pageContextLJIILIIL = null;
            if (collectStatus == CollectStatus.COLLECTED) {
                InterfaceC2193541AmL interfaceC2193541AmL2 = this.b;
                if (interfaceC2193541AmL2 != null) {
                    pageContextLJIILIIL = interfaceC2193541AmL2.LJIILIIL();
                }
                MusicLoggerUtil.LJJI(c2194521Anv, pageContextLJIILIIL);
                return;
            }
            if (collectStatus != CollectStatus.UNCOLLECTED) {
                return;
            }
            InterfaceC2193541AmL interfaceC2193541AmL3 = this.b;
            if (interfaceC2193541AmL3 != null) {
                pageContextLJIILIIL = interfaceC2193541AmL3.LJIILIIL();
            }
            MusicLoggerUtil.LJIL(c2194521Anv, pageContextLJIILIIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080 A[PHI: r0
      0x0080: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v16 java.lang.String) binds: [B:26:0x0074, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            X.1Ao1 r5 = r8.a
            boolean r0 = r5 instanceof X.C2194521Anv
            r3 = 0
            if (r0 == 0) goto L65
            X.1Anv r5 = (X.C2194521Anv) r5
            if (r5 == 0) goto L65
            boolean r0 = X.C2188241Adn.LIZ(r5)
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "queue_name"
            r2.appendParam(r0, r10)
            boolean r7 = r5 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            java.lang.String r6 = "Src is Dsp, but Dsp original src is null"
            java.lang.String r4 = "Src is luna, but luna src is null"
            if (r7 == 0) goto L82
            r0 = r5
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r1 = X.C2193201Aln.LIZJ(r5)
            if (r1 != 0) goto L37
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L36:
            r1 = r3
        L37:
            java.lang.String r0 = "music_id"
            r2.appendParam(r0, r1)
            if (r7 == 0) goto L66
            r0 = r5
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r0 = X.C2193201Aln.LIZ(r5)
            if (r0 != 0) goto L80
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        L4d:
            java.lang.String r0 = "meta_song_id"
            r2.appendParam(r0, r3)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "show_add_to_playlist"
            java.lang.String r2 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r3 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r4 = "logShowAddToPlaylist"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        L65:
            return
        L66:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r5.LIZ
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.musicdsp.SongInfo r0 = r0.getSongInfo()
            if (r0 == 0) goto L76
            java.lang.String r0 = r0.getSongId()
            if (r0 != 0) goto L80
        L76:
            boolean r0 = r5.getReallyPlayable()
            if (r0 == 0) goto L4d
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6)
            goto L4d
        L80:
            r3 = r0
            goto L4d
        L82:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r5.LIZ
            if (r0 == 0) goto L8c
            java.lang.String r1 = X.C2193201Aln.LIZIZ(r0)
            if (r1 != 0) goto L37
        L8c:
            boolean r0 = r5.getReallyPlayable()
            if (r0 == 0) goto L36
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView.LJI(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1AoR] */
    public MDMusicInfoView(final Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 391));
        this.f9635t = new Runnable() { // from class: X.1AoR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConstraintLayout constraintLayout = this.a.p;
                if (constraintLayout != null) {
                    C03ZF.LIZ(constraintLayout, true, 250L, true, Float.valueOf(0.0f), null, 16);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d245c, this, true);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lub);
        this.e = (MDMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yo8);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yc9);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ee_res_0x7f0ac55b);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x4g);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d6l);
        this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d6k);
        MDMarqueeView mDMarqueeView = this.e;
        if (mDMarqueeView != null) {
            mDMarqueeView.setMarqueeRepeatCount(0);
        }
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.1Aol
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LottieAnimationView lottieAnimationView2 = this.a.j;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.pauseAnimation();
                    }
                }
            });
        }
        LottieAnimationView lottieAnimationView2 = this.j;
        if (lottieAnimationView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView2, new DebounceOnClickListener() { // from class: X.1AoM
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    if (!AccountProxyService.userService().isLogin()) {
                        Context context2 = context;
                        final MDMusicInfoView mDMusicInfoView = this;
                        AccountProxyService.showLogin(context2, "dsp", "minibar_collect", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Aov
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                mDMusicInfoView.LIZ();
                            }
                        });
                    } else {
                        this.LIZ();
                    }
                    this.getClass();
                    C559490LqC.LIZIZ(30L);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1000L);
                }
            });
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new DebounceOnClickListener() { // from class: X.1Aom
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    InterfaceC2193541AmL interfaceC2193541AmL;
                    MDMusicInfoView mDMusicInfoView = this.a;
                    C2194581Ao1 c2194581Ao1 = mDMusicInfoView.a;
                    if (c2194581Ao1 != null && (interfaceC2193541AmL = mDMusicInfoView.b) != null) {
                        interfaceC2193541AmL.Ia(c2194581Ao1);
                    }
                }
            });
        }
        MDMusicFeedGuideUseLunaController guideUseLunaController = getGuideUseLunaController();
        guideUseLunaController.getClass();
        guideUseLunaController.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lub);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pjn);
        guideUseLunaController.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, guideUseLunaController.LJIJ);
        }
        View view = guideUseLunaController.LJI;
        if (view != null) {
            view.setVisibility(8);
        }
        guideUseLunaController.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2et_res_0x7f0ab8ca);
        guideUseLunaController.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2es_res_0x7f0ab8c9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wb2);
        guideUseLunaController.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m46);
        guideUseLunaController.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, guideUseLunaController.LJIJ);
        }
        guideUseLunaController.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ew_res_0x7f0ab8cd);
        guideUseLunaController.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ev_res_0x7f0ab8cc);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2eu_res_0x7f0ab8cb);
        guideUseLunaController.LJIILIIL = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, guideUseLunaController.LJIJ);
        }
        TextView textView2 = guideUseLunaController.LJII;
        if (textView2 != null) {
            String strLIZIZ = guideUseLunaController.LIZ().LIZIZ();
            textView2.setText(strLIZIZ == null ? "汽水音乐" : strLIZIZ);
        }
        TextView textView3 = guideUseLunaController.LJIIIIZZ;
        if (textView3 != null) {
            String strLIZ = guideUseLunaController.LIZ().LIZ();
            textView3.setText(strLIZ == null ? "去听完整版" : strLIZ);
        }
        TextView textView4 = guideUseLunaController.LJIIJJI;
        if (textView4 != null) {
            String strLJII = guideUseLunaController.LIZ().LJII();
            textView4.setText(strLJII != null ? strLJII : "汽水音乐");
        }
        TextView textView5 = guideUseLunaController.LJIIL;
        if (textView5 != null) {
            String strLJI = guideUseLunaController.LIZ().LJI();
            textView5.setText(strLJI == null ? "抖音官方出品" : strLJI);
        }
        guideUseLunaController.LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0097 A[PHI: r0
      0x0097: PHI (r0v14 java.lang.String) = (r0v13 java.lang.String), (r0v20 java.lang.String) binds: [B:30:0x008b, B:21:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            X.1Ao1 r4 = r8.a
            boolean r0 = r4 instanceof X.C2194521Anv
            r3 = 0
            if (r0 == 0) goto L7c
            X.1Anv r4 = (X.C2194521Anv) r4
            if (r4 == 0) goto L7c
            X.1AmL r0 = r8.b
            if (r0 == 0) goto L12
            r0.LJIILIIL()
        L12:
            X.1AmL r0 = r8.b
            if (r0 == 0) goto L19
            r0.getPlayListType()
        L19:
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "queueName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "queue_name"
            r2.appendParam(r0, r10)
            boolean r7 = r4 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            java.lang.String r6 = "Src is Dsp, but Dsp original src is null"
            java.lang.String r5 = "Src is luna, but luna src is null"
            if (r7 == 0) goto L99
            r0 = r4
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r1 = X.C2193201Aln.LIZJ(r4)
            if (r1 != 0) goto L49
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)
        L48:
            r1 = r3
        L49:
            java.lang.String r0 = "music_id"
            r2.appendParam(r0, r1)
            if (r7 == 0) goto L7d
            r0 = r4
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r0 = X.C2193201Aln.LIZ(r4)
            if (r0 != 0) goto L97
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)
        L5f:
            java.lang.String r0 = "meta_song_id"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r11)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "click_add_to_playlist"
            java.lang.String r2 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r3 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r4 = "logClickAddToPlaylist"
            java.lang.String r5 = "(Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/api/PlaylistType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        L7c:
            return
        L7d:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r4.LIZ
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.musicdsp.SongInfo r0 = r0.getSongInfo()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.getSongId()
            if (r0 != 0) goto L97
        L8d:
            boolean r0 = r4.getReallyPlayable()
            if (r0 == 0) goto L5f
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6)
            goto L5f
        L97:
            r3 = r0
            goto L5f
        L99:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r4.LIZ
            if (r0 == 0) goto La3
            java.lang.String r1 = X.C2193201Aln.LIZIZ(r0)
            if (r1 != 0) goto L49
        La3:
            boolean r0 = r4.getReallyPlayable()
            if (r0 == 0) goto L48
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6)
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView.LJFF(java.lang.String, java.lang.String, java.lang.String):void");
    }
}

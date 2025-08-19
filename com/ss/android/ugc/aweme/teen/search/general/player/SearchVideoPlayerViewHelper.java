package com.ss.android.ugc.aweme.teen.search.general.player;

import X.AbstractC1309890k5A;
import X.C09BC;
import X.C1305840jyd;
import X.C1309640k4l;
import X.C1309860k57;
import X.C1309900k5B;
import X.C1309970k5I;
import X.C1310000k5L;
import X.C1310040k5P;
import X.C1310450k64;
import X.C1318760kJT;
import X.C2203208dP;
import X.C2224908gu;
import X.C2227308hI;
import X.InterfaceC1308480k2t;
import X.InterfaceC1309980k5J;
import X.InterfaceC20091213cZ;
import X.InterfaceC835210Wiq;
import Y.ATListenerS0S0433002_20;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.player.ab.abs.TeenPlayerEnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenPlayerImpl;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenVideoPlayerManager;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.search.general.SearchGeneralUtils;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class SearchVideoPlayerViewHelper extends AbstractC1309890k5A<Aweme> implements Observer<C09BC>, WeakHandler.IHandler, InterfaceC1309980k5J, InterfaceC20091213cZ {
    public final Lazy d;
    public boolean e;
    public Aweme f;
    public Integer g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public TeenVideoPlayerManager k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f13014m;
    public final C1309860k57 n;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public void LIZ() {
    }

    public abstract SmartImageView LJIIIIZZ();

    public abstract LongPressLayout LJIIJJI();

    public abstract FrameLayout LJIIL();

    public void LJIILL(LongPressLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJIILLIIL(MotionEvent motionEvent) {
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    public final C1318760kJT LJIIIZ() {
        return (C1318760kJT) this.d.getValue();
    }

    public final TeenSharedVideoStateVM LJIILIIL() {
        return (TeenSharedVideoStateVM) this.j.getValue();
    }

    public final C1305840jyd LJIILJJIL() {
        return (C1305840jyd) this.i.getValue();
    }

    @Override // X.InterfaceC1309980k5J
    public final void LLILL() {
        C1310040k5P.LIZ("SearchVideoPlayerViewHelper", "onAllVideoStop");
        LJJ();
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        FrameLayout frameLayoutLJIIL = LJIIL();
        if (frameLayoutLJIIL == null) {
            return new FrameLayout(this.a.getContext());
        }
        return frameLayoutLJIIL;
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public void LIZJ() {
        String aid;
        C1309970k5I c1309970k5IYk1;
        LJIJJ();
        Aweme aweme = this.f;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            TeenVideoPlayerManager teenVideoPlayerManager = this.k;
            if (teenVideoPlayerManager != null) {
                teenVideoPlayerManager.LJIIJ(this.n);
            }
            TeenVideoPlayerManager teenVideoPlayerManager2 = this.k;
            if (teenVideoPlayerManager2 != null) {
                teenVideoPlayerManager2.g = false;
                teenVideoPlayerManager2.h = false;
                teenVideoPlayerManager2.i = false;
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILIIL = LJIILIIL();
            if (teenSharedVideoStateVMLJIILIIL != null && (c1309970k5IYk1 = teenSharedVideoStateVMLJIILIIL.Yk1()) != null) {
                c1309970k5IYk1.LIZ.remove(aid);
            }
            this.e = false;
            FrameLayout frameLayoutLJIIL = LJIIL();
            if (frameLayoutLJIIL != null) {
                frameLayoutLJIIL.setKeepScreenOn(false);
            }
        }
    }

    public final String LJIIJ() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid: ");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(";playingStatus:");
        sb.append(this.l);
        sb.append("; pos: ");
        sb.append(this.g);
        sb.append("; subPosition: ");
        sb.append(this.h);
        return StringBuilderCache.release(sb);
    }

    public final boolean LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPlaying, ");
        sb.append(LJIIJ());
        C1310040k5P.LIZ("SearchVideoPlayerViewHelper", StringBuilderCache.release(sb));
        if (this.l == 2) {
            return true;
        }
        return false;
    }

    public final void LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPause syncPauseStatus ");
        sb.append(LJIIJ());
        C1310040k5P.LIZ("SearchVideoPlayerViewHelper", StringBuilderCache.release(sb));
        C1318760kJT c1318760kJTLJIIIZ = LJIIIZ();
        if (c1318760kJTLJIIIZ != null) {
            c1318760kJTLJIIIZ.bl1(null, "general_search_on_try_pause");
        }
        this.l = 3;
        FrameLayout frameLayoutLJIIL = LJIIL();
        if (frameLayoutLJIIL != null) {
            frameLayoutLJIIL.setKeepScreenOn(false);
        }
    }

    public final void LJJ() {
        if (!LJIIZILJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPause pause ");
        sb.append(LJIIJ());
        C1310040k5P.LIZ("SearchVideoPlayerViewHelper", StringBuilderCache.release(sb));
        TeenVideoPlayerManager teenVideoPlayerManager = this.k;
        if (teenVideoPlayerManager != null) {
            teenVideoPlayerManager.LJIIIIZZ();
        }
        TeenVideoPlayerManager teenVideoPlayerManager2 = this.k;
        if (teenVideoPlayerManager2 != null) {
            teenVideoPlayerManager2.LJIIJ(this.n);
        }
        LJIJJLI();
    }

    public final void LJIJJ() {
        Video video;
        UrlModel originCover;
        SmartImageView smartImageViewLJIIIIZZ = LJIIIIZZ();
        if (smartImageViewLJIIIIZZ != null) {
            UiExtKt.LJJIFFI(smartImageViewLJIIIIZZ, true);
        }
        Aweme aweme = this.f;
        String uri = null;
        if (aweme != null) {
            video = aweme.getVideo();
        } else {
            video = null;
        }
        SmartImageView smartImageViewLJIIIIZZ2 = LJIIIIZZ();
        if (smartImageViewLJIIIIZZ2 != null) {
            if (video != null) {
                originCover = video.getOriginCover();
            } else {
                originCover = null;
            }
            boolean z = false;
            if (originCover != null && originCover.getUrlList() != null) {
                List<String> urlList = originCover.getUrlList();
                Intrinsics.checkNotNull(urlList);
                z = !urlList.isEmpty();
            }
            if (z) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(originCover));
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085d99);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f085d99;
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TeenSearchGeneralViewHolder");
                if (originCover != null) {
                    uri = originCover.getUri();
                }
                sb.append(uri);
                lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
                lightenImageRequestBuilderLoad.resize(smartImageViewLJIIIIZZ2.getWidth(), smartImageViewLJIIIIZZ2.getHeight());
                lightenImageRequestBuilderLoad.into(smartImageViewLJIIIIZZ2);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            smartImageViewLJIIIIZZ2.setBackgroundResource(R.drawable.__res_0x7f085d99);
        }
    }

    public final void LJIL() {
        Integer num;
        MutableLiveData<Aweme> mutableLiveData;
        Aweme value;
        MutableLiveData<Aweme> mutableLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncVideoViewModel ");
        sb.append(LJIIJ());
        C1310040k5P.LIZ("SearchVideoPlayerViewHelper", StringBuilderCache.release(sb));
        C1305840jyd c1305840jydLJIILJJIL = LJIILJJIL();
        if (c1305840jydLJIILJJIL != null) {
            C1305840jyd c1305840jydLJIILJJIL2 = LJIILJJIL();
            if (c1305840jydLJIILJJIL2 != null && (mutableLiveData2 = c1305840jydLJIILJJIL2.d) != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            c1305840jydLJIILJJIL.b = value;
        }
        C1305840jyd c1305840jydLJIILJJIL3 = LJIILJJIL();
        if (c1305840jydLJIILJJIL3 != null && (mutableLiveData = c1305840jydLJIILJJIL3.d) != null) {
            Aweme aweme = this.f;
            if (aweme == null) {
                return;
            } else {
                mutableLiveData.setValue(aweme);
            }
        }
        C1305840jyd c1305840jydLJIILJJIL4 = LJIILJJIL();
        if (c1305840jydLJIILJJIL4 != null && (num = this.g) != null) {
            c1305840jydLJIILJJIL4.c = num.intValue();
        }
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public void LIZLLL() {
        TeenAmeBaseFragment teenAmeBaseFragment;
        InterfaceC1308480k2t teenPlayerImpl;
        C1318760kJT c1318760kJTLJIIIZ = LJIIIZ();
        if (c1318760kJTLJIIIZ != null) {
            c1318760kJTLJIIIZ.al1("general_search_try_pause", this, false);
            c1318760kJTLJIIIZ.al1("general_search_try_play", this, false);
        }
        FrameLayout frameLayoutLJIIL = LJIIL();
        TeenVideoPlayerManager teenVideoPlayerManager = null;
        C1305840jyd c1305840jyd = null;
        if (frameLayoutLJIIL != null) {
            C1305840jyd c1305840jydLJIILJJIL = LJIILJJIL();
            if (c1305840jydLJIILJJIL == null || (teenPlayerImpl = c1305840jydLJIILJJIL.a) == null) {
                InterfaceC1308480k2t.G1.getClass();
                teenPlayerImpl = new TeenPlayerImpl();
            }
            boolean zLIZ = TeenPlayerEnableSurfaceViewExp.LIZ();
            C1305840jyd c1305840jydLJIILJJIL2 = LJIILJJIL();
            if (c1305840jydLJIILJJIL2 != null) {
                c1305840jydLJIILJJIL2.g = "general_search";
                c1305840jyd = c1305840jydLJIILJJIL2;
            }
            teenVideoPlayerManager = new TeenVideoPlayerManager(frameLayoutLJIIL, teenPlayerImpl, zLIZ, c1305840jyd);
        }
        this.k = teenVideoPlayerManager;
        Context context = this.a.getContext();
        if (context != null) {
            InterfaceC835210Wiq interfaceC835210Wiq = new InterfaceC835210Wiq() { // from class: X.0k5H
                @Override // X.InterfaceC835210Wiq
                public final void LIZ() {
                }

                @Override // X.InterfaceC835210Wiq
                public final void LIZIZ(MotionEvent motionEvent, View view) {
                    this.LIZ.LJIILLIIL(motionEvent);
                }
            };
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "SearchVideoPlayerViewHelper_initClick");
            ATListenerS0S0433002_20 aTListenerS0S0433002_20 = new ATListenerS0S0433002_20(context, weakHandler, interfaceC835210Wiq, 0);
            LongPressLayout longPressLayoutLJIIJJI = LJIIJJI();
            if (longPressLayoutLJIIJJI != null) {
                longPressLayoutLJIIJJI.setTapListener(aTListenerS0S0433002_20);
            }
            LongPressLayout longPressLayoutLJIIJJI2 = LJIIJJI();
            if (longPressLayoutLJIIJJI2 != null) {
                longPressLayoutLJIIJJI2.setClickable(false);
            }
            LongPressLayout longPressLayoutLJIIJJI3 = LJIIJJI();
            if (longPressLayoutLJIIJJI3 != null) {
                C2203208dP.LIZ(longPressLayoutLJIIJJI3, C2203208dP.LIZJ(AFLambdaS386S0000000_28.get$arr$(199)));
            }
        }
        C1310450k64 c1310450k64 = this.b;
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
            teenAmeBaseFragment.vV(new ALambdaS912S0100000_28(this, 587));
        }
    }

    @Override // X.AbstractC1309890k5A
    public final Aweme LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        return SearchGeneralUtils.LIZ(parentInput);
    }

    @Override // X.InterfaceC1309980k5J
    public final void LJ(boolean z) {
        if (StringUtilsKt.isNonNullOrEmpty(this.f13014m)) {
            C1309900k5B.LIZ(10000, this.f13014m, "page invisible");
            this.f13014m = "";
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        LongPressLayout longPressLayoutLJIIJJI;
        C1310450k64 c1310450k64 = this.b;
        if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
            boolean z = teenAmeBaseFragment.d;
            if (message != null && message.what == 0 && z && (longPressLayoutLJIIJJI = LJIIJJI()) != null) {
                LJIILL(longPressLayoutLJIIJJI);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0k57] */
    public SearchVideoPlayerViewHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = AbsFeedItemDelegateExtKt.LIZ(this);
        this.h = -1;
        this.i = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 956));
        this.j = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 955));
        this.f13014m = "";
        this.n = new IPlayListener() { // from class: X.0k57
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                IPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                IPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                IPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                IPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                IPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final /* synthetic */ void onPreRenderReady(String str) {
                OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                IPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPausePlay(String str) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                searchVideoPlayerViewHelper.l = 3;
                C1318760kJT c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_video_pause");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_play_completed");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPrepare(String str) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                searchVideoPlayerViewHelper.l = 2;
                C1318760kJT c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_play_prepare");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                searchVideoPlayerViewHelper.l = 2;
                C1318760kJT c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_playing");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onResumePlay(String str) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                searchVideoPlayerViewHelper.l = 2;
                SmartImageView smartImageViewLJIIIIZZ = searchVideoPlayerViewHelper.LJIIIIZZ();
                if (smartImageViewLJIIIIZZ != null) {
                    UiExtKt.LJIILL(smartImageViewLJIIIIZZ);
                }
                C1318760kJT c1318760kJTLJIIIZ = this.a.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_video_resume");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(String str, boolean z) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Boolean.valueOf(z), "on_buffering");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekEnd(String str, boolean z) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Boolean.valueOf(z), "on_seek_end");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                if (StringUtilsKt.isNonNullOrEmpty(searchVideoPlayerViewHelper.f13014m)) {
                    String id = this.a.f13014m;
                    Intrinsics.checkNotNullParameter(id, "id");
                    ConcurrentHashMap<String, C1309940k5F> concurrentHashMap = C1309900k5B.LIZ;
                    C1309940k5F c1309940k5F = concurrentHashMap.get(id);
                    if (c1309940k5F != null) {
                        c1309940k5F.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
                        c1309940k5F.LIZLLL = 1;
                        c1309940k5F.LJ = 2;
                        c1309940k5F.LJFF = "play error";
                        concurrentHashMap.remove(c1309940k5F.LIZ);
                        C1311290k7Q.LIZIZ(c1309940k5F);
                    }
                    SearchVideoPlayerViewHelper searchVideoPlayerViewHelper2 = this.a;
                    searchVideoPlayerViewHelper2.getClass();
                    searchVideoPlayerViewHelper2.f13014m = "";
                }
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper3 = this.a;
                searchVideoPlayerViewHelper3.l = 3;
                C1318760kJT c1318760kJTLJIIIZ = searchVideoPlayerViewHelper3.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(mediaError, "on_play_failed");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                TeenAmeBaseFragment teenAmeBaseFragment;
                if (StringUtilsKt.isNonNullOrEmpty(this.a.f13014m)) {
                    String id = this.a.f13014m;
                    Intrinsics.checkNotNullParameter(id, "id");
                    ConcurrentHashMap<String, C1309940k5F> concurrentHashMap = C1309900k5B.LIZ;
                    C1309940k5F c1309940k5F = concurrentHashMap.get(id);
                    if (c1309940k5F != null) {
                        c1309940k5F.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
                        c1309940k5F.LIZLLL = 0;
                        concurrentHashMap.remove(c1309940k5F.LIZ);
                        C1311290k7Q.LIZIZ(c1309940k5F);
                    }
                    SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                    searchVideoPlayerViewHelper.getClass();
                    searchVideoPlayerViewHelper.f13014m = "";
                }
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper2 = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper2.b;
                if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null && !teenAmeBaseFragment.d) {
                    return;
                }
                searchVideoPlayerViewHelper2.l = 2;
                SmartImageView smartImageViewLJIIIIZZ = searchVideoPlayerViewHelper2.LJIIIIZZ();
                if (smartImageViewLJIIIIZZ != null) {
                    UiExtKt.LJIILL(smartImageViewLJIIIIZZ);
                }
                C1318760kJT c1318760kJTLJIIIZ = this.a.LJIIIZ();
                if (c1318760kJTLJIIIZ != null) {
                    c1318760kJTLJIIIZ.bl1(str, "on_first_frame_render");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Long.valueOf(j), "on_buffer_progress");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Long.valueOf(j), "on_play_progress_change");
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekStart(String str, int i, float f) {
                C1318760kJT c1318760kJTLJIIIZ;
                TeenAmeBaseFragment teenAmeBaseFragment;
                SearchVideoPlayerViewHelper searchVideoPlayerViewHelper = this.a;
                C1310450k64 c1310450k64 = searchVideoPlayerViewHelper.b;
                if ((c1310450k64 == null || (teenAmeBaseFragment = c1310450k64.LIZ) == null || teenAmeBaseFragment.d) && (c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ()) != null) {
                    c1318760kJTLJIIIZ.bl1(Float.valueOf(f), "on_seek_start");
                }
            }
        };
    }

    public final void LJIJI(Aweme aweme) {
        String aid;
        C1310450k64 c1310450k64;
        GeneralSearchAutoPlayController generalSearchAutoPlayControllerLIZ;
        int iIntValue;
        if (aweme != null) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = this.f;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid) && (c1310450k64 = this.b) != null && (generalSearchAutoPlayControllerLIZ = C1310000k5L.LIZ(c1310450k64)) != null) {
                Integer num = this.g;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                generalSearchAutoPlayControllerLIZ.LJ(iIntValue, aweme);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        GeneralSearchAutoPlayController generalSearchAutoPlayControllerLIZ;
        C09BC t2 = (C09BC) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C1310450k64 c1310450k64 = this.b;
        if (c1310450k64 != null && (generalSearchAutoPlayControllerLIZ = C1310000k5L.LIZ(c1310450k64)) != null) {
            String str = t2.LIZ;
            int iHashCode = str.hashCode();
            int iIntValue = -1;
            if (iHashCode != 439522968) {
                if (iHashCode == 740001554 && str.equals("general_search_try_pause")) {
                    Aweme aweme = this.f;
                    Integer num = this.g;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    generalSearchAutoPlayControllerLIZ.LJ(iIntValue, aweme);
                    return;
                }
                return;
            }
            if (!str.equals("general_search_try_play")) {
                return;
            }
            Aweme aweme2 = this.f;
            Integer num2 = this.g;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            generalSearchAutoPlayControllerLIZ.LJFF(iIntValue, this.h, aweme2, false);
        }
    }

    public static final void LJJI(SearchVideoPlayerViewHelper searchVideoPlayerViewHelper, Aweme aweme) {
        TeenVideoPlayerManager teenVideoPlayerManager = searchVideoPlayerViewHelper.k;
        if (teenVideoPlayerManager != null) {
            teenVideoPlayerManager.LIZLLL(searchVideoPlayerViewHelper.n);
        }
        TeenVideoPlayerManager teenVideoPlayerManager2 = searchVideoPlayerViewHelper.k;
        if (teenVideoPlayerManager2 != null) {
            teenVideoPlayerManager2.LJIIJJI(aweme, searchVideoPlayerViewHelper);
        }
        TeenVideoPlayerManager teenVideoPlayerManager3 = searchVideoPlayerViewHelper.k;
        if (teenVideoPlayerManager3 != null) {
            teenVideoPlayerManager3.resume();
        }
        FrameLayout frameLayoutLJIIL = searchVideoPlayerViewHelper.LJIIL();
        if (frameLayoutLJIIL != null) {
            frameLayoutLJIIL.setKeepScreenOn(true);
        }
        searchVideoPlayerViewHelper.l = 2;
        C1318760kJT c1318760kJTLJIIIZ = searchVideoPlayerViewHelper.LJIIIZ();
        if (c1318760kJTLJIIIZ != null) {
            c1318760kJTLJIIIZ.bl1(null, "general_search_on_try_play");
        }
        TeenSharedVideoStateVM teenSharedVideoStateVMLJIILIIL = searchVideoPlayerViewHelper.LJIILIIL();
        if (teenSharedVideoStateVMLJIILIIL != null) {
            teenSharedVideoStateVMLJIILIIL.Zk1(null);
            teenSharedVideoStateVMLJIILIIL.d = null;
        }
    }

    @Override // X.InterfaceC1309980k5J
    public final void LJJIIJZLJL(String oldId, String newId) {
        String aid;
        Intrinsics.checkNotNullParameter(oldId, "oldId");
        Intrinsics.checkNotNullParameter(newId, "newId");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(oldId, aid) && StringUtilsKt.isNonNullOrEmpty(this.f13014m)) {
            C1309900k5B.LIZ(10004, this.f13014m, "slide");
            this.f13014m = "";
        }
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(int i, Aweme aweme) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        if (aweme != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                video.setSourceId(aweme.getAid());
            }
            this.f = aweme;
            this.g = Integer.valueOf(i);
            LJIJJ();
            C1309640k4l c1309640k4l = new C1309640k4l(0);
            c1309640k4l.LIZ = aweme;
            C1310450k64 c1310450k64 = this.b;
            if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
                c1309640k4l.LIZIZ = teenAmeBaseFragment;
                TeenVideoPlayerManager teenVideoPlayerManager = this.k;
                if (teenVideoPlayerManager != null) {
                    c1309640k4l.LIZLLL = teenVideoPlayerManager;
                    MobParams mobParamsLJII = C2224908gu.LJII(this.a);
                    Intrinsics.checkNotNullParameter(mobParamsLJII, "<set-?>");
                    c1309640k4l.LIZJ = mobParamsLJII;
                    C1318760kJT c1318760kJTLJIIIZ = LJIIIZ();
                    if (c1318760kJTLJIIIZ != null) {
                        c1318760kJTLJIIIZ.bl1(c1309640k4l, "feed_item_params_data");
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJLIL(int r15, int r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper.LJJLIL(int, int, java.lang.String, boolean):void");
    }
}

package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C0XAI;
import X.InterfaceC893403Uj;
import android.os.Trace;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.empty.EError;
import com.bytedance.common.ultra.danmaku.empty.ESHolderKey;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskDisableComputeAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskDropFrameOptAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskKeepFrameOptAB;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter implements InterfaceC893403Uj {
    public final CoroutineScope LIZ;
    public final ISimPlayer LIZIZ;
    public final Function1<Continuation<? super IDanmakuPlayer>, Object> LIZJ;
    public final ESHolderKey LIZLLL;
    public final MutableStateFlow<BarrageMaskData> LJ;
    public C0XAI LJFF;
    public PlaybackState LJI;
    public Job LJII;
    public IDanmakuPlayer LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public float LJIILIIL;
    public Runnable LJIILJJIL;
    public final MutableStateFlow<Boolean> LJIILL;
    public boolean LJIILLIIL;

    @Override // X.InterfaceC893803Un
    public final void LJLLLLLL(float f, int i) {
    }

    @Override // X.InterfaceC893803Un
    public final String P0() {
        return null;
    }

    @Override // X.InterfaceC893803Un
    public final boolean isActive() {
        return false;
    }

    @Override // X.InterfaceC893803Un
    public final void onBuffering() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlaybackState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlaybackState[] $VALUES;
        public static final PlaybackState Init;
        public static final PlaybackState Paused;
        public static final PlaybackState Resumed;

        public static EnumEntries<PlaybackState> getEntries() {
            return $ENTRIES;
        }

        public static PlaybackState[] values() {
            return (PlaybackState[]) $VALUES.clone();
        }

        static {
            PlaybackState playbackState = new PlaybackState("Init", 0);
            Init = playbackState;
            PlaybackState playbackState2 = new PlaybackState("Resumed", 1);
            Resumed = playbackState2;
            PlaybackState playbackState3 = new PlaybackState("Paused", 2);
            Paused = playbackState3;
            PlaybackState[] playbackStateArr = {playbackState, playbackState2, playbackState3};
            $VALUES = playbackStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playbackStateArr);
        }

        public static PlaybackState valueOf(String str) {
            return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
        }

        public PlaybackState(String str, int i) {
        }
    }

    public final void LJ() {
        if (this.LJIILLIIL && this.LJI == PlaybackState.Resumed) {
            this.LJIILJJIL.run();
        }
    }

    @Override // X.InterfaceC893803Un
    public final void onPlayPause() {
        if (this.LJI == PlaybackState.Resumed) {
            this.LJIIJ = this.LJIIIZ;
        }
        this.LJI = PlaybackState.Paused;
        IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
        if (iDanmakuPlayer != null) {
            iDanmakuPlayer.playback(new C2430971(null));
        }
    }

    @Override // X.InterfaceC893803Un
    public final void onPlayStop() {
        Trace.beginSection("DDanmaku stop");
        Trace.endSection();
        this.LJI = PlaybackState.Init;
        IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
        if (iDanmakuPlayer != null) {
            iDanmakuPlayer.playback(new C2430981(null));
        }
    }

    @Override // X.InterfaceC893803Un
    public final void LIZJ() {
        boolean z;
        ESTrackCenter.INSTANCE.onCompute(this.LIZLLL, "player_resume", EError.EVENT);
        this.LJI = PlaybackState.Resumed;
        if (this.LJIIIZ != this.LJIIJ) {
            z = true;
        } else {
            z = false;
        }
        IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
        if (iDanmakuPlayer != null) {
            iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$onResumePlay$1(z, this, null));
        }
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() {
        /*
            r5 = this;
            X.1454 r4 = X.AnonymousClass1454.LIZIZ
            X.0XAI r0 = r5.LJFF
            r3 = 0
            if (r0 == 0) goto Lf
            boolean r1 = r0.isLandScape()
            r0 = 1
            if (r1 != r0) goto Lf
            r3 = 1
        Lf:
            r2 = 0
            if (r3 != 0) goto L27
            X.0XAI r0 = r5.LJFF
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.getEventType()
        L1a:
            X.0XAI r0 = r5.LJFF
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
        L22:
            boolean r0 = r4.LJIIJJI(r2, r1)
            return r0
        L27:
            X.0XAI r0 = r5.LJFF
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.getPreviousPage()
            goto L1a
        L30:
            r1 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter.LIZLLL():boolean");
    }

    @Override // X.InterfaceC893803Un
    public final void onRenderFirstFrame() {
        ESTrackCenter.INSTANCE.onCompute(this.LIZLLL, "player_first_frame", EError.EVENT);
        this.LJI = PlaybackState.Resumed;
        ISimPlayer iSimPlayer = this.LIZIZ;
        if (iSimPlayer != null) {
            Trace.beginSection("DDanmaku start");
            Trace.endSection();
            IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
            if (iDanmakuPlayer != null) {
                iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$onRenderFirstFrame$1$1(iSimPlayer, this, null));
            }
        }
        LJ();
    }

    @Override // X.InterfaceC893803Un
    public final void LJLLJ(float f) {
        IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
        if (iDanmakuPlayer != null) {
            iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$onSpeedChanged$1(f, null));
        }
    }

    @Override // X.InterfaceC893803Un
    public final void onPlayCompleted(int i) {
        IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
        if (iDanmakuPlayer != null) {
            iDanmakuPlayer.playback(new AnonymousClass1(null));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayCompleted$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayCompleted$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IDanmakuPlayback iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
                this.label = 1;
                if (iDanmakuPlayback.reStart(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayPause$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayPause$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430971 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public C2430971(Continuation<? super C2430971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430971 c2430971 = new C2430971(continuation);
            c2430971.L$0 = obj;
            return c2430971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IDanmakuPlayback iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
                this.label = 1;
                if (iDanmakuPlayback.pause(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayStop$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onPlayStop$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430981 extends SuspendLambda implements Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public C2430981(Continuation<? super C2430981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430981 c2430981 = new C2430981(continuation);
            c2430981.L$0 = obj;
            return c2430981;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IDanmakuPlayback iDanmakuPlayback, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(iDanmakuPlayback, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IDanmakuPlayback iDanmakuPlayback = (IDanmakuPlayback) this.L$0;
                this.label = 1;
                if (iDanmakuPlayback.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC893403Uj
    public final void LIZ(boolean z) {
        if (z) {
            if (this.LJII == null) {
                this.LJII = BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new DanmakuPlaybackAdapter$onActiveChanged$1(this, null), 3, null);
            }
        } else {
            IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
            if (iDanmakuPlayer == null) {
                return;
            }
            iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$onActiveChanged$2(null));
        }
    }

    public final long LIZIZ(ISimPlayer iSimPlayer) {
        String sourceId;
        if (!LIZLLL()) {
            return iSimPlayer.getVideoInfoProvider().getCurrentPosition();
        }
        ISimPlayer.IVideoInfoProvider videoInfoProvider = iSimPlayer.getVideoInfoProvider();
        C0XAI c0xai = this.LJFF;
        if (c0xai != null) {
            sourceId = c0xai.getSourceId();
        } else {
            sourceId = null;
        }
        return videoInfoProvider.getCurrentPosition(sourceId);
    }

    @Override // X.InterfaceC893803Un
    public final void LJJZZIII(boolean z) {
        if (z) {
            ESTrackCenter.INSTANCE.onCompute(this.LIZLLL, "player_seek_end", EError.EVENT);
            ISimPlayer iSimPlayer = this.LIZIZ;
            if (iSimPlayer != null) {
                long jLIZIZ = LIZIZ(iSimPlayer);
                IDanmakuPlayer iDanmakuPlayer = this.LJIIIIZZ;
                if (iDanmakuPlayer != null) {
                    iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$onSeekEnd$1$1(jLIZIZ, null));
                }
            }
        }
    }

    @Override // X.InterfaceC893803Un
    public final void O0(BarrageMaskData barrageMaskData) {
        IDanmakuALog verboseALog;
        Integer numValueOf;
        String str;
        Lazy lazy = DanmakuMaskDisableComputeAB.LIZ;
        if (((Boolean) DanmakuMaskDisableComputeAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        Lazy lazy2 = DanmakuMaskDropFrameOptAB.LIZ;
        float fIntValue = ((Number) DanmakuMaskDropFrameOptAB.LIZ.getValue()).intValue();
        Lazy lazy3 = DanmakuMaskKeepFrameOptAB.LIZ;
        float fIntValue2 = ((Number) DanmakuMaskKeepFrameOptAB.LIZ.getValue()).intValue();
        if (fIntValue > 0.0f && fIntValue2 > 0.0f && fIntValue >= fIntValue2) {
            float f = fIntValue / fIntValue2;
            int i = (int) f;
            float f2 = f - i;
            if (this.LJIIJJI >= this.LJIIL) {
                this.LJ.setValue(barrageMaskData);
                int i2 = this.LJIIJJI + i;
                this.LJIIL = i2;
                float f3 = this.LJIILIIL + f2;
                this.LJIILIIL = f3;
                if (f3 >= 1.0f) {
                    this.LJIIL = i2 + 1;
                    this.LJIILIIL = f3 - 1;
                }
            }
            this.LJIIJJI++;
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 2 && (verboseALog = danmakuLogInstanceHolder.getVerboseALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMaskInfoCallback: code=");
                Integer numValueOf2 = null;
                if (barrageMaskData != null) {
                    numValueOf = Integer.valueOf(barrageMaskData.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("，info=");
                if (barrageMaskData != null) {
                    str = barrageMaskData.LIZJ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(", pts=");
                if (barrageMaskData != null) {
                    numValueOf2 = Integer.valueOf(barrageMaskData.LIZIZ);
                }
                sb.append(numValueOf2);
                sb.append(", currentPosition=");
                sb.append(this.LJIIIZ);
                IDanmakuALog.DefaultImpls.log$default(verboseALog, "lhx", StringBuilderCache.release(sb), null, 4, null);
            }
        }
    }

    @Override // X.InterfaceC893803Un
    public final void Q0(long j, long j2) {
        if (!LIZLLL()) {
            this.LJIIIZ = j;
            return;
        }
        ISimPlayer iSimPlayer = this.LIZIZ;
        if (iSimPlayer != null) {
            j = LIZIZ(iSimPlayer);
        }
        this.LJIIIZ = j;
    }

    public DanmakuPlaybackAdapter(LifecycleCoroutineScope coroutineScope, ISimPlayer iSimPlayer, Function1 danmakuPlayerInitBlock, ESHolderKey esKey, MutableStateFlow maskDataFlow, C0XAI c0xai) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(danmakuPlayerInitBlock, "danmakuPlayerInitBlock");
        Intrinsics.checkNotNullParameter(esKey, "esKey");
        Intrinsics.checkNotNullParameter(maskDataFlow, "maskDataFlow");
        this.LIZ = coroutineScope;
        this.LIZIZ = iSimPlayer;
        this.LIZJ = danmakuPlayerInitBlock;
        this.LIZLLL = esKey;
        this.LJ = maskDataFlow;
        this.LJFF = c0xai;
        this.LJI = PlaybackState.Init;
        this.LJIILJJIL = new Runnable() { // from class: X.0EfM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        this.LJIILL = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }
}

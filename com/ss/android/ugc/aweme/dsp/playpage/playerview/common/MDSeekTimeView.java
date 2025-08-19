package com.ss.android.ugc.aweme.dsp.playpage.playerview.common;

import X.AbstractC2194381Anh;
import X.C0XNL;
import X.C1103804Dh;
import X.C1362700lSL;
import X.C18RH;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.InterfaceC2193541AmL;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDPlayerSeekBar;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MDSeekTimeView extends FrameLayout implements InterfaceC2199061AvF, InterfaceC2199991Awk {
    public C2194581Ao1 a;
    public int b;
    public InterfaceC2193541AmL c;
    public MDPlayerSeekBar d;
    public TextView e;
    public TextView f;
    public long g;
    public boolean h;
    public long i;
    public boolean j;

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        super.onAttachedToWindow();
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJIJ(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LIZIZ(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJII(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LJJIII(this);
        }
        super.onDetachedFromWindow();
    }

    public final boolean LIZ() {
        String id;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        int i = this.b;
        if (i == -1 || i == 1) {
            C2194581Ao1 c2194581Ao1 = this.a;
            String id2 = null;
            if (c2194581Ao1 != null) {
                id = c2194581Ao1.getId();
            } else {
                id = null;
            }
            InterfaceC2193541AmL interfaceC2193541AmL = this.c;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
                id2 = current.getId();
            }
            if (Intrinsics.areEqual(id, id2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
        String id;
        String id2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIJ;
        C2194581Ao1 c2194581Ao1;
        long duration;
        long duration2;
        MusicPreviewInfoStruct previewInfoStruct;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        C2194581Ao1 current;
        C2194581Ao1 c2194581Ao12 = this.a;
        MusicPreviewInfoStruct previewInfoStruct2 = null;
        if (c2194581Ao12 != null) {
            id = c2194581Ao12.getId();
        } else {
            id = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL2.getCurrent()) != null) {
            id2 = current.getId();
        } else {
            id2 = null;
        }
        if (!Intrinsics.areEqual(id, id2)) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
        c1362700lSL.getClass();
        if (!C1362700lSL.LIZ(interfaceC2193541AmL2)) {
            return;
        }
        C2194581Ao1 c2194581Ao13 = this.a;
        if (c2194581Ao13 != null) {
            previewInfoStruct2 = c2194581Ao13.getPreviewInfoStruct();
        }
        if (previewInfoStruct2 != null && ((c2194581Ao1 = this.a) == null || (previewInfoStruct = c2194581Ao1.getPreviewInfoStruct()) == null || previewInfoStruct.getFullPlayUrl() == null)) {
            TextView textView = this.f;
            long duration3 = 0;
            if (textView != null) {
                C2194581Ao1 c2194581Ao14 = this.a;
                if (c2194581Ao14 != null) {
                    duration = c2194581Ao14.getDuration();
                } else {
                    duration = 0;
                }
                textView.setText(C1103804Dh.LIZLLL(duration));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("总时长");
                C2194581Ao1 c2194581Ao15 = this.a;
                if (c2194581Ao15 != null) {
                    duration2 = c2194581Ao15.getDuration();
                } else {
                    duration2 = 0;
                }
                sb.append(C1103804Dh.LIZJ(duration2));
                textView.setContentDescription(StringBuilderCache.release(sb));
            }
            MDPlayerSeekBar mDPlayerSeekBar = this.d;
            if (mDPlayerSeekBar != null) {
                C2194581Ao1 c2194581Ao16 = this.a;
                if (c2194581Ao16 != null) {
                    duration3 = c2194581Ao16.getDuration();
                }
                mDPlayerSeekBar.setMax((int) duration3);
            }
        } else {
            InterfaceC2193541AmL interfaceC2193541AmL3 = this.c;
            if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL3.LJLLLL()) != null && (lLJIIJ = abstractC2194381AnhLJLLLL.LJIIJ()) != null) {
                long jLongValue = lLJIIJ.longValue();
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setText(C1103804Dh.LIZLLL(jLongValue));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("总时长");
                    sb2.append(C1103804Dh.LIZJ(jLongValue));
                    textView2.setContentDescription(StringBuilderCache.release(sb2));
                }
                MDPlayerSeekBar mDPlayerSeekBar2 = this.d;
                if (mDPlayerSeekBar2 != null) {
                    mDPlayerSeekBar2.setMax((int) jLongValue);
                }
            }
        }
        this.j = true;
    }

    public void setPageIndex(int i) {
        this.b = i;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.c = playPage;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        MDPlayerSeekBar mDPlayerSeekBar;
        if (System.currentTimeMillis() - this.i < 1000 && (mDPlayerSeekBar = this.d) != null) {
            mDPlayerSeekBar.z.cancel();
            mDPlayerSeekBar.f9641t = -1;
            mDPlayerSeekBar.invalidate();
            return false;
        }
        return false;
    }

    public final void LIZIZ(long j) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(C1103804Dh.LIZLLL(j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已播放");
            sb.append(C1103804Dh.LIZJ(j));
            textView.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
        MDPlayerSeekBar mDPlayerSeekBar;
        Integer numValueOf;
        if (!LIZ()) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        c1362700lSL.getClass();
        if (C1362700lSL.LIZ(interfaceC2193541AmL) && (mDPlayerSeekBar = this.d) != null && (numValueOf = Integer.valueOf((int) (mDPlayerSeekBar.getMax() * f))) != null) {
            int iIntValue = numValueOf.intValue();
            MDPlayerSeekBar mDPlayerSeekBar2 = this.d;
            if (mDPlayerSeekBar2 != null) {
                mDPlayerSeekBar2.setSecondaryProgress(iIntValue);
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Context context;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (LIZ() && errorCode.LIZLLL && (context = getContext()) != null) {
            UIUtils.displayToast(context, context.getString(R.string.__res_0x7f115737));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        if (loadingState != LoadingState.LOAD_STATE_PLAYABLE && loadingState != LoadingState.LOAD_STATE_ERROR) {
            MDPlayerSeekBar mDPlayerSeekBar = this.d;
            if (mDPlayerSeekBar != null) {
                if (mDPlayerSeekBar.z.isRunning()) {
                    mDPlayerSeekBar.z.cancel();
                }
                mDPlayerSeekBar.z.start();
                return;
            }
            return;
        }
        MDPlayerSeekBar mDPlayerSeekBar2 = this.d;
        if (mDPlayerSeekBar2 == null) {
            return;
        }
        mDPlayerSeekBar2.z.cancel();
        mDPlayerSeekBar2.f9641t = -1;
        mDPlayerSeekBar2.invalidate();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState.isPlayingState() || currentState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            this.g = 0L;
            MDPlayerSeekBar mDPlayerSeekBar = this.d;
            if (mDPlayerSeekBar != null) {
                mDPlayerSeekBar.z.cancel();
                mDPlayerSeekBar.f9641t = -1;
                mDPlayerSeekBar.invalidate();
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        long jLongValue;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        if (seekState == SeekState.SEEK_SUCCESS) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.c;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
                jLongValue = lLJIIIIZZ.longValue();
            } else {
                jLongValue = 0;
            }
            onPlaybackTimeChanged(jLongValue);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.MDSeekTimeView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_MDSeekTimeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlaybackState playbackStateLIZ;
        if (LIZ() && (interfaceC2193541AmL = this.c) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ()) != null && !playbackStateLIZ.isPlayingState()) {
            this.i = System.currentTimeMillis();
            MDPlayerSeekBar mDPlayerSeekBar = this.d;
            if (mDPlayerSeekBar != null) {
                if (mDPlayerSeekBar.z.isRunning()) {
                    mDPlayerSeekBar.z.cancel();
                }
                mDPlayerSeekBar.z.start();
            }
        }
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        long jLongValue;
        MusicPreviewInfoStruct previewInfoStruct;
        Long startMs;
        if (!LIZ()) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        c1362700lSL.getClass();
        if (C1362700lSL.LIZ(interfaceC2193541AmL) && !this.h) {
            C2194581Ao1 c2194581Ao1 = this.a;
            if (c2194581Ao1 != null && (previewInfoStruct = c2194581Ao1.getPreviewInfoStruct()) != null && (startMs = previewInfoStruct.getStartMs()) != null) {
                jLongValue = startMs.longValue();
            } else {
                jLongValue = 0;
            }
            long j2 = j + jLongValue;
            long j3 = this.g;
            if (j2 < j3) {
                j2 = j3;
            } else {
                this.g = 0L;
            }
            LIZIZ(j2);
            MDPlayerSeekBar mDPlayerSeekBar = this.d;
            if (mDPlayerSeekBar != null) {
                mDPlayerSeekBar.setProgress((int) j2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDataSource(X.C2194581Ao1 r10) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView.setDataSource(X.1Ao1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDSeekTimeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.0lXn
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.a.h = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:55:0x00b7  */
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStopTrackingTouch(android.widget.SeekBar r9) {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView r0 = r8.a
                    boolean r0 = r0.h
                    if (r0 == 0) goto L94
                    if (r9 == 0) goto L8f
                    int r0 = r9.getProgress()
                    long r1 = (long) r0
                    com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView r5 = r8.a
                    X.1Ao1 r0 = r5.a
                    if (r0 == 0) goto Lcc
                    com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct r0 = r0.getPreviewInfoStruct()
                    if (r0 == 0) goto Lcc
                    java.lang.Long r0 = r0.getStartMs()
                    if (r0 == 0) goto Lcc
                    long r6 = r0.longValue()
                L23:
                    X.1Ao1 r0 = r5.a
                    if (r0 == 0) goto Lc8
                    com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct r0 = r0.getPreviewInfoStruct()
                    if (r0 == 0) goto Lc8
                    java.lang.Long r0 = r0.getDurationMs()
                    if (r0 == 0) goto Lc8
                    long r3 = r0.longValue()
                L37:
                    long r3 = r3 + r6
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 < 0) goto Lb7
                    X.1AmL r0 = r5.c
                    r4 = 0
                    if (r0 == 0) goto Lb5
                    X.1Anh r0 = r0.LJLLLL()
                    if (r0 == 0) goto Lb5
                    X.1Ao1 r3 = r0.getCurrent()
                L4b:
                    boolean r0 = r3 instanceof X.C2194521Anv
                    if (r0 != 0) goto L50
                    r3 = r4
                L50:
                    boolean r0 = X.C2193281Alv.LIZJ(r3)
                    if (r0 == 0) goto Lb7
                    X.1AmL r0 = r5.c
                    if (r0 == 0) goto L8f
                    X.1Anh r0 = r0.LJLLLL()
                    if (r0 == 0) goto L8f
                    java.lang.String r2 = r0.a
                    if (r2 == 0) goto L8f
                    com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r1 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
                    java.lang.Class<X.1AoN> r0 = X.InterfaceC2194801AoN.class
                    r1.getClass()
                    X.1AwX r3 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r2)
                    X.1AoI r3 = (X.InterfaceC2194751AoI) r3
                    if (r3 == 0) goto L8f
                    com.ss.android.ugc.aweme.player.queue.PlayMode r1 = r3.getPlayMode()
                    com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.SINGLE_LOOP
                    if (r1 != r0) goto L95
                    boolean r0 = r3.LJIIL()
                    if (r0 == 0) goto L8f
                    X.1Ao1 r2 = r3.getCurrent()
                    X.18RH r1 = new X.18RH
                    java.lang.String r0 = "FROM_AUTO_SINGLE_LOOP"
                    r1.<init>(r0)
                    r3.LJIIIZ(r2, r1)
                L8f:
                    com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView r1 = r8.a
                    r0 = 0
                    r1.h = r0
                L94:
                    return
                L95:
                    r0 = -1
                    boolean r0 = r3.LJI(r0)
                    if (r0 == 0) goto La7
                    X.18RH r1 = new X.18RH
                    java.lang.String r0 = "FROM_AUTO_PLAY_NEXT"
                    r1.<init>(r0)
                    r3.LJJJI(r1)
                    goto L8f
                La7:
                    X.1AmL r0 = r5.c
                    if (r0 == 0) goto L8f
                    X.1Anh r0 = r0.LJLLLL()
                    if (r0 == 0) goto L8f
                    r0.stop(r4)
                    goto L8f
                Lb5:
                    r3 = r4
                    goto L4b
                Lb7:
                    r5.g = r1
                    X.1AmL r0 = r5.c
                    if (r0 == 0) goto L8f
                    X.1Anh r0 = r0.LJLLLL()
                    if (r0 == 0) goto L8f
                    long r1 = r1 - r6
                    X.AbstractC2194381Anh.LJJIIZ(r0, r1)
                    goto L8f
                Lc8:
                    r3 = 30000(0x7530, double:1.4822E-319)
                    goto L37
                Lcc:
                    r6 = 0
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1366080lXn.onStopTrackingTouch(android.widget.SeekBar):void");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                long progress;
                long jLongValue;
                C2194581Ao1 current;
                AbstractC2194381Anh abstractC2194381AnhLJLLLL;
                C2194581Ao1 current2;
                AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
                MusicPreviewInfoStruct previewInfoStruct;
                Long durationMs;
                MusicPreviewInfoStruct previewInfoStruct2;
                Long startMs;
                C2194581Ao1 c2194581Ao1 = this.a.a;
                if (c2194581Ao1 != null && (previewInfoStruct2 = c2194581Ao1.getPreviewInfoStruct()) != null && (startMs = previewInfoStruct2.getStartMs()) != null) {
                    progress = startMs.longValue();
                } else {
                    progress = 0;
                }
                C2194581Ao1 c2194581Ao12 = this.a.a;
                if (c2194581Ao12 != null && (previewInfoStruct = c2194581Ao12.getPreviewInfoStruct()) != null && (durationMs = previewInfoStruct.getDurationMs()) != null) {
                    jLongValue = durationMs.longValue();
                } else {
                    jLongValue = 30000;
                }
                long progress2 = jLongValue + progress;
                long j = i;
                C2194581Ao1 c2194581Ao13 = null;
                if (j > progress2) {
                    InterfaceC2193541AmL interfaceC2193541AmL = this.a.c;
                    if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
                        current2 = abstractC2194381AnhLJLLLL2.getCurrent();
                    } else {
                        current2 = null;
                    }
                    if (!(current2 instanceof C2194521Anv)) {
                        current2 = null;
                    }
                    if (C2193281Alv.LIZJ(current2)) {
                        if (seekBar != null) {
                            seekBar.setProgress((int) progress2);
                        }
                        MDSeekTimeView mDSeekTimeView = this.a;
                        if (seekBar != null) {
                            progress2 = seekBar.getProgress();
                        }
                        mDSeekTimeView.LIZIZ(progress2);
                        return;
                    }
                }
                if (j < progress) {
                    InterfaceC2193541AmL interfaceC2193541AmL2 = this.a.c;
                    if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
                        current = abstractC2194381AnhLJLLLL.getCurrent();
                    } else {
                        current = null;
                    }
                    if (current instanceof C2194521Anv) {
                        c2194581Ao13 = current;
                    }
                    if (C2193281Alv.LIZJ(c2194581Ao13)) {
                        if (seekBar != null) {
                            seekBar.setProgress((int) progress);
                        }
                        MDSeekTimeView mDSeekTimeView2 = this.a;
                        if (seekBar != null) {
                            progress = seekBar.getProgress();
                        }
                        mDSeekTimeView2.LIZIZ(progress);
                        return;
                    }
                }
                this.a.LIZIZ(j);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2462, this, true);
        this.d = (MDPlayerSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tay);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fgj);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fgg);
        MDPlayerSeekBar mDPlayerSeekBar = this.d;
        if (mDPlayerSeekBar != null) {
            mDPlayerSeekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        }
        MDPlayerSeekBar mDPlayerSeekBar2 = this.d;
        if (mDPlayerSeekBar2 != null) {
            mDPlayerSeekBar2.setSplitTrack(false);
        }
        LIZIZ(0L);
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(C1103804Dh.LIZLLL(0L));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("总时长");
            sb.append(C1103804Dh.LIZJ(0L));
            textView.setContentDescription(StringBuilderCache.release(sb));
        }
    }
}

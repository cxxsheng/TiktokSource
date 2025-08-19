package com.ss.android.ugc.aweme.minilunaplayer.views.seek;

import X.AbstractC2194381Anh;
import X.C0XNL;
import X.C1362700lSL;
import X.C18RH;
import X.C2189291AfU;
import X.C2193501AmH;
import X.C2193521AmJ;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2198471AuI;
import X.C2199001Av9;
import X.C2200131Awy;
import X.InterfaceC2193541AmL;
import X.InterfaceC2193901Amv;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import X.InterfaceC2200151Ax0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackHighlight;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBarType;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.UpdateSeekBarType;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SeekContainerView extends LinearLayout implements InterfaceC2199061AvF, InterfaceC2199991Awk, InterfaceC2200151Ax0, InterfaceC2193901Amv {
    public C2194581Ao1 a;
    public int b;
    public InterfaceC2193541AmL c;
    public SeekBar d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public boolean i;
    public long j;

    @Override // X.InterfaceC2200151Ax0
    public final void LIZ() {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJ(float f, float f2, long j) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJII(float f, float f2, long j) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIIZZ(boolean z) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIZ(float f) {
    }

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

    public final SeekBar getMSeekBar() {
        return this.d;
    }

    public final boolean LJFF() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        C2194581Ao1 c2194581Ao1 = this.a;
        if (c2194581Ao1 instanceof MDLunaDataSource) {
            mDLunaDataSource = (MDLunaDataSource) c2194581Ao1;
        } else {
            mDLunaDataSource = null;
        }
        if (mDLunaDataSource == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || !C2194531Anw.LJIJJ(lunaOriginData)) {
            return false;
        }
        return true;
    }

    public final C2198471AuI getStartChorus() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        C2194581Ao1 c2194581Ao1 = this.a;
        if (!(c2194581Ao1 instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null) {
            return null;
        }
        return C2194531Anw.LIZJ(lunaOriginData);
    }

    public final long getStartTime() {
        MDLunaDataSource mDLunaDataSource;
        C2194581Ao1 c2194581Ao1 = this.a;
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
            return C2193521AmJ.LIZIZ(mDLunaDataSource);
        }
        return 0L;
    }

    private final long getCurrentPlayBackTime() {
        C2194581Ao1 current;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL2.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL2.getCurrent();
        } else {
            current = null;
        }
        if (!Intrinsics.areEqual(current, this.a) || (interfaceC2193541AmL = this.c) == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) == null || (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) == null) {
            return 0L;
        }
        return lLJIIIIZZ.longValue();
    }

    private final Map<String, String> getVIPEventParamsForFE() {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI = null;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL2.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL.LJIIJJI();
        }
        return C2194531Anw.LJIILLIIL(lunaOriginData, miniLunaPlayParamsLJIIJJI);
    }

    public final boolean LIZJ() {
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
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            seekBar.LIZJ(this);
        }
        SeekBar seekBar2 = this.d;
        if (seekBar2 != null) {
            seekBar2.setAccessibilityUpdateListener(this);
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
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            seekBar.LJFF(this);
        }
        SeekBar seekBar2 = this.d;
        if (seekBar2 != null) {
            seekBar2.setAccessibilityUpdateListener(null);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r8 = this;
            X.1Ao1 r2 = r8.a
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            r7 = 0
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r2 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r2
        L9:
            r1 = 1
            if (r2 == 0) goto L72
            com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r0 = r2.getLunaOriginData()
            if (r0 == 0) goto L72
            boolean r0 = X.C2194531Anw.LJIJJ(r0)
            if (r0 != r1) goto L72
            r0 = 1
        L19:
            r1 = 0
            if (r0 == 0) goto L28
            X.1Ao1 r0 = r8.a
            if (r0 == 0) goto L25
            long r1 = r0.getPlayDuration()
        L25:
            r8.h = r1
            return
        L28:
            X.1AmL r0 = r8.c
            if (r0 == 0) goto L69
            X.1Anh r0 = r0.LJLLLL()
            if (r0 == 0) goto L69
            java.lang.Long r6 = r0.LJIIJ()
            if (r6 == 0) goto L69
            long r4 = r6.longValue()
            X.1Ao1 r0 = r8.a
            if (r0 == 0) goto L67
            java.lang.String r3 = r0.getId()
        L44:
            X.1AmL r0 = r8.c
            if (r0 == 0) goto L58
            X.1Anh r0 = r0.LJLLLL()
            if (r0 == 0) goto L58
            X.1Ao1 r0 = r0.getCurrent()
            if (r0 == 0) goto L58
            java.lang.String r7 = r0.getId()
        L58:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r0 == 0) goto L69
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L69
            long r1 = r6.longValue()
            goto L25
        L67:
            r3 = r7
            goto L44
        L69:
            X.1Ao1 r0 = r8.a
            if (r0 == 0) goto L25
            long r1 = r0.getPlayDuration()
            goto L25
        L72:
            r0 = 0
            goto L19
        L74:
            r2 = r7
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView.LJIIJJI():void");
    }

    public final C2198471AuI getEndChorus() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        C2194581Ao1 c2194581Ao1 = this.a;
        Long lValueOf = null;
        if (!(c2194581Ao1 instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || !(lunaOriginData instanceof TrackPlayable)) {
            return null;
        }
        if (C2194531Anw.LJIJJ(lunaOriginData)) {
            return C2194531Anw.LJIILL(Long.valueOf(((TrackPlayable) lunaOriginData).getTrack().getPreview().getEnd()), false);
        }
        if (!((TrackPlayable) lunaOriginData).isHighlightOnly()) {
            return null;
        }
        NetTrackHighlight highlight = ((TrackPlayable) lunaOriginData).getTrack().getHighlight();
        if (highlight != null) {
            lValueOf = Long.valueOf(highlight.getEnd());
        }
        return C2194531Anw.LJIILL(lValueOf, false);
    }

    public final long getEndTime() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        long jLongValue;
        long jLongValue2;
        Long durationMs;
        Long startMs;
        C2194581Ao1 c2194581Ao1 = this.a;
        if (c2194581Ao1 instanceof MDLunaDataSource) {
            mDLunaDataSource = (MDLunaDataSource) c2194581Ao1;
        } else {
            mDLunaDataSource = null;
        }
        if (mDLunaDataSource == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || !C2194531Anw.LJIJJ(lunaOriginData)) {
            return Long.MAX_VALUE;
        }
        MusicPreviewInfoStruct previewInfoStruct = mDLunaDataSource.getPreviewInfoStruct();
        if (previewInfoStruct != null && (startMs = previewInfoStruct.getStartMs()) != null) {
            jLongValue = startMs.longValue();
        } else {
            jLongValue = 0;
        }
        MusicPreviewInfoStruct previewInfoStruct2 = mDLunaDataSource.getPreviewInfoStruct();
        if (previewInfoStruct2 != null && (durationMs = previewInfoStruct2.getDurationMs()) != null) {
            jLongValue2 = durationMs.longValue();
        } else {
            jLongValue2 = 30000;
        }
        return jLongValue + jLongValue2;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
        String id;
        String id2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        C2194581Ao1 c2194581Ao1 = this.a;
        String songName = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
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
        LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        C2194581Ao1 c2194581Ao12 = this.a;
        if (c2194581Ao12 != null) {
            songName = c2194581Ao12.getSongName();
        }
        sb.append(songName);
        sb.append(" REFRESH: ");
        sb.append(getStartTime() + this.j);
        Logger.e("SeekContainerView", StringBuilderCache.release(sb));
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            seekBar.LJII(new C2200131Awy(UpdateSeekBarType.REFRESH, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), true, (getStartTime() + this.j) / this.h, 0.0f, false, 1048));
        }
        this.g = true;
        this.j = 0L;
    }

    public final void setMSeekBar(SeekBar seekBar) {
        this.d = seekBar;
    }

    public void setPageIndex(int i) {
        this.b = i;
    }

    @Override // X.InterfaceC2193901Amv
    public final void LIZIZ(long j) {
        LJIIJ(j, "else");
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

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Context context;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (LIZJ() && errorCode.LIZLLL && (context = getContext()) != null) {
            UIUtils.displayToast(context, context.getString(R.string.__res_0x7f115737));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState.isPlayingState() || currentState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            this.e = 0L;
            SeekBar seekBar = this.d;
            if (seekBar != null) {
                seekBar.LJII(new C2200131Awy(UpdateSeekBarType.LOAD_STATE_CHANGED, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), true, 0.0f, 0.0f, false, 1560));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.see4.SeekContainerView", "com_ss_android_ugc_aweme_minilunaplayer_views_seek_SeekContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        SeekBar seekBar;
        if (System.currentTimeMillis() - this.f < 1000 && (seekBar = this.d) != null) {
            seekBar.LJII(new C2200131Awy(UpdateSeekBarType.LOAD_STATE_CHANGED, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), true, 0.0f, 0.0f, false, 1560));
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
        float fLongValue;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        if (!LIZJ()) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        c1362700lSL.getClass();
        if (!C1362700lSL.LIZ(interfaceC2193541AmL)) {
            return;
        }
        LJIIJJI();
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            UpdateSeekBarType updateSeekBarType = UpdateSeekBarType.SECONDARY_PROGRESS;
            long j = this.h;
            SeekBarType seekBarType = SeekBarType.SHOW_CHORUS_START_AND_END_POINT;
            InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
            if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
                fLongValue = lLJIIIIZZ.longValue();
            } else {
                fLongValue = 0.0f;
            }
            seekBar.LJII(new C2200131Awy(updateSeekBarType, j, seekBarType, LJFF(), getStartChorus(), getEndChorus(), true, (fLongValue + getStartTime()) / this.h, f, false, 24));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        if (loadingState != LoadingState.LOAD_STATE_PLAYABLE && loadingState != LoadingState.LOAD_STATE_ERROR) {
            SeekBar seekBar = this.d;
            if (seekBar != null) {
                seekBar.LJII(new C2200131Awy(UpdateSeekBarType.LOAD_STATE_CHANGED, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), true, 0.0f, 0.0f, true, 1560));
                return;
            }
            return;
        }
        SeekBar seekBar2 = this.d;
        if (seekBar2 == null) {
            return;
        }
        seekBar2.LJII(new C2200131Awy(UpdateSeekBarType.LOAD_STATE_CHANGED, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), true, 0.0f, 0.0f, false, 1560));
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlaybackState playbackStateLIZ;
        if (LIZJ() && (interfaceC2193541AmL = this.c) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ()) != null && !playbackStateLIZ.isPlayingState()) {
            this.f = System.currentTimeMillis();
            SeekBar seekBar = this.d;
            if (seekBar != null) {
                seekBar.LJII(new C2200131Awy(UpdateSeekBarType.LOAD_STATE_CHANGED, this.h, SeekBarType.SHOW_CHORUS_START_AND_END_POINT, LJFF(), getStartChorus(), getEndChorus(), false, 0.0f, 0.0f, true, 1560));
                return false;
            }
            return false;
        }
        return false;
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        DiversionEntranceParam diversionEntranceParam;
        Context context;
        float f;
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.c = playPage;
        PageContext pageContextLJIILIIL = playPage.LJIILIIL();
        if (pageContextLJIILIIL != null && (diversionEntranceParam = pageContextLJIILIIL.e) != null && diversionEntranceParam.c && !DisableMiniDiversion.LIZIZ()) {
            if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt() && !GuideUseLunaUtils.LJIL(false)) {
                context = getContext();
                f = 86.0f;
            } else {
                context = getContext();
                f = 67.0f;
            }
            LayoutParamExtensionsKt.setLayoutMarginBottom(this, (int) UIUtils.dip2Px(context, f));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        float fFloatValue;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL;
        Float fValueOf;
        if (!LIZJ()) {
            return;
        }
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL = this.c;
        c1362700lSL.getClass();
        if (!C1362700lSL.LIZ(interfaceC2193541AmL)) {
            return;
        }
        if (!this.i) {
            this.i = true;
            LJIIJJI();
        }
        long startTime = j + getStartTime();
        long j2 = this.e;
        if (startTime < j2) {
            startTime = j2;
        } else {
            this.e = 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        C2194581Ao1 c2194581Ao1 = this.a;
        String songName = null;
        if (c2194581Ao1 != null) {
            songName = c2194581Ao1.getSongName();
        }
        sb.append(songName);
        sb.append(" PLAYBACK_TIME_CHANGED: ");
        sb.append(startTime);
        Logger.e("SeekContainerView", StringBuilderCache.release(sb));
        SeekBar seekBar = this.d;
        if (seekBar != null) {
            UpdateSeekBarType updateSeekBarType = UpdateSeekBarType.PLAYBACK_TIME_CHANGED;
            long j3 = this.h;
            SeekBarType seekBarType = SeekBarType.SHOW_CHORUS_START_AND_END_POINT;
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(startTime, j3) / this.h;
            InterfaceC2193541AmL interfaceC2193541AmL2 = this.c;
            if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null && (interfaceC2194661Ao9LJIIL = abstractC2194381AnhLJLLLL.LJIIL()) != null && (fValueOf = Float.valueOf(interfaceC2194661Ao9LJIIL.LJIILJJIL())) != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            seekBar.LJII(new C2200131Awy(updateSeekBarType, j3, seekBarType, LJFF(), getStartChorus(), getEndChorus(), true, fCoerceAtMost, fFloatValue, false, 24));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDataSource(X.C2194581Ao1 r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView.setDataSource(X.1Ao1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekContainerView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        setOrientation(0);
        setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2821, this, true);
        SeekBar seekBar = (SeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl6);
        this.d = seekBar;
        if (seekBar != null) {
            seekBar.setContentDescription("播放进度条");
        }
        SeekBar seekBar2 = this.d;
        if (seekBar2 != null) {
            seekBar2.setSplitTrack(false);
        }
        SeekBar seekBar3 = this.d;
        if (seekBar3 != null) {
            seekBar3.setIndeterminateDrawable(new C2199001Av9());
        }
    }

    public final void LJIIJ(long j, String str) {
        long jLongValue;
        IPlayable lunaOriginData;
        boolean z;
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        C2194581Ao1 current;
        String str2;
        String id;
        PageContext pageContextLJIILIIL;
        IPlayable lunaOriginData2;
        SeekBar seekBar;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL3;
        PlaybackState playbackStateLIZ2;
        final TrackPlayable trackPlayable;
        InterfaceC2193541AmL interfaceC2193541AmL;
        PageContext pageContextLJIILIIL2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL4;
        PlaybackState playbackStateLIZ3;
        final boolean zIsPlayingState;
        PageContext pageContextLJIILIIL3;
        InterfaceC2193541AmL interfaceC2193541AmL2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL5;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL6;
        PlaybackState playbackStateLIZ4;
        ILunaVipPopupTrigger iLunaVipPopupTrigger;
        ILunaVipPopupTrigger.Type type;
        PageContext pageContextLJIILIIL4;
        DiversionEntranceParam diversionEntranceParam;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL7;
        C2194581Ao1 current2;
        C2194521Anv c2194521Anv;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL8;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL9;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL10;
        PlaybackState playbackStateLIZ5;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL11;
        InterfaceC2193541AmL interfaceC2193541AmL3;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL12;
        InterfaceC2193541AmL interfaceC2193541AmL4;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL13;
        MDLunaDataSource mDLunaDataSource2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL14;
        Long lLJIIIIZZ;
        InterfaceC2193541AmL interfaceC2193541AmL5 = this.c;
        if (interfaceC2193541AmL5 != null && (abstractC2194381AnhLJLLLL14 = interfaceC2193541AmL5.LJLLLL()) != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL14.LJIIIIZZ()) != null) {
            jLongValue = lLJIIIIZZ.longValue();
        } else {
            jLongValue = this.j;
        }
        long startTime = getStartTime();
        this.e = RangesKt___RangesKt.coerceAtMost(j, getEndTime());
        C2194581Ao1 c2194581Ao1 = this.a;
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194581Ao1) != null) {
            lunaOriginData = mDLunaDataSource2.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (!(lunaOriginData instanceof TrackPlayable)) {
            lunaOriginData = null;
        }
        if (lunaOriginData != null && LunaCommercializationAB.LIZ() && C2193501AmH.LIZJ(lunaOriginData) && ((startTime > j || j > getEndTime()) && (interfaceC2193541AmL3 = this.c) != null && (abstractC2194381AnhLJLLLL12 = interfaceC2193541AmL3.LJLLLL()) != null && abstractC2194381AnhLJLLLL12.LJIJJLI() && (interfaceC2193541AmL4 = this.c) != null && (abstractC2194381AnhLJLLLL13 = interfaceC2193541AmL4.LJLLLL()) != null)) {
            abstractC2194381AnhLJLLLL13.pause(null);
        }
        InterfaceC2193541AmL interfaceC2193541AmL6 = this.c;
        if (interfaceC2193541AmL6 != null && (abstractC2194381AnhLJLLLL11 = interfaceC2193541AmL6.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL11.LIZ();
        }
        PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_START;
        final long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j, getEndTime());
        InterfaceC2193541AmL interfaceC2193541AmL7 = this.c;
        if (interfaceC2193541AmL7 != null && (abstractC2194381AnhLJLLLL10 = interfaceC2193541AmL7.LJLLLL()) != null && (playbackStateLIZ5 = abstractC2194381AnhLJLLLL10.LIZ()) != null && playbackStateLIZ5.isPlayingState()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && getEndTime() - jCoerceAtMost < 1000) {
            InterfaceC2193541AmL interfaceC2193541AmL8 = this.c;
            if (interfaceC2193541AmL8 != null && (abstractC2194381AnhLJLLLL9 = interfaceC2193541AmL8.LJLLLL()) != null) {
                AbstractC2194381Anh.LJJIIZ(abstractC2194381AnhLJLLLL9, RangesKt___RangesKt.coerceAtLeast(jCoerceAtMost - startTime, 0L));
            }
        } else {
            InterfaceC2193541AmL interfaceC2193541AmL9 = this.c;
            if (interfaceC2193541AmL9 != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL9.LJLLLL()) != null) {
                AbstractC2194381Anh.LJJIIZ(abstractC2194381AnhLJLLLL2, RangesKt___RangesKt.coerceAtLeast(jCoerceAtMost - startTime, 0L));
            }
            InterfaceC2193541AmL interfaceC2193541AmL10 = this.c;
            if (interfaceC2193541AmL10 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL10.LJLLLL()) != null) {
                playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ();
            } else {
                playbackStateLIZ = null;
            }
            if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_STOPPED) {
                this.j = RangesKt___RangesKt.coerceAtLeast(jCoerceAtMost - startTime, 0L);
            }
        }
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCoerceAtMost - startTime, 0L);
        float f = this.h;
        float f2 = jLongValue / f;
        float f3 = jCoerceAtLeast / f;
        InterfaceC2193541AmL interfaceC2193541AmL11 = this.c;
        if (interfaceC2193541AmL11 != null && (abstractC2194381AnhLJLLLL8 = interfaceC2193541AmL11.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL8.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (c2194521Anv = (C2194521Anv) current) != null) {
            str2 = c2194521Anv.LIZLLL;
        } else {
            str2 = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL12 = this.c;
        if (interfaceC2193541AmL12 != null && (abstractC2194381AnhLJLLLL7 = interfaceC2193541AmL12.LJLLLL()) != null && (current2 = abstractC2194381AnhLJLLLL7.getCurrent()) != null) {
            id = current2.getId();
        } else {
            id = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL13 = this.c;
        if (interfaceC2193541AmL13 != null) {
            pageContextLJIILIIL = interfaceC2193541AmL13.LJIILIIL();
        } else {
            pageContextLJIILIIL = null;
        }
        MiniLunaCommonParams commonParams = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        map.put("from_action", "progress_bar_move");
        map.put("start_place", String.valueOf(jLongValue));
        map.put("start_place_pct", String.valueOf(f2));
        map.put("end_place", String.valueOf(jCoerceAtLeast));
        map.put("end_place_pct", String.valueOf(f3));
        map.put("group_id", String.valueOf(id));
        map.put("group_type", String.valueOf(str2));
        map.put("move_position", str);
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        MiniLunaLoggerUtil.LIZ(eventMapBuilder, commonParams);
        eventMapBuilder.appendParam(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("progress_bar_move", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logProgressBarMoveEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
        C2194581Ao1 c2194581Ao12 = this.a;
        if ((c2194581Ao12 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao12) != null) {
            lunaOriginData2 = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData2 = null;
        }
        if ((lunaOriginData2 instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData2) != null) {
            if (LunaCommercializationAB.LIZ()) {
                if (C2193501AmH.LIZJ(trackPlayable)) {
                    if (startTime <= j && j <= getEndTime()) {
                        return;
                    }
                    InterfaceC2193541AmL interfaceC2193541AmL14 = this.c;
                    if (!(interfaceC2193541AmL14 instanceof ILunaVipPopupTrigger) || (iLunaVipPopupTrigger = (ILunaVipPopupTrigger) interfaceC2193541AmL14) == null) {
                        return;
                    }
                    if (interfaceC2193541AmL14 != null && (pageContextLJIILIIL4 = interfaceC2193541AmL14.LJIILIIL()) != null && (diversionEntranceParam = pageContextLJIILIIL4.e) != null && diversionEntranceParam.LIZ()) {
                        type = ILunaVipPopupTrigger.Type.SNACK_BAR;
                    } else {
                        type = ILunaVipPopupTrigger.Type.POP_UP;
                    }
                    iLunaVipPopupTrigger.ho(type, null, "track_preview_finish", getVIPEventParamsForFE());
                    return;
                }
                return;
            }
            if (C2194531Anw.LJIJJ(trackPlayable) && j - startTime < 0) {
                InterfaceC2193541AmL interfaceC2193541AmL15 = this.c;
                if (interfaceC2193541AmL15 != null && (abstractC2194381AnhLJLLLL6 = interfaceC2193541AmL15.LJLLLL()) != null && (playbackStateLIZ4 = abstractC2194381AnhLJLLLL6.LIZ()) != null) {
                    zIsPlayingState = playbackStateLIZ4.isPlayingState();
                } else {
                    zIsPlayingState = false;
                }
                MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter = MiniLunaDiversionPopupCenter.LIZ;
                InterfaceC2193541AmL interfaceC2193541AmL16 = this.c;
                if (interfaceC2193541AmL16 != null) {
                    pageContextLJIILIIL3 = interfaceC2193541AmL16.LJIILIIL();
                } else {
                    pageContextLJIILIIL3 = null;
                }
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView$onFinishSeek$3$isNoticeShow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String id2;
                        InterfaceC2193541AmL interfaceC2193541AmL17;
                        AbstractC2194381Anh abstractC2194381AnhLJLLLL15;
                        AbstractC2194381Anh abstractC2194381AnhLJLLLL16;
                        C2194581Ao1 current3;
                        InterfaceC2193541AmL interfaceC2193541AmL18 = this.this$0.c;
                        if (interfaceC2193541AmL18 != null && (abstractC2194381AnhLJLLLL16 = interfaceC2193541AmL18.LJLLLL()) != null && (current3 = abstractC2194381AnhLJLLLL16.getCurrent()) != null) {
                            id2 = current3.getId();
                        } else {
                            id2 = null;
                        }
                        if (Intrinsics.areEqual(id2, trackPlayable.getPlayableId()) && zIsPlayingState && (interfaceC2193541AmL17 = this.this$0.c) != null && (abstractC2194381AnhLJLLLL15 = interfaceC2193541AmL17.LJLLLL()) != null) {
                            abstractC2194381AnhLJLLLL15.LJJIIJZLJL(null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                miniLunaDiversionPopupCenter.getClass();
                if (MiniLunaDiversionPopupCenter.LIZIZ(trackPlayable, pageContextLJIILIIL3, function0) == MiniLunaDiversionPopupCenter.DiversionPopupShowResult.SUCCESS && (interfaceC2193541AmL2 = this.c) != null && (abstractC2194381AnhLJLLLL5 = interfaceC2193541AmL2.LJLLLL()) != null) {
                    abstractC2194381AnhLJLLLL5.pause(null);
                }
            } else if (C2194531Anw.LJIJJ(trackPlayable) && j - getEndTime() > 0 && ((interfaceC2193541AmL = this.c) == null || (abstractC2194381AnhLJLLLL4 = interfaceC2193541AmL.LJLLLL()) == null || (playbackStateLIZ3 = abstractC2194381AnhLJLLLL4.LIZ()) == null || !playbackStateLIZ3.isPlayingState())) {
                MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter2 = MiniLunaDiversionPopupCenter.LIZ;
                InterfaceC2193541AmL interfaceC2193541AmL17 = this.c;
                if (interfaceC2193541AmL17 != null) {
                    pageContextLJIILIIL2 = interfaceC2193541AmL17.LJIILIIL();
                } else {
                    pageContextLJIILIIL2 = null;
                }
                miniLunaDiversionPopupCenter2.getClass();
                MiniLunaDiversionPopupCenter.LIZIZ(trackPlayable, pageContextLJIILIIL2, null);
            }
        }
        InterfaceC2193541AmL interfaceC2193541AmL18 = this.c;
        if ((interfaceC2193541AmL18 != null && (abstractC2194381AnhLJLLLL3 = interfaceC2193541AmL18.LJLLLL()) != null && (playbackStateLIZ2 = abstractC2194381AnhLJLLLL3.LIZ()) != null && playbackStateLIZ2.isPlayingState()) || (seekBar = this.d) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(seekBar, new Runnable() { // from class: X.1AmG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SeekBar mSeekBar = this.a.getMSeekBar();
                if (mSeekBar != null) {
                    UpdateSeekBarType updateSeekBarType = UpdateSeekBarType.PLAYBACK_TIME_CHANGED;
                    SeekContainerView seekContainerView = this.a;
                    long j2 = seekContainerView.h;
                    SeekBarType seekBarType = SeekBarType.SHOW_CHORUS_START_AND_END_POINT;
                    float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(jCoerceAtMost, seekContainerView.getEndTime()), this.a.getStartTime());
                    mSeekBar.LJII(new C2200131Awy(updateSeekBarType, j2, seekBarType, this.a.LJFF(), this.a.getStartChorus(), this.a.getEndChorus(), true, fCoerceAtLeast / r3.h, 0.0f, false, 1048));
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0021 A[PHI: r1
      0x0021: PHI (r1v1 long) = (r1v0 long), (r1v3 long), (r1v3 long), (r1v3 long) binds: [B:15:0x001e, B:6:0x000a, B:8:0x000e, B:10:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2200151Ax0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(float r5, long r6, boolean r8, X.C2200131Awy r9) {
        /*
            r4 = this;
            if (r8 == 0) goto L1b
            X.1AuI r0 = r4.getStartChorus()
            if (r0 == 0) goto L1b
            long r1 = r0.LIZLLL
        La:
            if (r9 == 0) goto L21
            X.1AuI r0 = r9.LJI
            if (r0 == 0) goto L21
            boolean r3 = r0.LJ
            r0 = 1
            if (r3 != r0) goto L21
            java.lang.String r0 = "chorus_point"
        L17:
            r4.LJIIJ(r1, r0)
            return
        L1b:
            float r0 = (float) r6
            float r5 = r5 * r0
            long r1 = (long) r5
            if (r8 == 0) goto L21
            goto La
        L21:
            java.lang.String r0 = "else"
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekContainerView.LIZLLL(float, long, boolean, X.1Awy):void");
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJI(float f, float f2, long j, boolean z, C2200131Awy c2200131Awy) {
        String str;
        C2198471AuI c2198471AuI;
        if (z && c2200131Awy != null && (c2198471AuI = c2200131Awy.LJI) != null && c2198471AuI.LJ) {
            str = "chorus_point";
        } else {
            str = "else";
        }
        LJIIJ((long) (f2 * j), str);
    }
}

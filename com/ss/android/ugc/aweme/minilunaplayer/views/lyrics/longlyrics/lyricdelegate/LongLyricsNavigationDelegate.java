package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.lyricdelegate;

import X.AbstractC1363360lTP;
import X.AbstractC2194381Anh;
import X.C2191591AjC;
import X.C2193671AmY;
import X.C2194571Ao0;
import X.C2194581Ao1;
import X.C2194621Ao5;
import X.C2198441AuF;
import X.C2198521AuN;
import X.C510070Jsg;
import X.InterfaceC1363350lTO;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.IndicatorAlignPositionWithLyric;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LongLyricsNavigationDelegate extends AbstractC1363360lTP<C2198521AuN> {
    public final InterfaceC1363350lTO LIZLLL;
    public final PageContext LJ;
    public boolean LJFF;

    @Override // X.AbstractC1363360lTP
    public final void LIZ() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        TrackPlayable trackPlayableLIZIZ;
        C2198521AuN c2198521AuN = (C2198521AuN) this.LIZJ;
        if (c2198521AuN != null) {
            InterfaceC1363350lTO interfaceC1363350lTO = this.LIZLLL;
            if (interfaceC1363350lTO != null) {
                abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL();
            } else {
                abstractC2194381AnhLJLLLL = null;
            }
            c2198521AuN.e = abstractC2194381AnhLJLLLL;
            if (abstractC2194381AnhLJLLLL != null) {
                abstractC2194381AnhLJLLLL.LJIJ(c2198521AuN.f);
            }
            AbstractC2194381Anh abstractC2194381Anh = c2198521AuN.e;
            if (abstractC2194381Anh != null && (current = abstractC2194381Anh.getCurrent()) != null && (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) != null) {
                c2198521AuN.d.postValue(trackPlayableLIZIZ);
            }
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<TrackPlayable> mutableLiveData;
        MutableLiveData<Object> mutableLiveData2;
        C2198521AuN c2198521AuN = (C2198521AuN) this.LIZJ;
        if (c2198521AuN != null && (mutableLiveData2 = c2198521AuN.c) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData2, new ALambdaS890S0100000_6(this, 699));
        }
        C2198521AuN c2198521AuN2 = (C2198521AuN) this.LIZJ;
        if (c2198521AuN2 != null && (mutableLiveData = c2198521AuN2.d) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData, new ALambdaS930S0100000_46(this, 572));
        }
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView, new ACListenerS43S0100000_6(this, 528));
        parentView.setContentDescription("已进入长歌词页面，双击可退出");
        parentView.sendAccessibilityEvent(8);
    }

    public final C2193671AmY LIZLLL(TrackPlayable trackPlayable) {
        PageContext pageContextLIZ;
        int iLIZIZ = C2194571Ao0.LIZIZ(trackPlayable.getTrack());
        int iLIZ = C2194571Ao0.LIZ(trackPlayable.getTrack());
        int iLIZJ = C2194571Ao0.LIZJ(trackPlayable.getTrack());
        LongLyricsTheme longLyricsThemeLIZ = C2198441AuF.LIZ(this.LIZIZ);
        Integer numValueOf = Integer.valueOf(iLIZIZ);
        Parcelable.Creator<LongLyricsTheme> creator = LongLyricsTheme.CREATOR;
        int i = longLyricsThemeLIZ.a;
        int i2 = longLyricsThemeLIZ.b;
        int i3 = longLyricsThemeLIZ.c;
        float f = longLyricsThemeLIZ.d;
        float f2 = longLyricsThemeLIZ.e;
        float f3 = longLyricsThemeLIZ.f;
        int i4 = longLyricsThemeLIZ.f11287m;
        int i5 = longLyricsThemeLIZ.n;
        int i6 = longLyricsThemeLIZ.o;
        int i7 = longLyricsThemeLIZ.p;
        int i8 = longLyricsThemeLIZ.q;
        int i9 = longLyricsThemeLIZ.r;
        int i10 = longLyricsThemeLIZ.s;
        int i11 = longLyricsThemeLIZ.f11288t;
        float f4 = longLyricsThemeLIZ.u;
        float f5 = longLyricsThemeLIZ.v;
        int i12 = longLyricsThemeLIZ.w;
        boolean z = longLyricsThemeLIZ.x;
        IndicatorAlignPositionWithLyric indicatorAlignPosition = longLyricsThemeLIZ.y;
        int i13 = longLyricsThemeLIZ.z;
        boolean z2 = longLyricsThemeLIZ.A;
        float f6 = longLyricsThemeLIZ.B;
        float f7 = longLyricsThemeLIZ.C;
        float f8 = longLyricsThemeLIZ.D;
        float f9 = longLyricsThemeLIZ.E;
        float f10 = longLyricsThemeLIZ.F;
        int i14 = longLyricsThemeLIZ.G;
        boolean z3 = longLyricsThemeLIZ.H;
        int i15 = longLyricsThemeLIZ.I;
        Intrinsics.checkNotNullParameter(indicatorAlignPosition, "indicatorAlignPosition");
        LongLyricsTheme longLyricsTheme = new LongLyricsTheme(i, i2, i3, f, f2, f3, iLIZIZ, iLIZIZ, iLIZ, iLIZ, numValueOf, iLIZJ, i4, i5, i6, i7, i8, i9, i10, i11, f4, f5, i12, z, indicatorAlignPosition, i13, z2, f6, f7, f8, f9, f10, i14, z3, i15);
        Bundle bundle = new Bundle();
        PageContext pageContext = this.LJ;
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            pageContextLIZ = C2191591AjC.LIZ(pageContext);
        } else {
            pageContextLIZ = null;
        }
        bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
        bundle.putParcelable("key_long_lyrics_data", longLyricsTheme);
        C2193671AmY c2193671AmY = new C2193671AmY(this.LIZLLL);
        c2193671AmY.q = trackPlayable;
        c2193671AmY.setArguments(bundle);
        return c2193671AmY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongLyricsNavigationDelegate(MDBaseFragment hostFragment, InterfaceC1363350lTO interfaceC1363350lTO, PageContext pageContext) {
        super(C2198521AuN.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.LIZLLL = interfaceC1363350lTO;
        this.LJ = pageContext;
    }
}

package com.ss.android.ugc.aweme.search.components.media;

import X.C0Y3F;
import X.C0Y3G;
import X.C0Y3J;
import X.InterfaceC20093313cu;
import X.InterfaceC872040Y2t;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS134S0110000_21;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS165S0101000_21;
import kotlin.jvm.internal.ALambdaS18S0102000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS31S1110000_21;
import kotlin.jvm.internal.ALambdaS35S1201000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchVideoListenerDelegate implements C0Y3F {
    public final SearchVideoDataProvider a;
    public final InterfaceC872040Y2t b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, float f) {
    }

    public final Set<C0Y3F> LIZIZ() {
        return (Set) this.c.getValue();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        LJ(new ALambdaS852S0100000_21(this, 909));
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        LJ(new ALambdaS852S0100000_21(this, 912));
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLI() {
        LJ(new ALambdaS852S0100000_21(this, 910));
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJ(new ALambdaS852S0100000_21(this, 913));
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        LJ(new ALambdaS852S0100000_21(this, 911));
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LJ(new ALambdaS852S0100000_21(this, 915));
    }

    @Override // X.C0Y3F
    public final boolean S3() {
        return ((Boolean) LJ(new ALambdaS852S0100000_21(this, 914))).booleanValue();
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
        LJ(new ALambdaS165S0101000_21(this, i, 1));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
        LJ(new ALambdaS134S0110000_21(this, z, 0));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
        LJ(new ALambdaS134S0110000_21(this, z, 1));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(MediaError mediaError) {
        LJ(new ALambdaS546S0200000_21(this, mediaError, 78));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(final float f) {
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onPlayProgressChange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                float f2 = f;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onPlayProgressChange(f2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        LJ(new ALambdaS546S0200000_21(this, playerFirstFrameEvent, 80));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderReady(PlayerEvent playerEvent) {
        LJ(new ALambdaS546S0200000_21(this, playerEvent, 81));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(MediaError mediaError) {
        LJ(new ALambdaS546S0200000_21(this, mediaError, 82));
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        LJ(new ALambdaS546S0200000_21(this, surfaceTexture, 83));
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJ(new ALambdaS546S0200000_21(this, v, 84));
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJ(new ALambdaS546S0200000_21(this, v, 85));
    }

    public final void LIZ(C0Y3F c0y3f) {
        if (this.f) {
            ((Set) this.d.getValue()).add(c0y3f);
        } else {
            LIZIZ().add(c0y3f);
        }
    }

    public final boolean LIZJ(String str) {
        Aweme aweme = this.a.d;
        if (aweme == null) {
            return false;
        }
        return TextUtils.equals(str, aweme.getAid());
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 14));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 15));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 16));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 17));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 18));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 20));
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPreparePlay(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 21));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 22));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 23));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (!LIZJ(str)) {
            return;
        }
        Set<C0Y3F> setLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onPlayCompleted(str);
            arrayList.add(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LJ(Function0<? extends T> function0) {
        this.f = true;
        T tInvoke = function0.invoke();
        this.f = false;
        if (!((Set) this.d.getValue()).isEmpty()) {
            Iterator it = ((Set) this.d.getValue()).iterator();
            while (it.hasNext()) {
                LIZIZ().add(it.next());
            }
            ((Set) this.d.getValue()).clear();
        }
        if (true ^ ((Set) this.e.getValue()).isEmpty()) {
            Iterator it2 = ((Set) this.e.getValue()).iterator();
            while (it2.hasNext()) {
                LIZIZ().remove(it2.next());
            }
            ((Set) this.e.getValue()).clear();
        }
        return tInvoke;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS197S1100000_21(this, str, 19));
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(final String str, final long j) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onBufferedTimeMs.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                long j2 = j;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onBufferedTimeMs(str2, j2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        LJ(new ALambdaS18S0102000_21(this, i, i2, 0));
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        LJ(new ALambdaS18S0102000_21(this, i, i2, 1));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS31S1110000_21(this, str, z, 0));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS31S1110000_21(this, str, z, 1));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS31S1110000_21(this, str, z, 2));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS546S0200000_21(this, mediaError, 79));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS150S1200000_21(this, str, jSONObject, 16));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS150S1200000_21(this, str, playerFirstFrameEvent, 17));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS150S1200000_21(this, str, mediaError, 18));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS31S1110000_21(this, str, z, 4));
    }

    public SearchVideoListenerDelegate(SearchVideoDataProvider dataProvider, InterfaceC872040Y2t core) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(core, "core");
        this.a = dataProvider;
        this.b = core;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(493));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(492));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(494));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS31S1110000_21(this, str, z, 3));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(final String str, final int i) {
        Integer numValueOf;
        ScrollStateObserver scrollStateObserverLJIIJ;
        if (!LIZJ(str)) {
            return;
        }
        a0 a0Var = this.a.f12094m;
        if (a0Var != null && (scrollStateObserverLJIIJ = a0Var.LJIIJ()) != null) {
            numValueOf = Integer.valueOf(scrollStateObserverLJIIJ.LJIIJJI());
        } else {
            numValueOf = null;
        }
        EventBusWrapper.post(new C0Y3J(numValueOf));
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onPlayCompleted.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                int i2 = i;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onPlayCompleted(str2, i2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(final String str, final long j, final int i) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onBufferedPercent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                long j2 = j;
                int i2 = i;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onBufferedPercent(str2, j2, i2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(final String str, final int i, final float f) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onSeekStart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                int i2 = i;
                float f2 = f;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onSeekStart(str2, i2, f2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(final String str, final int i, final int i2) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onVideoSizeChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                int i3 = i;
                int i4 = i2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onVideoSizeChanged(str2, i3, i4);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(final String str, final long j, final long j2) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate.onPlayProgressChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<C0Y3F> setLIZIZ = SearchVideoListenerDelegate.this.LIZIZ();
                String str2 = str;
                long j3 = j;
                long j4 = j2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
                Iterator<T> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    ((C0Y3G) it.next()).onPlayProgressChange(str2, j3, j4);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }

    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS35S1201000_21(this, str, i, jSONObject, 0));
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        if (!LIZJ(str)) {
            return;
        }
        LJ(new ALambdaS35S1201000_21(this, str, iResolution, i, 1));
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceTextureSizeChanged(i, i2);
    }
}

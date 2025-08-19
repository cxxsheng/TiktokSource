package com.ss.android.ugc.aweme.discover.mixfeed.player.live;

import X.AbstractC874830YDm;
import X.C0XNL;
import X.C0Y9M;
import X.C0YB9;
import X.C0YBG;
import X.C0YN2;
import X.C1184410gom;
import X.InterfaceC872110Y3a;
import X.InterfaceC873680Y9b;
import X.InterfaceC909250Zey;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveView extends FrameLayout implements InterfaceC873680Y9b, InterfaceC909250Zey {
    public boolean a;
    public boolean b;
    public final SearchLiveCore c;
    public final Lazy d;
    public InterfaceC909250Zey e;
    public boolean f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchLiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC909250Zey
    public final void onStop() {
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZIZ() {
        getDataProvider();
    }

    public final SearchLiveCore getLiveCore() {
        return this.c;
    }

    public final boolean getOutCorner() {
        return this.a;
    }

    public final boolean getTopCornerOnly() {
        return this.b;
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() {
        getDataProvider();
    }

    @Override // X.InterfaceC909250Zey
    public final void onDestroy() {
        getDataProvider();
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
        getDataProvider();
    }

    @Override // X.InterfaceC909250Zey
    public final void onLoading() {
        getDataProvider();
    }

    private final InterfaceC872110Y3a getMediaHelper() {
        return getDataProvider().d;
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.c.LJJLIIIJLLLLLLLZ();
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.LIZJ();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        this.f = true;
        getDataProvider();
        if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
            C1184410gom.LIZJ(this);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void LJFF() {
        this.c.LIZIZ();
        getDataProvider();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        InterfaceC872110Y3a mediaHelper = getMediaHelper();
        if (mediaHelper != null) {
            mediaHelper.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        InterfaceC872110Y3a mediaHelper = getMediaHelper();
        if (mediaHelper != null) {
            mediaHelper.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        InterfaceC872110Y3a mediaHelper = getMediaHelper();
        if (mediaHelper != null) {
            mediaHelper.LJJLI();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        InterfaceC872110Y3a mediaHelper = getMediaHelper();
        if (mediaHelper != null) {
            mediaHelper.LJLJLLL(50L);
        }
    }

    public final C0Y9M getDataProvider() {
        return (C0Y9M) this.d.getValue();
    }

    @Override // X.InterfaceC909250Zey
    public final void onPlaying() {
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.onPlaying();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC872110Y3a mediaHelper = getMediaHelper();
        if (mediaHelper != null) {
            mediaHelper.onDestroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ItemMobParam itemMobParam;
        super.onAttachedToWindow();
        if (SearchItemParamsWeakMapRemoveOpt.LIZ() && (itemMobParam = getDataProvider().g) != null) {
            C1184410gom.LIZIZ(this, itemMobParam);
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
        this.f = true;
        this.c.LJJIJ(true);
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.onFinish();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        this.f = true;
        this.c.LJJIJ(false);
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.onPause();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        Aweme aweme;
        Room roomLIZ;
        Aweme aweme2 = getDataProvider().f;
        Room roomLIZ2 = null;
        if (aweme2 != null) {
            roomLIZ2 = AwemeUtilsKt.LIZ(aweme2);
        }
        if ((roomLIZ2 == null || !roomLIZ2.liveTypeAudio) && (((aweme = getDataProvider().f) == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || !roomLIZ.isOfficialChannelRoom) && this.f)) {
            this.f = false;
            this.c.LJIILLIIL(true);
        }
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.onFirstFrame();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onIdle() {
        if (!this.a && getContext() != null) {
            if (this.b) {
                C0YN2.LJIIJ(this, 2, true, true, false, false);
            } else {
                C0YN2.LJIIJ(this, 2, true, true, true, true);
            }
        }
        getDataProvider();
    }

    public final void setOutCorner(boolean z) {
        this.a = z;
    }

    public final void setTopCornerOnly(boolean z) {
        this.b = z;
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void refreshStreamUrl(IRoom iRoom) {
        this.c.LJJIII(iRoom);
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.l.SearchLiveView", "com_ss_android_ugc_aweme_discover_mixfeed_player_live_SearchLiveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(C0YB9 mob) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(mob, "mob");
        SearchLiveCore searchLiveCore = this.c;
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 370);
        searchLiveCore.getClass();
        Object objInvoke = aLambdaS852S0100000_21.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(searchLiveCore.hashCode());
        sb.append(" removeLiveStatusListener: ");
        if (objInvoke != null) {
            numValueOf = Integer.valueOf(objInvoke.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        SearchLiveStatusListenerDelegate statusDelegate = searchLiveCore.getStatusDelegate();
        if (objInvoke != null) {
            statusDelegate.getClass();
            statusDelegate.LIZLLL().remove(objInvoke);
        }
        this.e = mob;
        this.c.LIZ(new ALambdaS852S0100000_21(this, 371));
    }

    public final void LIZLLL(Aweme aweme, ItemMobParam itemMob) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemMob, "itemMob");
        getDataProvider().g = itemMob;
        C1184410gom.LIZIZ(this, itemMob);
        this.f = true;
        this.c.LIZJ(aweme);
        this.c.LIZIZ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchLiveView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        SearchLiveCore searchLiveCore = new SearchLiveCore(context, attributeSet, 0);
        this.c = searchLiveCore;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 369));
        this.e = new C0YBG(getDataProvider());
        this.f = true;
        searchLiveCore.LIZ(new ALambdaS852S0100000_21(this, 367));
        searchLiveCore.LIZ(new ALambdaS852S0100000_21(this, 368));
        addView(searchLiveCore);
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LIZ(int i, Long l, String str, boolean z) {
        AbstractC874830YDm abstractC874830YDm = getDataProvider().o;
        if (abstractC874830YDm != null) {
            abstractC874830YDm.LIZ(i, l, str, z);
        }
    }
}

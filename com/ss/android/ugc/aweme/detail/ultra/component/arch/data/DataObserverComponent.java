package com.ss.android.ugc.aweme.detail.ultra.component.arch.data;

import X.C0LOB;
import X.C1232340i45;
import X.C1681590tkg;
import X.C20123413hl;
import X.C549580LaD;
import X.C551540LdN;
import X.InterfaceC1700890uFo;
import X.InterfaceC1700900uFp;
import X.InterfaceC549570LaC;
import X.InterfaceC551280Lcx;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DataObserverComponent extends C0LOB implements InterfaceC551280Lcx {
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 214));
    public int c = -1;
    public final C1232340i45 h = new C1232340i45();

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        InterfaceC549570LaC interfaceC549570LaCLJIILL = LJIILL();
        Intrinsics.checkNotNull(interfaceC549570LaCLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        int i = ((UltraDetailFeedContextImpl) interfaceC549570LaCLJIILL).c.LJ;
        if (i != 0) {
            this.c = i;
        }
        LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 15));
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ = LJIILL().kV().LJJ();
        if (loadMoreFrameLayoutLJJ != null) {
            loadMoreFrameLayoutLJJ.LIZ(new InterfaceC1700900uFp() { // from class: X.0LOl
                @Override // X.InterfaceC1700900uFp
                public final void onShow() {
                    this.LIZ.d = true;
                }
            });
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ2 = LJIILL().kV().LJJ();
        if (loadMoreFrameLayoutLJJ2 != null) {
            loadMoreFrameLayoutLJJ2.LIZIZ(new InterfaceC1700890uFo() { // from class: X.0LOm
                @Override // X.InterfaceC1700890uFo
                public final void onHide() {
                    this.a.d = false;
                }

                @Override // X.InterfaceC1700890uFo
                public final void onShow() {
                    this.a.d = true;
                }
            });
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        VideoCoverPreloader.LJI.getClass();
        VideoCoverPreloader.LJII.getValue().LIZLLL(LJIILL().R90().getPlaySceneID());
    }

    @Override // X.C0LOB
    public final void LJIJ(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.h.LIZIZ(event.LIZ, event.LIZIZ, LJIILL().R90().getSimKitSceneID(), C549580LaD.LIZ(LJIILL()));
    }

    public final void LJIJJ(int i, List list) {
        int size;
        Aweme aweme;
        String strLIZ = C549580LaD.LIZ(LJIILL());
        if (list != null) {
            size = list.size();
        } else {
            size = -1;
        }
        C20123413hl.LJI(size, strLIZ);
        if (list != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            aweme = null;
        }
        Aweme awemeLIZ = C551540LdN.LIZ(aweme);
        if (awemeLIZ != null) {
            C20123413hl.LIZ(Integer.valueOf(awemeLIZ.getAwemeType()), C549580LaD.LIZ(LJIILL()), "aweme_type");
            C20123413hl.LIZ(Integer.valueOf(i), C549580LaD.LIZ(LJIILL()), "cur_position");
        }
    }
}

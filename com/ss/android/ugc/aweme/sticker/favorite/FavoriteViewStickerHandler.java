package com.ss.android.ugc.aweme.sticker.favorite;

import X.C0R3E;
import X.C0RQ2;
import X.C1826370xWC;
import X.C700330RSi;
import X.C701110RVi;
import X.InterfaceC1826580xWX;
import X.InterfaceC288860BDt;
import X.InterfaceC700130RRo;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FavoriteViewStickerHandler extends C0RQ2 implements StickerViewStateListener, InterfaceC1826580xWX {
    public final AppCompatActivity b;
    public final LifecycleOwner c;
    public final InterfaceC288860BDt d;
    public final InterfaceC700130RRo e;
    public final IStickerMob f;
    public final C0R3E g;
    public final Function2<Effect, Boolean, Unit> h;
    public final Function1<Effect, Boolean> i;
    public final Function0<C1826370xWC> j;
    public FavoriteSticker k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Effect f12758m;

    @Override // X.C0RQ2
    public boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.l;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.f12758m = null;
        FavoriteSticker favoriteSticker = this.k;
        if (favoriteSticker != null) {
            LJIIIIZZ(favoriteSticker, false);
            favoriteSticker.LIZ(null);
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        FavoriteSticker favoriteSticker = this.k;
        if (favoriteSticker != null) {
            LJIIIIZZ(favoriteSticker, true);
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        FavoriteSticker favoriteSticker = this.k;
        if (favoriteSticker != null) {
            LJIIIIZZ(favoriteSticker, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        AppCompatActivity appCompatActivity = this.b;
        LifecycleOwner lifecycleOwner = this.c;
        InterfaceC700130RRo interfaceC700130RRo = this.e;
        IStickerMob iStickerMob = this.f;
        InterfaceC288860BDt interfaceC288860BDt = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.oh8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.lm1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = new FavoriteSticker(appCompatActivity, lifecycleOwner, interfaceC700130RRo, iStickerMob, interfaceC288860BDt, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.g, this.j, this.h);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (LJIIIZ(this.f12758m, new ALambdaS847S0100000_16(this, 821))) {
            return;
        }
        C1826370xWC c1826370xWCInvoke = this.j.invoke();
        if (c1826370xWCInvoke != null && c1826370xWCInvoke.LJI && state == StickerViewStateListener.AnimateState.BEFORE_ANIMATE) {
            if (this.f12758m != null && !this.l && this.e.LJJIIJZLJL()) {
                LJIL();
            }
            FavoriteSticker favoriteSticker = this.k;
            if (favoriteSticker != null) {
                favoriteSticker.LIZ(this.f12758m);
            }
        }
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE) {
            C1826370xWC c1826370xWCInvoke2 = this.j.invoke();
            if (c1826370xWCInvoke2 != null && c1826370xWCInvoke2.LJI) {
                return;
            }
            if (this.f12758m != null && !this.l && this.e.LJJIIJZLJL()) {
                LJIL();
            }
            FavoriteSticker favoriteSticker2 = this.k;
            if (favoriteSticker2 != null) {
                favoriteSticker2.LIZ(this.f12758m);
            }
        }
    }

    public final void LJIIIIZZ(FavoriteSticker favoriteSticker, boolean z) {
        this.l = z;
        favoriteSticker.LIZLLL(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (new org.json.JSONObject(r2).optBoolean("forbid_favorite") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r6 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if (r1 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function1<com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Boolean> r0 = r5.i
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L34
            if (r6 == 0) goto L3b
            java.lang.Object r0 = r0.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L34
            r1 = 1
        L15:
            java.lang.String r2 = r6.getExtra()
            if (r2 == 0) goto L38
            int r0 = r2.length()
            if (r0 <= 0) goto L38
            if (r1 != 0) goto L30
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r2)
            java.lang.String r0 = "forbid_favorite"
            boolean r0 = r1.optBoolean(r0)
            if (r0 == 0) goto L3b
        L30:
            r7.invoke()
            return r4
        L34:
            r1 = 0
            if (r6 == 0) goto L38
            goto L15
        L38:
            if (r1 == 0) goto L3b
            goto L30
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler.LJIIIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        FavoriteSticker favoriteSticker;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        if (C701110RVi.LJFF(this.e, session.LIZ)) {
            return;
        }
        Effect effect = session.LIZ;
        this.f12758m = effect;
        if (LJIIIZ(effect, new ALambdaS847S0100000_16(this, 822))) {
            return;
        }
        if (session.LIZJ == RequestSource.UI_CLICK) {
            this.e.LJJJIL(true);
        }
        if (this.e.LJJIIJZLJL() && (favoriteSticker = this.k) != null) {
            LJIIIIZZ(favoriteSticker, true);
            favoriteSticker.LIZ(session.LIZ);
        }
    }

    public FavoriteViewStickerHandler(AppCompatActivity activity, LifecycleOwner lifecycleOwner, InterfaceC288860BDt processor, InterfaceC700130RRo stickerDataManager, IStickerMob stickerMobHelper, C0R3E stickerPreferences, Function2 function2, Function0 configureProvider, int i) {
        function2 = (i & 64) != 0 ? null : function2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(stickerPreferences, "stickerPreferences");
        Intrinsics.checkNotNullParameter(configureProvider, "configureProvider");
        this.b = activity;
        this.c = lifecycleOwner;
        this.d = processor;
        this.e = stickerDataManager;
        this.f = stickerMobHelper;
        this.g = stickerPreferences;
        this.h = function2;
        this.i = null;
        this.j = configureProvider;
    }
}

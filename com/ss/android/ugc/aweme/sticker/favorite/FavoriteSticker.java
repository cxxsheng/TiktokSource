package com.ss.android.ugc.aweme.sticker.favorite;

import X.C0G7E;
import X.C0H1V;
import X.C0R3E;
import X.C1826370xWC;
import X.C1826810xWu;
import X.C413880G4p;
import X.InterfaceC288860BDt;
import X.InterfaceC700130RRo;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.style.StyleView;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public final class FavoriteSticker implements ByteXGenericLifecycleObserver {
    public final AppCompatActivity a;
    public final LifecycleOwner b;
    public final InterfaceC700130RRo c;
    public final IStickerMob d;
    public final InterfaceC288860BDt e;
    public final FrameLayout f;
    public final CheckableImageView g;
    public final C0R3E h;
    public final Function0<C1826370xWC> i;
    public final Function2<Effect, Boolean, Unit> j;
    public C1826810xWu k;
    public final Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f12756m;
    public final StyleView n;
    public final TextView o;
    public final View p;
    public final float q;
    public final float r;
    public CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12757t;
    public ValueAnimator u;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LJ() {
        this.c.LJJIJIIJIL().LIZLLL(new C413880G4p("sticker_category:favorite", 0, 0, 0, 0, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.g.setOnStateChangeListener(null);
        this.g.clearAnimation();
        C1826810xWu c1826810xWu = this.k;
        if (c1826810xWu != null) {
            C0H1V.LJ(c1826810xWu);
            this.k = null;
        }
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final boolean LIZJ(Effect effect) {
        if (effect == null) {
            return false;
        }
        return ((C0G7E) this.f12757t.getValue()).LJIIJ(effect);
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    public final void LIZ(Effect effect) {
        boolean zLIZJ = LIZJ(effect);
        LIZIZ(zLIZJ);
        this.o.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        if (zLIZJ) {
            layoutParams.width = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f070282);
        } else {
            layoutParams.width = (int) this.a.getResources().getDimension(R.dimen.__res_0x7f07027f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, layoutParams);
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            this.g.setImageDrawable(this.l);
            this.o.setText(this.a.getString(R.string.__res_0x7f1185f3));
        } else {
            this.g.setImageDrawable(this.f12756m);
            this.o.setText(this.a.getString(R.string.__res_0x7f1185ee));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0257  */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0H1W, X.0xWu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FavoriteSticker(androidx.appcompat.app.AppCompatActivity r14, androidx.lifecycle.LifecycleOwner r15, X.InterfaceC700130RRo r16, com.ss.android.ugc.aweme.sticker.mob.IStickerMob r17, X.InterfaceC288860BDt r18, android.widget.FrameLayout r19, com.ss.android.ugc.aweme.sticker.widget.CheckableImageView r20, X.C0R3E r21, kotlin.jvm.functions.Function0<X.C1826370xWC> r22, kotlin.jvm.functions.Function2<? super com.ss.android.ugc.effectmanager.effect.model.Effect, ? super java.lang.Boolean, kotlin.Unit> r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.favorite.FavoriteSticker.<init>(androidx.appcompat.app.AppCompatActivity, androidx.lifecycle.LifecycleOwner, X.0RRo, com.ss.android.ugc.aweme.sticker.mob.IStickerMob, X.0BDt, android.widget.FrameLayout, com.ss.android.ugc.aweme.sticker.widget.CheckableImageView, X.0R3E, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):void");
    }
}

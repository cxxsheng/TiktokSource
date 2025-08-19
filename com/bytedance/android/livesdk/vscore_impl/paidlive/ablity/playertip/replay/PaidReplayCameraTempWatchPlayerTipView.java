package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.playertip.replay;

import X.C07NN;
import X.C07U0;
import X.C1634230sWI;
import X.C1756906nc;
import X.C1911507Ty;
import X.C1912407Uh;
import X.C1915807Vp;
import X.C945200aax;
import X.InterfaceC1162204Zt;
import X.InterfaceC1753706n6;
import X.InterfaceC1910507To;
import X.InterfaceC1910707Tq;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class PaidReplayCameraTempWatchPlayerTipView implements C07U0 {
    public final IPaidSceneScope a;
    public final String b;
    public final Lazy c;
    public View d;
    public TextView e;
    public View f;
    public TextView g;
    public C1912407Uh h;
    public CompositeDisposable i;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final InterfaceC1910707Tq LIZJ() {
        return (InterfaceC1910707Tq) C07NN.LIZIZ(this.a).Kg(InterfaceC1910707Tq.class);
    }

    @Override // X.C07VH
    public final void onStop() {
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.i = null;
    }

    public final boolean LIZ() {
        IMainEpisode iMainEpisodeLIZIZ = LIZIZ();
        if (iMainEpisodeLIZIZ != null && iMainEpisodeLIZIZ.isPaidCameraReplay()) {
            return true;
        }
        IMainEpisode iMainEpisodeLIZIZ2 = LIZIZ();
        if (iMainEpisodeLIZIZ2 != null && iMainEpisodeLIZIZ2.isPrivilegeCameraReplay()) {
            return true;
        }
        return false;
    }

    public final IMainEpisode LIZIZ() {
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        if (episodeInvoke != null) {
            return (IMainEpisode) episodeInvoke.castToOrNull(IMainEpisode.class);
        }
        return null;
    }

    @Override // X.C07U0
    public final View getView() {
        if (this.e == null || this.f == null) {
            LIZLLL();
        }
        return (View) this.c.getValue();
    }

    @Override // X.C07U0
    public final void ji0() {
        InterfaceC1910707Tq interfaceC1910707TqLIZJ = LIZJ();
        if (interfaceC1910707TqLIZJ != null) {
            interfaceC1910707TqLIZJ.S5(false);
        }
        View view = this.d;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
        View view2 = this.f;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
        if (interfaceC1910507ToLJI != null) {
            interfaceC1910507ToLJI.Qn();
        }
    }

    public final void LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Observable<Object> observableThrottleFirst;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.i = new CompositeDisposable();
        View view = (View) this.c.getValue();
        TextView textView2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LJIIJ(29)));
        }
        View view2 = (View) this.c.getValue();
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s0c);
        } else {
            textView = null;
        }
        this.e = textView;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
        View view3 = (View) this.c.getValue();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.sz__res_0x7f0a7d16);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (observableThrottleFirst = new C945200aax(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).throttleFirst(500L, TimeUnit.MILLISECONDS)) != null && (disposableSubscribe = observableThrottleFirst.subscribe(new AConsumerS91S0100000_3(this, 601))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.i);
        }
        View view4 = (View) this.c.getValue();
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.sz__res_0x7f0a7d17);
        }
        this.g = textView2;
        View view5 = this.f;
        if (view5 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view5);
        }
    }

    @Override // X.C07U0
    public final void JP(C1912407Uh c1912407Uh) {
        this.h = c1912407Uh;
    }

    public PaidReplayCameraTempWatchPlayerTipView(IPaidSceneScope attachScene) {
        ReplayDataContext replayDataContextLJFF;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayCameraTempWatchPlayerTipView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 420));
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (replayDataContextLJFF = interfaceC1753706n6LIZJ.LJFF(attachScene.getPaidScopeDataProvider().getDataCenter())) != null && (interfaceC1162204ZtVl1 = replayDataContextLJFF.vl1()) != null && (observableOnValueChanged = interfaceC1162204ZtVl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(attachScene.getPaidScopeDataProvider().LIZ()))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 917), 602));
        }
    }

    @Override // X.C07U0
    public final void fC0(boolean z) {
        InterfaceC1910507To interfaceC1910507ToLJI;
        String str;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append("onPlayerTipShow");
        ALogger.i(str2, StringBuilderCache.release(sb));
        if (!LIZ()) {
            View view = this.d;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            TextView textView = this.e;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
            }
            View view2 = this.f;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
                return;
            }
            return;
        }
        if (this.e == null || this.f == null) {
            LIZLLL();
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            C1912407Uh c1912407Uh = this.h;
            if (c1912407Uh != null) {
                str = c1912407Uh.LIZIZ;
            } else {
                str = null;
            }
            textView2.setText(str);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZJ = LIZJ();
        if (interfaceC1910707TqLIZJ != null) {
            interfaceC1910707TqLIZJ.Xb(this);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZJ2 = LIZJ();
        if (interfaceC1910707TqLIZJ2 != null) {
            interfaceC1910707TqLIZJ2.S5(true);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ());
        sb2.append(" updatePaidLivePlayerTipState true");
        String strRelease = StringBuilderCache.release(sb2);
        String str3 = this.b;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(' ');
        sb3.append(strRelease);
        ALogger.i(str3, StringBuilderCache.release(sb3));
        if (z && (interfaceC1910507ToLJI = C1915807Vp.LJI(this.a)) != null) {
            interfaceC1910507ToLJI.SG();
        }
    }

    @Override // X.C07U0
    public final void mf(long j) {
        C07U0 c07u0O2;
        InterfaceC1910707Tq interfaceC1910707TqLIZJ;
        if (!LIZ()) {
            return;
        }
        C1912407Uh c1912407Uh = this.h;
        if (c1912407Uh != null) {
            if (j > 0) {
                String strLIZJ = C1911507Ty.LIZJ(j * 1000);
                TextView textView = this.e;
                if (textView != null) {
                    textView.setText(String.valueOf(StringsKt__StringsJVMKt.replace$default(c1912407Uh.LIZ, "%time%", strLIZJ, false, 4, (Object) null)));
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView2);
                }
                View view = this.f;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
                View view2 = this.d;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
            } else {
                TextView textView3 = this.e;
                if (textView3 != null) {
                    textView3.setText("");
                }
                TextView textView4 = this.e;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView4);
                }
                View view3 = this.f;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view3);
                }
                View view4 = this.d;
                if (view4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view4);
                }
            }
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZJ2 = LIZJ();
        if (interfaceC1910707TqLIZJ2 != null) {
            c07u0O2 = interfaceC1910707TqLIZJ2.O2();
        } else {
            c07u0O2 = null;
        }
        if (!Intrinsics.areEqual(c07u0O2, this) && (interfaceC1910707TqLIZJ = LIZJ()) != null) {
            interfaceC1910707TqLIZJ.Xb(this);
        }
        InterfaceC1910707Tq interfaceC1910707TqLIZJ3 = LIZJ();
        if (interfaceC1910707TqLIZJ3 != null) {
            interfaceC1910707TqLIZJ3.S5(true);
        }
    }
}

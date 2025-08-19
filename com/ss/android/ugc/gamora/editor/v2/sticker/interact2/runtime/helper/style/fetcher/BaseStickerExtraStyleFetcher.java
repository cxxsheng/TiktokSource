package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher;

import X.C0GBK;
import X.C1FCF;
import X.C620802Nn;
import Y.AConsumerS137S0100000_50;
import Y.AFunctionS481S0100000_50;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public abstract class BaseStickerExtraStyleFetcher extends C0GBK {
    public final Context LIZ;
    public boolean LIZIZ;
    public final C1FCF LIZJ;
    public Drawable LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public final List<Function0<Unit>> LJIIIZ;

    public abstract Drawable LIZJ();

    @Override // X.InterfaceC415280G9z
    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZLLL() {
        this.LJIIIIZZ = false;
        Iterator<Function0<Unit>> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            C620802Nn.LIZ(new ALambdaS881S0100000_50(it.next(), (Function0<Unit>) 424));
        }
        ((ArrayList) this.LJIIIZ).clear();
    }

    public BaseStickerExtraStyleFetcher(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new C1FCF(0);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 430));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 431));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 428));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 429));
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.InterfaceC415280G9z
    public final void LIZ(String str, Function0<Unit> function0) {
        boolean z;
        int i;
        int iIntValue;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        if (this.LIZIZ) {
            C620802Nn.LIZ(new ALambdaS881S0100000_50(function0, (Function0<Unit>) 425));
            return;
        }
        boolean z2 = true;
        if (str != null) {
            if (this.LJIIIIZZ) {
                ((ArrayList) this.LJIIIZ).add(function0);
                return;
            }
            this.LJIIIIZZ = true;
            C1FCF c1fcf = new C1FCF(0);
            try {
                JSONObject jSONObject = new JSONObject(str);
                c1fcf.LIZ = jSONObject.optString("atextfont", null);
                Integer numValueOf4 = Integer.valueOf(jSONObject.optInt("textbold", -1));
                if (numValueOf4.intValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue() && numValueOf4.intValue() == 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                c1fcf.LIZIZ = Integer.valueOf(i);
                Integer numValueOf5 = Integer.valueOf(jSONObject.optInt("gradientdirect", -1));
                if (numValueOf5.intValue() >= 0) {
                    iIntValue = numValueOf5.intValue();
                } else {
                    iIntValue = 0;
                }
                String strOptString = jSONObject.optString("textcolorfrom", null);
                if (strOptString != null) {
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString));
                } else {
                    numValueOf = null;
                }
                String strOptString2 = jSONObject.optString("textcolorto", null);
                if (strOptString2 != null) {
                    numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString2));
                } else {
                    numValueOf2 = null;
                }
                if (numValueOf != null) {
                    if (numValueOf2 != null) {
                        c1fcf.LIZJ = new int[]{numValueOf.intValue(), numValueOf2.intValue(), iIntValue};
                    } else {
                        c1fcf.LIZLLL = numValueOf;
                    }
                } else if (numValueOf2 != null) {
                    c1fcf.LIZLLL = numValueOf2;
                }
                String strOptString3 = jSONObject.optString("backgroundcolor", null);
                if (strOptString3 != null) {
                    numValueOf3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strOptString3));
                } else {
                    numValueOf3 = null;
                }
                c1fcf.LJ = numValueOf3;
                Integer numValueOf6 = Integer.valueOf(jSONObject.optInt("radius", -1));
                if (numValueOf6.intValue() < 0) {
                    z2 = false;
                }
                if (!Boolean.valueOf(z2).booleanValue()) {
                    numValueOf6 = null;
                }
                c1fcf.LJFF = numValueOf6;
                c1fcf.LJI = jSONObject.optString("iconurl", null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.h.sty.fet.bas175", "pastiex", "org/json/JSONException", ProfileManager.VERSION);
            }
            Observable.just(c1fcf).subscribeOn(Schedulers.io()).flatMap(new AFunctionS481S0100000_50(new ALambdaS893S0100000_9(this, 1080), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(this, (BaseStickerExtraStyleFetcher) function0, (Function0<Unit>) 59), 58), new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(this, (BaseStickerExtraStyleFetcher) function0, (Function0<Unit>) 60), 58), new Action() { // from class: X.1FCG
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
            return;
        }
        this.LIZIZ = true;
        C620802Nn.LIZ(new ALambdaS881S0100000_50(function0, (Function0<Unit>) 427));
    }
}

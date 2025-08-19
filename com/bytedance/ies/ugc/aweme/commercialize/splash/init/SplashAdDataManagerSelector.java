package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import X.C18TA;
import X.InterfaceC1569450qpo;
import X.InterfaceC21332618Tp;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdDataManagerSelector implements InterfaceC21332618Tp {
    public static final SplashAdDataManagerSelector LIZ = new SplashAdDataManagerSelector();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(58));

    @Override // X.InterfaceC21332618Tp
    public final void LIZLLL() {
        LJIJ().LIZLLL();
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJ() {
        LJIJ().LJ();
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJI() {
        LJIJ().LJI();
    }

    public static InterfaceC21332618Tp LJIJ() {
        return (InterfaceC21332618Tp) LIZIZ.getValue();
    }

    @Override // X.InterfaceC21332618Tp
    public final InterfaceC1569450qpo LJIIL() {
        return LJIJ().LJIIL();
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJIILL(InterfaceC1569450qpo interfaceC1569450qpo) {
        LJIJ().LJIILL(interfaceC1569450qpo);
    }

    @Override // X.InterfaceC21332618Tp
    public final boolean LIZ(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJ().LIZ(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final Long LIZIZ(String str) {
        return LJIJ().LIZIZ(str);
    }

    @Override // X.InterfaceC21332618Tp
    public final String LIZJ(VideoUrlModel videoUrlModel) {
        return LJIJ().LIZJ(videoUrlModel);
    }

    @Override // X.InterfaceC21332618Tp
    public final C18TA LJFF(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJ().LJFF(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJII(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        LJIJ().LJII(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final Pair LJIIIZ(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJ().LJIIIZ(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final String LJIIJ(JSONObject jSONObject) {
        return LJIJ().LJIIJ(jSONObject);
    }

    @Override // X.InterfaceC21332618Tp
    public final boolean LJIILJJIL(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJ().LJIILJJIL(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final List<String> LJIILLIIL(List<String> list) {
        return LJIJ().LJIILLIIL(list);
    }

    @Override // X.InterfaceC21332618Tp
    public final void preload(List<? extends Aweme> awesomeSplashAds) {
        Intrinsics.checkNotNullParameter(awesomeSplashAds, "awesomeSplashAds");
        LJIJ().preload(awesomeSplashAds);
    }

    @Override // X.InterfaceC21332618Tp
    public final boolean LJIIIIZZ(String str, List<String> list) {
        return LJIJ().LJIIIIZZ(str, list);
    }

    @Override // X.InterfaceC21332618Tp
    public final Aweme LJIILIIL(String str, boolean z) {
        return LJIJ().LJIILIIL(str, z);
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJIIZILJ(Context context, List<String> splashIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splashIds, "splashIds");
        LJIJ().LJIIZILJ(context, splashIds);
    }

    @Override // X.InterfaceC21332618Tp
    public final String LJIIJJI(String str, String str2, String str3, boolean z) {
        return LJIJ().LJIIJJI(str, str2, str3, z);
    }
}

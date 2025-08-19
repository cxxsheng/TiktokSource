package com.bytedance.ies.ugc.aweme.photos.service;

import X.InterfaceC1656550t6I;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public interface IPhotosScaleService {
    boolean LIZ(Aweme aweme);

    void LIZIZ(LifecycleOwner lifecycleOwner, AObjectS170S0100000_33 aObjectS170S0100000_33);

    boolean LIZJ(Aweme aweme, Integer num, String str);

    void LIZLLL(Map<String, Object> map);

    void LJ(boolean z, PhotoScaleScene photoScaleScene, int i);

    void LJFF(boolean z);

    @Deprecated(message = "优先使用上面的函数，拿不到 aweme 才调用这个")
    boolean LJI(PhotoScaleScene photoScaleScene, Function0<Unit> function0);

    void LJII(boolean z);

    void LJIIIIZZ(Observer<Pair<Integer, Boolean>> observer);

    boolean LJIIIZ();

    boolean LJIIJ(PhotoScaleScene photoScaleScene);

    boolean LJIIJJI();

    boolean LJIIL(Aweme aweme);

    boolean LJIILIIL(Integer num, String str);

    InterfaceC1656550t6I LJIILJJIL();

    int LJIILL();

    boolean LJIILLIIL();

    boolean LJIIZILJ(int i);

    boolean LJIJ(Aweme aweme, PhotoScaleScene photoScaleScene, Function0<Unit> function0);

    boolean isFlexibleScreen(Context context);

    void resetState();
}

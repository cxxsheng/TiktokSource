package com.ss.android.ugc.aweme.feed.helper.citycard;

import X.C03YA;
import android.animation.Animator;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CityCardVideoMaskHelper {
    public static String LJIIIZ;
    public final View LIZ;
    public final Fragment LIZIZ;
    public View LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public Aweme LJFF;
    public C03YA LJI;
    public Animator LJII;
    public final Lazy LJIIIIZZ;

    public static final class VideoMaskStatus extends ViewModel {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(324));
    }

    public final void LIZ(View view) {
        view.setVisibility(8);
        ((LiveData) ((VideoMaskStatus) this.LJIIIIZZ.getValue()).a.getValue()).setValue(Boolean.FALSE);
    }

    public CityCardVideoMaskHelper(Fragment fragment, View mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = mRootView;
        this.LIZIZ = fragment;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 203));
    }
}

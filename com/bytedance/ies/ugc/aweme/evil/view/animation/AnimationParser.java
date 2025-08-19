package com.bytedance.ies.ugc.aweme.evil.view.animation;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AnimationParser {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final ArrayList<Keyframe> LIZ = new ArrayList<>();
    public final ArrayList<Keyframe> LIZIZ = new ArrayList<>();
    public final ArrayList<Keyframe> LIZJ = new ArrayList<>();
    public final ArrayList<Keyframe> LIZLLL = new ArrayList<>();
    public final ArrayList<Keyframe> LJ = new ArrayList<>();
    public final ArrayList<Keyframe> LJFF = new ArrayList<>();
    public final ArrayList<Keyframe> LJI = new ArrayList<>();
    public final ArrayList<Keyframe> LJII = new ArrayList<>();
    public final ArrayList<Keyframe> LJIIIIZZ = new ArrayList<>();

    public static PropertyValuesHolder LIZIZ(String str, ArrayList arrayList, Function1 function1) {
        Object[] array = arrayList.toArray(new Keyframe[0]);
        if (array != null) {
            Keyframe[] keyframeArr = (Keyframe[]) array;
            PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, (Keyframe[]) Arrays.copyOf(keyframeArr, keyframeArr.length));
            function1.invoke(propertyValuesHolderOfKeyframe);
            Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfKeyframe, "PropertyValuesHolder.ofK…\n    ).apply(extraConfig)");
            return propertyValuesHolderOfKeyframe;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1873910yks LIZ(X.C1873940ykv r34, final java.lang.ref.WeakReference<android.view.View> r35, java.util.List<com.bytedance.ies.ugc.aweme.evil.node.Content> r36, final java.lang.Integer r37, final float r38, final float r39, final float r40) {
        /*
            Method dump skipped, instructions count: 1793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.view.animation.AnimationParser.LIZ(X.0ykv, java.lang.ref.WeakReference, java.util.List, java.lang.Integer, float, float, float):X.0yks");
    }
}

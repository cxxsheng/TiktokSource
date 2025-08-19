package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.collection.RenamedSimpleArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes39.dex */
public class MotionSpec {
    public final RenamedSimpleArrayMap<String, MotionTiming> timings = new RenamedSimpleArrayMap<>();

    public int hashCode() {
        return this.timings.hashCode();
    }

    public long getTotalDuration() {
        int size = this.timings.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            MotionTiming motionTimingValueAt = this.timings.valueAt(i);
            jMax = Math.max(jMax, motionTimingValueAt.getDelay() + motionTimingValueAt.getDuration());
        }
        return jMax;
    }

    public String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.timings + "}\n";
    }

    public boolean hasTiming(String str) {
        if (this.timings.get(str) != null) {
            return true;
        }
        return false;
    }

    public static MotionSpec createSpecFromAnimators(List<Animator> list) {
        MotionSpec motionSpec = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            addTimingFromAnimator(motionSpec, list.get(i));
        }
        return motionSpec;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.timings.equals(((MotionSpec) obj).timings);
        }
        return false;
    }

    public MotionTiming getTiming(String str) {
        if (hasTiming(str)) {
            return this.timings.get(str);
        }
        throw new IllegalArgumentException();
    }

    public void setTiming(String str, MotionTiming motionTiming) {
        this.timings.put(str, motionTiming);
    }

    public static void addTimingFromAnimator(MotionSpec motionSpec, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            motionSpec.setTiming(objectAnimator.getPropertyName(), MotionTiming.createFromAnimator(objectAnimator));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Animator must be an ObjectAnimator: ");
            sb.append(animator);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public static MotionSpec createFromResource(Context context, int i) throws Resources.NotFoundException {
        Animator animatorLoadAnimator;
        try {
            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
        } catch (Exception unused) {
        }
        if (animatorLoadAnimator instanceof AnimatorSet) {
            return createSpecFromAnimators(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
        }
        if (animatorLoadAnimator != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return createSpecFromAnimators(arrayList);
        }
        return null;
    }

    public static MotionSpec createFromAttribute(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return createFromResource(context, resourceId);
        }
        return null;
    }
}

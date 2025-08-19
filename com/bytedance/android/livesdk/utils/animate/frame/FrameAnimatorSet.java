package com.bytedance.android.livesdk.utils.animate.frame;

import X.AbstractC1383760m0J;
import X.C1383750m0I;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.os.Build;
import com.bytedance.android.livesdk.utils.animate.frame.FrameAnimatorSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class FrameAnimatorSet extends AbstractC1383760m0J {
    public TimeInterpolator b;
    public long a = -1;
    public PlayMode c = PlayMode.Sequentially;
    public final ArrayList<Animator> d = new ArrayList<>();

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return 0L;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return false;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long j) {
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.a;
    }

    @Override // android.animation.Animator
    public final TimeInterpolator getInterpolator() {
        return this.b;
    }

    @Override // android.animation.Animator
    public final long getTotalDuration() {
        return LJFF();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlayMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlayMode[] $VALUES;
        public static final PlayMode Sequentially;
        public static final PlayMode Together;

        public static EnumEntries<PlayMode> getEntries() {
            return $ENTRIES;
        }

        public static PlayMode[] values() {
            return (PlayMode[]) $VALUES.clone();
        }

        static {
            PlayMode playMode = new PlayMode("Together", 0);
            Together = playMode;
            PlayMode playMode2 = new PlayMode("Sequentially", 1);
            Sequentially = playMode2;
            PlayMode[] playModeArr = {playMode, playMode2};
            $VALUES = playModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(playModeArr);
        }

        public static PlayMode valueOf(String str) {
            return (PlayMode) Enum.valueOf(PlayMode.class, str);
        }

        public PlayMode(String str, int i) {
        }
    }

    @Override // android.animation.Animator
    public final void cancel() {
        Iterator<Animator> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    @Override // android.animation.Animator
    public final boolean isPaused() {
        ArrayList<Animator> arrayList = this.d;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<Animator> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isPaused()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.animation.Animator
    public final void pause() {
        Animator next;
        int i = C1383750m0I.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Iterator<Animator> it = this.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.isRunning()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Animator animator = next;
                if (animator != null) {
                    animator.pause();
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator<Animator> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().pause();
        }
    }

    @Override // android.animation.Animator
    public final void resume() {
        Animator next;
        int i = C1383750m0I.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Iterator<Animator> it = this.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.isPaused()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Animator animator = next;
                if (animator != null) {
                    animator.resume();
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator<Animator> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().resume();
        }
    }

    public final long LJFF() {
        Animator next;
        int i = C1383750m0I.LIZ[this.c.ordinal()];
        long jLIZ = 0;
        if (i != 1) {
            if (i == 2) {
                ArrayList<Animator> arrayList = this.d;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator<Animator> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (LIZ(it.next()) == -1) {
                            return -1L;
                        }
                    }
                }
                Iterator<Animator> it2 = this.d.iterator();
                while (it2.hasNext()) {
                    jLIZ += LIZ(it2.next());
                }
                return jLIZ;
            }
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<Animator> arrayList2 = this.d;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            Iterator<Animator> it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (LIZ(it3.next()) == -1) {
                    return -1L;
                }
            }
        }
        Iterator<Animator> it4 = this.d.iterator();
        if (!it4.hasNext()) {
            next = null;
        } else {
            next = it4.next();
            if (it4.hasNext()) {
                long jLIZ2 = LIZ(next);
                do {
                    Animator next2 = it4.next();
                    long jLIZ3 = LIZ(next2);
                    if (jLIZ2 < jLIZ3) {
                        next = next2;
                        jLIZ2 = jLIZ3;
                    }
                } while (it4.hasNext());
            }
        }
        Animator animator = next;
        if (animator == null) {
            return 0L;
        }
        return LIZ(animator);
    }

    @Override // android.animation.Animator
    public final void start() {
        Animator next;
        if (this.a > 0) {
            Iterator<Animator> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().setDuration(this.a);
            }
        }
        TimeInterpolator timeInterpolator = this.b;
        if (timeInterpolator != null) {
            Iterator<Animator> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next().setInterpolator(timeInterpolator);
            }
        }
        ArrayList<Animator.AnimatorListener> listeners = getListeners();
        if (listeners != null) {
            Iterator<Animator.AnimatorListener> it3 = listeners.iterator();
            while (it3.hasNext()) {
                it3.next().onAnimationStart(this);
            }
        }
        int i = C1383750m0I.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i == 2) {
                int size = this.d.size();
                if (size >= 2) {
                    int i2 = size - 1;
                    for (final int i3 = 0; i3 < i2; i3++) {
                        TimonTransmit.android_animation_Animator_addListener(this.d.get(i3), new AnimatorListenerAdapter() { // from class: X.0m0H
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.d.get(i3 + 1).start();
                            }
                        });
                    }
                }
                Animator animator = (Animator) CollectionsKt___CollectionsKt.lastOrNull((List) this.d);
                if (animator != null) {
                    TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0m0G
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ArrayList<Animator.AnimatorListener> listeners2 = this.a.getListeners();
                            if (listeners2 != null) {
                                FrameAnimatorSet frameAnimatorSet = this.a;
                                Iterator<Animator.AnimatorListener> it4 = listeners2.iterator();
                                while (it4.hasNext()) {
                                    it4.next().onAnimationEnd(frameAnimatorSet);
                                }
                            }
                        }
                    });
                }
                Animator animator2 = (Animator) CollectionsKt___CollectionsKt.firstOrNull((List) this.d);
                if (animator2 != null) {
                    animator2.start();
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterator<Animator> it4 = this.d.iterator();
        if (!it4.hasNext()) {
            next = null;
        } else {
            next = it4.next();
            if (it4.hasNext()) {
                long jLIZ = LIZ(next);
                do {
                    Animator next2 = it4.next();
                    long jLIZ2 = LIZ(next2);
                    if (jLIZ < jLIZ2) {
                        next = next2;
                        jLIZ = jLIZ2;
                    }
                } while (it4.hasNext());
            }
        }
        Animator animator3 = next;
        if (animator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator3, new AnimatorListenerAdapter() { // from class: X.0m0F
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ArrayList<Animator.AnimatorListener> listeners2 = this.a.getListeners();
                    if (listeners2 != null) {
                        FrameAnimatorSet frameAnimatorSet = this.a;
                        Iterator<Animator.AnimatorListener> it5 = listeners2.iterator();
                        while (it5.hasNext()) {
                            it5.next().onAnimationEnd(frameAnimatorSet);
                        }
                    }
                }
            });
        }
        Iterator<Animator> it5 = this.d.iterator();
        while (it5.hasNext()) {
            it5.next().start();
        }
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long j) {
        this.a = j;
        return this;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.b = timeInterpolator;
    }

    public static long LIZ(Animator animator) {
        if (animator instanceof FrameAnimatorSet) {
            return ((FrameAnimatorSet) animator).LJFF();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return animator.getTotalDuration();
        }
        return animator.getDuration();
    }

    public final void LIZIZ(List<? extends Animator> animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c = PlayMode.Sequentially;
        this.d.clear();
        this.d.addAll(animator);
    }

    public final void LIZJ(Collection<? extends Animator> animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.c = PlayMode.Together;
        this.d.clear();
        this.d.addAll(animator);
    }
}

package com.ss.android.ugc.aweme.feed.long_press_panel.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class DampReboundEdgeEffectFactory extends RecyclerView.EdgeEffectFactory {
    public final float LIZ = Float.MAX_VALUE;
    public final int LIZIZ = 17;
    public final boolean LIZJ = true;

    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundEdgeEffectFactory$createEdgeEffect$1, reason: invalid class name */
    public static final class AnonymousClass1 extends EdgeEffect {
        public final RecyclerView LIZ;
        public final int LIZIZ;
        public final Lazy LIZJ;
        public final /* synthetic */ int LIZLLL;
        public final /* synthetic */ DampReboundEdgeEffectFactory LJ;

        public final SpringAnimation LIZ() {
            return (SpringAnimation) this.LIZJ.getValue();
        }

        @Override // android.widget.EdgeEffect
        public final boolean isFinished() {
            return !LIZ().isRunning();
        }

        @Override // android.widget.EdgeEffect
        public final void onRelease() {
            super.onRelease();
            int i = this.LIZIZ;
            if (i == -1) {
                return;
            }
            if (i == 1) {
                if (this.LIZ.getTranslationY() != 0.0f) {
                    LIZ().start();
                }
            } else {
                if (this.LIZ.getTranslationX() == 0.0f) {
                    return;
                }
                LIZ().start();
            }
        }

        @Override // android.widget.EdgeEffect
        public final boolean draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            return super.draw(canvas);
        }

        @Override // android.widget.EdgeEffect
        public final void onPull(float f) {
            super.onPull(f);
            LIZIZ(f);
        }

        public final void LIZIZ(float f) {
            float fCoerceAtMost;
            int i = this.LIZIZ;
            int i2 = -1;
            if (i == -1) {
                return;
            }
            if (i == 1) {
                if (this.LIZLLL == 3) {
                    if ((this.LJ.LIZIZ & 1) != 1) {
                        return;
                    }
                } else if ((this.LJ.LIZIZ & 16) == 16) {
                    i2 = 1;
                    if (1 == 0) {
                        return;
                    }
                } else {
                    return;
                }
                this.LJ.getClass();
                float translationY = this.LIZ.getTranslationY() + (i2 * this.LIZ.getHeight() * f * 0.2f);
                if (translationY < 0.0f) {
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(translationY, -this.LJ.LIZ);
                } else {
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(translationY, this.LJ.LIZ);
                }
                this.LIZ.setTranslationY(fCoerceAtMost);
            } else {
                if (this.LIZLLL != 2) {
                    i2 = 1;
                }
                RecyclerView recyclerView = this.LIZ;
                recyclerView.setTranslationX(recyclerView.getTranslationX() + (i2 * this.LIZ.getWidth() * f * 0.2f));
            }
            LIZ().cancel();
        }

        @Override // android.widget.EdgeEffect
        public final void onAbsorb(int i) {
            if (!this.LJ.LIZJ) {
                return;
            }
            super.onAbsorb(i);
            int i2 = this.LIZIZ;
            int i3 = -1;
            if (i2 == -1) {
                return;
            }
            if (i2 == 1) {
                if (this.LIZLLL != 3) {
                    i3 = 1;
                }
                LIZ().cancel();
                SpringAnimation springAnimationLIZ = LIZ();
                springAnimationLIZ.setStartVelocity(i3 * i * 0.1f);
                springAnimationLIZ.start();
                return;
            }
            if (this.LIZLLL != 2) {
                i3 = 1;
            }
            LIZ().cancel();
            SpringAnimation springAnimationLIZ2 = LIZ();
            springAnimationLIZ2.setStartVelocity(i3 * i * 0.1f);
            springAnimationLIZ2.start();
        }

        @Override // android.widget.EdgeEffect
        public final void onPull(float f, float f2) {
            super.onPull(f, f2);
            LIZIZ(f);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecyclerView recyclerView, int i, DampReboundEdgeEffectFactory dampReboundEdgeEffectFactory, Context context) {
            int orientation;
            super(context);
            this.LIZLLL = i;
            this.LJ = dampReboundEdgeEffectFactory;
            this.LIZ = recyclerView;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                orientation = ((LinearLayoutManager) layoutManager).getOrientation();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                orientation = ((StaggeredGridLayoutManager) layoutManager).getOrientation();
            } else {
                orientation = -1;
            }
            this.LIZIZ = orientation;
            this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 445));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
    public final EdgeEffect createEdgeEffect(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return new AnonymousClass1(recyclerView, i, this, recyclerView.getContext());
    }
}

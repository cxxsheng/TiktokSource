package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.animation.Animator;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAnimationConfig {
    public static final Companion Companion = new Companion();
    public static final BdpAnimationConfig EMPTY = new BdpAnimationConfig(ResMode.EMPTY, new Object(), null, false, LifecycleListener.EMPTY, AFLambdaS364S0000000_11.get$arr$(26));
    public final Object fallbackRes;
    public final boolean isSync;
    public final LifecycleListener lifecycleListener;
    public final Function1<Throwable, Unit> onError;
    public final Object res;
    public final ResMode resMode;
    public Rect targetBounds;

    /* loaded from: classes34.dex */
    public interface LifecycleListener extends Animator.AnimatorListener, Animator.AnimatorPauseListener {
        public static final EMPTY EMPTY = EMPTY.$$INSTANCE;

        public static final class EMPTY implements LifecycleListener {
            public static final /* synthetic */ EMPTY $$INSTANCE = new EMPTY();
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        }
    }

    /* loaded from: classes32.dex */
    public enum ResMode {
        URL,
        ASSET,
        RAW_RES,
        JSON_STREAM,
        JSON_STRING,
        ZIP_STREAM,
        EMPTY
    }

    public final BdpAnimationConfig copy(ResMode resMode, Object res, Object obj, boolean z, LifecycleListener lifecycleListener, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(resMode, "resMode");
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new BdpAnimationConfig(resMode, res, obj, z, lifecycleListener, onError);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpAnimationConfig)) {
            return false;
        }
        BdpAnimationConfig bdpAnimationConfig = (BdpAnimationConfig) obj;
        return this.resMode == bdpAnimationConfig.resMode && Intrinsics.areEqual(this.res, bdpAnimationConfig.res) && Intrinsics.areEqual(this.fallbackRes, bdpAnimationConfig.fallbackRes) && this.isSync == bdpAnimationConfig.isSync && Intrinsics.areEqual(this.lifecycleListener, bdpAnimationConfig.lifecycleListener) && Intrinsics.areEqual(this.onError, bdpAnimationConfig.onError);
    }

    public int hashCode() {
        int iHashCode = ((this.resMode.hashCode() * 31) + this.res.hashCode()) * 31;
        Object obj = this.fallbackRes;
        return ((((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + (this.isSync ? 1231 : 1237)) * 31) + this.lifecycleListener.hashCode()) * 31) + this.onError.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpAnimationConfig(resMode=");
        sb.append(this.resMode);
        sb.append(", res=");
        sb.append(this.res);
        sb.append(", fallbackRes=");
        sb.append(this.fallbackRes);
        sb.append(", isSync=");
        sb.append(this.isSync);
        sb.append(", lifecycleListener=");
        sb.append(this.lifecycleListener);
        sb.append(", onError=");
        sb.append(this.onError);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final BdpAnimationConfig getEMPTY() {
            return BdpAnimationConfig.EMPTY;
        }
    }

    public final Object getFallbackRes() {
        return this.fallbackRes;
    }

    public final LifecycleListener getLifecycleListener() {
        return this.lifecycleListener;
    }

    public final Function1<Throwable, Unit> getOnError() {
        return this.onError;
    }

    public final Object getRes() {
        return this.res;
    }

    public final ResMode getResMode() {
        return this.resMode;
    }

    public final Rect getTargetBounds() {
        return this.targetBounds;
    }

    public final boolean isSync() {
        return this.isSync;
    }

    public final void setTargetBounds(Rect rect) {
        this.targetBounds = rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BdpAnimationConfig(ResMode resMode, Object res, Object obj, boolean z, LifecycleListener lifecycleListener, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(resMode, "resMode");
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.resMode = resMode;
        this.res = res;
        this.fallbackRes = obj;
        this.isSync = z;
        this.lifecycleListener = lifecycleListener;
        this.onError = onError;
    }
}

package com.ss.android.ugc.aweme.lancet;

import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes43.dex */
public class ViewPagerLancet {
    public RenderNode updateDisplayListIfDirty() {
        if (!C21314118Mm.LJI) {
            return (RenderNode) Origin.call();
        }
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
        C1CSD viewPagerSyncStrategy = ((C1CS6) obj).getViewPagerSyncStrategy();
        viewPagerSyncStrategy.LIZJ();
        try {
            return (RenderNode) Origin.call();
        } finally {
            viewPagerSyncStrategy.LIZ();
        }
    }

    public RenderNode updateDisplayListIfDirtyDmt() {
        if (!C21314118Mm.LJFF) {
            return (RenderNode) Origin.call();
        }
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
        C1CSD viewPagerSyncStrategy = ((C1CS6) obj).getViewPagerSyncStrategy();
        viewPagerSyncStrategy.LIZJ();
        try {
            return (RenderNode) Origin.call();
        } finally {
            viewPagerSyncStrategy.LIZ();
        }
    }

    public RenderNode updateDisplayListIfDirtyChildren() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) obj;
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (view.getParent() instanceof C1CS6)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(view)) {
                return (RenderNode) Origin.call();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return (RenderNode) Origin.call();
    }

    public RenderNode updateDisplayListIfDirtyChildren2() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) obj;
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (view.getParent() instanceof C1CS6)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(view)) {
                return (RenderNode) Origin.call();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return (RenderNode) Origin.call();
    }

    public RenderNode updateDisplayListIfDirtyChildren3() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) obj;
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (view.getParent() instanceof C1CS6)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(view)) {
                return (RenderNode) Origin.call();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return (RenderNode) Origin.call();
    }

    public RenderNode updateDisplayListIfDirtyChildren4() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) obj;
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (view.getParent() instanceof C1CS6)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(view)) {
                return (RenderNode) Origin.call();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return (RenderNode) Origin.call();
    }

    public RenderNode updateDisplayListIfDirtyChildren5() {
        Object obj = This.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) obj;
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (view.getParent() instanceof C1CS6)) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(view)) {
                return (RenderNode) Origin.call();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return (RenderNode) Origin.call();
    }
}

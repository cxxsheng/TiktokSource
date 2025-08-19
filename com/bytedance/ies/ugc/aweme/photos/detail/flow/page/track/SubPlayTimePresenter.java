package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track;

import X.AbstractC1071370dsS;
import X.C1068520dnr;
import X.C1071660dsv;
import X.C1075220dyf;
import X.C1075230dyg;
import X.C1075240dyh;
import X.C1076210e0G;
import X.C1663080tGp;
import X.C964050b5M;
import X.InterfaceC1068150dnG;
import X.InterfaceC1079190e54;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PhotosCommentCloseMobDetector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class SubPlayTimePresenter extends AbstractC1071370dsS {
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1079190e54 f7786m;
    public final C1075220dyf p;
    public final Rect q;
    public final Rect r;
    public final Rect s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7787t;
    public int u;
    public boolean v;
    public final C1075230dyg w;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 161), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 162), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 163), null);
    public final C1075220dyf n = new C1075220dyf(this, "graphic_detail_playtime_pic");
    public final C1075220dyf o = new C1075220dyf(this, "graphic_detail_playtime_text");

    public final C1071660dsv LJJJ() {
        return (C1071660dsv) this.h.getValue();
    }

    public SubPlayTimePresenter() {
        C1075220dyf c1075220dyf = new C1075220dyf(this, "graphic_detail_playtime_comment");
        this.p = c1075220dyf;
        this.q = new Rect();
        this.r = new Rect();
        this.s = new Rect();
        this.w = new C1075230dyg(c1075220dyf, new PhotosCommentCloseMobDetector());
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        Object objCreateFailure;
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJ().a)) {
            LJJJ().A.LIZLLL(getOwner(), new C1075240dyh(new ALambdaS908S0100000_24(this, 85)));
        } else {
            this.l = LJJIII(R.id.comment_container);
        }
        LJJJ().c.LIZLLL(getOwner(), new C1075240dyh(new ALambdaS908S0100000_24(this, 86)));
        LJJJ().g.LIZLLL(getOwner(), new C1075240dyh(new ALambdaS908S0100000_24(this, 87)));
        ((C1663080tGp) this.j.getValue()).e.LJFF(getOwner(), new C1075240dyh(new ALambdaS908S0100000_24(this, 88)));
        LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(getOwner());
        Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        try {
            objCreateFailure = ((Fragment) lifecycleOwnerLIZIZ).getChildFragmentManager();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.tr.sub21", "gchi1frmansaf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        final FragmentManager fragmentManager = (FragmentManager) objCreateFailure;
        if (fragmentManager != null) {
            fragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0dsO
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(f, "f");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (f instanceof InterfaceC1056080dTn) {
                        ((InterfaceC1056080dTn) f).aP(this.a.w);
                        fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                    }
                }
            }, false);
        }
    }

    public final boolean LJJIZ(Rect rect, View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        if (this.q.isEmpty()) {
            LJJII(R.id.tbt).getGlobalVisibleRect(this.q);
        }
        if (!view.getGlobalVisibleRect(rect) || !Rect.intersects(rect, this.q)) {
            return false;
        }
        return true;
    }
}

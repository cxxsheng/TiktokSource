package com.ss.android.ugc.aweme.storytab.ui;

import X.C0XZ2;
import X.C1D0J;
import X.C1D0T;
import X.C1D1D;
import X.C1DWW;
import X.C2253121D0p;
import X.C2253271D1e;
import X.C2253291D1g;
import X.C2253301D1h;
import X.C512540Jwf;
import X.C553640Lgl;
import X.InterfaceC1103540eiL;
import X.InterfaceC2252991D0c;
import X.InterfaceC2253001D0d;
import X.InterfaceC2253101D0n;
import X.InterfaceC2253461D1x;
import X.InterfaceC789210Uqq;
import android.content.Context;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class StoryTabTabLayout implements C1D1D, InterfaceC1103540eiL {
    public final C2253121D0p LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public C2253301D1h LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.C1D1D
    public final RecyclerView.ItemAnimator LIZ() {
        return null;
    }

    @Override // X.C1D1D
    public final InterfaceC1103540eiL LIZIZ() {
        return this;
    }

    @Override // X.C1D1D
    public final RecyclerView.LayoutManager LJ() {
        final Context context = (Context) this.LIZIZ.getValue();
        final int i = this.LJ.LIZIZ;
        return new GridLayoutManager(context, i) { // from class: com.ss.android.ugc.aweme.storytab.ui.StoryTabTabLayout$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                Object objCreateFailure;
                InterfaceC2252991D0c interfaceC2252991D0cLLJI;
                LiveData<List<Object>> dataList;
                List<Object> value;
                try {
                    super.onLayoutChildren(recycler, state);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto6.ui.StoryTabTabLayout$layoutManager$1", "olaychi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                StoryTabTabLayout storyTabTabLayout = this.a;
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    C2253121D0p c2253121D0p = storyTabTabLayout.LIZ;
                    InterfaceC789210Uqq interfaceC789210Uqq = c2253121D0p.LJFF.LJ;
                    Object objInvoke = c2253121D0p.LJI.invoke(C1D0T.class);
                    String strJoinToString$default = null;
                    if (!(objInvoke instanceof C1D0T)) {
                        objInvoke = null;
                    }
                    C1D0T c1d0t = (C1D0T) objInvoke;
                    if (c1d0t != null && (interfaceC2252991D0cLLJI = c1d0t.LLJI()) != null && (dataList = interfaceC2252991D0cLLJI.getDataList()) != null && (value = dataList.getValue()) != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value, null, null, null, 0, null, new ALambdaS903S0100000_19(interfaceC789210Uqq, 652), 31, null);
                    }
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLayoutChildren: ");
                    sb.append(strJoinToString$default);
                    socialLog.LIZIZ("StoryTabTabLayout", StringBuilderCache.release(sb));
                }
            }
        };
    }

    @Override // X.C1D1D
    public final RecyclerView.ItemDecoration LIZJ() {
        InterfaceC2253101D0n interfaceC2253101D0nLJLLJ;
        InterfaceC2253001D0d interfaceC2253001D0d = (InterfaceC2253001D0d) this.LJI.getValue();
        if (interfaceC2253001D0d != null && (interfaceC2253101D0nLJLLJ = interfaceC2253001D0d.LJLLJ()) != null) {
            Math.max(1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C2253291D1g c2253291D1g = new C2253291D1g(interfaceC2253101D0nLJLLJ.LJIIL(), interfaceC2253101D0nLJLLJ.LJJZ(), new ALambdaS879S0100000_48(this, 577));
            c2253291D1g.d = new ALambdaS879S0100000_48(this, 578);
            c2253291D1g.e = new ALambdaS932S0100000_48(this, 468);
            return c2253291D1g;
        }
        return null;
    }

    public StoryTabTabLayout(C2253121D0p socialTabContext) {
        int iLIZIZ;
        FragmentActivity activity;
        LiveData<C0XZ2> liveDataLJJI;
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.LIZ = socialTabContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 575));
        this.LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 576));
        this.LIZJ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 574));
        this.LIZLLL = lazy3;
        Context context = socialTabContext.LJIIIZ;
        if (!((Boolean) lazy3.getValue()).booleanValue() || (iLIZIZ = C1DWW.LIZIZ.LIZIZ((Fragment) lazy2.getValue())) <= 0) {
            iLIZIZ = C553640Lgl.LIZIZ((Context) lazy.getValue());
        }
        this.LJ = C2253271D1e.LIZJ(iLIZIZ, context);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 579));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 580));
        if (StoryTabSettings.LIZ().LIZ() && ((Boolean) lazy3.getValue()).booleanValue() && (activity = ((Fragment) lazy2.getValue()).getActivity()) != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity)) != null) {
            liveDataLJJI.observe((Fragment) lazy2.getValue(), new C512540Jwf(new ALambdaS932S0100000_48(this, 467)));
        }
    }

    @Override // X.InterfaceC1103540eiL
    public final int LIZLLL(C2253121D0p socialTabContext, int i, int i2, List<? extends Object> items) {
        InterfaceC2253461D1x interfaceC2253461D1xLIZJ;
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(items, "items");
        Object objInvoke = socialTabContext.LJI.invoke(InterfaceC2253001D0d.class);
        if (!(objInvoke instanceof InterfaceC2253001D0d)) {
            objInvoke = null;
        }
        InterfaceC2253001D0d interfaceC2253001D0d = (InterfaceC2253001D0d) objInvoke;
        if (interfaceC2253001D0d == null) {
            return i;
        }
        Pair<C1D0J, Integer> sectionForPosition = interfaceC2253001D0d.getSectionForPosition(i2);
        C1D0J first = sectionForPosition.getFirst();
        int iIntValue = sectionForPosition.getSecond().intValue();
        if (first != null && (interfaceC2253461D1xLIZJ = first.LIZJ()) != null) {
            return interfaceC2253461D1xLIZJ.LIZ(this.LJ, iIntValue);
        }
        return i;
    }
}

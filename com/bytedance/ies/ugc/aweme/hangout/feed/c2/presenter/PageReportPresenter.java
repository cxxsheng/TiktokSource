package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C0ME3;
import X.C14L6;
import X.C14L9;
import X.C14MT;
import X.C20293114Lu;
import Y.AObjectS12S0500000_40;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.PageReportPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.settings.AWEHangoutCellShowSetting;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutCellConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class PageReportPresenter extends C14MT {
    public final C0ME3 g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public RecyclerView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7683m;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJLIL() {
        C14L9 c14l9LIZIZ = C14L6.LIZIZ();
        if (c14l9LIZIZ != null) {
            c14l9LIZIZ.LIZ();
        }
        RecyclerView recyclerView = (RecyclerView) LLJL(R.id.cyz);
        this.k = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.14MM
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 1) {
                    PageReportPresenter pageReportPresenter = this.a;
                    if (!pageReportPresenter.l) {
                        pageReportPresenter.l = true;
                        for (Map.Entry entry : ((LinkedHashMap) C414701cc.LIZ).entrySet()) {
                            int iIntValue = ((Number) entry.getKey()).intValue();
                            Triple triple = (Triple) entry.getValue();
                            long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) triple.getSecond()).longValue();
                            if (jCurrentTimeMillis > ((HangoutCellConfig) AWEHangoutCellShowSetting.LIZIZ.getValue()).getMinReportTime()) {
                                C14MO c14mo = new C14MO((Aweme) triple.getFirst(), jCurrentTimeMillis, (FeedScene) triple.getThird(), iIntValue);
                                FeedScene feedScene = c14mo.LIZJ;
                                Aweme aweme = c14mo.LIZ;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                                C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme);
                                C14MK.LJ(eventMapBuilderNewBuilder);
                                eventMapBuilderNewBuilder.appendParam("enter_from", feedScene.LIZIZ);
                                eventMapBuilderNewBuilder.appendParam("show_order", c14mo.LIZLLL);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_slide_up", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutSlide", "(Lcom/bytedance/ies/ugc/aweme/hangout/utils/HangoutShowDurationParams;)V", "0");
                            }
                        }
                        return;
                    }
                }
                this.a.l = false;
                if (i == 0) {
                    ((C20295714Mu) this.a.j.getValue()).f = System.currentTimeMillis();
                }
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        ((C20293114Lu) this.h.getValue()).bl1(getFragment(), new Observer() { // from class: X.14L7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Boolean bool = (Boolean) obj;
                C14L9 c14l9LIZIZ = C14L6.LIZIZ();
                if (c14l9LIZIZ != null) {
                    Intrinsics.checkNotNull(bool);
                    c14l9LIZIZ.LIZLLL(bool.booleanValue());
                }
            }
        });
        C20293114Lu c20293114Lu = (C20293114Lu) this.h.getValue();
        Fragment owner = getFragment();
        androidx.lifecycle.Observer<? super Boolean> observer = new Observer() { // from class: X.14MI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    C14MK.LIZ = null;
                    String str = C14MK.LIZIZ;
                    C14MK.LIZJ = str;
                    C14MK.LIZLLL = str;
                    C14MK.LIZIZ = null;
                }
            }
        };
        c20293114Lu.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        c20293114Lu.c.observe(owner, observer);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(booleanRef, this, 2);
        final Ref.IntRef intRef = new Ref.IntRef();
        Observer observer2 = new Observer() { // from class: X.02IP
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (!booleanRef.element && booleanRef2.element && num.intValue() > intRef.element) {
                    aLambdaS565S0200000_40.invoke();
                }
                Ref.IntRef intRef2 = intRef;
                Intrinsics.checkNotNull(num);
                intRef2.element = num.intValue();
            }
        };
        ((PageHeaderVM) this.i.getValue()).Yk1(getFragment(), observer2);
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: X.0LeM
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (!booleanRef.element && booleanRef2.element && i2 > 0) {
                    aLambdaS565S0200000_40.invoke();
                }
            }
        };
        RecyclerView recyclerView = this.k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(onScrollListener);
        ((C20293114Lu) this.h.getValue()).al1(getFragment(), new AObjectS12S0500000_40(booleanRef2, booleanRef, this, observer2, onScrollListener, 0));
        this.g.y31().LJI(new ALambdaS871S0100000_40(this, 34));
        this.g.y31().LJIIIZ(new ALambdaS924S0100000_40(this, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageReportPresenter(PageContext pageContext, C0ME3 c2Context) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.g = c2Context;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 35));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 33));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 32));
        this.f7683m = true;
    }
}

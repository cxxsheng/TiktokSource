package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C105Y;
import X.C20293114Lu;
import Y.AObjectS12S0500000_40;
import Y.AObjectS57S0400000_40;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class WidgetOuterGuidePresenter extends BaseFragmentPresenter {
    public final Lazy c;
    public boolean d;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        ((PageHeaderVM) LLJLLL(PageHeaderVM.class)).Yk1(getFragment(), new AObjectS57S0400000_40(booleanRef4, booleanRef3, booleanRef2, this, 0));
        ((C20293114Lu) this.c.getValue()).al1(getFragment(), new AObjectS12S0500000_40(booleanRef, booleanRef2, booleanRef3, intRef, this, 1));
        final Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
        try {
            ((RecyclerView) LLJL(R.id.cyz)).addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.14MH
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    booleanRef4.element = true;
                    booleanRef3.element = false;
                    intRef.element = i;
                    HangoutWidgetGuideServiceImpl hangoutWidgetGuideServiceImpl = HangoutWidgetGuideServiceImpl.a;
                    if (!booleanRef.element && i == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    HangoutWidgetGuideServiceImpl.c = z;
                    if (i != 0) {
                        if (i == 1) {
                            booleanRef5.element = true;
                            this.LLJZIJLIL("list");
                            return;
                        }
                        return;
                    }
                    if (booleanRef5.element) {
                        this.LLL("list");
                    }
                    booleanRef5.element = false;
                    booleanRef4.element = false;
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.c2.pre.wid15", "obsscr1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetOuterGuidePresenter(PageContext pageContext) {
        super(pageContext.LIZIZ);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.c = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 38));
    }

    public static void LLJZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_scroll", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.WidgetOuterGuidePresenter", "com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.WidgetOuterGuidePresenter", "mobScroll", "(Ljava/lang/String;)V", "0");
    }

    public final void LLJZIJLIL(String str) {
        if (this.d) {
            return;
        }
        this.d = true;
        LLJZ("start");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStart: host=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
    }

    public final void LLL(String str) {
        if (!this.d) {
            return;
        }
        this.d = false;
        LLJZ("stop");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStop: host=");
        sb.append(str);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
    }
}

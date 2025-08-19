package com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter;

import X.AbstractC19258810Fz;
import X.C1AIX;
import X.C1BDC;
import X.C1BFL;
import X.C1BGL;
import X.C20295714Mu;
import X.C2205471BDi;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import Y.AConsumerS133S0100000_46;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter;
import com.bytedance.ies.ugc.aweme.hangout.settings.AWEHangoutCellShowSetting;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutCellConfig;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import dmt.viewpager.DmtViewPager;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class CellShowPresenter extends AbstractC19258810Fz {
    public final C20295714Mu l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7689m;
    public final C1BDC n;
    public C1BGL o;

    public abstract String LJI();

    public abstract void LJII();

    @Override // X.AbstractC19258810Fz
    public final void LIZLLL() {
        C1BGL c1bgl = this.o;
        if (c1bgl == null) {
            return;
        }
        Disposable disposableSubscribe = this.n.LIZLLL.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c1bgl, 23), 13));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZ(disposableSubscribe);
        Disposable disposableSubscribe2 = this.n.LJ.subscribe(new AConsumerS133S0100000_46(c1bgl, 12));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LIZ(disposableSubscribe2);
        Disposable disposableSubscribe3 = this.n.LJI.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c1bgl, 24), 13));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LIZ(disposableSubscribe3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellShowPresenter(View itemView, C1AIX vhContext) {
        FragmentActivity activity;
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.l = (C20295714Mu) CommonUtilsKt.LJJIJIIJI(C20295714Mu.class, this.g);
        this.f7689m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 40));
        C1BDC c1bdcLIZLLL = vhContext.LIZLLL();
        this.n = c1bdcLIZLLL;
        SightBuilder sightBuilder = new SightBuilder();
        C2205471BDi c2205471BDi = c1bdcLIZLLL.LIZ;
        if (c2205471BDi.LIZ) {
            FragmentActivity fragmentActivityRequireActivity = this.c.getFragment().requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            sightBuilder.sightActivityState(fragmentActivityRequireActivity, c2205471BDi.LIZIZ, c2205471BDi.LIZJ);
        }
        C2205471BDi c2205471BDi2 = c1bdcLIZLLL.LIZIZ;
        sightBuilder.sightAppState(0L, c2205471BDi2.LIZ, c2205471BDi2.LIZIZ);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDG
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                C2205471BDi c2205471BDiLIZ = this.LIZ.n.LIZJ.LIZ(ancestor);
                return new C1BE4(c2205471BDiLIZ.LIZ, c2205471BDiLIZ.LIZIZ, c2205471BDiLIZ.LIZJ);
            }
        });
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDj
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                return this.LIZ.LJI();
            }
        });
        sightBuilder.delay(50L);
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.1BDf
            @Override // X.InterfaceC2206251BGi
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.n.getClass();
            }
        });
        C1BGL c1bglBuild = sightBuilder.build(this.b);
        this.o = c1bglBuild;
        c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.14MG
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                C14M9 c14m9Zk1;
                String aid;
                if (z) {
                    CellShowPresenter cellShowPresenter = this.LIZ;
                    cellShowPresenter.LJII();
                    if (cellShowPresenter.c.getScene().LIZ == FeedScene.ID.HOMEPAGE_HANGOUT && (c14m9Zk1 = ((HangoutPageBridge) cellShowPresenter.f7689m.getValue()).Zk1()) != null) {
                        Aweme aweme = cellShowPresenter.i;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        c14m9Zk1.LIZ(aid);
                    }
                }
            }
        });
        if (this.c.getScene().LIZ == FeedScene.ID.HOMEPAGE_HANGOUT && (activity = this.c.getFragment().getActivity()) != null) {
            SightBuilder sightBuilder2 = new SightBuilder();
            Lazy lazy = AWEHangoutCellShowSetting.LIZIZ;
            sightBuilder2.minInvisiblePercent(((HangoutCellConfig) lazy.getValue()).getMinInvisiblePercent());
            sightBuilder2.minVisiblePercent(((HangoutCellConfig) lazy.getValue()).getMinVisiblePercent());
            sightBuilder2.sightActivityState(activity, true, 0L);
            sightBuilder2.canDetect(new C1BFL() { // from class: X.1BDK
                @Override // X.C1BFL
                public final C1BE4 LIZ(View ancestor) {
                    Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                    if (ancestor instanceof RecyclerView) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof DmtViewPager) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof CoordinatorLayout) {
                        return new C1BE4(true, true, 4);
                    }
                    if (ancestor instanceof FragmentTabHost) {
                        return new C1BE4(true, true, 4);
                    }
                    return new C1BE4(false, false, 6);
                }
            });
            sightBuilder2.build(itemView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.14MN
                @Override // X.InterfaceC2206261BGj
                public final void LIZ(boolean z) {
                    long jLongValue;
                    CellShowPresenter cellShowPresenter = this.LIZ;
                    Aweme aweme = cellShowPresenter.i;
                    int i = cellShowPresenter.j;
                    FeedScene scene = cellShowPresenter.f;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (aweme != null) {
                        if (z) {
                            C414701cc.LIZ.put(Integer.valueOf(i), new Triple<>(aweme, Long.valueOf(System.currentTimeMillis()), scene));
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Map<Integer, Triple<Aweme, Long, FeedScene>> map = C414701cc.LIZ;
                        Triple triple = (Triple) ((LinkedHashMap) map).get(Integer.valueOf(i));
                        if (triple != null) {
                            jLongValue = ((Number) triple.getSecond()).longValue();
                        } else {
                            jLongValue = 0;
                        }
                        long j = jCurrentTimeMillis - jLongValue;
                        if (j > ((HangoutCellConfig) AWEHangoutCellShowSetting.LIZIZ.getValue()).getMinReportTime()) {
                            C14MO c14mo = new C14MO(aweme, j, scene, i);
                            FeedScene feedScene = c14mo.LIZJ;
                            Aweme aweme2 = c14mo.LIZ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                            C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme2);
                            C14MK.LJ(eventMapBuilderNewBuilder);
                            eventMapBuilderNewBuilder.appendParam("duration", c14mo.LIZIZ);
                            eventMapBuilderNewBuilder.appendParam("enter_from", feedScene.LIZIZ);
                            eventMapBuilderNewBuilder.appendParam("show_order", c14mo.LIZLLL);
                            eventMapBuilderNewBuilder.appendParam("is_occupied", HangoutUtilsKt.LJFF(aweme2));
                            String str = C14MK.LIZIZ;
                            if ((str == null || str.length() == 0) && StringUtilsKt.isNonNullOrEmpty(C14MK.LIZJ)) {
                                eventMapBuilderNewBuilder.appendParam("pre_enter_method", C14MK.LIZJ);
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_show_duration", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutShowDuration", "(Lcom/bytedance/ies/ugc/aweme/hangout/utils/HangoutShowDurationParams;)V", "0");
                        }
                        map.remove(Integer.valueOf(i));
                    }
                }
            });
        }
    }
}

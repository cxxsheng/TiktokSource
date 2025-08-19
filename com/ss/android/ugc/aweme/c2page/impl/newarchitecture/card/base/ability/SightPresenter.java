package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1229570hzc;
import X.C1BFL;
import X.C1BGL;
import X.C2204121B8d;
import X.C547120LRb;
import X.InterfaceC2206221BGf;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206271BGk;
import X.InterfaceC2206281BGl;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.SightPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import dmt.viewpager.DmtViewPager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class SightPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 188));
    public int b = -1;
    public final Map<Integer, Pair<Aweme, Long>> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 28));

    public final C2204121B8d LIZ() {
        return (C2204121B8d) this.a.getValue();
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.b = getCardContext().LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        C1BGL c1bglBuild;
        SightBuilder sightBuilderInvoke;
        C1BGL c1bglBuild2;
        SightBuilder sightBuilderInvoke2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (LIZ().LIZ != null) {
            Function0<SightBuilder> function0 = LIZ().LIZ;
            if (function0 != null && (sightBuilderInvoke2 = function0.invoke()) != null) {
                sightBuilderInvoke2.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDP
                    @Override // X.InterfaceC2206281BGl
                    public final Object provide() {
                        return C1231890i3M.LIZJ(this.LIZ.getAweme());
                    }
                });
                c1bglBuild = sightBuilderInvoke2.build(itemView);
                if (c1bglBuild != null) {
                    c1bglBuild.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BD7
                        @Override // X.InterfaceC2206221BGf
                        public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                            String strLIZLLL;
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            this.LIZ.LIZ().getClass();
                            if (z) {
                                SightPresenter sightPresenter = this.LIZ;
                                sightPresenter.getPageContext().M70(new C1BDD(sightPresenter.getAweme(), sightPresenter.b, reason), IDispatcher.EventType.NONE);
                                C2204461B9l c2204461B9l = (C2204461B9l) sightPresenter.getCardContext().LJII(C2204461B9l.class);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onRealShow: ");
                                Aweme aweme = sightPresenter.getAweme();
                                if (aweme != null) {
                                    strLIZLLL = C1BCM.LIZLLL(aweme);
                                } else {
                                    strLIZLLL = null;
                                }
                                sb.append(strLIZLLL);
                                StringBuilderCache.release(sb);
                                MobEventsKt.LJIIIZ(C1BBR.LJ(sightPresenter), c2204461B9l, false);
                            }
                        }
                    });
                }
            } else {
                c1bglBuild = null;
            }
            if (LIZ().LIZLLL) {
                if (c1bglBuild != null) {
                    c1bglBuild.LIZJ((InterfaceC2206271BGk) this.d.getValue());
                }
                C0ME3 pageContext = getPageContext();
                pageContext.WE0(Reflection.getOrCreateKotlinClass(C547120LRb.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS518S0200000_46(c1bglBuild, this, 20));
            }
            C0ME3 pageContext2 = getPageContext();
            pageContext2.WE0(Reflection.getOrCreateKotlinClass(C1229570hzc.class), pageContext2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(c1bglBuild, 80));
            Function0<SightBuilder> function02 = LIZ().LIZ;
            if (function02 != null && (sightBuilderInvoke = function02.invoke()) != null && (c1bglBuild2 = sightBuilderInvoke.build(itemView)) != null) {
                c1bglBuild2.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BDA
                    @Override // X.InterfaceC2206221BGf
                    public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                        SightPresenter sightPresenter;
                        Aweme aweme;
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        this.LIZ.LIZ().getClass();
                        if (z && (aweme = (sightPresenter = this.LIZ).getAweme()) != null) {
                            sightPresenter.getPageContext().M70(new C1BDD(sightPresenter.getAweme(), sightPresenter.b, reason), IDispatcher.EventType.NONE);
                            if (C2204521B9r.LJ(aweme)) {
                                MobEventsKt.LJIILJJIL(C1BBR.LJ(sightPresenter));
                            }
                        }
                    }
                });
            }
        }
        if (LIZ().LIZIZ) {
            SightBuilder sightBuilder = new SightBuilder();
            sightBuilder.minInvisiblePercent(0.2f);
            sightBuilder.minVisiblePercent(0.8f);
            FragmentActivity fragmentActivityRequireActivity = getCardContext().c.getFragment().requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            sightBuilder.sightActivityState(fragmentActivityRequireActivity, true, 0L);
            sightBuilder.canDetect(new C1BFL() { // from class: X.1BDL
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
            Function1<? super SightBuilder, Unit> function1 = LIZ().LIZJ;
            if (function1 != null) {
                function1.invoke(sightBuilder);
            }
            sightBuilder.build(itemView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.1BCL
                @Override // X.InterfaceC2206261BGj
                public final void LIZ(boolean z) {
                    long jLongValue;
                    Aweme aweme;
                    String str;
                    int i;
                    this.LIZ.getPageContext().M70(new C2205331BCu(this.LIZ.b, this.LIZ.getAweme(), z), IDispatcher.EventType.NONE);
                    SightPresenter sightPresenter = this.LIZ;
                    Aweme aweme2 = sightPresenter.getAweme();
                    if (aweme2 != null) {
                        if (z) {
                            sightPresenter.c.put(Integer.valueOf(sightPresenter.b), new Pair<>(aweme2, Long.valueOf(System.currentTimeMillis())));
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Pair pair = (Pair) ((LinkedHashMap) sightPresenter.c).get(Integer.valueOf(sightPresenter.b));
                        if (pair != null) {
                            jLongValue = ((Number) pair.getSecond()).longValue();
                        } else {
                            jLongValue = 0;
                        }
                        long j = jCurrentTimeMillis - jLongValue;
                        if (j > 500) {
                            C2204461B9l c2204461B9l = (C2204461B9l) sightPresenter.getCardContext().LJII(C2204461B9l.class);
                            C1BBI ctx = C1BBR.LJ(sightPresenter);
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            if (!ctx.LJI.LIZ().LIZ.LIZLLL("feed_client_stay_time", ctx) && (aweme = ctx.LIZ) != null) {
                                boolean zLJIJ = C1BCM.LJIJ(aweme);
                                String str2 = ProfileManager.VERSION;
                                if (!zLJIJ) {
                                    str = "0";
                                } else {
                                    str = ProfileManager.VERSION;
                                }
                                if (!C1BCM.LJIILL(aweme)) {
                                    str2 = "0";
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                                C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
                                eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme)));
                                eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                                eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                                eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
                                if (c2204461B9l != null) {
                                    i = c2204461B9l.LIZ;
                                } else {
                                    i = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("cut_type", i);
                                eventMapBuilderNewBuilder.appendParam("is_cut", 0);
                                eventMapBuilderNewBuilder.appendParam("duration", j);
                                MobEventsKt.LJFF(eventMapBuilderNewBuilder, aweme);
                                MobEventsKt.LJI(eventMapBuilderNewBuilder, aweme);
                                MobEventsKt.LIZLLL(eventMapBuilderNewBuilder, aweme);
                                C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
                                MobEventsKt.LIZ(aweme, ctx.LJI.getEventType(), eventMapBuilderNewBuilder);
                                eventMapBuilderNewBuilder.appendParam(ctx.LJI.LIZ().LIZ(C2MobEventName.FEED_CLIENT_STAY_TIME, null));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobClientDuration", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;J)V", ProfileManager.VERSION);
                            }
                        }
                        sightPresenter.c.remove(Integer.valueOf(sightPresenter.b));
                    }
                }
            });
        }
    }
}

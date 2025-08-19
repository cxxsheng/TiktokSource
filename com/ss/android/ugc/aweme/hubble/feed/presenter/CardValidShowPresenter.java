package com.ss.android.ugc.aweme.hubble.feed.presenter;

import X.AbstractC2204171B8i;
import X.C1BGL;
import X.InterfaceC2206161BFz;
import X.InterfaceC2206221BGf;
import X.InterfaceC2206281BGl;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sight.SightBuilder;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.mob.MobExtKt;
import com.ss.android.ugc.aweme.hubble.feed.presenter.CardValidShowPresenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CardValidShowPresenter extends AbstractC2204171B8i {
    public C1BGL a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 820));

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        C1BGL c1bgl = this.a;
        if (c1bgl != null) {
            c1bgl.LJIIIZ();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        C1BGL c1bglBuild;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        getCardContext().LIZ();
        View view = getCardContext().k;
        if (view != null) {
            if (getCardContext().LIZ() < 4) {
                SightBuilder sightBuilderLIZLLL = MobExtKt.LIZLLL(getPageContext().getFragment());
                sightBuilderLIZLLL.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDS
                    @Override // X.InterfaceC2206281BGl
                    public final Object provide() {
                        return MobExtKt.LJ(this.LIZ.getAweme(), "search_valid_show");
                    }
                });
                sightBuilderLIZLLL.registerDetectorFactory(new InterfaceC2206161BFz() { // from class: X.1BFv
                    public View LIZ;

                    @Override // X.InterfaceC2206161BFz
                    public final AbstractC2206101BFt LIZ(View view2) {
                        View view3;
                        Intrinsics.checkNotNullParameter(view2, "view");
                        if (view2 instanceof SmartRefreshLayout) {
                            return new C2206141BFx((SmartRefreshLayout) view2);
                        }
                        if ((view2 instanceof ViewPager) && (view3 = this.LIZ) != null) {
                            Intrinsics.checkNotNull(view3);
                            return new C1BGY((ViewPager) view2, view3);
                        }
                        this.LIZ = view2;
                        return null;
                    }
                });
                sightBuilderLIZLLL.minVisiblePercent(0.8f);
                sightBuilderLIZLLL.minInvisiblePercent(0.2f);
                sightBuilderLIZLLL.delayMust(50L);
                sightBuilderLIZLLL.minDuration(400L);
                c1bglBuild = sightBuilderLIZLLL.build(view);
            } else {
                SightBuilder sightBuilderLIZLLL2 = MobExtKt.LIZLLL(getPageContext().getFragment());
                sightBuilderLIZLLL2.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDT
                    @Override // X.InterfaceC2206281BGl
                    public final Object provide() {
                        return MobExtKt.LJ(this.LIZ.getAweme(), "search_valid_show");
                    }
                });
                c1bglBuild = sightBuilderLIZLLL2.build(view);
            }
            this.a = c1bglBuild;
            if (c1bglBuild != null) {
                c1bglBuild.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BD6
                    @Override // X.InterfaceC2206221BGf
                    public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                        String str;
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        this.LIZ.b.getValue().getClass();
                        if (z) {
                            CardValidShowPresenter cardValidShowPresenter = this.LIZ;
                            cardValidShowPresenter.getCardContext().LJII(C2204461B9l.class);
                            HashMap<String, String> mapLIZIZ = MobExtKt.LIZIZ(cardValidShowPresenter.getCardContext());
                            C1BBI ctx = MobExtKt.LIZJ(cardValidShowPresenter, cardValidShowPresenter.getCardContext().c);
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            Aweme aweme2 = ctx.LIZ;
                            if (aweme2 != null) {
                                if (C1BCM.LJIJ(aweme2)) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                                MobExtKt.LIZ(eventMapBuilderNewBuilder, ctx);
                                eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(ctx.LIZ)));
                                eventMapBuilderNewBuilder.appendParam("rank", String.valueOf(ctx.LJ));
                                eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                                eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                                eventMapBuilderNewBuilder.appendParam("btm", C1231880i3L.LJFF(ctx.LIZJ));
                                eventMapBuilderNewBuilder.appendParam("recommended_rank", C1230240i0h.LIZ(ctx.LIZ));
                                C1231880i3L.LJ(eventMapBuilderNewBuilder, aweme2);
                                C1231880i3L.LIZJ(eventMapBuilderNewBuilder, aweme2);
                                C1231880i3L.LIZIZ(eventMapBuilderNewBuilder, aweme2);
                                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) mapLIZIZ);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_content_valid_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobMiddlePageContentValidShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Ljava/util/Map;)V", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            }
        }
    }
}

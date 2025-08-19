package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter;

import X.AbstractC1304430jwM;
import X.C1304650jwi;
import X.C1305060jxN;
import X.C1305870jyg;
import X.C1311260k7N;
import X.C1311270k7O;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectItemAwemeViewHolder;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenCollectInnerVideoAdapter extends AbstractC1304430jwM<Aweme> {
    public final TeenCollectTabFragment e;
    public final C1304650jwi f;

    public TeenCollectInnerVideoAdapter(TeenCollectTabFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = fragment;
        this.f = (C1304650jwi) ViewModelProviders.of(fragment).get(C1305060jxN.class);
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectInnerVideoAdapter$onCreateViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<View, Aweme, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, TeenCollectInnerVideoAdapter.class, "onAwemeClick", "onAwemeClick(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View view, Aweme aweme) {
            invoke2(view, aweme);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(View p0, Aweme p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            TeenCollectInnerVideoAdapter teenCollectInnerVideoAdapter = (TeenCollectInnerVideoAdapter) this.receiver;
            teenCollectInnerVideoAdapter.f.a.setValue(teenCollectInnerVideoAdapter.a);
            teenCollectInnerVideoAdapter.f.d.setValue(0);
            C1305870jyg.LIZ = teenCollectInnerVideoAdapter.f;
            Bundle bundle = new Bundle();
            bundle.putString("aid", p1.getAid());
            bundle.putInt("panel_type", 11);
            bundle.putBoolean("use_out_model", true);
            bundle.putString("enter_from", "personal_homepage_favourite");
            bundle.putSerializable("extra_mob", new MobParams("personal_homepage_favourite", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_position", "favourite_video"), TuplesKt.to("personal_homepage_tab", "collect")), MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_sub_tag", "collect_page"))));
            C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
            c1311270k7OLJFF.LIZIZ = "Feed";
            c1311270k7OLJFF.LIZJ = "Collect";
            c1311270k7OLJFF.LJIIJJI = 0;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(teenCollectInnerVideoAdapter.e.getContext(), "//teen_mode_only/detail");
            smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZ(p0, p0.getWidth(), p0.getHeight()).toBundle());
            smartRouteBuildRoute.open();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TeenCollectItemAwemeViewHolder) holder).bind((Aweme) ((ArrayList) this.a).get(i));
        if (((ArrayList) this.a).size() < this.c) {
            Boolean value = this.f.h.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                this.f.i.setValue(bool);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36b2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TeenCollectItemAwemeViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AnonymousClass1(this));
    }
}

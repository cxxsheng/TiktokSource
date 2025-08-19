package com.ss.android.ugc.aweme.mix.recommend.fragment;

import X.C0MIB;
import X.C2209211BRs;
import X.C554090LhU;
import X.C858730Xfg;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationRecommendFragment extends DetailFragment {
    public static final /* synthetic */ int I = 0;
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 626));

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/recommend/fragment/CompilationRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CompilationRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
    public final C858730Xfg BV() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C2209211BRs.LIZ(activity).g.LIZIZ(0, "page_root", "page_feed", true, true);
        C858730Xfg c858730Xfg = new C858730Xfg();
        c858730Xfg.LIZIZ(RelatedCompilationPageFragment.class, "page_feed", 0, 1.0f, getArguments());
        return c858730Xfg;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        String uid;
        String str2;
        MixStruct mixStructYk1;
        MixStruct mixStructYk12;
        User user;
        MixStruct mixStructYk13;
        super.onCreate(bundle);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", "compilation_play");
        C554090LhU c554090LhU = (C554090LhU) this.H.getValue();
        String string = null;
        if (c554090LhU != null && (mixStructYk13 = c554090LhU.Yk1()) != null) {
            str = mixStructYk13.mixId;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("compilation_id", str);
        C554090LhU c554090LhU2 = (C554090LhU) this.H.getValue();
        if (c554090LhU2 != null && (mixStructYk12 = c554090LhU2.Yk1()) != null && (user = mixStructYk12.author) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        pairArr[2] = TuplesKt.to("author_id", uid);
        pairArr[3] = TuplesKt.to("enter_method", "last_video_slide");
        C554090LhU c554090LhU3 = (C554090LhU) this.H.getValue();
        if (c554090LhU3 != null) {
            C0MIB c0mib = c554090LhU3.b;
            if (c0mib == null || (str2 = c0mib.LIZ) == null) {
                str2 = "";
            }
        } else {
            str2 = null;
        }
        pairArr[4] = TuplesKt.to("previous_page", str2);
        C554090LhU c554090LhU4 = (C554090LhU) this.H.getValue();
        if (c554090LhU4 != null && (mixStructYk1 = c554090LhU4.Yk1()) != null) {
            string = Integer.valueOf(mixStructYk1.mixType).toString();
        }
        pairArr[5] = TuplesKt.to("mix_type", string);
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("more_compilation_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.recommend.fragment.CompilationRecommendFragment", "com.ss.android.ugc.aweme.mix.recommend.fragment.CompilationRecommendFragment", "mobEnterEvent", "()V", "0");
    }
}

package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page;

import X.C1B52;
import X.C1B55;
import X.C2384211IEu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class PadMLVideoHistoryFragment extends MLVideoChannelFragment {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11344t = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1B55.class), new ALambdaS838S0100000_7((Fragment) this, 1078), null);

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/channel/pad/v1/second_page/PadMLVideoHistoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadMLVideoHistoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment
    public final C1B52 EV() {
        return (C1B52) this.f11344t.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", C2384211IEu.LIZIZ.LJIILLIIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_history_watch_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobHistoryPageShow", "()V", "0");
    }
}

package com.ss.android.ugc.aweme.pinch.pip.component;

import X.C1398550mOA;
import X.InterfaceC1659530tB6;
import X.InterfaceC2250071CvK;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FeedPlayingBackGroundComponent extends AbsFeedComponent implements ByteXGenericLifecycleObserver {
    public final Lazy j;
    public C1398550mOA k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPlayingBackGroundComponent";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            appResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            appStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void appResume() {
        IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.j.getValue();
        if (iVoiceSceneService != null) {
            iVoiceSceneService.LIZIZ(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0mOA] */
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void appStop() {
        if (this.a.feedPlayerContext().LJIIJ().isPlaying()) {
            if (this.k == null) {
                this.k = new InterfaceC2250071CvK() { // from class: X.0mOA
                    @Override // X.InterfaceC2250071CvK
                    public final int LIZ() {
                        return 4;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC2250081CvL
                    public final void LIZJ(InterfaceC2250071CvK interfaceC2250071CvK) {
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final int LIZLLL() {
                        return 2;
                    }

                    @Override // X.InterfaceC2250071CvK
                    public final String getSceneId() {
                        return "PinchWindowBackgroundPlaying";
                    }
                };
            }
            IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.j.getValue();
            if (iVoiceSceneService != null) {
                iVoiceSceneService.LIZ(this.k);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayingBackGroundComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(463));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
    }
}

package com.ss.android.ugc.aweme.ml.video.channel;

import X.C09DR;
import X.C1B52;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class MLVideoChannelBaseQPresenter extends QPresenter {
    public final LifecycleOwner a;
    public boolean b;
    public boolean c;
    public C09DR d;
    public InterfaceC1684230tow e;
    public MLChannelPlayableCardModel f;
    public final Lazy g = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 599));

    public void V(MLChannelPlayableCardModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void W(MLChannelPlayableCardModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void X(MLChannelPlayableCardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void onCreate() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public final C1B52 T() {
        return (C1B52) this.g.getValue();
    }

    public final Aweme U() {
        MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
        if (mLChannelPlayableCardModel != null) {
            return mLChannelPlayableCardModel.a;
        }
        return null;
    }

    public MLVideoChannelBaseQPresenter(LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        Lifecycle lifecycle;
        getQContext().setFragment(getQContext().getUiManager().getFragment());
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null) {
            this.d = interfaceC1684230towLIZIZ.getPlayer();
        } else {
            interfaceC1684230towLIZIZ = null;
        }
        this.e = interfaceC1684230towLIZIZ;
        if (!(qModel instanceof MLChannelPlayableCardModel)) {
            return;
        }
        if (!this.c) {
            LifecycleOwner lifecycleOwner = this.a;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0tqX
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_CREATE) {
                            onCreate();
                            return;
                        }
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        } else if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        } else if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate() {
                        this.a.onCreate();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        this.a.getClass();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        this.a.onPause();
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        this.a.onResume();
                    }
                });
            }
            X((MLChannelPlayableCardModel) qModel);
            this.c = true;
        }
        MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) qModel;
        this.f = mLChannelPlayableCardModel;
        W(mLChannelPlayableCardModel);
        if (!this.b) {
            V(mLChannelPlayableCardModel);
            this.b = true;
        }
    }
}

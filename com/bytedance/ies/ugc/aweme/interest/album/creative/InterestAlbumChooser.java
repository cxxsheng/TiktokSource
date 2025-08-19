package com.bytedance.ies.ugc.aweme.interest.album.creative;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InterestAlbumChooser implements IFlowResultCallback {
    public final Function1<IMAlbumFlowResult, Unit> a;
    public IComposerService b;
    public final CompositeDisposable c;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final String getCallbackTag() {
        return "moment_calendar_callback_tag";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterestAlbumChooser(Function1<? super IMAlbumFlowResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.c = new CompositeDisposable();
    }

    public final void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0KgQ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    IComposerService iComposerService = this.a.b;
                    if (iComposerService != null) {
                        iComposerService.unRegisterFlowControlCallback("moment_calendar_callback_tag");
                    }
                    this.a.c.clear();
                }
            }
        });
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, this, 8)).onFailure(AFLambdaS365S0000000_12.get$arr$(85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        if (flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, "AlbumFileFlowControlNextService")) {
            if (!(iFlowResult instanceof IMAlbumFlowResult)) {
                iFlowResult = null;
            }
            this.a.invoke(iFlowResult);
        }
    }
}

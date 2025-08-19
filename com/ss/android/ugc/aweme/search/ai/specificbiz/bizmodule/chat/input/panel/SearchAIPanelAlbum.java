package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel;

import X.C0L0L;
import X.C0L0M;
import X.C505480JlH;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchAIPanelAlbum extends C0L0L {
    public final SearchAIInputEditBar LIZLLL;
    public IComposerService LJ;
    public final C505480JlH LJFF;

    @Override // X.C0L0L
    public final void LIZ() {
        Creation creation = CreationDslKt.creation(AFLambdaS365S0000000_12.get$arr$(632));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.execute(new ALambdaS896S0100000_12(this, 745));
        Hive.INSTANCE.loadServiceByUser(IExternalService.class, "SearchAIPanelAlbum#onItemClick", new ALambdaS588S0200000_12(this, creation, 28));
        this.LIZ.getLifecycle().addObserver(this.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0JlH] */
    public SearchAIPanelAlbum(ViewGroup panelView, SearchAIInputEditBar inputEditBar, FragmentActivity activity, EnterMobParams enterMobParams) {
        super(panelView, activity, new C0L0M(R.drawable.__res_0x7f0825d7, R.string.__res_0x7f1177df, "album", enterMobParams));
        Intrinsics.checkNotNullParameter(panelView, "panelView");
        Intrinsics.checkNotNullParameter(inputEditBar, "inputEditBar");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = inputEditBar;
        this.LJFF = new LifecycleEventObserver() { // from class: X.0JlH
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                IComposerService iComposerService;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY && (iComposerService = this.a.LJ) != null) {
                    iComposerService.unRegisterFlowControlCallback("SearchAIPanelAlbum.callback");
                }
            }
        };
    }
}

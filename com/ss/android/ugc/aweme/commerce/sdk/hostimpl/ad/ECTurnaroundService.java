package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad;

import X.C21400218iD;
import X.InterfaceC1330510kcQ;
import X.InterfaceC1331650keG;
import android.R;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad.ECTurnaroundService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ECTurnaroundService implements IEcTurnaroundService {
    public AppCompatActivity LIZJ;
    public View LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECTurnaroundService$adTurnaroundService$2) new Function0<InterfaceC1330510kcQ>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad.ECTurnaroundService$adTurnaroundService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC1330510kcQ invoke() {
            return C21400218iD.LJFF().LJIIJ();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECTurnaroundService$adBackService$2) new Function0<InterfaceC1331650keG>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad.ECTurnaroundService$adBackService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC1331650keG invoke() {
            return C21400218iD.LIZ();
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new Function0<Observer<Object>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ad.ECTurnaroundService$turnaroundEnd$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Observer<Object> invoke() {
            final ECTurnaroundService eCTurnaroundService = this.this$0;
            return new Observer() { // from class: X.0keF
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String stringExtra;
                    Intent intent;
                    ECTurnaroundService eCTurnaroundService2 = eCTurnaroundService;
                    AppCompatActivity appCompatActivity = eCTurnaroundService2.LIZJ;
                    if (appCompatActivity != null && (intent = appCompatActivity.getIntent()) != null) {
                        stringExtra = intent.getStringExtra("ad_award_param");
                    } else {
                        stringExtra = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
                        ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                        AppCompatActivity appCompatActivity2 = eCTurnaroundService2.LIZJ;
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        eCHostUIService.showToast(appCompatActivity2, stringExtra, false, false);
                    }
                }
            };
        }
    });

    public final InterfaceC1330510kcQ LIZ() {
        return (InterfaceC1330510kcQ) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
    public final boolean onBackPressed() {
        return LIZ().onBackPressed();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
    public final void tryAddTurnaroundView() {
        AppCompatActivity appCompatActivity = this.LIZJ;
        if (appCompatActivity != null && this.LIZLLL != null) {
            LIZ().LIZ(appCompatActivity);
            LIZ().LIZLLL().observe(appCompatActivity, (androidx.lifecycle.Observer) this.LJ.getValue());
            ((ViewGroup) appCompatActivity.findViewById(R.id.content)).addView(this.LIZLLL);
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
    public final void tryAddBackThirdPartyAppBtn(Window window) {
        ((InterfaceC1331650keG) this.LIZIZ.getValue()).LIZ(window);
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService
    public final void bindActivity(final AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZJ = activity;
        this.LIZLLL = LIZ().LIZJ(activity, activity, activity.getIntent());
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0keE
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.LIZ().onPause(activity);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LIZ().onResume(activity);
            }
        });
    }
}

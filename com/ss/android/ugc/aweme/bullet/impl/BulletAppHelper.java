package com.ss.android.ugc.aweme.bullet.impl;

import com.bytedance.ies.bullet.core.AppState;
import com.bytedance.ies.bullet.core.BulletAbility;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletAppHelper {
    public static final BulletAppHelper INSTANCE = new BulletAppHelper();
    public static AtomicBoolean isInit = new AtomicBoolean(false);

    public final void initAppListener() {
        if (isInit.get()) {
            return;
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new Observer<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.impl.BulletAppHelper.initAppListener.1
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public /* bridge */ /* synthetic */ void onNext(Boolean bool) {
                onNext(bool.booleanValue());
            }

            public void onNext(boolean z) {
                if (z) {
                    new BulletAbility("default_bid").onAppStateChange(AppState.ON_APP_HIDE);
                } else {
                    new BulletAbility("default_bid").onAppStateChange(AppState.ON_APP_SHOW);
                }
            }
        });
        isInit.set(true);
    }
}

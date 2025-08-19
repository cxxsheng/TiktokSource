package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc;

import X.C1326220kVV;
import X.C1882390yyY;
import X.C1G4O;
import X.C2268221DjV;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DataSearchManager {
    public C1882390yyY LIZ = new C1882390yyY(null, 15);
    public Disposable LIZIZ;

    public final void LIZ(C1G4O containerProxy, String keyword, boolean z, Function1<? super String, Unit> onStart, Function3<? super String, ? super List<ShootPositionCommon.ShootPosition>, ? super Boolean, Unit> onSuccess, Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit> onFail, Function1<? super String, Unit> onShowBackUp) {
        boolean z2;
        Intrinsics.checkNotNullParameter(containerProxy, "containerProxy");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Intrinsics.checkNotNullParameter(onShowBackUp, "onShowBackUp");
        InfiniPackData infiniPackDataLJ = containerProxy.LJ();
        if (keyword.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.LIZ = new C1882390yyY(null, 15);
            Disposable disposable = this.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZIZ = null;
            onShowBackUp.invoke(infiniPackDataLJ.getUuid());
            return;
        }
        if (z && TextUtils.equals(keyword, this.LIZ.LIZ)) {
            if (this.LIZIZ != null || this.LIZ.LIZLLL) {
                return;
            }
        } else {
            Disposable disposable2 = this.LIZIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZIZ = null;
            this.LIZ = new C1882390yyY(keyword, 14);
        }
        if (!C1326220kVV.LIZ(C2268221DjV.LIZIZ())) {
            onFail.invoke(infiniPackDataLJ.getUuid(), this.LIZ.LIZIZ);
        } else {
            onStart.invoke(infiniPackDataLJ.getUuid());
            this.LIZIZ = Single.timer(CameraPositionSearchWaitTime.INSTANCE.getWaitTime(), TimeUnit.MILLISECONDS).flatMap(new AFunctionS469S0100000_37((Function1) new ALambdaS921S0100000_37(this, 584), 13)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(this, (DataSearchManager) onSuccess, (Function3<? super String, ? super List<ShootPositionCommon.ShootPosition>, ? super Boolean, Unit>) infiniPackDataLJ, (InfiniPackData) 28), 50), new AConsumerS124S0100000_37((Function1) new ALambdaS260S0300000_37(this, (DataSearchManager) onFail, (Function2<? super String, ? super List<ShootPositionCommon.ShootPosition>, Unit>) infiniPackDataLJ, (InfiniPackData) 29), 50));
        }
    }
}

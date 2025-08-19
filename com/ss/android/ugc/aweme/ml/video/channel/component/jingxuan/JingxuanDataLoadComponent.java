package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan;

import X.C02HD;
import X.C02HE;
import X.C1B6Z;
import X.C2203401B5j;
import X.InterfaceC2203521B5v;
import Y.AConsumerS99S0100000_12;
import android.text.TextUtils;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class JingxuanDataLoadComponent extends C1B6Z {
    public final void LJJ() {
        C2203401B5j.LJIIL(6, "auto", null, false);
        LJIIIIZZ().el1(PullType.REFRESH, "auto", true, true);
    }

    @Override // X.C1B6Z
    public final void onCreate() {
        MLVideoChannelCacheManager.LIZ.getClass();
        if (!C02HD.LIZ) {
            ((CopyOnWriteArrayList) C02HD.LJFF).add(new C02HE() { // from class: com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.JingxuanDataLoadComponent.onCreate.1
                /* JADX WARN: Type inference failed for: r0v5, types: [T, io.reactivex.disposables.Disposable] */
                @Override // X.C02HE
                public final void onInit() {
                    C02HD.LIZ(this);
                    if (!TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
                        JingxuanDataLoadComponent.this.LJJ();
                    } else {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(JingxuanDataLoadComponent.this, (JingxuanDataLoadComponent) objectRef, (Ref.ObjectRef<Disposable>) 183), 68));
                    }
                }
            });
        } else {
            LJJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JingxuanDataLoadComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

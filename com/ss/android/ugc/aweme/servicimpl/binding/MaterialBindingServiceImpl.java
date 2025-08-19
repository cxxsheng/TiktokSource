package com.ss.android.ugc.aweme.servicimpl.binding;

import X.C1292890jdk;
import X.C2317371Fga;
import Y.AConsumerS124S0100000_37;
import android.app.Application;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingService;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingRequestParam;
import com.ss.android.ugc.aweme.servicimpl.binding.MaterialBindingNetApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S1200000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MaterialBindingServiceImpl implements IMaterialBindingService {
    public final List<IMaterialBindingDataConsumer> LIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingService
    public final void registerBindingDataApply(IMaterialBindingDataConsumer materialBindingDataConsumer) {
        Intrinsics.checkNotNullParameter(materialBindingDataConsumer, "materialBindingDataConsumer");
        ((ArrayList) this.LIZ).add(materialBindingDataConsumer);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingService
    public final void unregisterBindingDataApply(IMaterialBindingDataConsumer materialBindingDataConsumer) {
        Intrinsics.checkNotNullParameter(materialBindingDataConsumer, "materialBindingDataConsumer");
        ((ArrayList) this.LIZ).remove(materialBindingDataConsumer);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingService
    public final void fetchBindings(List<MaterialBindingRequestParam> params, String enterFrom) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        List<IMaterialBindingDataConsumer> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((IMaterialBindingDataConsumer) next).checkCanFetch()) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty() || params.isEmpty()) {
            return;
        }
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ.put(CachePolicy.class, new CachePolicy(86400000, 1, 16, null));
        MaterialBindingNetApi.LIZ.getClass();
        MaterialBindingNetApi value = MaterialBindingNetApi.Companion.LIZIZ.getValue();
        String jSONString = FormatExtensionKtKt.toJSONString(params);
        Application application = C2317371Fga.LIZ;
        value.getMaterialBinding(jSONString, enterFrom, BuildConfig.VERSION_NAME, c1292890jdk).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS118S1200000_37(this, (MaterialBindingServiceImpl) arrayList, (List<? extends IMaterialBindingDataConsumer>) enterFrom, (String) 13), 39), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (MaterialBindingServiceImpl) arrayList, (List<? extends IMaterialBindingDataConsumer>) 68), 39));
    }
}

package com.bytedance.android.livesdkapi.bytecast;

import X.C923290a1c;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public interface ILiveByteCastService extends IService {
    public static final Companion LLLLII = Companion.LIZ;

    boolean LJJIJL(Room room);

    void LJJJZ(HashMap<String, String> map);

    void appendCastSDKLogCommonParams(Map<String, String> map);

    boolean isCasting();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final C923290a1c<ILiveByteCastService> LIZJ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Companion.class, "inst", "getInst()Lcom/bytedance/android/livesdkapi/bytecast/ILiveByteCastService;", 0);
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = new C923290a1c<>(AFLambdaS320S0000000_22.get$arr$(577));
        }
    }
}

package dmt.av.video.editorfactory;

import X.C1257840ijD;
import X.InterfaceC2313461FaH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class NLECreativeExperiment {
    public static final NLECreativeExperiment LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final C1257840ijD LIZLLL;
    public static final C1257840ijD LJ;
    public static boolean LJFF;
    public static final ConcurrentHashMap<String, List<Long>> LJI;

    public final boolean LIZ() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        InterfaceC2313461FaH interfaceC2313461FaH = (InterfaceC2313461FaH) LJ.getValue(this, LIZIZ[2]);
        if (interfaceC2313461FaH == null || !interfaceC2313461FaH.isEnabled()) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NLECreativeExperiment.class, "callback", "getCallback()Ldmt/av/video/editorfactory/NLECreativeExperiment$CallBack;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(NLECreativeExperiment.class, "publicCallback", "getPublicCallback()Ldmt/av/video/editorfactory/NLECreativeExperiment$VEPublicCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(NLECreativeExperiment.class, "advancedCallback", "getAdvancedCallback()Ldmt/av/video/editorfactory/NLECreativeExperiment$AdvancedEditCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new NLECreativeExperiment();
        LIZJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(721));
        LIZLLL = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(722));
        LJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        LJI = new ConcurrentHashMap<>();
    }
}

package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C1985907jS;
import X.InterfaceC1152050fya;
import X.InterfaceC1155450g44;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LuckyCatContainerIDManager {
    public static final Map<String, WeakReference<InterfaceC1152050fya>> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, WeakReference<InterfaceC1152050fya>>> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "";

    public static InterfaceC1152050fya LIZ(String str) {
        Reference reference = (Reference) ((LinkedHashMap) LIZ).get(str);
        if (reference != null) {
            return (InterfaceC1152050fya) reference.get();
        }
        return null;
    }

    public static void LIZIZ(final List list) {
        if (list != null && !list.isEmpty()) {
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager$registerXBridges$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC1152050fya interfaceC1152050fya;
                    InterfaceC1155450g44 luckyCatView;
                    Map<String, WeakReference<InterfaceC1152050fya>> map = LuckyCatContainerIDManager.LIZ;
                    if (map != null) {
                        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                        while (it.hasNext()) {
                            Reference reference = (Reference) ((Map.Entry) it.next()).getValue();
                            if (reference != null && (interfaceC1152050fya = (InterfaceC1152050fya) reference.get()) != null && (luckyCatView = interfaceC1152050fya.getLuckyCatView()) != null) {
                                luckyCatView.registerXBridges(list);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            TransmitHandler transmitHandler = C1985907jS.LIZ;
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                function0.invoke();
            } else {
                C1985907jS.LIZ.post(new Runnable() { // from class: X.07ni
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                    }
                });
            }
        }
    }
}

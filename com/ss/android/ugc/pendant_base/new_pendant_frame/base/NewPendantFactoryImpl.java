package com.ss.android.ugc.pendant_base.new_pendant_frame.base;

import X.C1128420fMT;
import X.C1128460fMX;
import X.C1128530fMe;
import X.C1128550fMg;
import X.C1128560fMh;
import X.InterfaceC1128400fMR;
import X.InterfaceC1128470fMY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory;
import com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowancePendantPresenter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NewPendantFactoryImpl implements INewPendantFactory {
    public static final ConcurrentHashMap<String, C1128560fMh> LIZ = new ConcurrentHashMap<>();
    public static volatile NewPendantFactoryImpl LIZIZ;

    public static NewPendantFactoryImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (NewPendantFactoryImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NewPendantFactoryImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZIZ() {
        return LIZ("shopping_inner");
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZLLL() {
        return LIZ("shopping_allowance");
    }

    public static INewPendantFactory LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INewPendantFactory.class, false);
        if (serviceFromMap != null) {
            return (INewPendantFactory) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, C1128560fMh> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(key)) {
            C1128560fMh c1128560fMh = concurrentHashMap.get(key);
            Intrinsics.checkNotNull(c1128560fMh);
            return c1128560fMh;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't find ");
        sb.append(key);
        sb.append(" impl:");
        C1128530fMe.LIZJ("PendantFactory", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZJ(C1128420fMT pipelineConfig) {
        C1128420fMT c1128420fMTLLZLLLL;
        C1128560fMh allowancePendantPresenter;
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        ConcurrentHashMap<String, C1128560fMh> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey("shopping_allowance")) {
            int i = C1128460fMX.LIZ[pipelineConfig.LIZ.getPendantType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    allowancePendantPresenter = new C1128560fMh(pipelineConfig);
                } else {
                    allowancePendantPresenter = new C1128550fMg(pipelineConfig);
                }
            } else {
                allowancePendantPresenter = new AllowancePendantPresenter(pipelineConfig);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPendantFromMap ");
            sb.append("shopping_allowance");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1128530fMe.LIZJ("pendantlog", msg);
            concurrentHashMap.put("shopping_allowance", allowancePendantPresenter);
            C1128530fMe.LIZ("create pendant with config");
        } else {
            C1128560fMh c1128560fMh = concurrentHashMap.get("shopping_allowance");
            if (c1128560fMh != null && (c1128420fMTLLZLLLL = c1128560fMh.LLZLLLL()) != null) {
                InterfaceC1128470fMY interfaceC1128470fMY = pipelineConfig.LIZIZ;
                Intrinsics.checkNotNullParameter(interfaceC1128470fMY, "<set-?>");
                c1128420fMTLLZLLLL.LIZIZ = interfaceC1128470fMY;
            }
            C1128530fMe.LIZ("create pendant without config");
        }
        C1128560fMh c1128560fMh2 = concurrentHashMap.get("shopping_allowance");
        Intrinsics.checkNotNull(c1128560fMh2);
        return c1128560fMh2;
    }
}

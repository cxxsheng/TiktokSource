package com.bytedance.interaction.game.api.service;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionServiceManager {
    public static final InteractionServiceManager INSTANCE = new InteractionServiceManager();
    public static final ConcurrentHashMap<String, IInteractionService> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, IInteractionService> LIZIZ = new ConcurrentHashMap<>();
    public static volatile boolean LIZJ;

    public final <T extends IInteractionService> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (LIZJ) {
            IInteractionService iInteractionService = LIZIZ.get(clazz.getName());
            if (!(iInteractionService instanceof IInteractionService)) {
                return null;
            }
            return (T) iInteractionService;
        }
        IInteractionService iInteractionService2 = LIZ.get(clazz.getName());
        if (!(iInteractionService2 instanceof IInteractionService)) {
            return null;
        }
        return (T) iInteractionService2;
    }

    public final void LIZ(Class clazz, IInteractionService serviceInst) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        ConcurrentHashMap<String, IInteractionService> concurrentHashMap = LIZ;
        String name = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
        concurrentHashMap.put(name, serviceInst);
        ConcurrentHashMap<String, IInteractionService> concurrentHashMap2 = LIZIZ;
        String name2 = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "clazz.name");
        concurrentHashMap2.put(name2, serviceInst);
    }

    public final <T extends IInteractionService> InteractionServiceManager registerService(Class<? extends T> clazz, T serviceInst, boolean z) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        if (z) {
            LIZJ = true;
            ConcurrentHashMap<String, IInteractionService> concurrentHashMap = LIZIZ;
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
            concurrentHashMap.put(name, serviceInst);
            return this;
        }
        ConcurrentHashMap<String, IInteractionService> concurrentHashMap2 = LIZ;
        String name2 = clazz.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "clazz.name");
        concurrentHashMap2.put(name2, serviceInst);
        return this;
    }
}

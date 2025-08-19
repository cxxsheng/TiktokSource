package com.bytedance.badger;

import com.bytedance.news.common.service.manager.ServiceManager;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes27.dex */
public final class b extends Lambda implements Function0 {
    public static final b a = new b();

    public b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        Object service = ServiceManager.getService(IBadger.class);
        if (service != null) {
            return service;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.badger.BadgerCore");
    }
}

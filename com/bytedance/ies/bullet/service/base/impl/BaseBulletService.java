package com.bytedance.ies.bullet.service.base.impl;

import X.C1523580pdp;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BaseBulletService implements IBulletService {
    public static final C1523580pdp Companion = new Object() { // from class: X.0pdp
    };
    public String bid = "default_bid";
    public final String subModule = "Service";

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public void onUnRegister() {
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public String getBid() {
        return this.bid;
    }

    public final String getSubModule() {
        return this.subModule;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
    public void onRegister(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.bid = bid;
    }

    public final <T extends IBulletService> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ServiceCenter.Companion.instance().get(this.bid, clazz);
    }

    public final <T> T getDependency(IServiceToken token, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) token.getServiceContext().getDependency(clazz);
    }
}

package com.ss.android.ugc.aweme.services;

import X.InterfaceC497700JWz;
import X.InterfaceC765020Tsv;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DecoupleKt {
    public static final InterfaceC497700JWz getCommerceService(InterfaceC765020Tsv interfaceC765020Tsv) {
        Intrinsics.checkNotNullParameter(interfaceC765020Tsv, "<this>");
        return AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getCommerceService();
    }
}

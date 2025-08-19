package com.bytedance.unisus.uniservice.settings;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes13.dex */
public final /* synthetic */ class UnisusSettings$loadModel$$inlined$also$lambda$1$1 extends FunctionReference implements Function2<Long, Long, String> {
    public UnisusSettings$loadModel$$inlined$also$lambda$1$1(UnisusSettings unisusSettings) {
        super(2, unisusSettings);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "getSettingsNative";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(UnisusSettings.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getSettingsNative(JJ)Ljava/lang/String;";
    }

    public final String invoke(long j, long j2) {
        return ((UnisusSettings) this.receiver).getSettingsNative(j, j2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ String invoke(Long l, Long l2) {
        return invoke(l.longValue(), l2.longValue());
    }
}

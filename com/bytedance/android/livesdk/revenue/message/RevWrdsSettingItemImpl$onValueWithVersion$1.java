package com.bytedance.android.livesdk.revenue.message;

import X.C1608610rqy;
import X.C1628310sMk;
import X.C1628360sMp;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: classes27.dex */
public /* synthetic */ class RevWrdsSettingItemImpl$onValueWithVersion$1<T> extends FunctionReferenceImpl implements Function1<C1608610rqy<T>, C1628310sMk<T>> {
    public static final RevWrdsSettingItemImpl$onValueWithVersion$1 INSTANCE = new RevWrdsSettingItemImpl$onValueWithVersion$1();

    public RevWrdsSettingItemImpl$onValueWithVersion$1() {
        super(1, C1628360sMp.class, "toRevType", "toRevType(Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem$ValueWithVersion;)Lcom/bytedance/android/livesdk/revenue/message/IRevWrdsSettingItem$ValueWithVersion;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1628310sMk<T> invoke(C1608610rqy<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C1628310sMk<>(p0.LIZIZ);
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1836160xlz;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class MyFansGroupLoader$converter$1 extends FunctionReferenceImpl implements Function1<C1836160xlz, IMContact> {
    public MyFansGroupLoader$converter$1(Object obj) {
        super(1, obj, MyFansGroupLoader.class, "convert", "convert(Lcom/ss/android/ugc/aweme/im/service/model/GroupStruct;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(C1836160xlz c1836160xlz) {
        this.receiver.getClass();
        if (c1836160xlz == null) {
            return null;
        }
        return c1836160xlz.LIZ();
    }
}

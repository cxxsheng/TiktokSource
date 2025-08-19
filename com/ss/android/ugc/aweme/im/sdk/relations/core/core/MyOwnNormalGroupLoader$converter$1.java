package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1839710xri;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class MyOwnNormalGroupLoader$converter$1 extends FunctionReferenceImpl implements Function1<Object, IMContact> {
    public MyOwnNormalGroupLoader$converter$1(Object obj) {
        super(1, obj, MyOwnNormalGroupLoader.class, "convert", "convert(Ljava/lang/Object;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(Object obj) {
        this.receiver.getClass();
        if (obj instanceof Conversation) {
            C1839710xri.LIZ.getClass();
            return C1839710xri.LIZIZ((Conversation) obj, true, false);
        }
        return null;
    }
}

package com.ss.android.ugc.aweme.im.selectpanel;

import X.C1839710xri;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class MixedLoader$converter$1 extends FunctionReferenceImpl implements Function1<Object, IMContact> {
    public MixedLoader$converter$1(Object obj) {
        super(1, obj, MixedLoader.class, "convert", "convert(Ljava/lang/Object;)Lcom/ss/android/ugc/aweme/im/service/model/IMContact;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final IMContact invoke(Object obj) {
        List<String> listInvoke;
        List<String> listInvoke2;
        MixedLoader mixedLoader = (MixedLoader) this.receiver;
        mixedLoader.getClass();
        if (obj instanceof Conversation) {
            Function0<? extends List<String>> function0 = mixedLoader.LJIIIZ;
            if (function0 != null && (listInvoke2 = function0.invoke()) != null && listInvoke2.contains(((Conversation) obj).getConversationId())) {
                return null;
            }
            C1839710xri.LIZ.getClass();
            return C1839710xri.LIZIZ((Conversation) obj, true, false);
        }
        if (obj instanceof IMUser) {
            Function0<? extends List<String>> function02 = mixedLoader.LJIIIZ;
            if (function02 != null && (listInvoke = function02.invoke()) != null && CollectionsKt___CollectionsKt.contains(listInvoke, ((IMUser) obj).getUid())) {
                return null;
            }
            return (IMContact) obj;
        }
        if (!(obj instanceof IMContact)) {
            return null;
        }
        return (IMContact) obj;
    }
}

package com.bytedance.im.core.model;

import com.bytedance.im.core.client.IStrangerHandler;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes37.dex */
public final class StrangerModel extends MultiInstanceBaseObject {
    public int a;
    public long b;
    public final Map<String, Conversation> c;
    public final Set<IStrangerHandler> d;

    /* renamed from: com.bytedance.im.core.model.StrangerModel$1, reason: invalid class name */
    public class AnonymousClass1 extends IPageRequestListener<List<Conversation>> {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            boolean z;
            Iterator it = ((HashSet) StrangerModel.this.d).iterator();
            while (it.hasNext()) {
                IStrangerHandler iStrangerHandler = (IStrangerHandler) it.next();
                if (StrangerModel.this.b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                iStrangerHandler.onLoadConversationFail(z);
            }
        }

        @Override // com.bytedance.im.core.client.callback.IPageRequestListener
        public final void onResult(List<Conversation> list, long j, boolean z) {
            boolean z2;
            List<Conversation> list2 = list;
            StrangerModel strangerModel = StrangerModel.this;
            if (strangerModel.b == 0) {
                z2 = true;
                ((LinkedHashMap) strangerModel.c).clear();
            } else {
                z2 = false;
            }
            StrangerModel.this.b = j;
            if (list2 != null && !list2.isEmpty()) {
                for (Conversation conversation : list2) {
                    StrangerModel.this.c.put(conversation.getConversationId(), conversation);
                }
            }
            if (z2) {
                Iterator it = ((HashSet) StrangerModel.this.d).iterator();
                while (it.hasNext()) {
                    ((IStrangerHandler) it.next()).onInitConversation(list2);
                }
            } else {
                Iterator it2 = ((HashSet) StrangerModel.this.d).iterator();
                while (it2.hasNext()) {
                    ((IStrangerHandler) it2.next()).onAppendConversation(list2);
                }
            }
        }
    }

    public StrangerModel(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.c = new LinkedHashMap();
        this.d = new HashSet();
    }
}

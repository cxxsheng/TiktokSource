package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.AbstractC1860600yPP;
import X.C01G2;
import X.C1750190vXK;
import X.C1861730yRE;
import X.C1861880yRT;
import X.C20433614qh;
import X.InterfaceC1861790yRK;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class UnreadTabSessionListLogic extends LabelTabSessionListLogic {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 11;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        Pair<? extends List<? extends AbstractC1860600yPP>, Boolean> pair;
        List<? extends AbstractC1860600yPP> first;
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        Conversation conversation;
        SessionCacheManager.LIZ.getClass();
        if (!C01G2.LIZ(2)) {
            pair = SessionCacheManager.LIZIZ;
        } else {
            pair = SessionCacheManager.LIZIZ;
            SessionCacheManager.LIZIZ = null;
        }
        UnreadSessionListLogicPreloader.LJ.LJFF(true);
        if (pair != null && (first = pair.getFirst()) != null && !first.isEmpty()) {
            List<? extends AbstractC1860600yPP> first2 = pair.getFirst();
            if (first2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : first2) {
                    AbstractC1860600yPP abstractC1860600yPP = (AbstractC1860600yPP) obj;
                    IMKevaConfig.Companion.getClass();
                    if (!C1750190vXK.LIZ().getMsgTabInfoListContainsRubbishTab() || abstractC1860600yPP == null || (conversation = abstractC1860600yPP.LIZ) == null || !ConversationExtKt.LJIIIZ(conversation, "6-无效消息")) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC1860600yPP abstractC1860600yPP2 = (AbstractC1860600yPP) it.next();
                    if (abstractC1860600yPP2 != null && acceptSessionData(abstractC1860600yPP2)) {
                        Iterator<T> it2 = getConverters().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPP2.LIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
                        if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPP2)) != null) {
                            iMSessionInteractLIZ.LJIIJJI(getInteractContext());
                            getSessionInteracts().put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
                        }
                    }
                }
            }
            setConversationHasMore(pair.getSecond().booleanValue());
        }
        SessionCacheManager.LIZ.getClass();
        SessionCacheManager.LIZJ = null;
        SessionCacheManager.LIZLLL = null;
        SessionCacheManager.LIZIZ = null;
        IMLog2.LJIIJ(IMModuleTag.PRELOAD, "UnreadTabSessionListLogic onCreate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("size", Integer.valueOf(getSessionInteracts().size()))));
        super.onCreate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadTabSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (super.acceptConversation(conversation) && conversation.getUnreadCount() > 0 && !ConversationExtKt.LLIILII(conversation)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public boolean acceptSessionData(AbstractC1860600yPP sessionData) {
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        if (sessionData.LJIIJ().LIZLLL() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic
    public Pair<List<Conversation>, Boolean> loadConversations(boolean z) {
        List listLJJIIZ;
        boolean z2;
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getMsgTabInfoListContainsRubbishTab()) {
            C1861880yRT c1861880yRTLIZ = C1861730yRE.LIZ();
            long sortOrder = getSortOrder();
            int page_size = getPAGE_SIZE();
            c1861880yRTLIZ.getClass();
            listLJJIIZ = C20433614qh.LJIILIIL().LJJIJIIJI(page_size, sortOrder, "6-无效消息");
        } else {
            C1861880yRT c1861880yRTLIZ2 = C1861730yRE.LIZ();
            long sortOrder2 = getSortOrder();
            int page_size2 = getPAGE_SIZE();
            c1861880yRTLIZ2.getClass();
            listLJJIIZ = C20433614qh.LJIILIIL().LJJIIZ(page_size2, sortOrder2);
        }
        if (listLJJIIZ.size() < getPAGE_SIZE()) {
            z2 = false;
        } else {
            z2 = true;
        }
        return new Pair<>(listLJJIIZ, Boolean.valueOf(z2));
    }
}

package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.C1859550yNi;
import X.C1859830yOA;
import X.C1861660yR7;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SplitIMSessionListLogic extends SessionListLogic {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 12;
    }

    private final List<SessionInteract> assembleChatSessionData() {
        Collection<SessionInteract> collectionValues = getSessionInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (C1859830yOA.LJIIIIZZ().k) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((SessionInteract) obj).c > C1859830yOA.LJIIIIZZ().l) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    private final List<SessionInteract> assembleFoldGroupSessionData() {
        Collection<SessionInteract> collectionValues = getNoticeInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof FoldGroupBoxSessionInteract) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    private final List<SessionInteract> assembleStrangerSessionData() {
        Collection<SessionInteract> collectionValues = getNoticeInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof StrangerBoxSessionInteract) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public List<SessionInteract> assembleListData() {
        ArrayList arrayList = new ArrayList();
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) assembleStrangerSessionData(), (Iterable) assembleFoldGroupSessionData());
        DefaultFlavorService.LIZIZ().isImReduction();
        arrayList.addAll(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) assembleChatSessionData(), (Iterable) C1859550yNi.LIZJ(listPlus)), C1861660yR7.a));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitIMSessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}

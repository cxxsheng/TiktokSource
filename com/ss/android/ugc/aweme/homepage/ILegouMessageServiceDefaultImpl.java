package com.ss.android.ugc.aweme.homepage;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ILegouMessageServiceDefaultImpl implements ILegouMessageBizService {
    public static volatile ILegouMessageServiceDefaultImpl LIZ;

    public static ILegouMessageServiceDefaultImpl LJIJI() {
        if (LIZ == null) {
            synchronized (ILegouMessageServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ILegouMessageServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void getUnreadCount() {
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final List<Object> LJFF() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final Map getConversation() {
        return new LinkedHashMap();
    }

    public static ILegouMessageBizService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouMessageBizService.class, false);
        if (serviceFromMap != null) {
            return (ILegouMessageBizService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LIZ(String defaultContent) {
        Intrinsics.checkNotNullParameter(defaultContent, "defaultContent");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LIZLLL(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJI(BaseCellModel cellModel) {
        Intrinsics.checkNotNullParameter(cellModel, "cellModel");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJII(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void LJIIIIZZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final <T extends BaseCellModel> void LJIIIZ(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final <T extends BaseCellModel> void LJIIL(T model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final <T extends BaseCellModel> void LJIILJJIL(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final void getConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.ss.android.ugc.aweme.homepage.ILegouMessageBizService
    public final int LJIIJ(Function0<Integer> injectDefault) {
        Intrinsics.checkNotNullParameter(injectDefault, "injectDefault");
        return injectDefault.invoke().intValue();
    }
}

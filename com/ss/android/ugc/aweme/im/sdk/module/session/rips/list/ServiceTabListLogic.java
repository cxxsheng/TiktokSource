package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1861480yQp;
import X.C1861700yRB;
import X.C1861860yRR;
import X.C1861990yRe;
import X.InterfaceC1861800yRL;
import Y.AComparatorS815S0100000_36;
import android.content.Context;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.setting.IMBusinessSessionLimitSettings;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ServiceTabListLogic extends SessionListLogic {
    public static final C1861860yRR Companion = new Object() { // from class: X.0yRR
    };
    public static final Set<String> abandonId = SetsKt__SetsKt.setOf((Object[]) new String[]{"interactive_session", "fans_session", "stranger_1", "enter_group_review_cell_session_id_1"});
    public final ConcurrentHashMap<String, BusinessSessionInteract> businessInteractMap;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void autoLoadMore(int i) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public int getTag() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public long loadMore(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void observeViewModel() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
    }

    public final ConcurrentHashMap<String, BusinessSessionInteract> getBusinessInteractMap() {
        return this.businessInteractMap;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        BaseSessionListLogic.Companion.getClass();
        Collection<BaseCellModel> collectionValues = BaseSessionListLogic.businessSessionMapGlobal.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        businessModelToUiModel(CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues));
        SessionListLogic.onRefreshUI$default(this, assembleListData(), null, false, false, null, null, "serv_create", 62, null);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void doOnInit() {
        NoticeSessionUtilsKt.LIZJ("ServiceTabListLogic_doOnInit", AFLambdaS334S0000000_36.get$arr$(583), true);
        BaseSessionListLogic.Companion.getClass();
        ConcurrentHashMap<String, AbstractC1861480yQp> concurrentHashMap = BaseSessionListLogic.externalInteractMapGlobal;
        if (!concurrentHashMap.isEmpty()) {
            Collection<AbstractC1861480yQp> collectionValues = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (AbstractC1861480yQp abstractC1861480yQp : collectionValues) {
                Intrinsics.checkNotNull(abstractC1861480yQp);
                if (acceptThisExternalInteract(abstractC1861480yQp)) {
                    BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                    Context context = (Context) getInjectionAware().get(Context.class, null);
                    InterfaceC1861800yRL interactContext = getInteractContext();
                    companion.getClass();
                    BaseSessionListLogic.Companion.LJIIIIZZ(abstractC1861480yQp, context, interactContext);
                    getNoticeInteracts().put(abstractC1861480yQp.a, abstractC1861480yQp);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public List<SessionInteract> assembleListData() {
        Integer cardType;
        int iLongValue;
        int iLongValue2;
        ArrayList arrayList = new ArrayList();
        Collection<BusinessSessionInteract> collectionValues = this.businessInteractMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues));
        Collection<SessionInteract> collectionValues2 = getNoticeInteracts().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues2));
        List<SessionInteract> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS815S0100000_36((Function2) AFLambdaS449S0000000_36.get$arr$(38), 3)));
        Lazy lazy = IMBusinessSessionLimitSettings.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0 && mutableList.size() > ((Number) lazy.getValue()).intValue()) {
            for (SessionInteract sessionInteract : CollectionsKt___CollectionsKt.takeLast(mutableList, mutableList.size() - ((Number) lazy.getValue()).intValue())) {
                if (sessionInteract instanceof BusinessSessionInteract) {
                    this.businessInteractMap.remove(sessionInteract.a);
                    mutableList.remove(sessionInteract);
                }
            }
        }
        int i = 0;
        for (Map.Entry<String, BusinessSessionInteract> entry : this.businessInteractMap.entrySet()) {
            Boolean boolIsDelete = entry.getValue().h.isDelete();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolIsDelete, bool) && !Intrinsics.areEqual(entry.getValue().h.getMute(), bool) && !Intrinsics.areEqual(entry.getValue().h.isShowRedDot(), bool) && (cardType = entry.getValue().h.getCardType()) != null && cardType.intValue() == 10001) {
                Long unreadCnt = entry.getValue().h.getUnreadCnt();
                if (unreadCnt != null) {
                    iLongValue = (int) unreadCnt.longValue();
                } else {
                    iLongValue = 0;
                }
                i += iLongValue;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("id=");
                sb.append(entry.getValue().h.getConversationId());
                sb.append(", cnt=");
                Long unreadCnt2 = entry.getValue().h.getUnreadCnt();
                if (unreadCnt2 != null) {
                    iLongValue2 = (int) unreadCnt2.longValue();
                } else {
                    iLongValue2 = 0;
                }
                sb.append(iLongValue2);
                NoticeSessionUtilsKt.LIZLLL("ripsSession/queryExternalData", StringBuilderCache.release(sb));
            }
        }
        C1861990yRe.LJFF().LJII(i);
        return mutableList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceTabListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.businessInteractMap = new ConcurrentHashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public boolean acceptThisCellModel(BaseCellModel cellModel) {
        Intrinsics.checkNotNullParameter(cellModel, "cellModel");
        Integer cardType = cellModel.getCardType();
        if (cardType != null && cardType.intValue() == 10001) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public boolean acceptThisExternalInteract(AbstractC1861480yQp external) {
        Intrinsics.checkNotNullParameter(external, "external");
        if (super.acceptThisExternalInteract(external) && !abandonId.contains(external.a)) {
            return true;
        }
        return false;
    }

    public final boolean businessModelToUiModel(List<BaseCellModel> list) {
        if (C1861700yRB.LIZ(list, new ALambdaS920S0100000_36(this, 285), new ALambdaS973S0100000_36(this, 25), new ALambdaS920S0100000_36(this, 286), this).isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        NoticeSessionUtilsKt.LIZJ("ServiceTabListLogic_onUpdateBusinessData", new ALambdaS561S0200000_36(this, (ServiceTabListLogic) list, (List<BaseCellModel>) 111), true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic
    public void onRefreshUI(List<? extends SessionInteract> list, List<? extends SessionInteract> list2, boolean z, boolean z2, SessionListState.LoadMoreStatus loadMoreStatus, TraceLog traceLog, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (list != null) {
            buildReadOnlyItems(list);
        }
        setState(new ALambdaS896S0100000_12(this, 445));
    }
}

package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1855070yGU;
import X.C1855640yHP;
import X.InterfaceC1754700veb;
import X.InterfaceC1854960yGJ;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatEnteredGroupDataSource extends NoSupportPageDataSource<IMContact> {
    @Override // X.AbstractC1840950xti
    public final IMContact LJI(Object obj) {
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return item;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    public final Object LJIIJJI(Continuation<? super List<? extends IMContact>> continuation) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object objBlockingFirst = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.picker.business.datasource.IncentiveChatEnteredGroupDataSource$getOriginList$2
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<Conversation>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC1754700veb interfaceC1754700vebLJII = C1855070yGU.LIZIZ.LJII();
                IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings = IncentiveChatSelectGroupPanelSettings.INSTANCE;
                interfaceC1754700vebLJII.LJI(incentiveChatSelectGroupPanelSettings.getMaxShowCount(), "select_group", new Function1<List<? extends Conversation>, Unit>() { // from class: com.ss.android.ugc.aweme.im.picker.business.datasource.IncentiveChatEnteredGroupDataSource$getOriginList$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Conversation> list) {
                        List<? extends Conversation> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        emitter.onNext(it);
                        emitter.onComplete();
                        return Unit.INSTANCE;
                    }
                }, incentiveChatSelectGroupPanelSettings.getEnableFilterDuplicateGroup());
            }
        }).blockingFirst();
        Intrinsics.checkNotNullExpressionValue(objBlockingFirst, "blockingFirst(...)");
        for (Conversation conversation : (Iterable) objBlockingFirst) {
            InterfaceC1854960yGJ interfaceC1854960yGJLJI = C1855070yGU.LIZIZ.LJI();
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ChatRelation chatRelationLJJIJIL = interfaceC1854960yGJLJI.LJJIJIL(conversationId);
            if (chatRelationLJJIJIL != null) {
                if (C1855640yHP.LIZLLL(chatRelationLJJIJIL)) {
                    arrayList.add(ConversationExtKt.LLLF(conversation));
                } else {
                    arrayList2.add(ConversationExtKt.LLLF(conversation));
                }
            } else {
                Boxing.boxBoolean(arrayList2.add(ConversationExtKt.LLLF(conversation)));
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList);
    }
}

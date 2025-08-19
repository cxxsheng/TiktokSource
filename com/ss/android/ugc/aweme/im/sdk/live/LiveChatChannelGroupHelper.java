package com.ss.android.ugc.aweme.im.sdk.live;

import X.C1838840xqJ;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveChatChannelGroupHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ(List list) {
        String str;
        Map<String, String> ext;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Conversation conversation = (Conversation) obj;
            if (conversation.isGroupChat()) {
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                    str = ext.get("a:s_group_create_type");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "17")) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static void LIZ(List list, int i, final Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Conversation conversation = (Conversation) obj;
            if (!conversation.isDissolved() && !C1838840xqJ.LIZIZ.LIZJ().LJII(conversation)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final Conversation conversation2 = (Conversation) it.next();
            arrayList2.add(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.sdk.live.LiveChatChannelGroupHelper$convertToLiveChatChannelGroupInfo$2$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Conversation> emitter) throws NumberFormatException {
                    IImGroupService groupService;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    long j = 0;
                    try {
                        String conversationId = conversation2.getConversationId();
                        if (conversationId != null) {
                            j = Long.parseLong(conversationId);
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.l.LiveChatChannelGroupHelper$convertToLiveChatChannelGroupInfo$2$1", "sub1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                    IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                    if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (groupService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getGroupService()) != null) {
                        String conversationId2 = conversation2.getConversationId();
                        final Conversation conversation3 = conversation2;
                        groupService.LIZLLL(j, conversationId2, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.live.LiveChatChannelGroupHelper$convertToLiveChatChannelGroupInfo$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    emitter.onNext(conversation3);
                                }
                                emitter.onComplete();
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    emitter.onComplete();
                }
            }));
        }
        Observable.merge(arrayList2).toList().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS134S0101000_34(i, (int) function1, (Function1<? super List<? extends IMConversation>, Unit>) 14), 99), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.live.LiveChatChannelGroupHelper$convertToLiveChatChannelGroupInfo$3$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get channel group failed. msg=");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log("ttlive_logger_ChatChannelTracer", StringBuilderCache.release(sb));
                function1.invoke(CollectionsKt__CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
        }, 99));
    }
}

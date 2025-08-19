package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.collects;

import X.C0MC3;
import X.C0MC5;
import X.C1729600v07;
import X.C1736770vBg;
import X.C20437514rK;
import X.C20453114tq;
import X.C20453214tr;
import X.C2423811Jns;
import X.C576640Mcl;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectsCardHandler extends AbsMessageCardRequestHandler {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIIJ() {
        super.LJIIJ();
        LruCache<String, C20453114tq> lruCache = this.LIZIZ;
        if (lruCache != null) {
            lruCache.evictAll();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJI(102);
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(300);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LJIIIIZZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!super.LJIIIIZZ(message) && LIZJ(message) != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final boolean LIZ(Message message) {
        ShareCollectsContent shareCollectsContent;
        Long collectsId;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 102) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (!(baseContentLIZ instanceof ShareCollectsContent) || (shareCollectsContent = (ShareCollectsContent) baseContentLIZ) == null || (collectsId = shareCollectsContent.getCollectsId()) == null || collectsId.longValue() != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        ShareCollectsContent shareCollectsContent;
        Long collectsId;
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof ShareCollectsContent) || (shareCollectsContent = (ShareCollectsContent) baseContentLIZ) == null || (collectsId = shareCollectsContent.getCollectsId()) == null || (string = collectsId.toString()) == null) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        ShareCollectsContent shareCollectsContent;
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10));
        Iterator<T> it = messages.iterator();
        while (true) {
            Long collectsId = null;
            if (!it.hasNext()) {
                break;
            }
            Message message = (Message) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\"');
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof ShareCollectsContent) && (shareCollectsContent = (ShareCollectsContent) baseContentLIZ) != null) {
                collectsId = shareCollectsContent.getCollectsId();
            }
            sb.append(collectsId);
            sb.append('\"');
            arrayList.add(StringBuilderCache.release(sb));
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        if (mutableSet == null || mutableSet.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableSet);
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[");
        sb2.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, mutableList));
        sb2.append("]");
        Disposable disposableSubscribe = ChatRoomApiUtil.LIZ.queryShareCollects(StringBuilderCache.release(sb2), 1).subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS446S0100000_13(new ALambdaS236S0300000_13((List) arrayList2, (List<C20453114tq>) this, (CollectsCardHandler) messages, (List<Message>) 13), 16)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (CollectsCardHandler) arrayList2, (List<C20453114tq>) 44), 39), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (CollectsCardHandler) arrayList2, (List<C20453114tq>) 45), 39));
        ArrayList arrayList3 = new ArrayList();
        Intrinsics.checkNotNull(disposableSubscribe);
        arrayList3.add(disposableSubscribe);
        return arrayList3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        ShareCollectsContent shareCollectsContent;
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj instanceof FavoritesFolderInfo) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if ((baseContentLIZ instanceof ShareCollectsContent) && (shareCollectsContent = (ShareCollectsContent) baseContentLIZ) != null) {
                FavoritesFolderInfo favoritesFolderInfo = (FavoritesFolderInfo) obj;
                if (!Intrinsics.areEqual(shareCollectsContent.getCollectsId(), favoritesFolderInfo.getId())) {
                    return;
                }
                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                IMLog iMLog = IMLog.LIZ;
                if (shareCollectsContent.getCollectsCount() == favoritesFolderInfo.getVideosCount() && Intrinsics.areEqual(shareCollectsContent.getCollectsName(), favoritesFolderInfo.getName())) {
                    if (Intrinsics.areEqual(C1729600v07.LJIIIZ(message), String.valueOf(favoritesFolderInfo.getFilterReason()))) {
                        return;
                    }
                } else {
                    shareCollectsContent.setCollectsCount(favoritesFolderInfo.getVideosCount());
                    shareCollectsContent.setCollectsName(favoritesFolderInfo.getName());
                    message.setContent(C20437514rK.LIZIZ(shareCollectsContent));
                }
                if (C0MC3.LIZ(favoritesFolderInfo)) {
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("local_collects_status", String.valueOf(0));
                } else {
                    int filterReason = favoritesFolderInfo.getFilterReason();
                    Map<String, String> localExt2 = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                    localExt2.put("local_collects_status", String.valueOf(filterReason));
                }
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }
}

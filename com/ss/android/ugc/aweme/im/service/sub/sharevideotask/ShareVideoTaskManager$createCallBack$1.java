package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import X.C0LKR;
import X.C1723450uqC;
import X.C1726820uvd;
import X.C1740710vI2;
import X.C1748520vUd;
import X.C1754270vdu;
import X.C580930Mjg;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class ShareVideoTaskManager$createCallBack$1 implements IImShareCallback, Runnable {
    public CallbackRunnable _d_p;
    public List<? extends IMContact> sendContactList;
    public Set<IMContact> successContactList = new LinkedHashSet();

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public final List<IMContact> getSendContactList() {
        return this.sendContactList;
    }

    public final Set<IMContact> getSuccessContactList() {
        return this.successContactList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    public void run() {
        ?? EmptyList;
        Object next;
        Conversation conversationLJII;
        ChatRoomEnterType chatRoomEnterType;
        ShareVideoTaskManager shareVideoTaskManager = ShareVideoTaskManager.LIZ;
        List<? extends IMContact> list = this.sendContactList;
        boolean z = true;
        if (list != null) {
            EmptyList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (this.successContactList.contains(iMContact) && (!(iMContact instanceof IMUser) || ((IMUser) iMContact).getFollowStatus() == 2)) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        shareVideoTaskManager.getClass();
        if (!EmptyList.isEmpty()) {
            C1726820uvd c1726820uvd = ShareVideoTaskManager.LIZIZ;
            if (c1726820uvd == null || !c1726820uvd.LIZ()) {
                z = false;
            }
            if (!z) {
                ShareVideoTaskManager.LIZIZ = null;
                ShareVideoTaskManager.LIZLLL(false);
                return;
            }
            C1726820uvd c1726820uvd2 = ShareVideoTaskManager.LIZIZ;
            Intrinsics.checkNotNull(c1726820uvd2);
            ArrayList arrayList = new ArrayList();
            Iterator it = EmptyList.iterator();
            while (it.hasNext()) {
                String strLIZLLL = C1748520vUd.LIZLLL((IMContact) it.next());
                if (strLIZLLL != null) {
                    arrayList.add(strLIZLLL);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (!((ArrayList) c1726820uvd2.LJI).contains(next2)) {
                    ((ArrayList) c1726820uvd2.LJI).add(next2);
                } else {
                    IMLog.i("no jump im");
                    return;
                }
            }
            IMLog.i("shareTaskSuccessContact success,start jumpToIM");
            Iterator it3 = EmptyList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof IMUser) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IMContact iMContact2 = (IMContact) next;
            if (iMContact2 == null) {
                iMContact2 = (IMContact) EmptyList.get(0);
            }
            String strLIZLLL2 = C1748520vUd.LIZLLL(iMContact2);
            if (strLIZLLL2 == null || (conversationLJII = C1723450uqC.LIZ().LJII(strLIZLLL2)) == null) {
                return;
            }
            Context contextLIZJ = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
            boolean zIsGroupChat = conversationLJII.isGroupChat();
            if (ImTaskShareFeed2IMSettings.LIZ().getCanJumpIM()) {
                if (zIsGroupChat) {
                    chatRoomEnterType = ChatRoomEnterType.TypeGroup;
                } else {
                    chatRoomEnterType = ChatRoomEnterType.TypeFriend;
                }
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
                c0lkr.LIZLLL = strLIZLLL2;
                c0lkr.LJI = "";
                c0lkr.LJII = "";
                iChatRoomServiceLIZIZ.LJJLIIIJJI(contextLIZJ, c0lkr.LIZ(), null);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ShareVideoTaskManager$shareTaskSuccessContact$2(conversationLJII, strLIZLLL2, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onContactSelect(IMContact iMContact) {
        IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareResult(boolean z) {
        IImShareCallback.DefaultImpls.onShareResult(this, z);
    }

    public final void setSendContactList(List<? extends IMContact> list) {
        this.sendContactList = list;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public final void setSuccessContactList(Set<IMContact> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.successContactList = set;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
        IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
        IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
        IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccess(SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, contractList);
        this.sendContactList = contractList;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, contact);
        this.successContactList.add(contact);
        C580930Mjg.LIZ(this);
        C580930Mjg.LIZJ(this, 500L);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onPanelHeadClick(boolean z, IMContact iMContact, String str) {
        IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
        IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context) {
        IImShareCallback.DefaultImpls.onChannelShare(this, str, z, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
    }
}

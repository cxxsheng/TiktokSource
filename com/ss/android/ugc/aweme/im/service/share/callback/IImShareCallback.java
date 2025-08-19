package com.ss.android.ugc.aweme.im.service.share.callback;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.IIMShareCallback;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public interface IImShareCallback extends Serializable, IIMShareCallback {
    void onChannelShare(String str, SharePackage sharePackage);

    void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context);

    void onContactSelect(IMContact iMContact);

    void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1);

    void onDismiss(Long l, SharePackage sharePackage, Context context);

    void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle);

    void onPanelHeadClick(boolean z, IMContact iMContact, String str);

    boolean onPreShare(SharePackage sharePackage);

    void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage);

    void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage);

    void onShareCancel(SharePackage sharePackage);

    void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list);

    void onShareFailed(SharePackage sharePackage);

    void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError);

    void onShareResult(boolean z);

    void onShareStart(SharePackage sharePackage, List<? extends IMContact> list);

    void onShareSuccess(SharePackage sharePackage, boolean z);

    void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact);

    void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list);

    public static final class DefaultImpls {
        public static void onChannelShare(IImShareCallback iImShareCallback, String channel, SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        }

        public static void onChannelShare(IImShareCallback iImShareCallback, String channelKey, boolean z, SharePackage sharePackage, Context context) {
            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onContactSelect(IImShareCallback iImShareCallback, IMContact contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
        }

        public static void onDataNotReady(IImShareCallback iImShareCallback, SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
            Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
            Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        }

        public static void onDismiss(IImShareCallback iImShareCallback, Long l, SharePackage sharePackage, Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public static void onPanelHeadClick(IImShareCallback iImShareCallback, boolean z, IMContact iMContact, String itemType) {
            Intrinsics.checkNotNullParameter(itemType, "itemType");
        }

        public static boolean onPreShare(IImShareCallback iImShareCallback, SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            return true;
        }

        public static void onSendMessageFailed(IImShareCallback iImShareCallback, Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        }

        public static void onSendMessageSuccess(IImShareCallback iImShareCallback, Conversation conversation, Message message, SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(conversation, "conversation");
        }

        public static void onShareComplete(IImShareCallback iImShareCallback, SharePackage sharePackage, List<? extends IMContact> contractList) {
            Intrinsics.checkNotNullParameter(contractList, "contractList");
        }

        public static void onShareResult(IImShareCallback iImShareCallback, boolean z) {
        }

        public static void onShareStart(IImShareCallback iImShareCallback, SharePackage sharePackage, List<? extends IMContact> contractList) {
            Intrinsics.checkNotNullParameter(contractList, "contractList");
        }

        public static void onShareSuccessWithSingleUser(IImShareCallback iImShareCallback, SharePackage sharePackage, IMContact contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
        }

        public static void onShareSuccessWithUser(IImShareCallback iImShareCallback, SharePackage sharePackage, List<? extends IMContact> contractList) {
            Intrinsics.checkNotNullParameter(contractList, "contractList");
            if (sharePackage != null) {
                boolean z = true;
                if (contractList.size() <= 1) {
                    z = false;
                }
                iImShareCallback.onShareSuccess(sharePackage, z);
            }
        }

        public static void onShareFailedWithUser(IImShareCallback iImShareCallback, SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
            Intrinsics.checkNotNullParameter(contractList, "contractList");
            if (sharePackage != null) {
                iImShareCallback.onShareFailed(sharePackage);
            }
        }

        public static void onDismiss(IImShareCallback iImShareCallback, Long l, SharePackage sharePackage, Context context) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Intrinsics.checkNotNullParameter(context, "context");
            iImShareCallback.onDismiss(l, sharePackage, context, null);
        }
    }
}

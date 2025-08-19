package com.ss.android.ugc.aweme.im.service.share.callback;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class SimpleImShareCallback implements IImShareCallback {
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccess(SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onContactSelect(IMContact iMContact) {
        IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareResult(boolean z) {
        IImShareCallback.DefaultImpls.onShareResult(this, z);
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
    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            boolean z = true;
            if (contractList.size() <= 1) {
                z = false;
            }
            onShareSuccess(sharePackage, z);
        }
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
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            onShareFailed(sharePackage);
        }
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

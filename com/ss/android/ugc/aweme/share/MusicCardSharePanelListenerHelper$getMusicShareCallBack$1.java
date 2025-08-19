package com.ss.android.ugc.aweme.share;

import X.C1087750eIs;
import X.C16EP;
import X.C2244551CmQ;
import X.C2266301DgP;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MusicCardSharePanelListenerHelper$getMusicShareCallBack$1 implements IImShareCallback {
    public final /* synthetic */ Aweme $aweme;

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onContactSelect(IMContact iMContact) {
        IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareResult(boolean z) {
        IImShareCallback.DefaultImpls.onShareResult(this, z);
    }

    public MusicCardSharePanelListenerHelper$getMusicShareCallBack$1(Aweme aweme) {
        this.$aweme = aweme;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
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
    public void onChannelShare(String str, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onChannelShare(this, str, sharePackage);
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
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
        IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccess(SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        String itemType;
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        if (!Intrinsics.areEqual(itemType, "music_card")) {
            return;
        }
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        C2244551CmQ c2244551CmQ = new C2244551CmQ();
        c2244551CmQ.bindModel(new C1087750eIs());
        C2266301DgP c2266301DgP = new C2266301DgP();
        c2266301DgP.LIZIZ = this.$aweme.getAid();
        c2266301DgP.LIZIZ(this.$aweme.isFamiliar());
        c2266301DgP.LJJJI = 1;
        c2266301DgP.LIZJ = this.$aweme.getAwemeType();
        c2266301DgP.LIZLLL = "im_share";
        c2266301DgP.LIZ = C16EP.LIZ(string);
        c2266301DgP.LJJIJIIJIL = VideoHighLightIdsKt.LIZ(this.$aweme);
        c2244551CmQ.sendRequest(c2266301DgP.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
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
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context) {
        IImShareCallback.DefaultImpls.onChannelShare(this, str, z, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
    }
}

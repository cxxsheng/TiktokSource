package com.ss.android.ugc.aweme.im.sdk.share.panel;

import X.C1065070diI;
import X.C1069070dok;
import X.C1087620eIf;
import X.C782320Ufj;
import X.InterfaceC1087550eIY;
import X.InterfaceC1094020eSz;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImShareLandscapePanelController implements IImShareLandscapePanelCallback {
    public final C1069070dok model;
    public final C1087620eIf provider;
    public InterfaceC1094020eSz realImChannel;

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback
    public void onDismiss() {
        this.provider.LIZ.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback
    public void onMoreContactClick() {
        this.provider.LIZ.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareResult(boolean z) {
        IImShareCallback.DefaultImpls.onShareResult(this, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback
    public void bindShareChannel(InterfaceC1094020eSz channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.realImChannel = channel;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onContactSelect(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IImShareCallback.DefaultImpls.onContactSelect(this, contact);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareCancel(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareCancel(sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareFailed(sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public boolean onPreShare(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            return interfaceC1087550eIY.onPreShare(sharePackage);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback
    public void onUpdateContact(List<IMContact> list) {
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData;
        C1069070dok c1069070dok = this.model;
        if (c1069070dok != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ(c1069070dok, C782320Ufj.class, null)) != null && (mutableLiveData = c782320Ufj.a) != null) {
            boolean z = false;
            if (list != null && !list.isEmpty()) {
                z = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccess(SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        IImShareCallback.DefaultImpls.onDataNotReady(this, unreadySharePackage, onDataReady);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, contractList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, contractList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, contact);
    }

    public ImShareLandscapePanelController(C1087620eIf provider, C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
        this.model = c1069070dok;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.LIZIZ, R.id.title).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onChannelShare(channel, sharePackage);
        }
        if (Intrinsics.areEqual(channel, "chat_merge")) {
            this.provider.LIZ.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        boolean z;
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null && extras.getInt("dialog_ui_mode") == ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey()) {
                z = true;
            } else {
                z = false;
            }
            sharePackage.getExtras().getBoolean("use_new_style_landscape_share_panel", false);
            if (z) {
                Intrinsics.areEqual(sharePackage.getItemType(), "live");
            }
            this.provider.LIZ.dismiss();
        }
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            interfaceC1087550eIY.onShareSuccessWithUser(sharePackage, contractList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onPanelHeadClick(boolean z, IMContact iMContact, String itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        IImShareCallback.DefaultImpls.onPanelHeadClick(this, z, iMContact, itemType);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, contractList, iMError);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback
    public void onContactSelect(IMContact contact, boolean z, List<IMContact> list) {
        boolean z2;
        C782320Ufj c782320Ufj;
        MutableLiveData<Boolean> mutableLiveData;
        boolean z3;
        Intrinsics.checkNotNullParameter(contact, "contact");
        InterfaceC1087550eIY interfaceC1087550eIY = this.provider.LJ;
        if (interfaceC1087550eIY != null) {
            if (list != null && !list.isEmpty()) {
                z3 = false;
            } else {
                z3 = true;
            }
            interfaceC1087550eIY.LIZJ(!z3);
        }
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = !z2;
        C1069070dok c1069070dok = this.model;
        if (c1069070dok != null && (c782320Ufj = (C782320Ufj) C1065070diI.LIZ(c1069070dok, C782320Ufj.class, null)) != null && (mutableLiveData = c782320Ufj.b) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z4));
        }
        if (z4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.provider.LIZIZ, R.id.x44).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.provider.LIZIZ, R.id.x44).setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onChannelShare(this, channelKey, z, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
    }
}

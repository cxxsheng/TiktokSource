package com.ss.android.ugc.aweme.im.sdk.share;

import X.C1082410eAG;
import X.C1749190vVi;
import X.C1838830xqI;
import X.C1845850y1c;
import X.C1846110y22;
import X.C522410KUa;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMBanFloatingTipSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.TipShowMoment;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareTipsCallBack implements IImShareCallback {
    public final Context context;
    public final ITipParams tipParams;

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

    public final Context getContext() {
        return this.context;
    }

    public final ITipParams getTipParams() {
        return this.tipParams;
    }

    public final int LIZIZ() {
        Integer numLIZ;
        Integer numLIZ2;
        Integer numLIZ3;
        Integer numLIZ4;
        if (PlatformAbility.LIZIZ.getShare().isShareImBan() && !(this.tipParams instanceof C1838830xqI)) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BanTipStrategy getTipParmasShowMoment 新逻辑 ");
            ITipParams iTipParams = this.tipParams;
            if (iTipParams != null) {
                numLIZ3 = iTipParams.LIZ();
            } else {
                numLIZ3 = null;
            }
            sb.append(numLIZ3);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            ITipParams iTipParams2 = this.tipParams;
            if (iTipParams2 != null && (numLIZ4 = iTipParams2.LIZ()) != null) {
                return numLIZ4.intValue();
            }
            return TipShowMoment.SHARE_SUCCESS_OR_FAIL_WITH_USER.getValue();
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_PANEL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BanTipStrategy getTipParmasShowMoment 老逻辑");
        ITipParams iTipParams3 = this.tipParams;
        if (iTipParams3 != null) {
            numLIZ = iTipParams3.LIZ();
        } else {
            numLIZ = null;
        }
        sb2.append(numLIZ);
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        ITipParams iTipParams4 = this.tipParams;
        if (iTipParams4 != null && (numLIZ2 = iTipParams4.LIZ()) != null) {
            return numLIZ2.intValue();
        }
        return TipShowMoment.ON_SHARE_START.getValue();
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
    public void onShareFailed(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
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
    public void onShareSuccess(SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    public ShareTipsCallBack(Context context, ITipParams iTipParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.tipParams = iTipParams;
    }

    public final void onSendAfter(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage == null || LIZIZ() != TipShowMoment.SEND_AFTER.getValue()) {
            return;
        }
        C1845850y1c.LIZJ(this.context, null, this.tipParams, sharePackage, LIZ(sharePackage, contractList), null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage == null || LIZIZ() != TipShowMoment.ON_SHARE_START.getValue()) {
            return;
        }
        C1845850y1c.LIZJ(this.context, null, this.tipParams, sharePackage, LIZ(sharePackage, contractList), null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage == null || LIZIZ() != TipShowMoment.SHARE_SUCCESS_OR_FAIL_WITH_USER.getValue()) {
            return;
        }
        C1845850y1c.LIZJ(this.context, null, this.tipParams, sharePackage, LIZ(sharePackage, contractList), null);
    }

    public static List LIZ(SharePackage sharePackage, List list) {
        List<Long> friendWhiteList;
        IncentiveFeedShareTask.Companion.getClass();
        IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage);
        if (incentiveFeedShareTaskLIZ != null && (friendWhiteList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) != null) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (friendWhiteList.contains(Long.valueOf(C522410KUa.LJ(C1749190vVi.LIZIZ(obj))))) {
                    arrayList.add(obj);
                    mutableList.remove(obj);
                }
            }
            return CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) mutableList);
        }
        return list;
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
    public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> contractList, IMError iMError) {
        String checkMsg;
        String checkMsg2;
        Intrinsics.checkNotNullParameter(contractList, "contractList");
        if (sharePackage == null || !((C1846110y22) IMBanFloatingTipSetting.LIZIZ.getValue()).LIZ() || LIZIZ() != TipShowMoment.SHARE_SUCCESS_OR_FAIL_WITH_USER.getValue()) {
            return;
        }
        Bundle extras = sharePackage.getExtras();
        if (iMError != null) {
            checkMsg = iMError.getCheckMsg();
        } else {
            checkMsg = null;
        }
        FragmentBundleDataDelegateKt.put(extras, "key_share_message_fail_info", checkMsg);
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BanTipStrategy onShareFailedWithUser error?.checkMsg");
        if (iMError != null) {
            checkMsg2 = iMError.getCheckMsg();
        } else {
            checkMsg2 = null;
        }
        sb.append(checkMsg2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1845850y1c.LIZJ(this.context, null, this.tipParams, sharePackage, LIZ(sharePackage, contractList), null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onChannelShare(String str, boolean z, SharePackage sharePackage, Context context) {
        IImShareCallback.DefaultImpls.onChannelShare(this, str, z, sharePackage, context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
        IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
    public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
        IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
    }
}

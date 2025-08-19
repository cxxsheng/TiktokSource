package com.ss.android.ugc.aweme.share;

import X.C14ND;
import X.C14NO;
import X.C14NT;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public interface ILiveShareService {
    EnterRelationParams convertToEnterRelationParams(Context context, C14NO c14no, ShareParams shareParams);

    InterfaceC1094210eTI createBaseImChannel();

    InterfaceC1094210eTI createShareDailyChannel();

    String getChannelKey(C14ND c14nd);

    Drawable getPromotionDrawable(Context context);

    void getQrCodeUrl(int i, String str, Function1<? super String, Unit> function1);

    void getQrCodeUrlFromUrl(int i, String str, String str2, Function1<? super String, Unit> function1);

    C14NT getShareCallback();

    Object getThisCompanionObject();

    InterfaceC1094210eTI keyToChannel(String str, Activity activity);

    InterfaceC1094210eTI keyToChannel(String str, Activity activity, EnterRelationParams enterRelationParams, SharePackage sharePackage);

    C14NO parseLive(ShareParams shareParams, Context context);

    void setImChannelCallback(InterfaceC1094210eTI interfaceC1094210eTI, Callback<RelationPanelData> callback);

    void setLiveShareCallback(C14NT c14nt);

    void shareLive(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareLiveNew(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareWeb(Activity activity, LiveWebShareParams liveWebShareParams, C14NT c14nt);

    void unRegister();
}

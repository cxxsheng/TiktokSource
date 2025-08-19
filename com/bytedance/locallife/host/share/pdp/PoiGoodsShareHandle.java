package com.bytedance.locallife.host.share.pdp;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import X.C20662215mT;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiGoodsShareHandle {
    public static final /* synthetic */ int LIZ = 0;

    public static CommandSharePlatformChannel LIZ(IntentChannel intentChannel, GoodsSharePackage goodsSharePackage) {
        return new CommandSharePlatformChannel(45, goodsSharePackage, intentChannel, (C20662215mT) null, GoodsShareCommandParams.INSTANCE);
    }

    public static final class JsbShareImChannel extends ForwardChannel {
        public final GoodsSharePackage b;
        public final String c;
        public final BaseCommonJavaMethod.IReturn d;
        public final ITipParams e;

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            Activity activity = C1280360jJX.LIZIZ(context);
            GoodsSharePackage sharePackage = this.b;
            String str = this.c;
            final BaseCommonJavaMethod.IReturn iReturn = this.d;
            ITipParams iTipParams = this.e;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            String str2 = "";
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(activity, "", "click_shareim_button");
                if (iReturn != null) {
                    iReturn.onFailed(0, "has not login");
                }
                return true;
            }
            String url = sharePackage.getUrl();
            if (TextUtils.isEmpty(null)) {
                if (!TextUtils.isEmpty(str)) {
                    if (str == null) {
                        str = "";
                    }
                    str2 = str;
                } else {
                    str2 = url;
                }
            }
            if (!TextUtils.equals(str2, sharePackage.getUrl())) {
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.LJ = sharePackage.getUrl();
                builder.LJFF = sharePackage.getUrlV2();
                builder.LJI = sharePackage.getUrlV2Version();
                builder.LIZLLL = sharePackage.getDescription();
                builder.LIZJ = sharePackage.getTitle();
                builder.LIZIZ = sharePackage.getIdentifier();
                builder.LIZ = sharePackage.getItemType();
                builder.LJIIJ.putAll(sharePackage.getExtras());
                builder.LJII(str2);
                sharePackage = new GoodsSharePackage(builder, null, null);
            }
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.b = sharePackage;
            enterRelationParams.W = iTipParams;
            builderLIZ.setCallback(new Callback() { // from class: X.15pi
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    RelationPanelData relationPanelData = (RelationPanelData) obj;
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        if (relationPanelData.getShareStatus() == 1) {
                            iReturn2.onSuccess("", relationPanelData.getShareStatus(), "share succeed");
                        } else {
                            iReturn2.onFailed(relationPanelData.getShareStatus(), "share failed");
                        }
                    }
                }
            });
            IMProxy.get().getContactSelectPanelService().enterChooseContact(activity, builderLIZ.LIZ);
            ShareUtilImpl.LJJJLIIL().recordLastShareType("common");
            return true;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsbShareImChannel(InterfaceC1094210eTI channel, GoodsSharePackage sharePackage, FloatingTipsParams floatingTipsParams) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.b = sharePackage;
            this.c = null;
            this.d = null;
            this.e = floatingTipsParams;
        }
    }
}

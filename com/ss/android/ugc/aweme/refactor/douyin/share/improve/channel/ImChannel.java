package com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel;

import X.AbstractC20673315oG;
import X.C038V;
import X.C1092180eQ1;
import X.C10ZF;
import X.C1280360jJX;
import X.C1844300xz7;
import X.C1844530xzU;
import X.InterfaceC1089280eLL;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImChannel extends BaseImChannel {
    public static final String k = ChannelKey.chat_merge.getValue();
    public final SharePackage b;
    public final String c;
    public final int d;
    public InterfaceC1089280eLL e;
    public final EnterRelationParams f;
    public final C038V g;
    public Callback<RelationPanelData> h;
    public boolean i;
    public final boolean j;

    @Override // com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f08342b;
    }

    public final void LIZ(final Callback<RelationPanelData> callback) {
        this.h = new Callback() { // from class: X.0eLK
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                Callback<RelationPanelData> callback2 = callback;
                if (callback2 != null) {
                    callback2.run(obj);
                }
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ImChannel(EnterRelationParams enterRelationParams) {
        Intrinsics.checkNotNullParameter(enterRelationParams, "enterRelationParams");
        SharePackage sharePackage = enterRelationParams.b;
        if (sharePackage == null) {
            List<? extends SharePackage> list = enterRelationParams.h;
            if (list != null && !list.isEmpty()) {
                List<? extends SharePackage> list2 = enterRelationParams.h;
                Intrinsics.checkNotNull(list2);
                sharePackage = list2.get(0);
            } else {
                sharePackage = null;
            }
        }
        Intrinsics.checkNotNull(sharePackage);
        this(-1, sharePackage, "");
        this.f = enterRelationParams;
    }

    @Override // com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel, X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView imageView) {
        IIMService iIMServiceLJIILLIIL;
        C10ZF xPlanService;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (this.e == null || (((iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL()) != null && (xPlanService = iIMServiceLJIILLIIL.getXPlanService()) != null && !xPlanService.LIZIZ()) || !this.j)) {
            C1092180eQ1.LIZ(this, imageView, z);
            return;
        }
        InterfaceC1089280eLL interfaceC1089280eLL = this.e;
        Intrinsics.checkNotNull(interfaceC1089280eLL);
        interfaceC1089280eLL.LJII(imageView, z);
    }

    @Override // com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.BaseImChannel, X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        IExternalContactSelectPanelService contactSelectPanelService;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            String loginEnterFrom = this.c;
            Bundle bundle = new Bundle();
            SharePackage sharePackage = this.b;
            if (sharePackage instanceof LiveSharePackage) {
                if (!StringUtils.isEmpty(((LiveSharePackage) sharePackage).a.getLoginEnterFrom()) && (loginEnterFrom = ((LiveSharePackage) this.b).a.getLoginEnterFrom()) == null) {
                    loginEnterFrom = this.c;
                }
                bundle = ((LiveSharePackage) this.b).a.getLoginBundle();
                if (bundle == null) {
                    bundle = new Bundle();
                }
            }
            AccountProxyService.showLogin(C1280360jJX.LIZIZ(context), loginEnterFrom, "click_shareim_button", bundle);
            return true;
        }
        String str = "";
        String string = this.b.getExtras().getString("conversation_id", "");
        IExternalGroupService groupService = IMProxy.get().getGroupService();
        Intrinsics.checkNotNull(string);
        String str2 = this.c;
        if (str2 != null) {
            str = str2;
        }
        groupService.LJIIZILJ(string, str, "friend_list");
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (contactSelectPanelService = iIMServiceLJIILLIIL.getContactSelectPanelService()) != null) {
            SharePackage sharePackage2 = this.b;
            String str3 = this.c;
            EnterRelationParams enterRelationParams = this.f;
            boolean z = this.i;
            InterfaceC1089280eLL interfaceC1089280eLL = this.e;
            if (interfaceC1089280eLL != null) {
                numValueOf = Integer.valueOf(interfaceC1089280eLL.getShareStyle());
            } else {
                numValueOf = null;
            }
            contactSelectPanelService.LIZJ(context, sharePackage2, str3, enterRelationParams, z, numValueOf, this.j, BaseImChannel.a, this.d, this.h);
            return true;
        }
        return false;
    }

    public ImChannel(int i, SharePackage sharePackage, String enterFrom) {
        IExternalShareService shareService;
        IExternalShareService shareService2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b = sharePackage;
        this.c = enterFrom;
        this.d = i;
        C038V<T> c038v = new Callback() { // from class: X.038V
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final /* bridge */ /* synthetic */ void run(Object obj) {
            }
        };
        this.g = c038v;
        this.h = c038v;
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        C1844530xzU c1844530xzULJJII = null;
        if (iIMServiceLJIILLIIL != null && (shareService2 = iIMServiceLJIILLIIL.getShareService()) != null) {
            c1844530xzULJJII = shareService2.LJJII(new C1844300xz7(AppContextManager.INSTANCE.getApplicationContext(), sharePackage, null, 12));
        }
        this.e = c1844530xzULJJII;
        this.i = true;
        IIMService iIMServiceLJIILLIIL2 = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        this.j = (iIMServiceLJIILLIIL2 == null || (shareService = iIMServiceLJIILLIIL2.getShareService()) == null || shareService.LJJLIIIJLJLI(sharePackage.getItemType()) != 0) ? false : true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImChannel(int i, SharePackage sharePackage, String str, int i2) {
        int i3;
        str = (i & 2) != 0 ? "" : str;
        if ((i & 4) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        this(i3, sharePackage, str);
    }
}

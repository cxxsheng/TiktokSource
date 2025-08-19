package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845060y0L;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC1847170y3k;
import com.bytedance.framwork.core.utils.ListUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.model.CarrierShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes31.dex */
public final class NotifyCarrierShareCompleteSlice extends AbstractC1845060y0L<ShareAwemeContent> {
    public static volatile NotifyCarrierShareCompleteSlice LIZIZ;

    public static NotifyCarrierShareCompleteSlice LJI() {
        if (LIZIZ == null) {
            synchronized (NotifyCarrierShareCompleteSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NotifyCarrierShareCompleteSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return PlatformAbility.LIZIZ.getCoin().LIZ();
    }

    @Override // X.AbstractC1845060y0L
    public final void LJ(C579520MhP<ShareAwemeContent> input, C1847130y3g shareContext) {
        boolean z;
        IMContact iMContact;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        SharePackage sharePackage = shareContext.LIZJ;
        final List<IMContact> list = shareContext.LJ;
        if (list.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        String string = sharePackage.getExtras().getString("enter_method");
        if (ListUtils.isEmpty(list)) {
            iMContact = null;
        } else {
            iMContact = list.get(0);
        }
        CarrierShareCompleteEvent carrierShareCompleteEvent = new CarrierShareCompleteEvent(list, iMContact, z, sharePackage.getItemType(), sharePackage.getExtras().getString("enter_from"), string, sharePackage.getExtras().getString("aid"), new InterfaceC1847170y3k() { // from class: X.0y3j
        });
        carrierShareCompleteEvent.canShowWhenCommentPanelShow = sharePackage.getExtras().getBoolean("show_share_tip_when_comment_show", false);
        carrierShareCompleteEvent.enterMethod = sharePackage.getExtras().getString("enter_method");
        carrierShareCompleteEvent.isFromSearchMore = sharePackage.getExtras().getBoolean("is_from_search_more");
        carrierShareCompleteEvent.sharePackage = sharePackage;
        EventBus.getDefault().post(carrierShareCompleteEvent);
    }
}

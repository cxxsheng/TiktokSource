package com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SyncToBeautyMeChannel extends PureLogicChannel {
    public final Aweme a;
    public final String b;

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830ca;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "sync_to_ulike";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "发布至轻颜";
    }

    public SyncToBeautyMeChannel(SharePackage sharePackage) {
        AwemeSharePackage awemeSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Aweme aweme = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null) {
            aweme = awemeSharePackage.a;
        }
        this.a = aweme;
        this.b = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        IAVPublishService iAVPublishServicePublishService;
        ISyncToBeautyMeService iSyncToBeautyMeServiceCreationSyncService;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && (iSyncToBeautyMeServiceCreationSyncService = iAVPublishServicePublishService.creationSyncService()) != null) {
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            Aweme aweme = this.a;
            String enterFrom = this.b;
            Intrinsics.checkNotNullExpressionValue(enterFrom, "enterFrom");
            if (iSyncToBeautyMeServiceCreationSyncService.syncToBeautyMe(activityLIZIZ, aweme, new ISyncToBeautyMeService.MobParams("click_share_button", enterFrom)) != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}

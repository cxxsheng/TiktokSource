package com.bytedance.android.livesdk.schema;

import X.InterfaceC1449520niN;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.LiveAdSchemaModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveAdComponentHandler implements IBaseSchemaHandler<LiveAdSchemaModel> {
    public final Lazy mLiveAdService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(459));

    private final IHostLiveAd getMLiveAdService() {
        return (IHostLiveAd) this.mLiveAdService$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        String queryParameter;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!TextUtils.equals("webcast_ad_popup", host) || uri == null || (queryParameter = uri.getQueryParameter("url")) == null || queryParameter.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, LiveAdSchemaModel liveAdSchemaModel) {
        String url;
        if (liveAdSchemaModel != null) {
            url = liveAdSchemaModel.getUrl();
        } else {
            url = null;
        }
        Activity currentActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || url == null || url.length() <= 0) {
            return false;
        }
        IHostLiveAd mLiveAdService = getMLiveAdService();
        Intrinsics.checkNotNull(mLiveAdService);
        Bundle bundle = new Bundle();
        bundle.putString("url", url);
        InterfaceC1449520niN liveAdLandingPageDialogFragment = mLiveAdService.getLiveAdLandingPageDialogFragment(currentActivity, bundle, ((FragmentActivity) currentActivity).getSupportFragmentManager());
        if (liveAdLandingPageDialogFragment != null) {
            liveAdLandingPageDialogFragment.show();
        }
        return true;
    }
}

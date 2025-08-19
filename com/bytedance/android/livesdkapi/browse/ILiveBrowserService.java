package com.bytedance.android.livesdkapi.browse;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import io.reactivex.Observable;

@ServiceLookup("com.bytedance.android.livesdk.browse.LiveBrowserService")
/* loaded from: classes37.dex */
public interface ILiveBrowserService extends IService {
    Uri createH5SchemeByUrl(String str);

    Uri createLynxSchemeByUrl(String str);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle);

    void initAnnie();

    Observable<LiveSubscriberJsEvent> registerJsEventSubscriber(String str);

    <T> void sendEventToAllJsBridges(String str, T t2);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle);

    void xBridge3Adapter();
}

package com.bytedance.android.livesdkapi.service.gamecp;

import X.AbstractC1419370mvk;
import X.C18485075s;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.IService;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes25.dex */
public interface IHybridService extends IService {
    void activateGeckoResource(Context context);

    void closeWebDialog();

    List<Object> getBehaviorList();

    Long getGeckoLatestChannelVersion(String str);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    void initAnnie();

    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    Observable<C18485075s> registerJsEventSubscriber(String str);

    <T> void sendEventToAllJsBridges(String str, T t2);

    HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle);
}

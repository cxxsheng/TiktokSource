package com.ss.android.ugc.aweme.im.business.chat.feature.debug;

import X.C1745920vQR;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class BulletDebugLogic extends BasicRipsLogic<C1745920vQR> implements BulletDebugApi {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.debug.BulletDebugApi
    public void refresh() {
        Set<Map.Entry<String, CopyOnWriteArrayList<IContainerView>>> setEntrySet;
        String messageId;
        String queryParameter;
        MessageInfo messageInfo;
        LruCache<String, CopyOnWriteArrayList<IContainerView>> cachedContainerList = IMBulletService.LJIILIIL().getBulletCacheData(((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).getConversationId()).getCachedContainerList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Map<String, CopyOnWriteArrayList<IContainerView>> mapSnapshot = cachedContainerList.snapshot();
        if (mapSnapshot != null && (setEntrySet = mapSnapshot.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                for (IContainerView iContainerView : (Iterable) value) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) objectRef.element);
                    ClientData mClientData = iContainerView.getMClientData();
                    if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null) {
                        messageId = messageInfo.getMessageId();
                    } else {
                        messageId = null;
                    }
                    sb.append(messageId);
                    sb.append(", ");
                    Uri curUri = iContainerView.getCurUri();
                    if (curUri != null) {
                        queryParameter = curUri.getQueryParameter("bundle");
                    } else {
                        queryParameter = null;
                    }
                    sb.append(queryParameter);
                    sb.append('\n');
                    objectRef.element = StringBuilderCache.release(sb);
                }
            }
        }
        postState(new ALambdaS918S0100000_34(objectRef, (Ref.ObjectRef<String>) 187));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletDebugLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}

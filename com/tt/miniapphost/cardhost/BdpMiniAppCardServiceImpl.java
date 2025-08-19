package com.tt.miniapphost.cardhost;

import android.content.Context;
import android.util.SparseArray;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard;
import com.tt.miniapp.card.MiniAppCardService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpMiniAppCardServiceImpl implements BdpMiniAppCardService {
    public final String TAG = "BdpMiniAppCardServiceImpl";
    public final SparseArray<IBdpCard> mCardList = new SparseArray<>();
    public final Object mCardListLock = new Object();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService
    public void removeCard(int i) {
        synchronized (this.mCardListLock) {
            this.mCardList.remove(i);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService
    public void addCard(IBdpCard bdpCard) {
        Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
        synchronized (this.mCardListLock) {
            this.mCardList.put(bdpCard.getCardId(), bdpCard);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService
    public boolean hasResumedCard(String str) {
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (appContextByAppId == null) {
            return false;
        }
        return ((MiniAppCardService) appContextByAppId.getService(MiniAppCardService.class)).hasResumedCard();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService
    public void destroyAllCard(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.i(this.TAG, "clear all card host");
        ArrayList arrayList = new ArrayList();
        synchronized (this.mCardListLock) {
            int size = this.mCardList.size();
            for (int i = 0; i < size; i++) {
                IBdpCard iBdpCardValueAt = this.mCardList.valueAt(i);
                if ((iBdpCardValueAt instanceof MiniAppCardHost) && Intrinsics.areEqual(((MiniAppCardHost) iBdpCardValueAt).getAppId(), appId)) {
                    arrayList.add(iBdpCardValueAt);
                }
            }
            this.mCardList.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MiniAppCardHost) it.next()).closeView();
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService
    public void createCard(Context context, String appId, int i, int i2, BdpMiniAppCardService.BdpCanvasSetupCallback setupCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
        MiniAppCardHost.Companion.createMiniAppCard(context, appId, i, i2, setupCallback);
    }
}

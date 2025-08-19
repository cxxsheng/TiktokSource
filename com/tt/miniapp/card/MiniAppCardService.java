package com.tt.miniapp.card;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppCardService extends ContextService<BdpAppContext> {
    public final String TAG;
    public final SparseArray<MiniAppCardClient> mCardList;
    public final Object mCardListLock;

    private final boolean cardIdValid(int i) {
        return i > 0;
    }

    public final boolean noCardExist() {
        synchronized (this.mCardListLock) {
            if (this.mCardList.size() > 0) {
                return false;
            }
            return true;
        }
    }

    public final boolean hasResumedCard() {
        synchronized (this.mCardListLock) {
            if (this.mCardList.size() <= 0) {
                return false;
            }
            int size = this.mCardList.size();
            for (int i = 0; i < size; i++) {
                if (this.mCardList.valueAt(i).isResume()) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i(this.TAG, "onDestroy");
        ArrayList arrayList = new ArrayList();
        synchronized (this.mCardListLock) {
            int size = this.mCardList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(this.mCardList.valueAt(i));
            }
            this.mCardList.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MiniAppCardClient) it.next()).close();
        }
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            ((MainCardIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(MainCardIpcProvider.class)).clearAppCardHost(appId);
        }
    }

    private final MiniAppCardClient getCardWithId(int i) {
        MiniAppCardClient miniAppCardClient;
        synchronized (this.mCardListLock) {
            miniAppCardClient = this.mCardList.get(i);
        }
        return miniAppCardClient;
    }

    public final void hideCard(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.hide();
        }
    }

    public final void pauseCast(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.pauseCast();
        }
    }

    public final void resumeCast(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.resumeCast();
        }
    }

    public final void showCard(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.show();
        }
    }

    public final void stopCast(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.stopCast();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCardService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "MiniAppCardService";
        this.mCardList = new SparseArray<>();
        this.mCardListLock = new Object();
    }

    public final void closeCard(int i) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.close();
        }
        synchronized (this.mCardListLock) {
            this.mCardList.remove(i);
        }
    }

    public final void blankCheckEvent(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            Event.Builder builder = Event.builder("mp_blank_screen_detect", getAppContext(), null, null);
            JSONObject jSONObject = new JSONObject(jsonStr);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builder.kv(next, jSONObject.opt(next));
            }
            builder.flush();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.car.MiniAppCardService", "blankCheckEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void onSurfaceDestroyed(int i, Surface surface) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.onSurfaceDestroyed(surface);
        }
    }

    public final void onTouchEvent(int i, MotionEvent motionEvent) {
        MiniAppCardClient cardWithId;
        if (motionEvent != null && (cardWithId = getCardWithId(i)) != null) {
            cardWithId.onTouchEvent(motionEvent);
        }
    }

    public final void updateCastConfig(int i, int i2) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.updateCastConfig(i2);
        }
    }

    public final void startCast(int i, Surface surface, int i2) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.startCast(surface, i2);
        }
    }

    public final void updateCardSize(int i, int i2, int i3) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.updateSize(i2, i3);
        }
    }

    public final void onSurfaceChanged(int i, Surface surface, int i2, int i3) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            cardWithId.onSurfaceChanged(surface, i2, i3);
        }
    }

    public final MiniAppCardClient createCard(int i, int i2, int i3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        MiniAppCardClient cardWithId = getCardWithId(i);
        if (cardWithId != null) {
            return cardWithId;
        }
        if (!cardIdValid(i)) {
            if (ipcBaseCallback != null) {
                ipcBaseCallback.onResponse(103, "card id is invalid", null);
            }
            return null;
        }
        MiniAppCardClient miniAppCardClientCreateMiniAppCard = MiniAppCardClient.Companion.createMiniAppCard(i, getAppContext(), i2, i3, ipcBaseCallback);
        synchronized (this.mCardListLock) {
            this.mCardList.put(i, miniAppCardClientCreateMiniAppCard);
        }
        return miniAppCardClientCreateMiniAppCard;
    }

    public final void onSurfaceCreate(int i, Surface surface, int i2, int i3, @Callback IpcBaseCallback<Bundle> ipcBaseCallback) {
        MiniAppCardClient miniAppCardClientCreateCard = createCard(i, i2, i3, ipcBaseCallback);
        if (miniAppCardClientCreateCard != null) {
            miniAppCardClientCreateCard.onSurfaceCreate(surface, i2, i3);
        }
    }
}

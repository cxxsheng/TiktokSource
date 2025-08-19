package com.bytedance.android.livesdkapi.service;

import X.C18485075s;
import X.C1931007ab;
import X.InterfaceC1931107ac;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import io.reactivex.Observable;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public interface IInternalBusinessService {
    void asyncCommerceGoodsPageStatus(int i);

    IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, InterfaceC1931107ac interfaceC1931107ac);

    IExternalLynxComponent createLynxComponent(Activity activity, String str, IExternalLiveLynxCallback iExternalLiveLynxCallback);

    void enqueueEvent(String str, JSONObject jSONObject);

    C1931007ab getAppState();

    List<Object> getLiveExportedXElements();

    <T> T getLiveSettingValue(String str, T t2);

    void handleSchema(Context context, Uri uri);

    void injectRoomControllerProvider(ILiveRoomControllerProvider iLiveRoomControllerProvider);

    Observable<C18485075s> registerJsEventSubscriber(String str);

    <T> void sendEventToAllJsBridges(String str, T t2);
}

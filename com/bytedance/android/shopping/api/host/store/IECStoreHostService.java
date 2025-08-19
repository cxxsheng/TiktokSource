package com.bytedance.android.shopping.api.host.store;

import X.C602140Ncn;
import X.InterfaceC602120Ncl;
import X.InterfaceC778480UYx;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ec.model.ECUser;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECStoreHostService {
    InterfaceC602120Ncl createLiveExternalOperator(Context context, boolean z, int i, Map<String, ? extends InterfaceC778480UYx> map, C602140Ncn c602140Ncn);

    void enterLiveRoomWithAnim(Context context, View view, String str, String str2, String str3, Bundle bundle, String str4);

    Single<ECUser> getUserInfo(String str, String str2);

    void requestForShoppingAccess(Context context, String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void enterLiveRoomWithAnim$default(IECStoreHostService iECStoreHostService, Context context, View view, String str, String str2, String str3, Bundle bundle, String str4, int i, Object obj) {
            if (obj == null) {
                if ((i & 64) != 0) {
                    str4 = null;
                }
                iECStoreHostService.enterLiveRoomWithAnim(context, view, str, str2, str3, bundle, str4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterLiveRoomWithAnim");
        }
    }
}

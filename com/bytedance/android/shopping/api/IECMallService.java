package com.bytedance.android.shopping.api;

import android.content.Intent;
import android.view.View;
import com.bytedance.android.shopping.api.mall.ECMallHostType;
import com.bytedance.android.shopping.api.mall.IECMallComponent;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECMallService {
    JSONObject LIZ(String str);

    void LIZIZ(String str);

    View getInflowAddCartView();

    View getInflowCartView();

    IECMallComponent getTTChannelMallComponent();

    IECMallComponent getTTChannelMallComponent(ECMallHostType eCMallHostType);

    IECMallComponent getTTNavbarMallComponent();

    IECMallComponent getTTNavbarMallComponent(ECMallHostType eCMallHostType);

    boolean handleMallBootIntent(Intent intent, String str, String str2);

    void runMallSubsidyBootPreTask(String str, String str2, boolean z);

    void runMallSubsidyNaRedirectPreTask(String str);
}

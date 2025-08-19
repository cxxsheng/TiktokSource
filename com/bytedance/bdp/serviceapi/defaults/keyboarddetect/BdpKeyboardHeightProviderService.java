package com.bytedance.bdp.serviceapi.defaults.keyboarddetect;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes43.dex */
public interface BdpKeyboardHeightProviderService extends IBdpService {
    void addObserver(IKeyboardObserver iKeyboardObserver);

    void bind(Activity activity);

    void removeObserver(IKeyboardObserver iKeyboardObserver);

    void unBind();
}

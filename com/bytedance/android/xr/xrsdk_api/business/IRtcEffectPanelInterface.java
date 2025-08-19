package com.bytedance.android.xr.xrsdk_api.business;

import X.InterfaceC1820560xMp;
import X.InterfaceC1820570xMq;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public interface IRtcEffectPanelInterface {
    void bindShareSelector(LifecycleOwner lifecycleOwner, Observer<Triple<String, Integer, Effect>> observer);

    void cleanStickerData();

    InterfaceC1820560xMp createBeautyPanel(Object obj, LifecycleOwner lifecycleOwner, ViewStub viewStub, int i, Function0<Boolean> function0);

    InterfaceC1820570xMq createSpecialStickerPanel(Context context, ViewGroup viewGroup, String str, String str2);

    EffectConfiguration getEffectConfiguration();

    EffectManager getEffectManager();

    void setShareSelectSticker(String str, int i, Effect effect);

    void unbindShareSelector();
}

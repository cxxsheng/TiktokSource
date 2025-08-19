package com.bytedance.android.xferrari.livecore;

import X.InterfaceC1814810xDY;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXQLiveCoreEffect {
    void appendComposerNodesWithTag(String[] strArr, int i, String[] strArr2);

    void composerAppendNodes(String[] strArr);

    void composerReloadNodes(String[] strArr, int i);

    void composerRemoveNodes(String[] strArr, int i);

    void composerSetMode(int i, int i2);

    void composerSetNodes(String[] strArr, int i);

    void composerUpdateNode(String str, String str2, float f);

    /* synthetic */ void disableGenderDetect();

    void enableEffect(boolean z);

    IXrAudioPlayerAbility getAudioPlayerAbility();

    String getCurrentSticker();

    /* synthetic */ void getEffectHandler(Function1<? super Long, Unit> function1);

    void replaceComposerNodesWithTag(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    void setComposerNodesWithTag(String[] strArr, int i, String[] strArr2);

    /* synthetic */ void setExpressionDetectListener(InterfaceC1814810xDY interfaceC1814810xDY);

    void setFilter(String str);

    void setSticker(String str);
}

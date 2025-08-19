package com.bytedance.android.livesdkapi.sti.framework;

import X.InterfaceC1627490sLQ;
import X.InterfaceC1627970sMC;
import android.animation.Animator;
import android.view.View;

/* loaded from: classes50.dex */
public interface ITiltedTempIconTemplate extends InterfaceC1627490sLQ, InterfaceC1627970sMC {
    View LIZ();

    void LIZLLL();

    View getContentView();

    /* synthetic */ Animator getEntryAnimation(long j);

    @Override // X.InterfaceC1627970sMC
    /* synthetic */ String getLabel();

    /* synthetic */ String getSuperscript();

    View getTempShortTermView();

    @Override // X.InterfaceC1627490sLQ
    /* synthetic */ View getView();

    /* synthetic */ boolean isBackgroundEnabled();

    /* synthetic */ boolean isMaskEnabled();

    @Override // X.InterfaceC1627970sMC
    /* synthetic */ void setBackgroundEnabled(boolean z);

    void setContentRightMargin(int i);

    void setContentTopMargin(int i);

    void setContentView(View view);

    @Override // X.InterfaceC1627970sMC
    /* synthetic */ void setLabel(String str);

    /* synthetic */ void setMaskEnabled(boolean z);

    void setResizeContentView(Boolean bool);

    void setRotated(Boolean bool);

    @Override // X.InterfaceC1627970sMC
    /* synthetic */ void setSuperscript(String str);

    void setTempShortTermView(View view);

    /* synthetic */ void setTemplateAlpha(float f);
}

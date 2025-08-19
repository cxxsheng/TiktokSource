package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public interface INfcContext {
    Bundle getCjContext();

    INfcCommonData getCommonData();

    Context getContext();

    Intent getIntent();

    INfcRootAbility getRootAbility();

    INfcRootPageState getRootPageState();

    INfcRootView getRootViewManger();

    boolean isDestroyed();

    void release();
}

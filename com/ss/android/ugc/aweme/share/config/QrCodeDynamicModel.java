package com.ss.android.ugc.aweme.share.config;

import X.InterfaceC1094340eTV;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public final class QrCodeDynamicModel {
    public InterfaceC1094340eTV LIZJ;
    public ViewGroup LIZLLL;
    public boolean LJFF;
    public final Map<Integer, Bitmap> LIZ = new LinkedHashMap();
    public final Map<String, ViewGroup> LIZIZ = new LinkedHashMap();
    public Bundle LJ = new Bundle();

    public final InterfaceC1094340eTV getDialog() {
        return this.LIZJ;
    }

    public final ViewGroup LIZ() {
        return (ViewGroup) ((LinkedHashMap) this.LIZIZ).get("default");
    }

    public final void setDialog(InterfaceC1094340eTV interfaceC1094340eTV) {
        this.LIZJ = interfaceC1094340eTV;
    }
}

package com.bytedance.android.livesdkapi.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ListenLiveStatus {
    public boolean LIZ;
    public boolean LIZJ;
    public View LIZLLL;
    public ListenLiveEventHandler LJ;
    public boolean LJI;
    public boolean LIZIZ = true;
    public String LJFF = "";

    public final boolean getChangedFailed() {
        return this.LIZJ;
    }

    public final String getEndReason() {
        return this.LJFF;
    }

    public final ListenLiveEventHandler getEventHandler() {
        return this.LJ;
    }

    public final boolean getInChanging() {
        return this.LJI;
    }

    public final View getListenLiveView() {
        return this.LIZLLL;
    }

    public final boolean isInit() {
        return this.LIZIZ;
    }

    public final boolean isOpen() {
        return this.LIZ;
    }

    public final void setChangedFailed(boolean z) {
        this.LIZJ = z;
    }

    public final void setEventHandler(ListenLiveEventHandler listenLiveEventHandler) {
        this.LJ = listenLiveEventHandler;
    }

    public final void setInChanging(boolean z) {
        this.LJI = z;
    }

    public final void setInit(boolean z) {
        this.LIZIZ = z;
    }

    public final void setListenLiveView(View view) {
        this.LIZLLL = view;
    }

    public final void setOpen(boolean z) {
        this.LIZ = z;
    }

    public final void setEndReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }
}

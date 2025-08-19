package com.ss.android.ugc.aweme.sticker.bean;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TemplateStickerState {
    public MutableLiveData<Pair<String, View>> clickEvent;
    public MutableLiveData<String> showEvent;

    public final MutableLiveData<Pair<String, View>> getClickEvent() {
        return this.clickEvent;
    }

    public final MutableLiveData<String> getShowEvent() {
        return this.showEvent;
    }

    public TemplateStickerState() {
        this(new MutableLiveData(), new MutableLiveData());
    }

    public final void setClickEvent(MutableLiveData<Pair<String, View>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.clickEvent = mutableLiveData;
    }

    public final void setShowEvent(MutableLiveData<String> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.showEvent = mutableLiveData;
    }

    public TemplateStickerState(MutableLiveData<Pair<String, View>> clickEvent, MutableLiveData<String> showEvent) {
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        Intrinsics.checkNotNullParameter(showEvent, "showEvent");
        this.clickEvent = clickEvent;
        this.showEvent = showEvent;
    }
}

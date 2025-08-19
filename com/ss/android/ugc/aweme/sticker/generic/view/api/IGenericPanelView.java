package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C0RGC;
import X.C0RO6;
import X.InterfaceC1826540xWT;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import io.reactivex.Observable;

/* loaded from: classes31.dex */
public interface IGenericPanelView extends InterfaceC1826540xWT, C0RO6 {
    Observable<StickerViewState> LJLIL();

    C0RGC getStickerSearchView();

    void hide();

    void hideSearchKeyboard();

    void jK();

    ViewGroup lT();

    void prepare();

    void show();

    void showSearchStickerPanel();

    Boolean xS();

    FrameLayout ye();
}

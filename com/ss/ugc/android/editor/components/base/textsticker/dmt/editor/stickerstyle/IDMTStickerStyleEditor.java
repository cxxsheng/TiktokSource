package com.ss.ugc.android.editor.components.base.textsticker.dmt.editor.stickerstyle;

import X.C2339351Gaw;
import X.InterfaceC2339341Gav;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.news.common.service.manager.IService;

/* loaded from: classes48.dex */
public interface IDMTStickerStyleEditor extends IService {
    void destroy();

    View getView();

    void hide();

    void init(FragmentActivity fragmentActivity, FrameLayout frameLayout);

    void setListener(InterfaceC2339341Gav interfaceC2339341Gav);

    void show(C2339351Gaw c2339351Gaw);
}

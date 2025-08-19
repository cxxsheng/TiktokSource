package com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard;

import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IViewListener;

/* loaded from: classes46.dex */
public interface IKeyBoardListener extends IViewListener {
    void onDelete();

    void onDone();

    void onInput(String str);
}

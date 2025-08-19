package com.ss.ugc.android.editor.components.base.textsticker.ck;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.news.common.service.manager.IService;

/* loaded from: classes3.dex */
public interface ICKTextStyleEditor extends IService {
    void hide();

    void init(FragmentActivity fragmentActivity, int i);

    boolean isResetState();

    void resetState();

    void show();
}

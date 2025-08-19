package com.bytedance.android.livesdkapi.feed;

import X.InterfaceC669630Q8g;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public final class LivePreviewPlayerContainerAbility implements InterfaceC669630Q8g {
    public final ViewGroup LIZ;

    @Override // X.InterfaceC669630Q8g
    public final Integer getHeight() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getHeight());
        }
        return null;
    }

    @Override // X.InterfaceC669630Q8g
    public final ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return viewGroup.getLayoutParams();
        }
        return null;
    }

    @Override // X.InterfaceC669630Q8g
    public final Integer getWidth() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getWidth());
        }
        return null;
    }

    public LivePreviewPlayerContainerAbility(ViewGroup viewGroup) {
        this.LIZ = viewGroup;
    }

    @Override // X.InterfaceC669630Q8g
    public final void LIZ(Float f) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("translationY change: ");
        if (f != null) {
            string = f.toString();
        } else {
            string = null;
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (f != null) {
            float fFloatValue = f.floatValue();
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                viewGroup.setTranslationY(fFloatValue);
            }
        }
    }

    @Override // X.InterfaceC669630Q8g
    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layoutParams change: ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("width = ");
        sb2.append(Integer.valueOf(layoutParams.width));
        sb2.append("、height = ");
        sb2.append(Integer.valueOf(layoutParams.height));
        sb.append(StringBuilderCache.release(sb2));
        StringBuilderCache.release(sb);
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }
}

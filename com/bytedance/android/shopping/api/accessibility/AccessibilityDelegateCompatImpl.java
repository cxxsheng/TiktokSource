package com.bytedance.android.shopping.api.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AccessibilityDelegateCompatImpl extends AccessibilityDelegateCompat implements AccessibilityDelegateEnv {
    public final View a;
    public CharSequence b;
    public final String c;

    @Override // com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateEnv
    public final void setDescription(CharSequence charSequence) {
        this.b = charSequence;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onInitializeAccessibilityEvent(host, event);
        CharSequence contentDescription = this.b;
        if (contentDescription == null) {
            contentDescription = host.getContentDescription();
        }
        event.setContentDescription(contentDescription);
        event.setClassName(this.c);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        CharSequence contentDescription = this.b;
        if (contentDescription == null) {
            contentDescription = host.getContentDescription();
        }
        info.setContentDescription(contentDescription);
        info.setClassName(this.c);
    }

    public AccessibilityDelegateCompatImpl(View host, CharSequence charSequence, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        charSequence = (i & 2) != 0 ? null : charSequence;
        str = (i & 4) != 0 ? Button.class.getName() : str;
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = host;
        this.b = charSequence;
        this.c = str;
    }
}

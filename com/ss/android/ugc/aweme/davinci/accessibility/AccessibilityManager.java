package com.ss.android.ugc.aweme.davinci.accessibility;

import X.C0SN4;
import X.InterfaceC723030SHq;
import android.app.Activity;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.TrackPanel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AccessibilityManager {
    public final Activity LIZ;
    public final C0SN4 LIZIZ;
    public final TrackPanel LIZJ;
    public final FrameLayout LIZLLL;
    public final Lazy LJ;

    public final void LIZ() {
        View view;
        float fLJ;
        InterfaceC723030SHq player;
        this.LIZ.findViewById(R.id.mgi).setContentDescription(this.LIZ.getString(R.string.__res_0x7f110327));
        final TrackPanel trackPanel = this.LIZJ;
        if (trackPanel != null) {
            String string = this.LIZ.getString(R.string.__res_0x7f110326);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            trackPanel.setNullAudioTrackContentDescription(string);
            trackPanel.setFocusable(true);
            NLEEditorContext nLEEditorContext = (NLEEditorContext) this.LJ.getValue();
            if (nLEEditorContext != null && (player = nLEEditorContext.getPlayer()) != null) {
                fLJ = player.LJ();
            } else {
                fLJ = 0.0f;
            }
            trackPanel.setContentDescription(this.LIZ.getString(R.string.__res_0x7f110356, Float.valueOf(fLJ / 1000)));
            ViewCompat.setAccessibilityDelegate(trackPanel, new AccessibilityDelegateCompat() { // from class: X.0SMX
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    float fLJ2;
                    InterfaceC723030SHq player2;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    super.onPopulateAccessibilityEvent(host, event);
                    if (event.getEventType() == 32768) {
                        NLEEditorContext nLEEditorContext2 = (NLEEditorContext) this.a.LJ.getValue();
                        if (nLEEditorContext2 != null && (player2 = nLEEditorContext2.getPlayer()) != null) {
                            fLJ2 = player2.LJ();
                        } else {
                            fLJ2 = 0.0f;
                        }
                        trackPanel.setContentDescription(this.a.LIZ.getString(R.string.__res_0x7f110356, Float.valueOf(fLJ2 / 1000)));
                        C1473905j4.LIZ(host, trackPanel.getContentDescription().toString());
                    }
                }
            });
        }
        C0SN4 c0sn4 = this.LIZIZ;
        if (c0sn4 != null && (view = c0sn4.j) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxe);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxh);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxg);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxf);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(this.LIZ.getString(R.string.__res_0x7f110365));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(this.LIZ.getString(R.string.__res_0x7f110380));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setContentDescription(this.LIZ.getString(R.string.__res_0x7f110370));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setContentDescription(this.LIZ.getString(R.string.__res_0x7f11036e));
            final Activity activity = this.LIZ;
            ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new AccessibilityDelegateCompat(activity) { // from class: X.05A4
                public final Activity a;

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a = activity;
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    if (!host.isEnabled()) {
                        info.setHintText(this.a.getString(R.string.__res_0x7f110353));
                    }
                }
            });
            final Activity activity2 = this.LIZ;
            ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new AccessibilityDelegateCompat(activity2) { // from class: X.05A4
                public final Activity a;

                {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    this.a = activity2;
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                    if (!host.isEnabled()) {
                        info.setHintText(this.a.getString(R.string.__res_0x7f110353));
                    }
                }
            });
        }
        this.LIZLLL.setFocusable(true);
        this.LIZLLL.setContentDescription(this.LIZ.getString(R.string.__res_0x7f11036f));
    }

    public AccessibilityManager(Activity activity, C0SN4 c0sn4, TrackPanel trackPanel, FrameLayout previewContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previewContainer, "previewContainer");
        this.LIZ = activity;
        this.LIZIZ = c0sn4;
        this.LIZJ = trackPanel;
        this.LIZLLL = previewContainer;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 28));
    }
}

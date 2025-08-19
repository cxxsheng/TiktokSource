package com.ss.android.ugc.aweme.local_test.services;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class SwitchBuilder implements IPanelViewBuilder<Companion.SwitchButtonInfo> {
    public static final Companion Companion = new Companion();

    public static final class Companion {

        public static final class SwitchButtonInfo extends PanelItemInfo {
            public final Function1<Boolean, Unit> onSwitch;
            public final boolean switchDefaultOn;

            public final Function1<Boolean, Unit> getOnSwitch() {
                return this.onSwitch;
            }

            public final boolean getSwitchDefaultOn() {
                return this.switchDefaultOn;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public SwitchButtonInfo(boolean z, Function1<? super Boolean, Unit> onSwitch, String panelTitle, String desc, String author) {
                super(panelTitle, desc, author);
                Intrinsics.checkNotNullParameter(onSwitch, "onSwitch");
                Intrinsics.checkNotNullParameter(panelTitle, "panelTitle");
                Intrinsics.checkNotNullParameter(desc, "desc");
                Intrinsics.checkNotNullParameter(author, "author");
                this.switchDefaultOn = z;
                this.onSwitch = onSwitch;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
    public View buildView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Companion.SwitchButtonInfo switchButtonInfoInitPanelInfo = initPanelInfo();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setText(switchButtonInfoInitPanelInfo.getItemTitle());
        textView.setTextSize(14.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        SwitchCompat switchCompat = new SwitchCompat(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(switchCompat, new LinearLayout.LayoutParams(-2, -2));
        switchCompat.setChecked(switchButtonInfoInitPanelInfo.getSwitchDefaultOn());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(switchCompat, new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.local_test.services.SwitchBuilder$buildView$switchBtn$1$1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                switchButtonInfoInitPanelInfo.getOnSwitch().invoke(Boolean.valueOf(z));
            }
        });
        linearLayout.addView(textView);
        linearLayout.addView(switchCompat);
        return linearLayout;
    }
}

package com.ss.android.ugc.aweme.social.camera.service;

import X.C0GW1;
import X.C2269431DlS;
import X.C519030KHa;
import X.C675800QVz;
import X.InterfaceC675780QVx;
import X.InterfaceC688740QtB;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraBottomTabHintColorSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraBottomTabHintTimesSetting;
import com.ss.android.ugc.aweme.social.camera.tab.SocialCameraTabHintLogicComponent;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SocialCameraTabRuntimeService implements InterfaceC675780QVx {
    public static final SocialCameraTabRuntimeService LIZ = new SocialCameraTabRuntimeService();

    @Override // X.InterfaceC675780QVx
    public final boolean LIZJ() {
        boolean z = C675800QVz.LIZ;
        C675800QVz.LIZ = false;
        return z;
    }

    @Override // X.InterfaceC675780QVx
    public final void LIZIZ() {
        Keva keva = C519030KHa.LIZ;
        Log.INSTANCE.d("SocialCameraTabKeva", "increaseHintShownTimes");
        C519030KHa.LIZ.storeInt("key_hint_shown_times", C519030KHa.LIZ() + 1);
    }

    @Override // X.InterfaceC675780QVx
    public final void LIZLLL() {
        Keva keva = C519030KHa.LIZ;
        Log.INSTANCE.d("SocialCameraTabKeva", "markHasClicked");
        C519030KHa.LIZ.storeBoolean("key_has_clicked", true);
    }

    @Override // X.InterfaceC675780QVx
    public final boolean LJFF() {
        boolean z = C519030KHa.LIZ.getBoolean("key_has_clicked", false);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasClicked result = ");
        sb.append(z);
        log.d("SocialCameraTabKeva", StringBuilderCache.release(sb));
        if (z || C519030KHa.LIZ() >= ((Number) SocialCameraBottomTabHintTimesSetting.LIZ.getValue()).intValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC675780QVx
    public final View LIZ(Context context) {
        GradientDrawable gradientDrawable;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3555, (ViewGroup) null);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085c10);
        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
            Pattern pattern = SocialCameraBottomTabHintColorSetting.LIZIZ;
            Lazy lazy = SocialCameraBottomTabHintColorSetting.LIZ;
            if (pattern.matcher((String) lazy.getValue()).matches()) {
                str = (String) lazy.getValue();
            } else {
                str = "#13C14A";
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gmk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            }
        }
        return viewInflate;
    }

    @Override // X.InterfaceC675780QVx
    public final void LJ(AlsComponentBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(SocialCameraTabHintLogicComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC688740QtB.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC688740QtB.class, SocialCameraTabHintLogicComponent.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 275));
    }
}

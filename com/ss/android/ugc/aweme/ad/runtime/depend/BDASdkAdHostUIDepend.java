package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C1067503zi;
import X.C1545810qDg;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDASdkAdHostUIDepend implements IAdHostUIDepend {
    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final String getSkinName() {
        return TiktokSkinHelper.currentSkinName();
    }

    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final String getSkinType() {
        return SkinHelper.getSkinType();
    }

    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final float getSystemFontScale() {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            return iLargeFontModeServiceLIZ.getSystemFontScale();
        }
        return 1.0f;
    }

    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final float LIZIZ() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            return fontMode.getFontScale();
        }
        return 1.0f;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.03zi] */
    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final C1067503zi createLoadingView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context) { // from class: X.03zi
            public Map<Integer, View> a;

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ru.w.cen2", "com_ss_android_ugc_aweme_ad_runtime_widget_CenterDoubleColorBallLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Drawable colorDrawable;
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new LinkedHashMap();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0bd4, this, true);
                if (this.a == null) {
                    this.a = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.pw5));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pw5);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.a.put(Integer.valueOf(R.id.pw5), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(0));
                try {
                    colorDrawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0843db, null);
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ru.w.cen2", "<i", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    colorDrawable = new ColorDrawable(0);
                }
                setBackground(colorDrawable);
            }
        };
    }

    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final Dialog LIZ(C1545810qDg dialogBuilder) {
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        DmtDialog.Builder builder = new DmtDialog.Builder(dialogBuilder.LIZ);
        builder.setTitle(dialogBuilder.LIZIZ);
        builder.setMessage(dialogBuilder.LIZJ);
        builder.setPositiveButton(dialogBuilder.LIZLLL, dialogBuilder.LJ);
        builder.setNegativeButton(dialogBuilder.LJFF, dialogBuilder.LJI);
        builder.setThemeRes(R.style.__res_0x7f120747);
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(dialogBuilder.LJIIIIZZ);
        return dialogShowDmtDialog;
    }

    @Override // com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend
    public final void showToast(final Context context, final String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.0kZQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makePositiveToast(context.getApplicationContext(), message).show();
            }
        });
    }
}

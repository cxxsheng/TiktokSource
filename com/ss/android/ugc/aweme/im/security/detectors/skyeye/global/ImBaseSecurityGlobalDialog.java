package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global;

import X.C11A6;
import X.C15KG;
import X.C15KI;
import X.C1866710yZG;
import X.C559630LqQ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel.BaseGlobalPanel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class ImBaseSecurityGlobalDialog extends AppCompatDialogFragment {
    public static final C15KG Companion = new Object() { // from class: X.15KG
    };
    public SkyEyeContentConfig config;
    public String extra;
    public int level;
    public final C15KI mPanelHost;
    public String toastCode;

    public abstract int layoutId();

    public abstract BaseGlobalPanel onCreatePanel(View view);

    public final SkyEyeContentConfig getConfig() {
        return this.config;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getLevel() {
        return this.level;
    }

    public final C15KI getMPanelHost() {
        return this.mPanelHost;
    }

    public final String getToastCode() {
        return this.toastCode;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.glo.imb16", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    public final int getConfigId() {
        Integer numLIZ;
        SkyEyeContentConfig skyEyeContentConfig = this.config;
        if (skyEyeContentConfig != null && (numLIZ = skyEyeContentConfig.LIZ()) != null) {
            return numLIZ.intValue();
        }
        return -1;
    }

    public final void setConfig(SkyEyeContentConfig skyEyeContentConfig) {
        this.config = skyEyeContentConfig;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setToastCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toastCode = str;
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15KF
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        SkyEyeContentConfig skyEyeContentConfig = this.config;
        if (skyEyeContentConfig != null) {
            outState.putParcelable("config", skyEyeContentConfig);
        }
        outState.putInt("level", this.level);
        outState.putString("toast_code", this.toastCode);
        outState.putString(MiPushMessage.KEY_EXTRA, this.extra);
    }

    private final void fitDialogUIForPad(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f38);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            C559630LqQ.LJFF("dialog root content should use id R.id.dialog_root_content", false, false, false, 14);
            return;
        }
        ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
        if (!(parent instanceof RelativeLayout) && !(parent instanceof FrameLayout) && !(parent instanceof LinearLayout)) {
            C559630LqQ.LJFF("dialog root container should be RelativeLayout or FrameLayout or LinearLayout", false, false, false, 14);
        }
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.width = C11A6.LIZJ(context);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams3.removeRule(12);
                layoutParams3.addRule(13);
            } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
            } else if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
            } else {
                C559630LqQ.LJFF("adjust dialog root content to center failed", false, false, false, 14);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        SkyEyeContentConfig skyEyeContentConfig;
        int i;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if ((bundle == null || (skyEyeContentConfig = (SkyEyeContentConfig) bundle.getParcelable("config")) == null) && (skyEyeContentConfig = this.config) == null) {
            dismiss();
            return;
        }
        this.config = skyEyeContentConfig;
        if (bundle != null) {
            i = bundle.getInt("level", this.level);
        } else {
            i = this.level;
        }
        this.level = i;
        if (bundle == null || (string = bundle.getString("toast_code", this.toastCode)) == null) {
            string = this.toastCode;
        }
        this.toastCode = string;
        if (bundle == null || (string2 = bundle.getString(MiPushMessage.KEY_EXTRA, this.extra)) == null) {
            string2 = this.extra;
        }
        this.extra = string2;
        BaseGlobalPanel baseGlobalPanelOnCreatePanel = onCreatePanel(view);
        String toastCode = this.toastCode;
        baseGlobalPanelOnCreatePanel.getClass();
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        SkyEyeUiConfig skyEyeUiConfigLIZJ = skyEyeContentConfig.LIZJ();
        if (skyEyeUiConfigLIZJ != null) {
            baseGlobalPanelOnCreatePanel.LIZIZ = toastCode;
            baseGlobalPanelOnCreatePanel.LIZJ = skyEyeContentConfig;
            baseGlobalPanelOnCreatePanel.LJI(skyEyeUiConfigLIZJ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_code", toastCode);
            jSONObject.put("config_id", baseGlobalPanelOnCreatePanel.LIZ());
            jSONObject.put("ui_type", baseGlobalPanelOnCreatePanel.LIZLLL());
            jSONObject.put("action_type", "show");
            jSONObject.put("skyeye_extra", baseGlobalPanelOnCreatePanel.LIZ.getExtra());
            C1866710yZG.LJI("im_warning_global_window", jSONObject);
        }
        fitDialogUIForPad(view);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }

    public ImBaseSecurityGlobalDialog(String toastCode, int i, SkyEyeContentConfig skyEyeContentConfig, String str) {
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        this.toastCode = toastCode;
        this.level = i;
        this.config = skyEyeContentConfig;
        this.extra = str;
        setStyle(1, R.style.__res_0x7f12089a);
        this.mPanelHost = new C15KI() { // from class: X.15KE
            @Override // X.C15KI
            public final LifecycleCoroutineScope LLJIJIL() {
                return LifecycleOwnerKt.getLifecycleScope(this.LIZ);
            }

            @Override // X.C15KI
            public final boolean LLJILJIL() {
                return this.LIZ.isAdded();
            }

            @Override // X.C15KI
            public final String getExtra() {
                return this.LIZ.getExtra();
            }

            @Override // X.C15KI
            public final void LIZ(C15KJ result) {
                Intrinsics.checkNotNullParameter(result, "result");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                if (ImEnterChatFragmentExp.LIZIZ()) {
                    C10CP c10cp = (C10CP) C1754270vdu.LIZIZ().LJJJLZIJ(activity, C10CP.class);
                    c10cp.getClass();
                    ((ArrayList) c10cp.a).add(result);
                } else {
                    C10CP c10cp2 = (C10CP) ViewModelProviders.of(activity).get(C10CP.class);
                    c10cp2.getClass();
                    ((ArrayList) c10cp2.a).add(result);
                }
            }

            @Override // X.C15KI
            public final void LLJILJILJ(int i2) {
                C10CP c10cp;
                SkyEyeContentConfig config;
                List<SkyEyeContentConfig> listLIZIZ;
                Integer numLIZ;
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                if (ImEnterChatFragmentExp.LIZIZ()) {
                    c10cp = (C10CP) C1754270vdu.LIZIZ().LJJJLZIJ(activity, C10CP.class);
                } else {
                    c10cp = (C10CP) ViewModelProviders.of(activity).get(C10CP.class);
                }
                Object obj = null;
                if (i2 > 0 && (config = this.LIZ.getConfig()) != null && (listLIZIZ = config.LIZIZ()) != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        SkyEyeContentConfig skyEyeContentConfig2 = (SkyEyeContentConfig) next;
                        if (skyEyeContentConfig2 != null && (numLIZ = skyEyeContentConfig2.LIZ()) != null && numLIZ.intValue() == i2) {
                            obj = next;
                            break;
                        }
                    }
                }
                c10cp.b.setValue(TuplesKt.to(Integer.valueOf(this.LIZ.getLevel() + 1), obj));
            }
        };
    }
}

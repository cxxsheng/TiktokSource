package com.minigame.merge.miniapp.cloudminigame.view;

import X.C0JF9;
import X.C0JFJ;
import X.C0JFK;
import X.C0JJ3;
import X.C492840JEh;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CloudQualitySettingDialog extends BdpDialogFragment {
    public static final C0JFK Companion = new Object() { // from class: X.0JFK
    };
    public final BdpAppContext appContext;
    public final Lazy greenNetworkLatencyColor$delegate;
    public boolean isFirstChecked;
    public TextView networkLatencyTextView;
    public RadioGroup qualityRadioGroup;
    public final Lazy redNetworkLatencyColor$delegate;
    public Boolean tempNetworkLatencySwitchState;

    private final int getGreenNetworkLatencyColor() {
        return ((Number) this.greenNetworkLatencyColor$delegate.getValue()).intValue();
    }

    private final int getRedNetworkLatencyColor() {
        return ((Number) this.redNetworkLatencyColor$delegate.getValue()).intValue();
    }

    private final void setDialogWindowAttributes() {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window3;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window4;
        Window window5;
        WindowManager.LayoutParams attributes2;
        Integer numValueOf = null;
        if (getResources().getConfiguration().orientation == 2) {
            Dialog dialog = getDialog();
            if (dialog != null && (window5 = dialog.getWindow()) != null && (attributes2 = window5.getAttributes()) != null) {
                attributes2.width = C492840JEh.LIZ(getContext(), 375.0f);
                attributes2.height = -1;
                attributes2.gravity = 8388613;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window4 = dialog2.getWindow()) != null) {
                window4.setWindowAnimations(R.style.__res_0x7f120960);
            }
        } else {
            Window window6 = ((MenuDialogService) this.appContext.getService(MenuDialogService.class)).getMenuDialog().getWindow();
            if (window6 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window6)) != null) {
                numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
            }
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window2 = dialog3.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
                attributes.width = -1;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -2;
                }
                attributes.height = iIntValue;
                attributes.gravity = 80;
            }
            Dialog dialog4 = getDialog();
            if (dialog4 != null && (window = dialog4.getWindow()) != null) {
                window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            }
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null && (window3 = dialog5.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
    }

    /* renamed from: com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog$initView$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public AnonymousClass6(Object obj) {
            super(1, obj, CloudQualitySettingDialog.class, "checkResolution", "checkResolution(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            ((CloudQualitySettingDialog) this.receiver).checkResolution(str);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.mgl_i_full_screen_dialog);
    }

    public final void checkResolution(String str) {
        RadioGroup radioGroup;
        CompoundButton compoundButton;
        if (str != null && (radioGroup = this.qualityRadioGroup) != null && (compoundButton = (CompoundButton) radioGroup.findViewWithTag(str)) != null && !compoundButton.isChecked()) {
            compoundButton.setChecked(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((MenuDialogService) this.appContext.getService(MenuDialogService.class)).getMenuDialog().dismissDirectly();
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme());
        noLeakDialog.setCanceledOnTouchOutside(true);
        return noLeakDialog;
    }

    public CloudQualitySettingDialog(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.redNetworkLatencyColor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(325));
        this.greenNetworkLatencyColor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(324));
        this.isFirstChecked = true;
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Boolean bool = this.tempNetworkLatencySwitchState;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            BdpAppContext appContext = this.appContext;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            C0JJ3 hostClientUserInfo = ((UserInfoManager) appContext.getService(UserInfoManager.class)).getHostClientUserInfo();
            SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(appContext.getApplicationContext(), "sp_cloud_network_latency");
            if (sharedPreferencesC490270J4kLIZJ == null) {
                BdpLogger.d("CloudGameUIServiceImpl", "sp is null");
            } else {
                String str = hostClientUserInfo.LJI;
                String appId = appContext.getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4kLIZJ.edit();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('_');
                sb.append(appId);
                sb.append("_switch_state");
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) editorEdit;
                sharedPreferencesEditorC490300J4n.putBoolean(StringBuilderCache.release(sb), zBooleanValue);
                sharedPreferencesEditorC490300J4n.apply();
            }
        }
        ((ArrayList) C0JF9.LIZ).remove(new AnonymousClass2(this));
        C0JF9.LIZJ = null;
        super.onDismiss(dialog);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog.initView(android.view.View):void");
    }

    /* renamed from: com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog$initView$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
        public AnonymousClass5(Object obj) {
            super(2, obj, CloudQualitySettingDialog.class, "setNetworkLatency", "setNetworkLatency(IZ)V", 0);
        }

        public final void invoke(int i, boolean z) {
            ((CloudQualitySettingDialog) this.receiver).setNetworkLatency(i, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
            invoke(num.intValue(), bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.minigame.merge.miniapp.cloudminigame.view.CloudQualitySettingDialog$onDismiss$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(2, obj, CloudQualitySettingDialog.class, "setNetworkLatency", "setNetworkLatency(IZ)V", 0);
        }

        public final void invoke(int i, boolean z) {
            ((CloudQualitySettingDialog) this.receiver).setNetworkLatency(i, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
            invoke(num.intValue(), bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setDialogWindowAttributes();
        initView(view);
    }

    public final void setTextFontWeight(CompoundButton compoundButton, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            compoundButton.setTypeface(Typeface.create(compoundButton.getTypeface(), i, false));
        }
    }

    public final void setNetworkLatency(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("ms");
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = this.networkLatencyTextView;
        if (textView != null) {
            textView.setText(strRelease);
        }
        if (z) {
            TextView textView2 = this.networkLatencyTextView;
            if (textView2 != null) {
                textView2.setTextColor(getRedNetworkLatencyColor());
                return;
            }
            return;
        }
        TextView textView3 = this.networkLatencyTextView;
        if (textView3 == null) {
            return;
        }
        textView3.setTextColor(getGreenNetworkLatencyColor());
    }

    private final RadioButton createRadioButton(final int i, final C0JFJ c0jfj) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        RadioButton radioButton = new RadioButton(context);
        radioButton.setTag(c0jfj.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radioButton, new RadioGroup.LayoutParams(C492840JEh.LIZ(radioButton.getContext(), 51.0f), C492840JEh.LIZ(radioButton.getContext(), 28.0f)));
        radioButton.setText(c0jfj.LIZIZ);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(radioButton.getContext(), R.color.__res_0x7f0612e0));
        radioButton.setGravity(17);
        radioButton.setBackground(ContextCompat.getDrawable(radioButton.getContext(), R.drawable.__res_0x7f0845be));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(radioButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.0JFI
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton buttonView, boolean z) {
                int i2;
                CloudQualitySettingDialog cloudQualitySettingDialog = this.a;
                Intrinsics.checkNotNullExpressionValue(buttonView, "buttonView");
                if (z) {
                    i2 = LivePhotoEditExperiments.DEFAULT;
                } else {
                    i2 = 400;
                }
                cloudQualitySettingDialog.setTextFontWeight(buttonView, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createRadioButton check, name=");
                sb.append(c0jfj.LIZIZ);
                BdpLogger.d("CloudQualitySettingDialog", StringBuilderCache.release(sb));
                if (z) {
                    C489900J2z.LIZ().switchResolution(i);
                    CloudQualitySettingDialog cloudQualitySettingDialog2 = this.a;
                    if (cloudQualitySettingDialog2.isFirstChecked) {
                        cloudQualitySettingDialog2.isFirstChecked = false;
                        return;
                    }
                    BdpAppContext bdpAppContext = cloudQualitySettingDialog2.appContext;
                    String string = buttonView.getText().toString();
                    int i3 = C482310Ip0.LIZIZ;
                    C473260IaP c473260IaP = new C473260IaP("mp_xplay_change_clarity_click", bdpAppContext, null, null);
                    c473260IaP.LIZ.kv("minigame_type", 1);
                    c473260IaP.LIZ.kv("clarity_label", string);
                    c473260IaP.LIZ();
                }
            }
        });
        radioButton.setEnabled(true);
        return radioButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2481, viewGroup, false);
    }
}

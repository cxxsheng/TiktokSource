package com.minigame.merge.miniapp.subscribe;

import X.C492840JEh;
import X.C496360JRv;
import X.InterfaceC494840JLz;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.view.AppbrandSwitch;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SubscribeMsgRequestDialog extends BdpDialogFragment implements CompoundButton.OnCheckedChangeListener {
    public TextView allowBtn;
    public final BdpAppContext appContext;
    public final InterfaceC494840JLz callback;
    public boolean neverAsk;
    public int openSwitchCount;
    public final Map<String, Boolean> resultMap;
    public final boolean showAlwaysChoice;
    public final Map<String, String> templateInfos;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final View createDividerView() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        int iLIZ = C492840JEh.LIZ(getContext(), 16.0f);
        layoutParams.setMargins(iLIZ, 0, iLIZ, 0);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return view;
    }

    private final void updateAllowBtnIfNeed() throws Resources.NotFoundException {
        Resources resources;
        Resources resources2;
        int i = this.openSwitchCount;
        Drawable drawable = null;
        if (i > 0) {
            TextView textView = this.allowBtn;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allowBtn");
                textView = null;
            }
            Context context = getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                drawable = resources2.getDrawable(R.drawable.__res_0x7f0845aa);
            }
            textView.setBackground(drawable);
            return;
        }
        if (i != 0) {
            return;
        }
        TextView textView2 = this.allowBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allowBtn");
            textView2 = null;
        }
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            drawable = resources.getDrawable(R.drawable.__res_0x7f0845ab);
        }
        textView2.setBackground(drawable);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window5;
        Window window6;
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.getWindow() != null) {
                Dialog dialog2 = getDialog();
                WindowManager.LayoutParams attributes = null;
                if (dialog2 != null && (window6 = dialog2.getWindow()) != null) {
                    attributes = window6.getAttributes();
                }
                if (this.appContext.getAppInfo().isLandScape()) {
                    if (attributes != null) {
                        getContext();
                        attributes.width = (int) C496360JRv.LIZIZ(375.0f);
                        attributes.height = -2;
                        attributes.gravity = 80;
                    }
                } else if (attributes != null) {
                    attributes.width = -1;
                    attributes.height = -2;
                    attributes.gravity = 80;
                }
                Dialog dialog3 = getDialog();
                if (dialog3 != null && (window5 = dialog3.getWindow()) != null) {
                    window5.setAttributes(attributes);
                }
                Dialog dialog4 = getDialog();
                if (dialog4 != null && (window4 = dialog4.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_APP);
                }
                Dialog dialog5 = getDialog();
                if (dialog5 != null && (window3 = dialog5.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window3, 512, 512);
                }
                Dialog dialog6 = getDialog();
                if (dialog6 != null && (window2 = dialog6.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 67108864);
                }
                Dialog dialog7 = getDialog();
                if (dialog7 != null && (window = dialog7.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                }
                Dialog dialog8 = getDialog();
                if (dialog8 != null) {
                    dialog8.setCanceledOnTouchOutside(false);
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
    }

    public final void showDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
        int i;
        if (compoundButton != null) {
            Map<String, Boolean> map = this.resultMap;
            Object tag = compoundButton.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            map.put(tag, Boolean.valueOf(z));
            if (z) {
                i = this.openSwitchCount + 1;
            } else {
                i = this.openSwitchCount - 1;
            }
            this.openSwitchCount = i;
            updateAllowBtnIfNeed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String appName;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zey);
        roundedImageView.setIsOval(true);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.appContext.getAppInfo().getIcon()));
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JLx
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions.into(roundedImageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zez);
        if (this.appContext.getAppInfo().getAppName().length() > 6) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = this.appContext.getAppInfo().getAppName().substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            appName = StringBuilderCache.release(sb);
        } else {
            appName = this.appContext.getAppInfo().getAppName();
        }
        textView.setText(appName);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zex), new ACListenerS48S0100000_11(this, 20));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ze0), new ACListenerS48S0100000_11(this, 21));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zew);
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS48S0100000_11(this, 22));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<TextVi…)\n            }\n        }");
        this.allowBtn = textView2;
        CheckItemView checkItemView = (CheckItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ra7);
        checkItemView.setOnCheckedChangeListener(new CheckItemView.OnCheckedChangedListener() { // from class: X.0JLw
            @Override // com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView.OnCheckedChangedListener
            public final void onCheckedChanged(CheckItemView checkItemView2, boolean z) {
                this.LIZ.neverAsk = z;
            }
        });
        checkItemView.setCheckBoxBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), -1);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ze1);
        Iterator<T> it = this.templateInfos.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linearLayout.addView(createDividerView());
            LayoutInflater layoutInflater = getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
            linearLayout.addView(createTemplateView(layoutInflater, linearLayout, (String) entry.getKey(), (String) entry.getValue()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d24a5, viewGroup, false);
    }

    public SubscribeMsgRequestDialog(BdpAppContext appContext, Map<String, String> templateInfos, boolean z, InterfaceC494840JLz callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(templateInfos, "templateInfos");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.appContext = appContext;
        this.templateInfos = templateInfos;
        this.showAlwaysChoice = z;
        this.callback = callback;
        this.resultMap = new LinkedHashMap();
        this.neverAsk = true;
        this.openSwitchCount = templateInfos.keySet().size();
    }

    private final View createTemplateView(LayoutInflater layoutInflater, LinearLayout linearLayout, String str, String str2) throws Throwable {
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d24a6, linearLayout, false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ze2)).setText(str2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.no3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<Appbra…oapp_m_permission_switch)");
        AppbrandSwitch appbrandSwitch = (AppbrandSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        appbrandSwitch.setTag(str);
        appbrandSwitch.setChecked(this.showAlwaysChoice);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, this);
        Context context = getContext();
        if (!TextUtils.isEmpty("#33E088") && !TextUtils.isEmpty("#33161623")) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161623");
            Drawable drawableMutate = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084856).mutate();
            DrawableCompat.wrap(drawableMutate);
            DrawableCompat.setTintList(drawableMutate, ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
            stateListDrawable.addState(new int[]{-16842912}, drawableMutate);
            int[] iArr = {android.R.attr.state_checked};
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33E088");
            Drawable drawableMutate2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084856).mutate();
            DrawableCompat.wrap(drawableMutate2);
            DrawableCompat.setTintList(drawableMutate2, ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2));
            stateListDrawable.addState(iArr, drawableMutate2);
            appbrandSwitch.setTrackDrawable(stateListDrawable);
        }
        this.resultMap.put(str, Boolean.valueOf(this.showAlwaysChoice));
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }
}

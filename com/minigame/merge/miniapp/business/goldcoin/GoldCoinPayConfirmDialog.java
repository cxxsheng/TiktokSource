package com.minigame.merge.miniapp.business.goldcoin;

import X.C1412905Ye;
import X.C1413205Yh;
import X.C496360JRv;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.view.MaxWHLinearLayout;
import com.bytedance.minigame.merge.appbase.auth.util.AuthDialogUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.heytap.mcssdk.constant.MessageConstant;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class GoldCoinPayConfirmDialog extends BdpDialogFragment {
    public static final C1413205Yh Companion = new Object() { // from class: X.05Yh
    };
    public Map<Integer, View> _$_findViewCache;
    public final BdpAppContext appContext;
    public final Function2<Boolean, Boolean, Unit> clickListener;
    public final long goldCoinNum;
    public final C1412905Ye popBox;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final SpannableStringBuilder createGoldCoinProtocolText() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ResUtils.getString(R.string.__res_0x7f115817));
        String string = ResUtils.getString(R.string.__res_0x7f115816);
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0JGv
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(C496360JRv.LJIILJJIL("#04498D"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/micro_game_face_info/mg-gold-protocol.html");
                String strRelease = StringBuilderCache.release(sb);
                Activity currentActivity = this.a.appContext.getCurrentActivity();
                if (currentActivity != null) {
                    C491450J8y.LJIIIZ(this.a.appContext, currentActivity, strRelease, null);
                }
            }
        }, spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    private final void initCheckBox() {
        CheckBox checkBox = (CheckBox) _$_findCachedViewById(R.id.q6d);
        final ImageView imageView = (ImageView) _$_findCachedViewById(R.id.q6e);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f0602ab));
        Drawable drawable = ResUtils.getDrawable(R.drawable.__res_0x7f0847fe);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, drawable);
        checkBox.setBackground(stateListDrawable);
        checkBox.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qut), new ACListenerS40S0100000_2(checkBox, 1192));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.05Yf
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(4);
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        int iLIZIZ;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (this.appContext.getAppInfo().isLandScape()) {
                    window.getContext();
                    iLIZIZ = (int) C496360JRv.LIZIZ(375.0f);
                } else {
                    iLIZIZ = -1;
                }
                attributes.width = iLIZIZ;
                attributes.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
                window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            }
        }
    }

    public final void onProtocolDetailClick() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity currentActivity = this.appContext.getCurrentActivity();
        if (currentActivity != null) {
            View view = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d2581, (ViewGroup) null);
            MaxWHLinearLayout maxWHLinearLayout = (MaxWHLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqf);
            maxWHLinearLayout.setBackground(ResUtils.getDrawable(R.drawable.__res_0x7f084791));
            AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(currentActivity);
            maxWHLinearLayout.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqg)).setText(ResUtils.getString(R.string.__res_0x7f115819));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqe);
            textView.setText(createGoldCoinProtocolText());
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setHighlightColor(ResUtils.getColor(currentActivity, R.color.__res_0x7f061367));
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nqd);
            imageView.setImageResource(R.drawable.__res_0x7f08481d);
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(250L);
            BdpAppContext bdpAppContext = this.appContext;
            Intrinsics.checkNotNullExpressionValue(view, "view");
            Dialog dialogGeneratePermissionDialog = AuthDialogUtil.generatePermissionDialog(bdpAppContext, currentActivity, view, true, R.style.mgl_i_full_screen_dialog);
            Window window = dialogGeneratePermissionDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(objectAnimatorOfFloat, dialogGeneratePermissionDialog, 253));
            dialogGeneratePermissionDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.05Yg
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    objectAnimatorOfFloat.start();
                }
            });
            if (!currentActivity.isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogGeneratePermissionDialog);
                objectAnimatorOfFloat2.start();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.mgl_i_full_screen_dialog);
    }

    public final void show(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.popBox.LIZJ() == PopBoxType.CONFIRM.getType()) {
            _$_findCachedViewById(R.id.quu).setVisibility(8);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.j5c).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            getContext();
            marginLayoutParams.bottomMargin = (int) C496360JRv.LIZIZ(46.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.j5c), marginLayoutParams);
        } else {
            initCheckBox();
            _$_findCachedViewById(R.id.j5b).setVisibility(8);
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.j5c).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            getContext();
            marginLayoutParams2.topMargin = (int) C496360JRv.LIZIZ(32.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.j5c), marginLayoutParams2);
        }
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(ResUtils.getResources(), BitmapFactory.decodeResource(ResUtils.getResources(), R.drawable.__res_0x7f0845e1));
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(\n            ResU…g\n            )\n        )");
        getContext();
        roundedBitmapDrawableCreate.setCornerRadius(C496360JRv.LIZIZ(20.0f));
        ((ImageView) _$_findCachedViewById(R.id.j5e)).setImageDrawable(roundedBitmapDrawableCreate);
        if (!StringsKt__StringsKt.isBlank(this.popBox.LIZ())) {
            ((TextView) _$_findCachedViewById(R.id.j5b)).setText(this.popBox.LIZ());
        }
        ((TextView) _$_findCachedViewById(R.id.qov)).setText(String.valueOf(this.goldCoinNum));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j5c), new ACListenerS40S0100000_2(this, 1193));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j5f), new ACListenerS40S0100000_2(this, 1194));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rbk), new ACListenerS40S0100000_2(this, 1195));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d248d, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoldCoinPayConfirmDialog(BdpAppContext appContext, long j, C1412905Ye popBox, Function2<? super Boolean, ? super Boolean, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(popBox, "popBox");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.appContext = appContext;
        this.goldCoinNum = j;
        this.popBox = popBox;
        this.clickListener = clickListener;
        this._$_findViewCache = new LinkedHashMap();
    }
}

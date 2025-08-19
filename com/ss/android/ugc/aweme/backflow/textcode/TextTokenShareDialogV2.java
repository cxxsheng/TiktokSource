package com.ss.android.ugc.aweme.backflow.textcode;

import X.AbstractC1630430sQA;
import X.C1093370eRw;
import X.C1121080fAd;
import X.C1306804xD;
import X.C20668715nW;
import X.C20669715ng;
import X.C20669815nh;
import X.C20669915ni;
import X.C20670115nk;
import X.C20670315nm;
import X.C20670515no;
import X.C20680615pR;
import X.InterfaceC20670415nn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS54S0200000_42;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.experiment.ShareTokenSettings;
import com.ss.android.ugc.aweme.backflow.textcode.TextTokenShareDialogV2;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class TextTokenShareDialogV2 extends DialogFragment {
    public static final C20669815nh Companion = new C20669815nh();
    public String currentChannelKey;
    public TokenShareDialogParams dialogParams;
    public final Lazy errorView$delegate;
    public boolean hasError;
    public final C20669915ni iTokenPresenterView;
    public final Lazy isCoinTask$delegate;
    public final Lazy loadingView$delegate;
    public C20670115nk platformViewFactory;
    public final Lazy tokenPresenter$delegate;
    public final MutableLiveData<Integer> tokenState;
    public final Lazy tvToken$delegate;
    public final Lazy tvTokenState$delegate;

    public final TextView getSuccessContentView() {
        return getTvToken();
    }

    private final String getMEnterFrom() {
        String enterFrom;
        TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
        if (tokenShareDialogParams == null || (enterFrom = tokenShareDialogParams.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    private final void initDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    private final boolean isCoinTask() {
        return ((Boolean) this.isCoinTask$delegate.getValue()).booleanValue();
    }

    public final View getErrorView() {
        return (View) this.errorView$delegate.getValue();
    }

    public final View getLoadingView() {
        return (View) this.loadingView$delegate.getValue();
    }

    public final C20670315nm getTokenPresenter() {
        return (C20670315nm) this.tokenPresenter$delegate.getValue();
    }

    public final TextView getTvToken() {
        return (TextView) this.tvToken$delegate.getValue();
    }

    public final TextView getTvTokenState() {
        return (TextView) this.tvTokenState$delegate.getValue();
    }

    private final void observeState() {
        this.tokenState.observe(this, new C1306804xD(new ALambdaS926S0100000_42(this, 156)));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        if (TextUtils.equals("close_friends_moment", getMEnterFrom())) {
            EventBusWrapper.post(new C1121080fAd(false, 2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C20680615pR c20680615pR = getTokenPresenter().LIZ;
        AbstractC1630430sQA<Long> abstractC1630430sQA = c20680615pR.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            c20680615pR.LIZJ.dispose();
        }
        c20680615pR.LIZIZ.clear();
    }

    private final void initData() {
        String tipText;
        if (isCoinTask()) {
            TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
            String tipText2 = null;
            if (tokenShareDialogParams != null && (tipText = tokenShareDialogParams.getTipText()) != null && tipText.length() != 0) {
                TokenShareDialogParams tokenShareDialogParams2 = this.dialogParams;
                if (tokenShareDialogParams2 != null) {
                    tipText2 = tokenShareDialogParams2.getTipText();
                }
                updateForCoinTask(tipText2);
            }
        }
        observeState();
        C20669715ng.LIZ(getTokenPresenter(), this.dialogParams);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.15ni] */
    public TextTokenShareDialogV2() {
        super(R.layout.__res_0x7f0d0b97);
        this.tokenPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 126));
        this.tokenState = new MutableLiveData<>();
        this.currentChannelKey = "";
        this.tvToken$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 123));
        this.tvTokenState$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 124));
        this.loadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 122));
        this.errorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, BuildConfig.VERSION_CODE));
        this.isCoinTask$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 125));
        this.iTokenPresenterView = new InterfaceC20670415nn() { // from class: X.15ni
            @Override // X.InterfaceC20681015pV
            public final void setPresenter(InterfaceC20669315nc interfaceC20669315nc) {
            }

            @Override // X.InterfaceC20681015pV
            public final void showDummyTextToken(String str) {
            }

            @Override // X.InterfaceC20681015pV
            public final void setGeneratedOKState() {
                this.a.postTokenState(2);
            }

            @Override // X.InterfaceC20681015pV
            public final void setGeneratingState() {
                this.a.postTokenState(1);
            }

            @Override // X.InterfaceC20681015pV
            public final Context getContext() {
                FragmentActivity activity = this.a.getActivity();
                if (activity == null) {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }
                return activity;
            }

            @Override // X.InterfaceC20681015pV
            public final boolean isViewValid() {
                if (this.a.getView() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC20681015pV
            public final void setGenerateFailState(Throwable th) {
                TextTokenShareDialogV2 textTokenShareDialogV2 = this.a;
                textTokenShareDialogV2.hasError = true;
                textTokenShareDialogV2.postTokenState(3);
            }

            @Override // X.InterfaceC20681015pV
            public final void showTextToken(String str) {
                TextView tvToken = this.a.getTvToken();
                if (tvToken != null) {
                    if (str == null) {
                        str = "";
                    }
                    tvToken.setText(str);
                }
            }
        };
    }

    private final void addSharePlatform() {
        LinearLayout linearLayout;
        String targetChannelKey;
        Boolean boolValueOf;
        View view = getView();
        if (view != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f2f)) != null) {
            C20670115nk c20670115nk = new C20670115nk(requireActivity(), false);
            this.platformViewFactory = c20670115nk;
            TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
            if (tokenShareDialogParams == null || (targetChannelKey = tokenShareDialogParams.getTargetChannelKey()) == null) {
                targetChannelKey = "";
            }
            TokenShareDialogParams tokenShareDialogParams2 = this.dialogParams;
            if (tokenShareDialogParams2 != null) {
                boolValueOf = Boolean.valueOf(tokenShareDialogParams2.getWechatDowngrade());
            } else {
                boolValueOf = null;
            }
            c20670115nk.LIZ(linearLayout, targetChannelKey, boolValueOf, new ALambdaS926S0100000_42(this, 155));
        }
    }

    private final void initView() {
        TextView tvToken;
        ImageView imageView;
        TextView tvTokenState;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RemoteImageView remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Context context = getContext();
        if (context == null) {
            return;
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0s6_res_0x7f0aae79)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        View view2 = getView();
        if (view2 != null && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0s6_res_0x7f0aae79)) != null) {
            int iLJI = ShareTokenSettings.LIZ().LJI();
            if (iLJI > 0) {
                float f = iLJI;
                UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), remoteImageView);
            }
            FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarMedium(), remoteImageView);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.dialog_root)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04fh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1198204fh.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1198204fh viewOnClickListenerC1198204fh, View view4) {
                    String simpleName;
                    viewOnClickListenerC1198204fh.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1198204fh.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.TextTokenShareDialogV2$initView$2", "com_ss_android_ugc_aweme_backflow_textcode_TextTokenShareDialogV2$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.nqi)) != null) {
            DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 319));
        }
        TextView tvToken2 = getTvToken();
        if (tvToken2 != null) {
            try {
                tvToken2.setTypeface(Typeface.createFromAsset(tvToken2.getContext().getAssets(), "DINCond-BoldAlternate.otf"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.tex50", "setvtokfon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        int iLJIIIIZZ = ShareTokenSettings.LIZ().LJIIIIZZ();
        if (iLJIIIIZZ > 0 && (tvTokenState = getTvTokenState()) != null) {
            tvTokenState.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLJIIIIZZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        addSharePlatform();
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0829e0);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            View view5 = getView();
            if (view5 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0s8_res_0x7f0aae7b)) != null) {
                imageView.setImageDrawable(drawableMutate);
            }
        }
        View errorView = getErrorView();
        if (errorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(errorView, new ACListenerS54S0200000_42(errorView, this, 20));
        }
        float fLJIIJ = ShareTokenSettings.LIZ().LJIIJ();
        if (fLJIIJ > 0.0f && (tvToken = getTvToken()) != null) {
            tvToken.setLetterSpacing(fLJIIJ);
        }
    }

    public final void postTokenState(int i) {
        this.tokenState.postValue(Integer.valueOf(i));
    }

    private final void updateForCoinTask(String str) {
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0s__res_0x7f0aae7d)) != null) {
            textView.setVisibility(0);
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        TextView tvTokenState = getTvTokenState();
        if (tvTokenState != null) {
            tvTokenState.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120af9);
        initDialog();
        Bundle arguments = getArguments();
        TokenShareDialogParams tokenShareDialogParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("dialog_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof TokenShareDialogParams) {
            tokenShareDialogParams = (TokenShareDialogParams) serializable;
        }
        this.dialogParams = tokenShareDialogParams;
        if (TextUtils.equals("close_friends_moment", getMEnterFrom())) {
            EventBusWrapper.post(new C1121080fAd(true, 2));
        }
    }

    private final void updateWidth(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
    }

    public final void clickShare(String mChannelKey, Boolean bool) {
        this.currentChannelKey = mChannelKey;
        C20670315nm tokenPresenter = getTokenPresenter();
        TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
        FragmentActivity activity = getActivity();
        Boolean bool2 = Boolean.TRUE;
        boolean z = !Intrinsics.areEqual(bool, bool2);
        Intrinsics.checkNotNullParameter(mChannelKey, "mChannelKey");
        if (tokenPresenter != null && tokenShareDialogParams != null && activity != null && mChannelKey.length() != 0) {
            HashMap map = new HashMap();
            map.put("enter_from", tokenShareDialogParams.getEnterFrom());
            map.put("schema_type", 16);
            C1093370eRw.LIZIZ(map);
            C20668715nW.LIZ(tokenShareDialogParams, mChannelKey, false);
            if (!TextUtils.isEmpty(tokenPresenter.LIZ.LIZLLL)) {
                BaseCopyAction baseCopyAction = new BaseCopyAction(16, "", false);
                String strLIZ = tokenPresenter.LIZ.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getShareTextWithToken(...)");
                baseCopyAction.LIZ(activity, strLIZ);
                if (!z || C20670515no.LIZ(activity, mChannelKey, true)) {
                    dismiss();
                }
            } else {
                C20669715ng.LIZ(tokenPresenter, tokenShareDialogParams);
            }
        }
        if (Intrinsics.areEqual(bool, bool2) && getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            DuxToast.showText(context, "口令已复制，发送后朋友可以关注你");
        }
    }
}

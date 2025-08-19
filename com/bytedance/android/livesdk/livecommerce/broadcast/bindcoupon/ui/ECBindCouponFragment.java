package com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui;

import X.C0OP7;
import X.C0OY9;
import X.C0OYD;
import X.C0XNL;
import X.C20593915bS;
import X.C20594315bW;
import X.C20594515bY;
import X.C555840LkJ;
import X.C562240Lud;
import X.C778930UaG;
import X.InterfaceC19884712kM;
import X.InterfaceC20594415bX;
import X.InterfaceC20595015bd;
import Y.AConsumerS129S0100000_42;
import Y.AConsumerS287S0200000_42;
import Y.ATListenerS647S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.bytedance.android.livesdk.livecommerce.dialog.ECBottomDialog;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.view.coupon.ECNewAddCouponLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ECBindCouponFragment extends ECBaseDialogFragment<C20593915bS> {
    public String mAnchorId;
    public ImageView mBackImageView;
    public WeakReference<InterfaceC20594415bX> mBindCouponObserverReference;
    public String mBindNotice;
    public String mCipherText;
    public TextView mConfirmTextView;
    public ECNewAddCouponLayout mCouponDetailLayout;
    public EditText mCouponIdEditText;
    public LinearLayout mCouponParentLayout;
    public View mDeleteTextView;
    public RelativeLayout mEditRegionLayout;
    public ViewGroup mEditWrapper;
    public ImageView mHostImg;
    public int mInputIndex;
    public ViewGroup mNoCouponHost;
    public TextView mPromptMessageText;
    public String mRoomId;
    public C562240Lud mUICoupon;

    private void observeData() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dcc;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/bindcoupon/ui/ECBindCouponFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECBindCouponFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingData() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingError() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void onLoadingFinish() {
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public boolean transparentDialogBackground() {
        return true;
    }

    private void resetPromptMessageText() {
        if (getContext() != null) {
            this.mPromptMessageText.setText(this.mBindNotice);
        }
    }

    public InterfaceC20594415bX getBindCouponObserver() {
        WeakReference<InterfaceC20594415bX> weakReference = this.mBindCouponObserverReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    public void showSoftInputMethod() {
        Context context = getContext();
        if (context != null) {
            EditText editText = this.mCouponIdEditText;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                editText.requestFocus();
                inputMethodManager.showSoftInput(editText, 0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        InputMethodManager inputMethodManager;
        if (getContext() != null) {
            Context context = getContext();
            EditText editText = this.mCouponIdEditText;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            if (context != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive(editText)) {
                Context context2 = getContext();
                EditText editText2 = this.mCouponIdEditText;
                InputMethodManager inputMethodManager2 = (InputMethodManager) context2.getSystemService("input_method");
                if (inputMethodManager2 != null) {
                    inputMethodManager2.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    editText2.clearFocus();
                }
                TransmitHandler transmitHandler2 = new TransmitHandler();
                QmiHandler.setName2(transmitHandler2, "ECBindCouponFragment_dismiss");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.15bU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        super/*com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment*/.dismiss();
                    }
                }, 200L);
                return;
            }
        }
        super.dismiss();
    }

    private void findView() {
        View view = getView();
        if (view == null || getContext() == null) {
            return;
        }
        this.mEditRegionLayout = (RelativeLayout) findViewById(R.id.wbr);
        this.mDeleteTextView = findViewById(R.id._13__res_0x7f0ab681);
        this.mBackImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxi);
        this.mCouponIdEditText = editText;
        String str = this.mCipherText;
        if (str != null) {
            editText.setHint(str);
        }
        this.mConfirmTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_confirm);
        this.mPromptMessageText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._21n_res_0x7f0abc67);
        this.mNoCouponHost = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2sh_res_0x7f0abaf5);
        this.mHostImg = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gx_);
        String str2 = this.mBindNotice;
        if (str2 != null) {
            this.mPromptMessageText.setText(str2);
        }
        this.mCouponParentLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pf7);
        this.mCouponDetailLayout = (ECNewAddCouponLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kji);
        this.mConfirmTextView.setTextColor(PluginResourcesKt.color(getContext(), R.color.__res_0x7f060aca));
        this.mConfirmTextView.setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackImageView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmTextView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDeleteTextView, this);
        this.mDeleteTextView.setVisibility(8);
        this.mNoCouponHost.setVisibility(8);
        this.mConfirmTextView.setTextSize(1, 16.0f);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gy2);
        this.mEditWrapper = viewGroup;
        viewGroup.setVisibility(0);
        this.mCouponIdEditText.addTextChangedListener(new TextWatcher() { // from class: X.15bR
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!TextUtils.isEmpty(charSequence)) {
                    if (this.a.getContext() == null) {
                        return;
                    }
                    ECBindCouponFragment eCBindCouponFragment = this.a;
                    eCBindCouponFragment.mConfirmTextView.setTextColor(PluginResourcesKt.color(eCBindCouponFragment.getContext(), R.color.__res_0x7f060a68));
                    this.a.mConfirmTextView.setEnabled(true);
                    this.a.mPromptMessageText.setVisibility(8);
                    this.a.mNoCouponHost.setVisibility(8);
                    this.a.mDeleteTextView.setVisibility(0);
                    StringBuilder sb = new StringBuilder();
                    String strReplace = charSequence.toString().replace(" ", "");
                    for (int i4 = 0; i4 <= strReplace.length() / 4; i4++) {
                        int i5 = i4 * 4;
                        sb.append(strReplace.subSequence(i5, Math.min(i5 + 4, strReplace.length())));
                        sb.append(" ");
                    }
                    this.a.mCouponIdEditText.removeTextChangedListener(this);
                    String strTrim = sb.toString().trim();
                    this.a.mCouponIdEditText.setText(strTrim);
                    this.a.mCouponIdEditText.setSelection(strTrim.length());
                    this.a.mCouponIdEditText.addTextChangedListener(this);
                    return;
                }
                if (this.a.getContext() == null) {
                    return;
                }
                ECBindCouponFragment eCBindCouponFragment2 = this.a;
                eCBindCouponFragment2.mConfirmTextView.setTextColor(PluginResourcesKt.color(eCBindCouponFragment2.getContext(), R.color.__res_0x7f060aca));
                ECBindCouponFragment eCBindCouponFragment3 = this.a;
                eCBindCouponFragment3.mUICoupon = null;
                eCBindCouponFragment3.mCouponParentLayout.setVisibility(8);
                this.a.mPromptMessageText.setVisibility(0);
                ECBindCouponFragment eCBindCouponFragment4 = this.a;
                eCBindCouponFragment4.mPromptMessageText.setText(eCBindCouponFragment4.mBindNotice);
                this.a.mConfirmTextView.setEnabled(false);
                this.a.mDeleteTextView.setVisibility(8);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mCouponIdEditText, new ATListenerS647S0100000_42(this, 0));
        TimonTransmit.android_view_View_postDelayed(this.mCouponIdEditText, new Runnable() { // from class: X.15bT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.showSoftInputMethod();
            }
        }, 300L);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public /* bridge */ /* synthetic */ Dialog onCreateDialog(Bundle bundle) {
        return onCreateDialog(bundle);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment
    public ECBottomDialog onCreateDialog(Bundle bundle) {
        ECBottomDialog eCBottomDialogOnCreateDialog = super.onCreateDialog(bundle);
        eCBottomDialogOnCreateDialog.setMaxHeight(-1);
        return eCBottomDialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getViewModel().getClass();
        findView();
        observeData();
        getViewModel().getClass();
    }

    public void registerCouponObserver(InterfaceC20594415bX interfaceC20594415bX) {
        WeakReference<InterfaceC20594415bX> weakReference = this.mBindCouponObserverReference;
        if (weakReference != null) {
            weakReference.clear();
        }
        if (interfaceC20594415bX != null) {
            this.mBindCouponObserverReference = new WeakReference<>(interfaceC20594415bX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$bindCoupon$3(Throwable th) {
        Context context = getContext();
        if (context != null) {
            String strString = PluginResourcesKt.string(context, R.string.__res_0x7f11287e);
            if (this.mCouponParentLayout.getVisibility() == 0) {
                C20593915bS viewModel = getViewModel();
                if (viewModel.a == null) {
                    viewModel.a = new MutableLiveData<>();
                }
                viewModel.a.postValue(strString);
                return;
            }
            this.mPromptMessageText.setText(strString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$queryCouponInfo$1(Throwable th) {
        this.mCouponParentLayout.setVisibility(8);
        this.mPromptMessageText.setVisibility(0);
        this.mNoCouponHost.setVisibility(0);
        this.mPromptMessageText.setText(PluginResourcesKt.string(getContext(), R.string.__res_0x7f11287e));
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public void initArgs(Bundle bundle) {
        super.initArgs(bundle);
        if (bundle != null) {
            this.mAnchorId = bundle.getString("anchor_id");
            this.mRoomId = bundle.getString("room_id");
            this.mCipherText = bundle.getString("cipher_text");
            this.mBindNotice = bundle.getString("bind_notice");
        }
    }

    public void com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment__onClick$___twin___(View view) {
        super.onClick(view);
        if (view == this.mBackImageView) {
            dismiss();
            return;
        }
        if (view == this.mConfirmTextView) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            String strReplace = this.mCouponIdEditText.getEditableText().toString().replace(" ", "");
            if (TextUtils.isEmpty(strReplace)) {
                return;
            }
            queryCouponInfo(strReplace, new C20594515bY(this));
            this.mEditWrapper.setVisibility(8);
            EditText editText = this.mCouponIdEditText;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                editText.clearFocus();
            }
            this.mEditRegionLayout.requestFocus();
            return;
        }
        if (view != this.mDeleteTextView) {
            return;
        }
        this.mCouponIdEditText.setText("");
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ECBindCouponFragment eCBindCouponFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCBindCouponFragment, view);
        } else {
            OperateMonitor.onClick(view, eCBindCouponFragment.getClass().getName());
            com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(eCBindCouponFragment, view);
        }
    }

    private void queryCouponInfo(final String str, InterfaceC20595015bd interfaceC20595015bd) {
        String str2 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJIJ);
        C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C20594315bW>() { // from class: X.12kd
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C20594315bW> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("meta_id", str));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(strLIZ, filterNullArrayList), C20594315bW.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS287S0200000_42(interfaceC20595015bd, this, 9), new AConsumerS129S0100000_42(this, 114));
    }

    public static void com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ECBindCouponFragment eCBindCouponFragment, View view) {
        String simpleName;
        eCBindCouponFragment.com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCBindCouponFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.bindcoupon.ui.ECBindCouponFragment", "com_bytedance_android_livesdk_livecommerce_broadcast_bindcoupon_ui_ECBindCouponFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$queryCouponInfo$0(InterfaceC20595015bd interfaceC20595015bd, C20594315bW c20594315bW) {
        if (c20594315bW.statusCode == 0) {
            this.mCouponParentLayout.setVisibility(0);
            this.mPromptMessageText.setVisibility(8);
            this.mNoCouponHost.setVisibility(8);
            C562240Lud c562240LudLIZIZ = C0OP7.LIZIZ(c20594315bW.a);
            this.mUICoupon = c562240LudLIZIZ;
            if (c562240LudLIZIZ != null) {
                this.mCouponDetailLayout.setHandler(new C555840LkJ(this));
                this.mCouponDetailLayout.LIZIZ(this.mUICoupon);
            }
            if (interfaceC20595015bd != null) {
                C20594515bY c20594515bY = (C20594515bY) interfaceC20595015bd;
                if (c20594515bY.LIZ.getContext() != null) {
                    ECBindCouponFragment eCBindCouponFragment = c20594515bY.LIZ;
                    eCBindCouponFragment.mConfirmTextView.setTextColor(PluginResourcesKt.color(eCBindCouponFragment.getContext(), R.color.__res_0x7f060aca));
                    return;
                }
                return;
            }
            return;
        }
        this.mCouponParentLayout.setVisibility(8);
        this.mPromptMessageText.setVisibility(0);
        this.mNoCouponHost.setVisibility(0);
        String strString = PluginResourcesKt.string(getContext(), R.string.__res_0x7f11287e);
        if (!TextUtils.isEmpty(c20594315bW.statusMessage)) {
            strString = c20594315bW.statusMessage;
        }
        this.mPromptMessageText.setText(strString);
    }

    public static ECBindCouponFragment newInstance(String str, String str2, String str3, String str4) {
        ECBindCouponFragment eCBindCouponFragment = new ECBindCouponFragment();
        Bundle bundle = new Bundle();
        bundle.putString("room_id", str);
        bundle.putString("anchor_id", str4);
        bundle.putString("cipher_text", str2);
        bundle.putString("bind_notice", str3);
        eCBindCouponFragment.setArguments(bundle);
        return eCBindCouponFragment;
    }

    public void bindCoupon(final String str, final String str2, final String str3, final int i, final boolean z, final Function0<Unit> function0) {
        String str4 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJIJI);
        C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C778930UaG>() { // from class: X.12ke
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C778930UaG> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("meta_id", str2));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(strLIZ, filterNullArrayList), C778930UaG.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.15bV
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.a.lambda$bindCoupon$2(str3, str2, i, z, function0, (C778930UaG) obj);
            }
        }, new AConsumerS129S0100000_42(this, 115));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$bindCoupon$2(String str, String str2, int i, boolean z, Function0 function0, C778930UaG c778930UaG) {
        if (c778930UaG.statusCode == 0) {
            if (getContext() == null) {
                return;
            }
            C20593915bS viewModel = getViewModel();
            String strString = PluginResourcesKt.string(getContext(), R.string.__res_0x7f112711);
            if (viewModel.a == null) {
                viewModel.a = new MutableLiveData<>();
            }
            viewModel.a.postValue(strString);
            C20593915bS viewModel2 = getViewModel();
            C562240Lud c562240Lud = this.mUICoupon;
            if (c562240Lud != null) {
                ((ArrayList) viewModel2.j).add(0, c562240Lud);
            } else {
                viewModel2.getClass();
            }
            ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.15bZ
            };
            eCEventV3.LIZLLL("room_id", this.mRoomId);
            eCEventV3.LIZLLL("shop_id", str);
            eCEventV3.LIZLLL("coupon_id", str2);
            eCEventV3.LIZLLL("self_shop", String.valueOf(i));
            eCEventV3.LJII();
            ECEventV3 eCEventV32 = new ECEventV3() { // from class: X.15ba
            };
            eCEventV32.LIZLLL("room_id", this.mRoomId);
            eCEventV32.LIZLLL("coupon_id", str2);
            eCEventV32.LIZLLL("shop_id", str);
            eCEventV32.LIZLLL("self_shop", String.valueOf(i));
            eCEventV32.LIZLLL("coupon_id", this.mAnchorId);
            eCEventV32.LIZIZ(z ? 1 : 0, "fans_coupon");
            eCEventV32.LJII();
            this.mPromptMessageText.setVisibility(0);
            function0.invoke();
            resetPromptMessageText();
            InterfaceC20594415bX bindCouponObserver = getBindCouponObserver();
            if (bindCouponObserver != null) {
                bindCouponObserver.Ma1(getViewModel().j);
            }
            dismiss();
            return;
        }
        Context context = getContext();
        if (context != null) {
            String strString2 = PluginResourcesKt.string(context, R.string.__res_0x7f11287e);
            if (!TextUtils.isEmpty(c778930UaG.statusMessage)) {
                strString2 = c778930UaG.statusMessage;
            }
            if (this.mCouponParentLayout.getVisibility() == 0) {
                C20593915bS viewModel3 = getViewModel();
                if (viewModel3.a == null) {
                    viewModel3.a = new MutableLiveData<>();
                }
                viewModel3.a.postValue(strString2);
                return;
            }
            this.mPromptMessageText.setText(strString2);
        }
    }
}

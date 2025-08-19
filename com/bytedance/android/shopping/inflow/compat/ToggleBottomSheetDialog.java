package com.bytedance.android.shopping.inflow.compat;

import X.C0D4L;
import X.C0DMQ;
import X.C335420Cyf;
import X.C335740CzB;
import Y.ACListenerS44S0100000_7;
import Y.AConsumerS95S0100000_7;
import Y.ATListenerS249S0000000_7;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetDialog;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ToggleBottomSheetDialog extends ImmersiveAppCompatDialog {
    public Function0<Unit> eventLoggedCallBack;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public BottomSheetBehavior.BottomSheetCallback mBottomSheetCallback;
    public boolean mCancelable;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;
    public boolean mHasLoading;
    public int mLayoutId;

    public static /* synthetic */ boolean lambda$wrapInBottomSheet$1(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_shopping_inflow_compat_ToggleBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    private void setDialogStyle() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setAttributes(attributes);
        }
    }

    private boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_inflow_compat_ToggleBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(ImmersiveAppCompatDialog immersiveAppCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(immersiveAppCompatDialog);
        }
        super.onStart();
    }

    @Override // com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mCancelable) {
            this.mCancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
    }

    @Override // com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$wrapInBottomSheet$0(View view) {
        if (this.mCancelable && isShowing() && shouldWindowCloseOnTouchOutside()) {
            cancel();
            C0D4L c0d4l = C0D4L.LIZ;
            final Context context = getContext();
            c0d4l.getClass();
            C335740CzB.LIZ.getClass();
            if (!C335740CzB.LIZ()) {
                C0DMQ c0dmq = new C0DMQ();
                c0dmq.a = "slide";
                c0dmq.b = "half_screen";
                C335420Cyf.LIZJ(c0dmq, context, null);
            } else {
                Single.fromCallable(new Callable() { // from class: X.0DMP
                    public final /* synthetic */ int a = 2;
                    public final /* synthetic */ String c = "slide";
                    public final /* synthetic */ String d = "half_screen";

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C0DMQ c0dmq2 = new C0DMQ();
                        c0dmq2.a = this.c;
                        c0dmq2.b = this.d;
                        int i = this.a;
                        if (i != 0) {
                            if (i == 2) {
                                C335420Cyf.LIZ(c0dmq2, context);
                            }
                        } else {
                            C335420Cyf.LIZIZ(c0dmq2, context);
                        }
                        c0dmq2.buildLogParams();
                        InterfaceC330220CqH.LIZ.getClass();
                        c0dmq2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                        return c0dmq2;
                    }
                }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
            }
            if (this.mHasLoading) {
                C0D4L.LIZJ(getContext());
            }
            this.eventLoggedCallBack.invoke();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public ToggleBottomSheetDialog(Context context, int i, Function0<Unit> function0) {
        super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f120305);
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0DMT
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View view, float f) {
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancel();
                }
            }
        };
        this.mLayoutId = i;
        this.eventLoggedCallBack = function0;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) {
        int i2 = this.mLayoutId;
        if (i2 <= 0) {
            i2 = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0d58;
        }
        View viewInflate = PluginResourcesKt.inflate(getContext(), i2, null, false);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.d2u);
        if (i != 0 && view == null) {
            view = PluginResourcesKt.inflate(getContext(), i, viewGroup, false);
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.cz4);
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup2);
        this.mBehavior = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setBottomSheetCallback(this.mBottomSheetCallback);
        this.mBehavior.setHideable(this.mCancelable);
        if (layoutParams == null) {
            viewGroup2.addView(view);
        } else {
            viewGroup2.addView(view, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS44S0100000_7(this, 36));
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.0DfT
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (this.a.mCancelable) {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                } else {
                    accessibilityNodeInfoCompat.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view2, int i3, Bundle bundle) {
                if (i3 == 1048576) {
                    ToggleBottomSheetDialog toggleBottomSheetDialog = this.a;
                    if (toggleBottomSheetDialog.mCancelable) {
                        toggleBottomSheetDialog.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view2, i3, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup2, new ATListenerS249S0000000_7(1));
        setDialogStyle();
        return viewInflate;
    }
}

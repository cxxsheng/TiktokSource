package com.ss.android.ugc.aweme.face2face.v2;

import X.AnonymousClass1164;
import X.C05ZZ;
import X.C0W6H;
import X.C1273204rn;
import X.C1465205hf;
import X.C1465305hg;
import X.C2256591DDy;
import X.C821790W5m;
import X.InterfaceC2256481DDn;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class F2FSettingDialogFragmentV2 extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C05ZZ Companion = new Object() { // from class: X.05ZZ
    };
    public final Lazy presenter$delegate;
    public final Lazy switcher$delegate;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/v2/F2FSettingDialogFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "F2FSettingDialogFragmentV2";
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final C821790W5m getPresenter() {
        return (C821790W5m) this.presenter$delegate.getValue();
    }

    private final CommonItemView getSwitcher() {
        return (CommonItemView) this.switcher$delegate.getValue();
    }

    public F2FSettingDialogFragmentV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.switcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS850S0100000_19(this, 423));
        this.presenter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(506));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void changeSetting() {
        char c;
        String str;
        CommonItemView switcher = getSwitcher();
        if (switcher != null && switcher.LJIIIZ()) {
            c = 1;
        } else {
            c = 0;
        }
        boolean z = c ^ 1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        if (z != 0) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.F2FSettingDialogFragmentV2", "com.ss.android.ugc.aweme.face2face.v2.F2FSettingDialogFragmentV2", "changeSetting", "()V", "0");
        C821790W5m presenter = getPresenter();
        int i = !z ? 1 : 0;
        presenter.getClass();
        C821790W5m.LIZ("shake_status", i, null);
        CommonItemView switcher2 = getSwitcher();
        if (switcher2 != null) {
            switcher2.setChecked(z);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207dd);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setCancelable(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f1207e0;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0W5l
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("action_type", "show");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.F2FSettingDialogFragmentV2", "com.ss.android.ugc.aweme.face2face.v2.F2FSettingDialogFragmentV2$onCreateDialog$1$1", "onShow", "(Landroid/content/DialogInterface;)V", "0");
            }
        });
        return dialogOnCreateDialog;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSettingChanged(C1465305hg event) {
        CommonItemView switcher;
        Intrinsics.checkNotNullParameter(event, "event");
        CommonItemView switcher2 = getSwitcher();
        if (switcher2 != null) {
            switcher2.setRightUIMode(1);
        }
        CommonItemView switcher3 = getSwitcher();
        if ((switcher3 != null && switcher3.LJIIIZ() == event.LIZ) || (switcher = getSwitcher()) == null) {
            return;
        }
        switcher.setChecked(event.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String curUserId = AccountProxyService.userService().getCurUserId();
        CommonItemView switcher = getSwitcher();
        if (switcher != null) {
            Integer numLIZIZ = C1465205hf.LIZLLL.LIZIZ(curUserId);
            if (numLIZIZ == null) {
                switcher.setRightUIMode(-1);
                AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
                anonymousClass1164.LJIIJJI().LJI();
                anonymousClass1164.LJIIJJI().LJIILL("f2f_video_share_setting");
            } else {
                switcher.setRightUIMode(1);
                if (numLIZIZ.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                switcher.setCheckedWithoutAnimator(z);
            }
            ViewExtensionFunctionsKt.onDebounceClick(500L, switcher, new ALambdaS101S1200000_19(curUserId, switcher, this, 6));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (textView != null) {
            String strLJIJI = C0W6H.LIZIZ().LJIJI();
            if (strLJIJI == null || strLJIJI.length() <= 0) {
                strLJIJI = "抖一抖面对面分享视频";
            }
            textView.setText(strLJIJI);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
        if (textView2 != null) {
            String strLJIJ = C0W6H.LIZIZ().LJIJ();
            if (strLJIJ == null || strLJIJ.length() <= 0) {
                strLJIJ = "关闭后，你将无法和朋友面对面分享或接收视频";
            }
            textView2.setText(strLJIJ);
        }
        EventBusWrapper.safeRegisterOnCreate(this, this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b83, viewGroup, false);
    }
}

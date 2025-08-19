package com.ss.android.ugc.aweme.profile.ui.widget;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes23.dex */
public final class PublishStoryDialog extends BottomSheetDialog {
    public Function1<? super PublishStoryDialog, Unit> initViewListener;
    public final boolean isPublishStoryBoxChecked;
    public final int layoutViewId;
    public final Function1<Boolean, Unit> publishStoryBoxChecked;
    public CheckBox publishStoryCheckBox;
    public final Function1<Boolean, Unit> publishStoryCompleteClicked;

    private final int getViewId() {
        return this.layoutViewId;
    }

    public final Function1<PublishStoryDialog, Unit> getInitViewListener() {
        return this.initViewListener;
    }

    public final void setInitViewListener(Function1<? super PublishStoryDialog, Unit> function1) {
        this.initViewListener = function1;
    }

    /* renamed from: com.ss.android.ugc.aweme.profile.ui.widget.PublishStoryDialog$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<Boolean, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            bool.booleanValue();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.profile.ui.widget.PublishStoryDialog$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1<Boolean, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            bool.booleanValue();
            return Unit.INSTANCE;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        TextView textView;
        super.onCreate(bundle);
        setContentView(getViewId());
        Function1<? super PublishStoryDialog, Unit> function1 = this.initViewListener;
        if (function1 != null) {
            function1.invoke(this);
        }
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        CheckBox checkBox = (CheckBox) findViewById(R.id.u63);
        this.publishStoryCheckBox = checkBox;
        if (checkBox != null) {
            checkBox.setChecked(this.isPublishStoryBoxChecked);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.05mV
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.a.publishStoryBoxChecked.invoke(Boolean.valueOf(z));
                }
            });
        }
        View viewFindViewById = findViewById(R.id.u61);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3587));
        }
        View viewFindViewById2 = findViewById(R.id.u64);
        if ((viewFindViewById2 instanceof TextView) && (textView = (TextView) viewFindViewById2) != null) {
            textView.setText(ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f11872a, MomentStoryDisplayName.INSTANCE.getName()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublishStoryDialog(Context context, int i, boolean z, Function1<? super Boolean, Unit> publishStoryBoxChecked, Function1<? super Boolean, Unit> publishStoryCompleteClicked) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishStoryBoxChecked, "publishStoryBoxChecked");
        Intrinsics.checkNotNullParameter(publishStoryCompleteClicked, "publishStoryCompleteClicked");
        this.layoutViewId = i;
        this.isPublishStoryBoxChecked = z;
        this.publishStoryBoxChecked = publishStoryBoxChecked;
        this.publishStoryCompleteClicked = publishStoryCompleteClicked;
    }
}

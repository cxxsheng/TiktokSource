package com.ss.android.ugc.aweme.applet.publish;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes23.dex */
public final class AppletPublishChooseDialog extends AppCompatDialog {
    public DmtTextView cancelButton;
    public DmtTextView chooseButton;
    public final String chooseInfo;
    public final AppCompatActivity mActivity;
    public DmtTextView mainContentView;
    public final String mainInfo;
    public Function1<? super Boolean, Unit> onSuccess;
    public final String title;
    public DmtTextView titleView;

    /* renamed from: com.ss.android.ugc.aweme.applet.publish.AppletPublishChooseDialog$1, reason: invalid class name */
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

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        DmtTextView dmtTextView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-1, -1);
        setContentView(R.layout.__res_0x7f0d0262);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.__res_0x7f08427a));
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window2.setAttributes(attributes);
        this.titleView = (DmtTextView) findViewById(R.id.v0__res_0x7f0a901a);
        this.mainContentView = (DmtTextView) findViewById(R.id.qea);
        this.chooseButton = (DmtTextView) findViewById(R.id.djb);
        this.cancelButton = (DmtTextView) findViewById(R.id.c18);
        DmtTextView dmtTextView2 = this.titleView;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(this.title);
        }
        DmtTextView dmtTextView3 = this.mainContentView;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(this.mainInfo);
        }
        if (TextUtils.isEmpty(this.mainInfo) && (dmtTextView = this.mainContentView) != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.chooseButton;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(this.chooseInfo);
        }
        DmtTextView dmtTextView5 = this.cancelButton;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS40S0100000_2(this, 1444));
        }
        DmtTextView dmtTextView6 = this.chooseButton;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS40S0100000_2(this, 1445));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletPublishChooseDialog(AppCompatActivity mActivity, String title, String mainInfo, String chooseInfo, Function1<? super Boolean, Unit> onSuccess) {
        super(mActivity);
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(mainInfo, "mainInfo");
        Intrinsics.checkNotNullParameter(chooseInfo, "chooseInfo");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.mActivity = mActivity;
        this.title = title;
        this.mainInfo = mainInfo;
        this.chooseInfo = chooseInfo;
        this.onSuccess = onSuccess;
    }
}

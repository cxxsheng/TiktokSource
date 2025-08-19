package com.bytedance.ies.android.rifle.xbridge.utils.upload;

import X.C043W;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1544500qBZ;
import X.C524810KbM;
import X.C541430L5e;
import Y.ACListenerS49S0100000_12;
import Y.ACallableS399S0100000_12;
import Y.AContinuationS663S0100000_12;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class RifleImageChooseUploadActivity extends Activity {
    public static C524810KbM k;
    public View a;
    public RecyclerView b;
    public TextView c;
    public TextView d;
    public C541430L5e e;
    public List<String> f;
    public int g = 1;
    public final int h = 4;
    public final Function2<View, String, Unit> i = AFLambdaS425S0000000_12.get$arr$(0);
    public final Function1<List<String>, Unit> j = new ALambdaS896S0100000_12(this, 61);

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        k = null;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        C524810KbM c524810KbM = k;
        if (c524810KbM != null) {
            c524810KbM.LIZJ.onFailed(0, "User cancelled");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.ut.up.RifleImageChooseUploadActivity", "com_bytedance_ies_android_rifle_xbridge_utils_upload_RifleImageChooseUploadActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.a.rif.xb.ut.up.RifleImageChooseUploadActivity", "com_bytedance_ies_android_rifle_xbridge_utils_upload_RifleImageChooseUploadActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void dismiss(View view) {
        view.setVisibility(8);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        View c043w;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.up.RifleImageChooseUploadActivity", "INVOKESPECIAL_com_bytedance_ies_android_rifle_xbridge_utils_upload_RifleImageChooseUploadActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2ce1);
        IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
        if (iHostStyleUIDepend == null || (c043w = iHostStyleUIDepend.getContainerLoadingView(this)) == null) {
            c043w = new C043W(this);
        }
        this.a = c043w;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.woa);
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(null, this.h));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            final int i = this.h;
            final int iDip2Px = (int) UIUtils.dip2Px(this, 1.0f);
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, iDip2Px) { // from class: X.08kJ
                public final int a;
                public final int b;
                public final boolean c = false;

                {
                    this.a = i;
                    this.b = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView3, RecyclerView.State state) {
                    int childAdapterPosition = recyclerView3.getChildAdapterPosition(view);
                    int i2 = this.a;
                    int i3 = childAdapterPosition % i2;
                    if (this.c) {
                        int i4 = this.b;
                        rect.left = i4 - ((i3 * i4) / i2);
                        rect.right = ((i3 + 1) * i4) / i2;
                        if (childAdapterPosition < i2) {
                            rect.top = i4;
                        }
                        rect.bottom = i4;
                        return;
                    }
                    int i5 = this.b;
                    rect.left = (i3 * i5) / i2;
                    rect.right = i5 - (((i3 + 1) * i5) / i2);
                    if (childAdapterPosition < i2) {
                        return;
                    }
                    rect.top = i5;
                }
            });
        }
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._2sl_res_0x7f0abaf9);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._3cr_res_0x7f0abec7);
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.tv_cancel);
        if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById, new ACListenerS49S0100000_12(this, 3));
        }
        TextView textView = this.c;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS49S0100000_12(this, 4));
        }
        if (getIntent().hasExtra("shouldWithCamera")) {
            getIntent().getBooleanExtra("shouldWithCamera", true);
        }
        if (getIntent().hasExtra("maxSelectNum")) {
            this.g = getIntent().getIntExtra("maxSelectNum", 9);
        }
        this.e = new C541430L5e(this, this.h, this.g);
        View view = this.a;
        if (view != null) {
            view.setVisibility(0);
        }
        Task.callInBackground(new ACallableS399S0100000_12(this, 3)).continueWith(new AContinuationS663S0100000_12(this, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RifleImageChooseUploadActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}

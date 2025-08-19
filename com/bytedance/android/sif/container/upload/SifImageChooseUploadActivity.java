package com.bytedance.android.sif.container.upload;

import X.C043V;
import X.C0L5Z;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1544500qBZ;
import X.InterfaceC540550L1u;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS444S0000000_31;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SifImageChooseUploadActivity extends Activity {
    public static InterfaceC540550L1u l;
    public View a;
    public RecyclerView b;
    public TextView c;
    public TextView d;
    public C0L5Z e;
    public List<String> f;
    public final Map<Integer, View> k = new LinkedHashMap();
    public int g = 1;
    public final int h = 4;
    public final Function2<View, String, Unit> i = AFLambdaS444S0000000_31.get$arr$(0);
    public final Function1<List<String>, Unit> j = new ALambdaS896S0100000_12(this, 51);

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l = null;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        InterfaceC540550L1u interfaceC540550L1u = l;
        if (interfaceC540550L1u != null) {
            interfaceC540550L1u.cancelMultiUpload();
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
                CatcherTrace.reportThrowable(th, "c.b.a.sif.con.up.SifImageChooseUploadActivity", "com_bytedance_android_sif_container_upload_SifImageChooseUploadActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sif.con.up.SifImageChooseUploadActivity", "com_bytedance_android_sif_container_upload_SifImageChooseUploadActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        View c043v;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.con.up.SifImageChooseUploadActivity", "INVOKESPECIAL_com_bytedance_android_sif_container_upload_SifImageChooseUploadActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3502);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.k;
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = (View) linkedHashMap.get(Integer.valueOf(R.id.qk));
        if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.qk);
            if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById != null) {
                linkedHashMap.put(Integer.valueOf(R.id.qk), viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById);
                viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.setBackgroundColor(-1);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById.setBackgroundColor(-1);
        }
        IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
        if (iHostStyleUIDepend == null || (c043v = iHostStyleUIDepend.getContainerLoadingView(this)) == null) {
            c043v = new C043V(this);
        }
        this.a = c043v;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.woa);
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(null, this.h));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            final int i = this.h;
            final int iDip2Px = (int) UIUtils.dip2Px(this, 1.0f);
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, iDip2Px) { // from class: X.05U5
                public final int a;
                public final int b;
                public final boolean c = false;

                {
                    this.a = i;
                    this.b = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    int i2 = this.a;
                    int i3 = childAdapterPosition % i2;
                    if (this.c) {
                        int i4 = this.b;
                        outRect.left = i4 - ((i3 * i4) / i2);
                        outRect.right = ((i3 + 1) * i4) / i2;
                        if (childAdapterPosition < i2) {
                            outRect.top = i4;
                        }
                        outRect.bottom = i4;
                        return;
                    }
                    int i5 = this.b;
                    outRect.left = (i3 * i5) / i2;
                    outRect.right = i5 - (((i3 + 1) * i5) / i2);
                    if (childAdapterPosition < i2) {
                        return;
                    }
                    outRect.top = i5;
                }
            });
        }
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._2sl_res_0x7f0abaf9);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._3cr_res_0x7f0abec7);
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.tv_cancel);
        if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById2, new ACListenerS49S0100000_12(this, 1));
        }
        TextView textView = this.c;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS49S0100000_12(this, 2));
        }
        if (getIntent().hasExtra("shouldWithCamera")) {
            getIntent().getBooleanExtra("shouldWithCamera", true);
        }
        if (getIntent().hasExtra("maxSelectNum")) {
            this.g = getIntent().getIntExtra("maxSelectNum", 9);
        }
        this.e = new C0L5Z(this, this.h, this.g);
        View view = this.a;
        if (view != null) {
            view.setVisibility(0);
        }
        Task.callInBackground(new ACallableS399S0100000_12(this, 2)).continueWith(new AContinuationS663S0100000_12(this, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SifImageChooseUploadActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}

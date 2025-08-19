package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1DRD;
import X.C2260271DSc;
import X.C430550Gni;
import X.C430560Gnj;
import X.C739390Ssg;
import Y.ACListenerS244S0200000_9;
import Y.ACListenerS538S0100000_9;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AwemeBaseActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreatorUtil;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreatorEditActivity extends AwemeBaseActivity {
    public static final C430560Gnj o = new C430560Gnj();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 202));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 201));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 399));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 203));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 199));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 198));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 204));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12371m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, CameraPositionSearchWaitTime.DEFAULT));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 197));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X3();
    }

    public final C430550Gni Y3() {
        return (C430550Gni) this.g.getValue();
    }

    public final ICoCreatorEditActivityLauncher$PageParam Z3() {
        return (ICoCreatorEditActivityLauncher$PageParam) this.f.getValue();
    }

    public final List<CoCreatorRoleStruct> a4() {
        return (List) this.l.getValue();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.activity_no_anim, R.anim.bottom_out);
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
    }

    public final boolean W3() {
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ3 = Z3();
        if (iCoCreatorEditActivityLauncher$PageParamZ3 == null || !iCoCreatorEditActivityLauncher$PageParamZ3.getDisableEdit()) {
            return false;
        }
        CoCreatorUtil.LIZLLL("disableEdit, return");
        setResult(0);
        finish();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.coc.cre20.coc5", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.coc.cre20.coc5", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 0) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility -= 8192;
        }
        if (!TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility |= 8192;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }

    public final void X3() {
        List<CoCreatorModel> old;
        if (W3()) {
            return;
        }
        List<CoCreatorModel> listCl1 = Y3().cl1();
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ3 = Z3();
        if (iCoCreatorEditActivityLauncher$PageParamZ3 == null || (old = iCoCreatorEditActivityLauncher$PageParamZ3.getCoCreators()) == null) {
            old = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(listCl1, "new");
        if (!Intrinsics.areEqual(old, listCl1)) {
            if (old.size() == listCl1.size()) {
                int size = old.size();
                for (int i = 0; i < size; i++) {
                    if (Intrinsics.areEqual(old.get(i).getUserId(), listCl1.get(i).getUserId()) && old.get(i).getRoleId() == listCl1.get(i).getRoleId()) {
                    }
                }
            }
            C1DRD c1drd = new C1DRD();
            String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f1171d0);
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = strLIZJ;
            c2260271DSc.LJIIL = 0;
            c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1171cf), new ACListenerS538S0100000_9(this, 8));
            c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1171c8), new ACListenerS244S0200000_9(this, listCl1, 1));
            CreativeStyleDialogFactory.LIZ(this, 1216, c1drd).show();
            return;
        }
        CoCreatorUtil.LIZLLL("finish, data no change");
        setResult(0);
        finish();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0176, code lost:
    
        if (r10 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0178, code lost:
    
        r8 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
     */
    @Override // com.ss.android.ugc.aweme.base.AwemeBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CoCreatorEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}

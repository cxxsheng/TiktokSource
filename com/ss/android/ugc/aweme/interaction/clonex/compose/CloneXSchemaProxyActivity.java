package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C10W6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19512111Fk;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.interaction.clonex.compose.utils.ProfileNaviParamFactoryKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class CloneXSchemaProxyActivity extends AppCompatActivity {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3() {
        /*
            r3 = this;
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r0 = "selected_tab"
            java.lang.String r2 = r1.getStringExtra(r0)
            if (r2 == 0) goto L30
            int r1 = r2.hashCode()
            r0 = 49
            if (r1 == r0) goto L26
            r0 = 50
            if (r1 != r0) goto L30
            java.lang.String r0 = "2"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L30
            r1 = 6
        L21:
            r0 = 0
            r3.W3(r1, r0)
            return
        L26:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L30
            r1 = 7
            goto L21
        L30:
            r1 = 2
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXSchemaProxyActivity.X3():void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.clo4.com28.clo54", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXSchemaProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.int1.clo4.com28.clo54", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXSchemaProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cb  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.ss.android.ugc.aweme.profile.model.User] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXSchemaProxyActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloneXSchemaProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void W3(int i, Boolean bool) {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        ProfileNaviParam profileNaviParamLIZ = ProfileNaviParamFactoryKt.LIZ(extras);
        ArrayList arrayList = new ArrayList();
        User userLIZJ = C10W6.LIZJ();
        Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
        arrayList.add(new UserStruct(userLIZJ));
        String str = this.b;
        if (str != null) {
            try {
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                User userQueryUser = c19512111Fk.queryUser(c19512111Fk.userUrl(null, str, null, 0), false, null);
                if (userQueryUser != null) {
                    arrayList.add(new UserStruct(userQueryUser));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.clo54", "qus", "java/lang/Exception", ProfileManager.VERSION);
            }
            DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f11853d).show();
            finish();
            return;
        }
        profileNaviParamLIZ.setDestination(i);
        profileNaviParamLIZ.setUsers(arrayList);
        if (bool != null) {
            profileNaviParamLIZ.setSkipCreatedRedirection(bool.booleanValue());
        }
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(this, profileNaviParamLIZ, 144));
    }
}

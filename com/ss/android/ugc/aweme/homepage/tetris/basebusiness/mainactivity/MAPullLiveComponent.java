package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C039G;
import X.C0I49;
import X.C0O4K;
import X.C788130Up6;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class MAPullLiveComponent extends BaseComponent<ViewModel> implements C0I49 {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAPullLiveComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    @Override // X.C0I49
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBackPressed() {
        /*
            r24 = this;
            boolean r0 = com.ss.android.ugc.aweme.utils.imm.RomUtils.isOppoRom()
            r14 = 0
            if (r0 != 0) goto Ld
            boolean r0 = com.ss.android.ugc.aweme.utils.imm.RomUtils.isVivoRom()
            if (r0 == 0) goto Lf8
        Ld:
            androidx.fragment.app.FragmentActivity r0 = r24.getActivity()
            android.content.Intent r0 = r0.getIntent()
            java.lang.String r3 = "VENDOR_BACK_INTENT_FOR_INTENT_KEY"
            r6 = 0
            if (r0 == 0) goto Lf8
            android.os.Parcelable r1 = r0.getParcelableExtra(r3)
            android.content.Intent r1 = (android.content.Intent) r1
            if (r1 == 0) goto Lf8
            android.net.Uri r2 = r1.getData()
            r0 = 1
            if (r2 == 0) goto L3d
            java.lang.String r5 = r2.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            java.lang.String r4 = "http"
            r2 = 2
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r5, r4, r14, r2, r6)
            if (r2 == 0) goto L3d
            return r0
        L3d:
            androidx.fragment.app.FragmentActivity r2 = r24.getActivity()
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.ComponentName r10 = r1.resolveActivity(r2)
            if (r10 == 0) goto Lf8
            java.lang.String[] r2 = com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting()
            if (r2 == 0) goto Lf8
            r5 = 101322(0x18bca, float:1.41982E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10)
            if (r4 != 0) goto Leb
            java.lang.Object[] r11 = new java.lang.Object[r14]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10, r11)
            if (r4 != 0) goto Leb
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r4 = "()Ljava/lang/String;"
            r13.<init>(r14, r4)
            r4 = 1959001864(0x74c3ff08, float:1.2422736E32)
            r13.setHashTokenValue(r4)
            r13.psm = r0
            r7 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.String r12 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r5 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r4 = r5.isIntercept()
            if (r4 == 0) goto Ld2
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.Object r12 = r5.getReturnValue()
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r4 = r5.getReturnValue()
        L98:
            boolean r2 = kotlin.collections.ArraysKt.contains(r2, r4)
            if (r2 == 0) goto Lf8
            androidx.fragment.app.FragmentActivity r2 = r24.getActivity()
            android.content.Intent r2 = r2.getIntent()
            r2.removeExtra(r3)
            int r2 = r1.getFlags()
            r2 = r2 & (-196(0xffffffffffffff3c, float:NaN))
            r1.setFlags(r2)
            java.lang.String r3 = r10.getClassName()
            java.lang.String r2 = "getClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            X.C0WXP.LIZIZ(r1, r3)
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r2 = "back_to_vendor_disable_intent_action"
            int r2 = r3.getIntValue(r2, r0)
            if (r2 != r0) goto Lf0
            androidx.fragment.app.FragmentActivity r2 = r24.getActivity()
            X.C0WXP.LIZJ(r2, r1)
            return r0
        Ld2:
            java.lang.String r4 = r10.getPackageName()
            java.lang.String r17 = "android/content/ComponentName"
            java.lang.String r18 = "getPackageName"
            r15 = r6
            r16 = r7
            r19 = r10
            r20 = r11
            r21 = r4
            r22 = r13
            r23 = r0
            r15.postInvoke(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L98
        Leb:
            java.lang.String r4 = r10.getPackageName()
            goto L98
        Lf0:
            androidx.fragment.app.FragmentActivity r2 = r24.getActivity()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r2, r1)
            return r0
        Lf8:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MAPullLiveComponent.onBackPressed():boolean");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C0I49.class, this, activity);
        }
    }
}

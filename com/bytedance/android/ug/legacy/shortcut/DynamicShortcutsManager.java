package com.bytedance.android.ug.legacy.shortcut;

import O.O;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1108620eqX;
import X.C1109420erp;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.ug.legacy.api.experiment.DynamicShortcutExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizInitDataListResponse;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class DynamicShortcutsManager {
    public static final DynamicShortcutsManager LIZ = new DynamicShortcutsManager();

    public static void LIZ() {
        CrashlyticsWrapper.log("DynamicShortcutsManager", "clear shortcut");
        if (Build.VERSION.SDK_INT < 25) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new DynamicShortcutsManager$clearShortcuts$1(null), 3, null);
    }

    public static void LIZLLL() {
        String strLJFF;
        if (!((Boolean) DynamicShortcutExperiment.LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log("DynamicShortcutsManager", "experiment is disable");
            return;
        }
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            C1108620eqX c1108620eqX = C1108620eqX.LIZ;
            UGUndertakeBizInitDataListResponse uGUndertakeBizInitDataListResponseLIZ = C1108620eqX.LIZ();
            if (uGUndertakeBizInitDataListResponseLIZ == null) {
                CrashlyticsWrapper.log("DynamicShortcutsManager", "bizData is null");
                return;
            }
            List<C1104770ekK> listLJJLIIIJLJLI = uGUndertakeBizInitDataListResponseLIZ.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                loop0: while (true) {
                    strLJFF = null;
                    for (C1104770ekK c1104770ekK : listLJJLIIIJLJLI) {
                        if (Intrinsics.areEqual("shortcut_info_list", c1104770ekK.LIZ())) {
                            C1104750ekI c1104750ekILIZJ = c1104770ekK.LIZJ();
                            if (c1104750ekILIZJ != null) {
                                strLJFF = c1104750ekILIZJ.LJFF();
                            }
                        }
                    }
                }
                if (strLJFF != null) {
                    CrashlyticsWrapper.log("DynamicShortcutsManager", "try add shortcut");
                    if (!TextUtils.isEmpty(strLJFF)) {
                        try {
                            Object objFromJson = new Gson().fromJson(strLJFF, new TypeToken<List<? extends C1109420erp>>() { // from class: X.090n
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            List shortcutInfoList = (List) objFromJson;
                            Intrinsics.checkNotNullParameter(shortcutInfoList, "shortcutInfoList");
                            if (Build.VERSION.SDK_INT >= 25) {
                                if (shortcutInfoList.isEmpty()) {
                                    LIZ();
                                    return;
                                } else {
                                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new DynamicShortcutsManager$tryAddShortcut$3(shortcutInfoList, null), 3, null);
                                    return;
                                }
                            }
                            CrashlyticsWrapper.log("DynamicShortcutsManager", "the os version is not support");
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.dyn11", "trasho8", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log("DynamicShortcutsManager", O.C("add shortcut exception：", e.getMessage()));
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        LIZ();
        CrashlyticsWrapper.log("DynamicShortcutsManager", "privacy or guest mode");
    }

    public static ShortcutInfo LIZIZ(C1109420erp c1109420erp) {
        if (c1109420erp.LJIIIIZZ == null) {
            return null;
        }
        ShortcutInfo.Builder icon = new ShortcutInfo.Builder(AppContextManager.INSTANCE.getApplicationContext(), c1109420erp.LIZIZ()).setShortLabel(c1109420erp.LJFF()).setLongLabel(c1109420erp.LIZJ()).setRank(c1109420erp.LIZLLL()).setIcon(Icon.createWithBitmap(c1109420erp.LJIIIIZZ));
        String strLJ = c1109420erp.LJ();
        String strLIZIZ = c1109420erp.LIZIZ();
        Uri uri = Uri.parse(strLJ);
        if (uri != null && !uri.isOpaque()) {
            Uri.Builder builderPath = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath());
            String queryParameter = uri.getQueryParameter("gd_label");
            if (queryParameter == null) {
                queryParameter = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("os_3dtouch_");
            sb.append(strLIZIZ);
            sb.append('_');
            sb.append(queryParameter);
            builderPath.appendQueryParameter("gd_label", StringBuilderCache.release(sb));
            for (String str : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str, "gd_label")) {
                    builderPath.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            strLJ = builderPath.build().toString();
            Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        LIZ.getClass();
        if (!TextUtils.isEmpty(strLJ)) {
            try {
                String scheme = Uri.parse(strLJ).getScheme();
                if (scheme != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("snssdk");
                    sb2.append(AppContextManager.INSTANCE.getAppId());
                    strLJ = StringsKt__StringsJVMKt.replace$default(strLJ, scheme, StringBuilderCache.release(sb2), false, 4, (Object) null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.dyn11", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLJ).buildUpon();
        builderBuildUpon.appendQueryParameter("launch_mode", "os_3dtouch");
        builderBuildUpon.appendQueryParameter("enter_to", strLIZIZ);
        builderBuildUpon.appendQueryParameter("item_type", strLIZIZ);
        intent.setData(builderBuildUpon.build());
        intent.putExtra("launch_method", "android_3d_touch");
        return icon.setIntent(intent).build();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C1109420erp r8, kotlin.coroutines.Continuation<? super android.content.pm.ShortcutInfo> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1
            if (r0 == 0) goto L90
            r6 = r9
            com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1 r6 = (com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L90
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L5b
            if (r0 != r3) goto L98
            java.lang.Object r8 = r6.L$1
            X.0erp r8 = (X.C1109420erp) r8
            java.lang.Object r3 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            X.085m r1 = (X.C21027085m) r1
            X.085l r0 = r1.LIZ()
            X.085k r2 = r0.LIZ()
            java.lang.String r0 = r2.LIZJ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L97
            int r1 = r2.LIZ()
            r0 = 30
            if (r1 < r0) goto L97
            java.lang.String r0 = r2.LIZJ()
            r8.LJII(r0)
            java.lang.String r0 = r2.LIZJ()
            r8.LJI(r0)
            r3.getClass()
            android.content.pm.ShortcutInfo r0 = LIZIZ(r8)
            return r0
        L5b:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L69
            return r4
        L69:
            com.ss.android.ugc.quota.BDNetworkTagManager r1 = com.ss.android.ugc.quota.BDNetworkTagManager.getInstance()
            com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$buildBDNetworkTag$1 r0 = new com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$buildBDNetworkTag$1
            r0.<init>()
            android.util.Pair r0 = r1.buildBDNetworkTag(r0)
            com.bytedance.android.ug.legacy.shortcut.ShortcutApi r2 = com.bytedance.android.ug.legacy.shortcut.ShortcutApi.LIZ
            java.lang.Object r1 = r0.second
            java.lang.String r0 = "second"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r3
            java.lang.Object r1 = r2.LIZ(r1, r6)
            if (r1 != r5) goto L8e
            return r5
        L8e:
            r3 = r7
            goto L29
        L90:
            com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1 r6 = new com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager$createRealShortCutInfoForWidthDraw$1
            r6.<init>(r7, r9)
            goto L12
        L97:
            return r4
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.shortcut.DynamicShortcutsManager.LIZJ(X.0erp, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

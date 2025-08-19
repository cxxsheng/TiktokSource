package com.ss.android.ugc.aweme.update.dialog.ui;

import X.AbstractC1279570jIG;
import X.C12F9;
import X.C12FB;
import X.C19765312Eu;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogButtonConsumeStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.update.UpdateGrayApkPreDownloadHelper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UpdateDialogTrigger extends CommonForceTrigger {
    public final Context LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C19765312Eu LJ;
    public final C12FB LJFF;

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final String LIZ() {
        return "dialog_version_update_force";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger, com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return "trigger_version_update_force";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final AbstractC1279570jIG LIZIZ() {
        final C12F9 c12f9 = new C12F9(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
        final String str = this.LIZLLL;
        return new AbstractC1279570jIG(c12f9, str) { // from class: X.12FC
            public final C12F9 LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final Map<String, String> LLIIZ() {
                return MapsKt__MapsKt.mapOf(new Pair("source", this.LIZLLL), new Pair("enter_from", this.LIZJ));
            }

            @Override // X.AbstractC1279570jIG
            public final C2243331CkS LIZ() {
                String str2;
                NativeDynamicPopViewStyle nativeDynamicPopViewStyle = NativeDynamicPopViewStyle.CENTER;
                DynamicPopViewIconStyle dynamicPopViewIconStyle = DynamicPopViewIconStyle.NO_ICON;
                C12IG[] c12igArr = new C12IG[2];
                if (this.LIZIZ.LJFF) {
                    str2 = "安装";
                } else {
                    str2 = "升级";
                }
                c12igArr[0] = new C12IG(str2, null, DynamicPopViewDialogStyle.POSITIVE.getValue(), 0, DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue());
                c12igArr[1] = new C12IG("取消", null, DynamicPopViewDialogStyle.NEGATIVE.getValue(), 0, DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue());
                return new C2243331CkS(nativeDynamicPopViewStyle, dynamicPopViewIconStyle, null, "发现新版本", "我们优化了多项功能，快来下载新版本试试吧！", CollectionsKt__CollectionsKt.listOf((Object[]) c12igArr));
            }

            @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLL(C2243481Ckh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.LIZIZ.getClass();
                UpdateLogKt.LJFF("dialog onShow");
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLJJLI(C2243481Ckh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C12F9 c12f92 = this.LIZIZ;
                c12f92.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("press cancel forceUpdate:");
                sb.append(c12f92.LIZIZ);
                sb.append(" downloaded:");
                sb.append(c12f92.LJFF);
                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILII(C2243481Ckh param) {
                C964300b5l c964300b5lLIZJ;
                String strLIZIZ;
                C19765312Eu c19765312Eu;
                C964300b5l c964300b5lLIZJ2;
                String strLIZ;
                String strLIZIZ2;
                String strLIZ2;
                int iIntValue;
                int iIntValue2;
                Integer numLJII;
                Integer numLJIIIIZZ;
                C964300b5l c964300b5lLIZJ3;
                C964300b5l c964300b5lLIZJ4;
                Intrinsics.checkNotNullParameter(param, "param");
                if (UpdateGrayApkPreDownloadHelper.LIZ) {
                    UpdateGrayApkPreDownloadHelper.LIZIZ = true;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f11b53e), null, null, 0, false, null, false, 252, null);
                    if (iDuxToastOperationMakeShowSystemToast$default != null) {
                        iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                    }
                    UpdateLogKt.LJFF("click update when pre downloading gray apk");
                    return;
                }
                C12F9 c12f92 = this.LIZIZ;
                c12f92.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("press update forceUpdate:");
                sb.append(c12f92.LIZIZ);
                sb.append(" downloaded:");
                sb.append(c12f92.LJFF);
                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                File file = c12f92.LJ;
                if (file != null && file.exists()) {
                    UpdateLogKt.LJFF("press update and downloaded");
                    UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
                    Context context = c12f92.LIZ;
                    UpdateManager.LIZ.getClass();
                    int iLJII = UpdateManager.LJII();
                    updateTokenCertHelper.getClass();
                    UpdateTokenCertHelper.LIZ(context, file, iLJII, true);
                } else {
                    C19765312Eu c19765312Eu2 = c12f92.LIZJ;
                    String strLJIIIZ = null;
                    if (c19765312Eu2 != null && (c964300b5lLIZJ = c19765312Eu2.LIZJ()) != null && (strLIZIZ = c964300b5lLIZJ.LIZIZ()) != null && strLIZIZ.length() != 0 && (c19765312Eu = c12f92.LIZJ) != null && (c964300b5lLIZJ2 = c19765312Eu.LIZJ()) != null && (strLIZ = c964300b5lLIZJ2.LIZ()) != null && strLIZ.length() != 0) {
                        UpdateLogKt.LJFF("press update and start to diff download");
                        C12F7 c12f7 = c12f92.LIZLLL;
                        C19765312Eu c19765312Eu3 = c12f7.LIZIZ;
                        if (c19765312Eu3 != null && (c964300b5lLIZJ4 = c19765312Eu3.LIZJ()) != null) {
                            strLIZIZ2 = c964300b5lLIZJ4.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        C19765312Eu c19765312Eu4 = c12f7.LIZIZ;
                        if (c19765312Eu4 != null && (c964300b5lLIZJ3 = c19765312Eu4.LIZJ()) != null) {
                            strLIZ2 = c964300b5lLIZJ3.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        C19765312Eu c19765312Eu5 = c12f7.LIZIZ;
                        if (c19765312Eu5 != null) {
                            strLJIIIZ = c19765312Eu5.LJIIIZ();
                        }
                        if (!TextUtils.isEmpty(strLIZIZ2) && !TextUtils.isEmpty(strLIZ2) && !TextUtils.isEmpty(strLJIIIZ)) {
                            c12f7.LIZLLL = 1;
                            Intrinsics.checkNotNull(strLIZIZ2);
                            UpdateManager.LIZ.getClass();
                            String strLJIIIIZZ = UpdateManager.LJIIIIZZ();
                            if (strLJIIIIZZ == null) {
                                strLJIIIIZZ = "";
                            }
                            Intrinsics.checkNotNull(strLJIIIZ);
                            C19765312Eu c19765312Eu6 = c12f7.LIZIZ;
                            if (c19765312Eu6 != null && (numLJIIIIZZ = c19765312Eu6.LJIIIIZZ()) != null) {
                                iIntValue = numLJIIIIZZ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            C19765312Eu c19765312Eu7 = c12f7.LIZIZ;
                            if (c19765312Eu7 != null && (numLJII = c19765312Eu7.LJII()) != null) {
                                iIntValue2 = numLJII.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            new C19589611dr(strLIZIZ2, strLJIIIIZZ, strLJIIIZ, iIntValue, iIntValue2, c12f7.LIZ, strLIZ2, c12f7.LJ, c12f7.LJFF, false).LIZ();
                        } else {
                            UpdateLogKt.LIZIZ("diff condition fail and start to full download");
                            c12f7.LIZ();
                        }
                    } else {
                        UpdateLogKt.LJFF("press update and start to full download");
                        c12f92.LIZLLL.LIZ();
                    }
                }
                if (this.LIZIZ.LJFF) {
                    return;
                }
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default2 = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext2, applicationContext2.getString(R.string.__res_0x7f11b53e), null, null, 0, false, null, false, 252, null);
                if (iDuxToastOperationMakeShowSystemToast$default2 == null) {
                    return;
                }
                iDuxToastOperationMakeShowSystemToast$default2.makeShow(3000, 17);
            }

            {
                Integer numLJII;
                Intrinsics.checkNotNullParameter(c12f9, "updateDialogActionHandler");
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                this.LIZIZ = c12f9;
                this.LIZJ = str;
                UpdateManager updateManager = UpdateManager.LIZ;
                C19765312Eu c19765312Eu = c12f9.LIZJ;
                if (c19765312Eu != null) {
                    numLJII = c19765312Eu.LJII();
                } else {
                    numLJII = null;
                }
                updateManager.getClass();
                this.LIZLLL = UpdateManager.LJIIJJI(numLJII);
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLIZIL(C2243481Ckh param, PopViewCloseType closeType) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(closeType, "closeType");
                if (closeType == PopViewCloseType.CLOSE_BY_X_BTN) {
                    C12F9 c12f92 = this.LIZIZ;
                    c12f92.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("press close forceUpdate:");
                    sb.append(c12f92.LIZIZ);
                    sb.append(" downloaded:");
                    sb.append(c12f92.LJFF);
                    UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                }
            }
        };
    }

    public UpdateDialogTrigger(Context context, boolean z, String enterFrom, C19765312Eu c19765312Eu, C12FB c12fb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = 1;
        this.LIZJ = z;
        this.LIZLLL = enterFrom;
        this.LJ = c19765312Eu;
        this.LJFF = c12fb;
    }
}

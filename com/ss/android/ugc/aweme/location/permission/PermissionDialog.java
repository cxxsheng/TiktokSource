package com.ss.android.ugc.aweme.location.permission;

import X.AbstractC20540615Iz;
import X.C0X5I;
import X.C15J0;
import X.C15LU;
import X.C20545315Ku;
import X.C20545615Kx;
import X.InterfaceC20545415Kv;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.permission.DialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PermissionDialog extends DialogFragment {
    @Override // com.ss.android.ugc.aweme.location.permission.DialogFragment
    public String getClickEventName() {
        return "location_inapp_permission_click";
    }

    @Override // com.ss.android.ugc.aweme.location.permission.DialogFragment
    public String getShowEventName() {
        return "location_inapp_permission_show";
    }

    @Override // com.ss.android.ugc.aweme.location.permission.DialogFragment
    public AbstractC20540615Iz getUiConfig() {
        final Activity activity = getActivity();
        final C20545615Kx innerConfig = getInnerConfig();
        return new AbstractC20540615Iz(activity, innerConfig) { // from class: X.15Jq
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;

            @Override // X.AbstractC20540615Iz
            public final String LIZ() {
                return this.LIZJ;
            }

            @Override // X.AbstractC20540615Iz
            public final String LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC20540615Iz
            public final String LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20540615Iz
            public final String LIZLLL() {
                return this.LIZ;
            }

            {
                String string;
                String string2;
                String string3;
                String string4;
                C15LT c15lt;
                C15LT c15lt2;
                C15LT c15lt3;
                C15LT c15lt4;
                Intrinsics.checkNotNullParameter(activity, "context");
                Intrinsics.checkNotNullParameter(innerConfig, "config");
                C20545915La c20545915La = innerConfig.LIZ;
                if (c20545915La == null || (c15lt4 = c20545915La.LIZJ) == null || (string = c15lt4.LIZ) == null) {
                    string = activity.getString(R.string.__res_0x7f1169de);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                this.LIZ = string;
                C20545915La c20545915La2 = innerConfig.LIZ;
                if (c20545915La2 == null || (c15lt3 = c20545915La2.LIZJ) == null || (string2 = c15lt3.LIZIZ) == null) {
                    string2 = activity.getString(R.string.__res_0x7f1169db);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                this.LIZIZ = string2;
                C20545915La c20545915La3 = innerConfig.LIZ;
                if (c20545915La3 == null || (c15lt2 = c20545915La3.LIZJ) == null || (string3 = c15lt2.LIZLLL) == null) {
                    string3 = activity.getString(R.string.__res_0x7f1169dc);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
                this.LIZJ = string3;
                C20545915La c20545915La4 = innerConfig.LIZ;
                if (c20545915La4 == null || (c15lt = c20545915La4.LIZJ) == null || (string4 = c15lt.LIZJ) == null) {
                    string4 = activity.getString(R.string.__res_0x7f1169dd);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                }
                this.LIZLLL = string4;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.location.permission.DialogFragment
    public void initViews(C0X5I views) {
        Intrinsics.checkNotNullParameter(views, "views");
        super.initViews(views);
        InterfaceC20545415Kv interfaceC20545415Kv = C20545315Ku.LIZ;
        C20545315Ku.LIZIZ(getActivity(), createImageLoadCallback(views), getInnerConfig());
    }

    @Override // com.ss.android.ugc.aweme.location.permission.DialogFragment
    public void onClose(DialogFragment.CloseWay way) {
        C15LU c15lu;
        Intrinsics.checkNotNullParameter(way, "way");
        int i = C15J0.LIZ[way.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && (c15lu = getInnerConfig().LIZLLL) != null) {
                            c15lu.LIZ(10012, "在永久拒绝权限时，在弹起的inapp弹窗后，用户滑动关闭关闭弹窗");
                            return;
                        }
                        return;
                    }
                    C15LU c15lu2 = getInnerConfig().LIZLLL;
                    if (c15lu2 == null) {
                        return;
                    }
                    c15lu2.LIZ(10011, "在永久拒绝权限时，在弹起的inapp弹窗后，用户点击弹窗空白处关闭弹窗");
                    return;
                }
                C15LU c15lu3 = getInnerConfig().LIZLLL;
                if (c15lu3 == null) {
                    return;
                }
                c15lu3.LIZ(10009, "在永久拒绝权限时，在弹起的inapp弹窗后，用户back关闭弹窗");
                return;
            }
            C15LU c15lu4 = getInnerConfig().LIZLLL;
            if (c15lu4 == null) {
                return;
            }
            c15lu4.LIZ(10010, "在永久拒绝权限时，在弹起的inapp弹窗后，用户点击关闭图标关闭弹窗");
            return;
        }
        C15LU c15lu5 = getInnerConfig().LIZLLL;
        if (c15lu5 == null) {
            return;
        }
        c15lu5.LIZ(10004, "在永久拒绝权限时，在弹起的inapp弹窗上，用户点击取消");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionDialog(Activity activity, C20545615Kx innerConfig) {
        super(activity, innerConfig);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(innerConfig, "innerConfig");
    }
}

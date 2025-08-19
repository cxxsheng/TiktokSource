package com.ss.android.ugc.push.permission_dialog.dynamic;

import X.C05PU;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS56S0000000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DynamicDialogFragment extends BasePermissionDynamicFragment {
    public static IPushPermissionGuideData mPushGuideParams;
    public final String TAG = "DynamicDialogFragment";
    public ArrayList<BasePushDynamicData> pushGuideLayoutInfo;
    public static final C05PU Companion = new Object() { // from class: X.05PU
    };
    public static float renderScale = 1.0f;

    @Override // com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment
    public String getNotifyType() {
        return "dynamic_style";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/dynamic/DynamicDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DynamicDialogFragment";
    }

    private final void initStatic() {
        mPushGuideParams = getPushGuideParams();
    }

    private final void initData() {
        ArrayList<BasePushDynamicData> layoutInfo = this.pushGuideLayoutInfo;
        if (layoutInfo == null) {
            layoutInfo = getPushGuideParams().getLayoutInfo();
        }
        this.pushGuideLayoutInfo = layoutInfo;
        if (layoutInfo != null && layoutInfo.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(layoutInfo, new AComparatorS56S0000000_2(14));
        }
    }

    private final void setOutSideClickListener(RelativeLayout relativeLayout) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 4472));
    }

    @Override // com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initStatic();
        ArrayList<BasePushDynamicData> arrayList = this.pushGuideLayoutInfo;
        BasePushDynamicData basePushDynamicData = null;
        if (arrayList != null) {
            Iterator<BasePushDynamicData> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                BasePushDynamicData next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                BasePushDynamicData basePushDynamicData2 = next;
                if (Intrinsics.areEqual(basePushDynamicData2.getType(), "mask")) {
                    basePushDynamicData = basePushDynamicData2;
                }
            }
        }
        if (basePushDynamicData != null) {
            setStyle(1, R.style.__res_0x7f120658);
        } else {
            setStyle(1, R.style.__res_0x7f120656);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0178  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, androidx.appcompat.widget.AppCompatImageView, com.bytedance.dux.image.DuxImageView] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.widget.TextView, com.bytedance.dux.text.DuxTextView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView(android.widget.RelativeLayout r28) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment.initView(android.widget.RelativeLayout):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setPermissonDialogView((RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2c23, viewGroup, false));
        RelativeLayout permissonDialogView = getPermissonDialogView();
        if (permissonDialogView != null) {
            initView(permissonDialogView);
        }
        return getPermissonDialogView();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addViewInternal(android.widget.RelativeLayout r13, android.view.View r14, com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData r15) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment.addViewInternal(android.widget.RelativeLayout, android.view.View, com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData):void");
    }
}

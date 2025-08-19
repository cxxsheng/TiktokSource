package com.ss.android.ugc.aweme.im.sdk.chatprofile.ui;

import X.C1455505g6;
import X.C397450FbQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.like.bottom.InnerDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SelectValueBottomDialog extends BottomSheetDialogFragment {
    public static final C1455505g6 Companion = new C1455505g6();
    public Function1<? super Integer, Unit> callback;
    public List<C397450FbQ> groupMenuItemList;
    public int posInit;
    public int selectPos;
    public String titleString;

    public SelectValueBottomDialog() {
        this.titleString = "";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        List<C397450FbQ> list = this.groupMenuItemList;
        if (list != null) {
            list.clear();
        }
        this.callback = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public InnerDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(context, R.style.__res_0x7f1208cc, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int size;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgg);
        DuxPicker duxPicker = (DuxPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgh);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e);
        List<C397450FbQ> list = this.groupMenuItemList;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "";
        }
        if (StringExtKt.isNotNullOrEmpty(this.titleString)) {
            textView.setText(this.titleString);
        }
        if (size != 0) {
            List<C397450FbQ> list2 = this.groupMenuItemList;
            if (list2 != null) {
                int i2 = 0;
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C397450FbQ c397450FbQ = (C397450FbQ) obj;
                    if (c397450FbQ == null || (strLIZIZ = c397450FbQ.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    strArr[i2] = strLIZIZ;
                    i2 = i3;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hq2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(this, duxPicker, 700));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bz6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 2706));
            }
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            layoutParams.height = UExKt.LIZIZ(300);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            duxPicker.setVisibility(0);
            List<WheelView> entries = duxPicker.setEntries(ArraysKt___ArraysKt.toList(strArr));
            entries.get(0).setCurrentIndex(this.posInit);
            entries.get(0).setBackground(null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(entries.get(0), new View.OnTouchListener() { // from class: X.05g7
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    view2.getParent().getParent().requestDisallowInterceptTouchEvent(true);
                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18aa, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public SelectValueBottomDialog(List<? extends C397450FbQ> list, int i, Function1<? super Integer, Unit> function1, String str) {
        this();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            this.groupMenuItemList = arrayList;
            arrayList.addAll(list);
            this.posInit = i;
            this.callback = function1;
            this.titleString = str;
            return;
        }
        IMLog.LIZJ("the  groupMenus is null");
    }
}

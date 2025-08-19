package com.ss.android.ugc.aweme.lancet.pad;

import X.C0WQC;
import X.C2256571DDw;
import X.InterfaceC2256481DDn;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class PadLancet {
    public void dismiss() {
        Origin.callVoid();
        PadBusinessLegacyServiceImpl.LJIIJ().LJIIIIZZ(This.get());
    }

    public void onStart() {
        Origin.callVoid();
        PadBusinessLegacyServiceImpl.LJIIJ().LJI(This.get());
    }

    public void show() {
        Origin.callVoid();
        PadBusinessLegacyServiceImpl.LJIIJ().LIZ(This.get());
    }

    public static <V extends View> BottomSheetBehavior<V> from(V v) {
        try {
            return (BottomSheetBehavior) Origin.call();
        } catch (ClassCastException | IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.pad1.pad4", "f", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            ALog.e("PadLancet", "get BottomSheetBehavior error");
            return new BottomSheetBehavior<>();
        }
    }

    public static InterfaceC2256481DDn getPadDialogAdapter(Object obj) {
        if (obj instanceof InterfaceC2256481DDn) {
            return (InterfaceC2256481DDn) obj;
        }
        List<WeakReference<C0WQC>> listLJ = PadBusinessLegacyServiceImpl.LJIIJ().LJ();
        for (int i = 0; i < listLJ.size(); i++) {
            C0WQC c0wqc = listLJ.get(i).get();
            if (c0wqc != null && c0wqc.LIZIZ == obj) {
                return c0wqc.LIZ;
            }
        }
        return null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Origin.callVoid();
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind((Activity) This.get(), configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.pad1.pad4", "ocon22cha1", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public void onCreate(Bundle bundle) {
        Origin.callVoid();
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind((Activity) This.get(), ((Activity) This.get()).getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.pad1.pad4", "oc", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogLJIILJJIL;
        InterfaceC2256481DDn padDialogAdapter = getPadDialogAdapter(This.get());
        if (padDialogAdapter != null && PadCustomViewServiceImpl.LIZIZ().LJIIJJI(padDialogAdapter) && (dialogLJIILJJIL = PadCustomViewServiceImpl.LIZIZ().LJIILJJIL(padDialogAdapter, This.get())) != null) {
            return dialogLJIILJJIL;
        }
        return (Dialog) Origin.call();
    }

    public View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        InterfaceC2256481DDn padDialogAdapter = getPadDialogAdapter(This.get());
        if (padDialogAdapter != null) {
            C2256571DDw c2256571DDw = C2256571DDw.LIZIZ;
            if (c2256571DDw.LJIIJJI(padDialogAdapter)) {
                View viewLJIILIIL = c2256571DDw.LJIILIIL(i, view, layoutParams, padDialogAdapter, This.get());
                if (viewLJIILIIL == null) {
                    z = true;
                    viewLJIILIIL = (View) Origin.call();
                } else {
                    z = false;
                }
                return c2256571DDw.LJIIL(viewLJIILIIL, padDialogAdapter, z, This.get());
            }
        }
        return (View) Origin.call();
    }
}

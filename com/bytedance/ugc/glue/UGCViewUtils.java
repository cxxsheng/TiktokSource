package com.bytedance.ugc.glue;

import X.C20528515Ei;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes38.dex */
public final class UGCViewUtils {
    public static Activity getActivity(Context context) {
        C20528515Ei.LIZ().getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public static String getDiggText(int i) {
        C20528515Ei.LIZ().getClass();
        return String.valueOf(String.valueOf(i));
    }

    public static String getDisplayNum(String str) {
        C20528515Ei.LIZ().getClass();
        return String.valueOf(str);
    }

    public static FragmentActivity getFragmentActivity(View view) {
        Activity activity = getActivity(view);
        if (activity instanceof FragmentActivity) {
            return (FragmentActivity) activity;
        }
        return null;
    }

    public static String getDisplayNum(int i) {
        C20528515Ei c20528515EiLIZ = C20528515Ei.LIZ();
        String strValueOf = String.valueOf(i);
        c20528515EiLIZ.getClass();
        return String.valueOf(strValueOf);
    }

    public static Activity getActivity(View view) {
        C20528515Ei.LIZ().getClass();
        Activity activity = null;
        while (view != null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity == null) {
                    break;
                    break;
                }
                break;
            }
            activity = null;
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return activity;
    }
}

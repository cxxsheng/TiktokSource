package com.ss.android.ugc.aweme.services.external.ability;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes5.dex */
public interface IAVUtilsService {
    Dialog createCreativeProgressDialog(Activity activity, int i, String str);

    Dialog showCreativeDialog(Activity activity, int i, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2);

    boolean showToast(Activity activity, int i, long j, long j2);

    boolean validSDWritableWithLogger(String str);
}

package com.bytedance.ies.android.base.runtime.depend;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.ui.IAdHostStyleUIDepend", imports = {}))
/* loaded from: classes26.dex */
public final class DialogBuilder {
    public final DialogInterface.OnCancelListener cancelListener;
    public final boolean cancelOnTouchOutside;
    public final Context context;
    public final String message;
    public final String negativeBtnText;
    public final DialogInterface.OnClickListener negativeClickListener;
    public final String positiveBtnText;
    public final DialogInterface.OnClickListener positiveClickListener;
    public final String title;

    public final DialogBuilder copy(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DialogBuilder(context, str, str2, str3, onClickListener, str4, onClickListener2, onCancelListener, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogBuilder)) {
            return false;
        }
        DialogBuilder dialogBuilder = (DialogBuilder) obj;
        return Intrinsics.areEqual(this.context, dialogBuilder.context) && Intrinsics.areEqual(this.title, dialogBuilder.title) && Intrinsics.areEqual(this.message, dialogBuilder.message) && Intrinsics.areEqual(this.positiveBtnText, dialogBuilder.positiveBtnText) && Intrinsics.areEqual(this.positiveClickListener, dialogBuilder.positiveClickListener) && Intrinsics.areEqual(this.negativeBtnText, dialogBuilder.negativeBtnText) && Intrinsics.areEqual(this.negativeClickListener, dialogBuilder.negativeClickListener) && Intrinsics.areEqual(this.cancelListener, dialogBuilder.cancelListener) && this.cancelOnTouchOutside == dialogBuilder.cancelOnTouchOutside;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.positiveBtnText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener = this.positiveClickListener;
        int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        String str4 = this.negativeBtnText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener2 = this.negativeClickListener;
        int iHashCode7 = (iHashCode6 + (onClickListener2 == null ? 0 : onClickListener2.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.cancelListener;
        int iHashCode8 = (iHashCode7 + (onCancelListener != null ? onCancelListener.hashCode() : 0)) * 31;
        boolean z = this.cancelOnTouchOutside;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode8 + i;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogBuilder(context=");
        sb.append(this.context);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", positiveBtnText=");
        sb.append(this.positiveBtnText);
        sb.append(", positiveClickListener=");
        sb.append(this.positiveClickListener);
        sb.append(", negativeBtnText=");
        sb.append(this.negativeBtnText);
        sb.append(", negativeClickListener=");
        sb.append(this.negativeClickListener);
        sb.append(", cancelListener=");
        sb.append(this.cancelListener);
        sb.append(", cancelOnTouchOutside=");
        sb.append(this.cancelOnTouchOutside);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DialogInterface.OnCancelListener getCancelListener() {
        return this.cancelListener;
    }

    public final boolean getCancelOnTouchOutside() {
        return this.cancelOnTouchOutside;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final DialogInterface.OnClickListener getNegativeClickListener() {
        return this.negativeClickListener;
    }

    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    public final DialogInterface.OnClickListener getPositiveClickListener() {
        return this.positiveClickListener;
    }

    public final String getTitle() {
        return this.title;
    }

    public DialogBuilder(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.title = str;
        this.message = str2;
        this.positiveBtnText = str3;
        this.positiveClickListener = onClickListener;
        this.negativeBtnText = str4;
        this.negativeClickListener = onClickListener2;
        this.cancelListener = onCancelListener;
        this.cancelOnTouchOutside = z;
    }
}

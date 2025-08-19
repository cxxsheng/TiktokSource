package com.ss.android.ugc.aweme.common;

import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class PropReplaceServiceImpl implements IPropReplaceService {
    public static volatile PropReplaceServiceImpl LIZ;

    public static PropReplaceServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PropReplaceServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PropReplaceServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public final boolean isExperimentEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public final String replace(String str) {
        if (str == null) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace$default(str, "道具", "特效", false, 4, (Object) null);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public final void replace(View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        String string = textView.getText().toString();
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "道具", false, 2, (Object) null)) {
            textView.setText(StringsKt__StringsJVMKt.replace$default(string, "道具", "特效", false, 4, (Object) null));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public final void replace(View view, int i) {
        if (view != null) {
            String string = view.getContext().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "道具", false, 2, (Object) null)) {
                ((TextView) view).setText(StringsKt__StringsJVMKt.replace$default(string, "道具", "特效", false, 4, (Object) null));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IPropReplaceService
    public final void replace(View view, String str) {
        if (view != null && str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "道具", false, 2, (Object) null)) {
            ((TextView) view).setText(StringsKt__StringsJVMKt.replace$default(str, "道具", "特效", false, 4, (Object) null));
        }
    }
}

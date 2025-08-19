package com.ss.android.ugc.aweme.im.sdk.feed.util;

import X.C1754200vdn;
import X.C1849620y7h;
import X.C427210GiK;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SocialNetworkCreateGroupDebugDialog extends BaseBottomDialogFragment {
    public static final C1754200vdn Companion = new Object() { // from class: X.0vdn
    };
    public EditText contentTv;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c7f;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lty);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.contentTv = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        StringBuilder sb = new StringBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1849620y7h c1849620y7h = C1849620y7h.LIZ;
        long j = 1000;
        if (jCurrentTimeMillis < C1849620y7h.LIZLLL() * j) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("退场期间, 下次展示时间： ");
            sb2.append(C427210GiK.LIZ(C1849620y7h.LIZLLL() * j));
            sb.append(StringBuilderCache.release(sb2));
            sb.append("\n");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("当前展示关系组uid: ");
        Bundle arguments = getArguments();
        EditText editText = null;
        if (arguments != null) {
            string = arguments.getString("uid_first");
        } else {
            string = null;
        }
        sb3.append(string);
        sb3.append(",  ");
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("uid_second");
        } else {
            string2 = null;
        }
        sb3.append(string2);
        sb3.append(" \n");
        sb.append(StringBuilderCache.release(sb3));
        sb.append("当前所有推荐关系组信息：\n");
        sb.append(GsonUtil.LJIIL(C1849620y7h.LIZJ));
        EditText editText2 = this.contentTv;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
        } else {
            editText = editText2;
        }
        editText.setText(sb.toString());
    }
}

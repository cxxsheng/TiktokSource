package com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

@Deprecated(message = "已废弃")
/* loaded from: classes45.dex */
public final class CommentAnimManager {
    public final int LIZ;
    public final int LIZIZ;
    public final List<View> LIZJ;
    public final Lazy LIZLLL;

    public CommentAnimManager(Context context) {
        context = context == null ? AppContextManager.INSTANCE.getApplicationContext() : context;
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06080d);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.SDQuaternary);
        this.LIZJ = new ArrayList();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 164));
    }
}

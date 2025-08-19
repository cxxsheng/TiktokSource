package com.ss.android.ugc.aweme.comment.viewmodel;

import X.C1041280d5v;
import X.C1042790d8M;
import X.C1053070dOw;
import X.C2278208pV;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentColorViewModel extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(222));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(227));

    public final boolean Zk1() {
        return C1041280d5v.LIZLLL(Yk1());
    }

    public final boolean al1() {
        return C1041280d5v.LJFF(Yk1());
    }

    public final CommentColorMode Yk1() {
        CommentColorMode commentColorMode = (CommentColorMode) ((LiveData) this.a.getValue()).getValue();
        if (commentColorMode == null) {
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorMode;
    }

    public final void cl1(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == CommentColorMode.MODE_LIGHT_OR_DARK) {
            mode = C1041280d5v.LIZJ();
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ((LiveData) this.a.getValue()).setValue(mode);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setColorMode: ");
            sb.append(mode);
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
            commentLoggerBuilderLIZIZ.LJ("CommentColorViewModel", "setColorMode");
            commentLoggerBuilderLIZIZ.LIZLLL();
            return;
        }
        throw new RuntimeException("set comment color mode need in main thread!!");
    }

    public final void bl1(LifecycleOwner lifecycleOwner, C1042790d8M c1042790d8M) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ((LiveData) this.a.getValue()).observe(lifecycleOwner, new C2278208pV(new ALambdaS908S0100000_24(c1042790d8M, 313)));
    }
}

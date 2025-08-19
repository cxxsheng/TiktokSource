package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug;

import X.C052Q;
import X.C1317390kHG;
import X.C1317500kHR;
import X.C1CRI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.AntiAddictionDebugActivity;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DebugFragmentV2 extends Fragment implements SceneInterface {
    public final AntiAddictionDebugActivity.Type c;
    public final Lazy d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/debug/DebugFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DebugFragmentV2";
    }

    public DebugFragmentV2(AntiAddictionDebugActivity.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.c = type;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 142));
    }

    public static String uV(C1317500kHR c1317500kHR) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1317390kHG.LIZIZ(c1317500kHR, TimeUnit.MINUTES));
        sb.append("mins, 疲劳度:");
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(C1317390kHG.LIZ(c1317500kHR))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        AntiAddictionDebugActivity.Type type = this.c;
        if (type == AntiAddictionDebugActivity.Type.TeenMode) {
            ViewGroup viewGroup2 = (ViewGroup) this.d.getValue();
            if (viewGroup2 != null) {
                viewGroup2.addView(C052Q.LIZIZ(C052Q.LIZ, context, "青模", "青模面板", null, 8));
                return;
            }
            return;
        }
        if (type != AntiAddictionDebugActivity.Type.AntiAddiction || (viewGroup = (ViewGroup) this.d.getValue()) == null) {
            return;
        }
        C052Q c052q = C052Q.LIZ;
        viewGroup.addView(C052Q.LIZIZ(c052q, context, "重启App", null, new ACListenerS40S0100000_2(context, 1732), 4));
        viewGroup.addView(C052Q.LIZ(c052q, context, "防沉迷分段使用情况", new ALambdaS859S0100000_28(this, 143)));
        viewGroup.addView(C052Q.LIZ(c052q, context, "使用sessions", AFLambdaS326S0000000_28.get$arr$(143)));
        CommonItemView commonItemViewLIZIZ = C052Q.LIZIZ(c052q, context, null, null, null, 14);
        C1CRI.LIZ(commonItemViewLIZIZ, "KEY_DISABLE_BOOT_AVOID", "关闭防沉迷启动避让");
        viewGroup.addView(commonItemViewLIZIZ);
        CommonItemView commonItemViewLIZIZ2 = C052Q.LIZIZ(c052q, context, null, null, null, 14);
        C1CRI.LIZ(commonItemViewLIZIZ2, "KEY_DISABLE_FREQ_AVOID", "关闭防沉迷提醒间避让");
        viewGroup.addView(commonItemViewLIZIZ2);
        CommonItemView commonItemViewLIZIZ3 = C052Q.LIZIZ(c052q, context, null, null, null, 14);
        C1CRI.LIZ(commonItemViewLIZIZ3, "KEY_DISABLE_RELIEVE_VIDEO_AVOID", "关闭防沉迷提醒视频避让");
        viewGroup.addView(commonItemViewLIZIZ3);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd E HH:mm:ss", Locale.CHINESE);
        viewGroup.addView(C052Q.LIZ(c052q, context, "提醒视频展示记录", new ALambdaS859S0100000_28(simpleDateFormat, 144)));
        viewGroup.addView(C052Q.LIZ(c052q, context, "弱提醒视频展示记录", new ALambdaS859S0100000_28(simpleDateFormat, 145)));
        viewGroup.addView(C052Q.LIZ(c052q, context, "Toast提醒展示记录", new ALambdaS859S0100000_28(simpleDateFormat, 146)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a45, viewGroup, false);
    }
}

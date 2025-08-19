package com.ss.android.ugc.aweme.mix.refactor.detail;

import X.C1230970i1s;
import X.C1694890u68;
import X.C1699630uDm;
import X.C1699660uDp;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.download.CompilationDownloadActivity;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final /* synthetic */ class CompilationDetailFragmentV2$bindMixInfo$1 extends FunctionReferenceImpl implements Function1<Context, Unit> {
    public CompilationDetailFragmentV2$bindMixInfo$1(Object obj) {
        super(1, obj, CompilationDetailFragmentV2.class, "openDownloadPage", "openDownloadPage(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Context context) {
        invoke2(context);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0) {
        MixStruct mixStructLIZ;
        Aweme second;
        CompilationFlow compilationFlowLIZ;
        C1699630uDm c1699630uDmFl1;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final CompilationDetailFragmentV2 compilationDetailFragmentV2 = (CompilationDetailFragmentV2) this.receiver;
        FragmentActivity activity = compilationDetailFragmentV2.getActivity();
        if (activity != null) {
            Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
            C1230970i1s.LIZ(activity, CompilationDownloadActivity.class);
        }
        C1699660uDp c1699660uDp = compilationDetailFragmentV2.z;
        Aweme second2 = null;
        if (c1699660uDp != null && (compilationFlowLIZ = c1699660uDp.LIZ()) != null && (c1699630uDmFl1 = compilationFlowLIZ.Fl1()) != null) {
            mixStructLIZ = c1699630uDmFl1.LIZ();
        } else {
            mixStructLIZ = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(p0, "//compilation/download");
        smartRouteBuildRoute.withParam("mix_info", (Serializable) mixStructLIZ);
        smartRouteBuildRoute.withParam("previous_page", "compilation_detail");
        Pair<? extends Source, ? extends Aweme> value = compilationDetailFragmentV2.uV().d.getValue();
        if (value != null) {
            second = value.getSecond();
        } else {
            second = null;
        }
        smartRouteBuildRoute.withParam("just_watched_episode", C1694890u68.LJFF(second));
        Pair<? extends Source, ? extends Aweme> value2 = compilationDetailFragmentV2.uV().d.getValue();
        if (value2 != null) {
            second2 = value2.getSecond();
        }
        smartRouteBuildRoute.withParam("latest_watched_episode", C1694890u68.LJFF(second2));
        smartRouteBuildRoute.open(1, new OnActivityResultCallback() { // from class: X.0uDz
            @Override // com.bytedance.router.OnActivityResultCallback
            public final void onActivityResult(int i, int i2, Intent intent) {
                Context context;
                if (i2 == 1 && (context = compilationDetailFragmentV2.getContext()) != null) {
                    DownLoadUtils.LJIIIZ(DownLoadUtils.LIZ, context, "compilation_download", null, 60);
                }
            }
        });
    }
}

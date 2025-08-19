package com.ss.android.ugc.aweme.tools.infini.mob.copytask;

import X.AbstractC748810TIu;
import X.C0R66;
import X.C694510R5y;
import X.InterfaceC756950Tfu;
import Y.AObjectS287S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask.GeneralInfiniClipsCopyTask;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public final class CopyShootClipsToDraftTask {
    public final LifecycleOwner LIZ;
    public final CreationData LIZIZ;
    public final InterfaceC756950Tfu LIZJ;
    public final MutableLiveData<AbstractC748810TIu> LIZLLL;
    public Job LJ;
    public GeneralInfiniClipsCopyTask LJFF;

    public final Job LIZ() {
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CopyShootClipsToDraftTask$runJob$1(this, null), 2, null);
        this.LJ = jobLaunch$default;
        return jobLaunch$default;
    }

    public CopyShootClipsToDraftTask(FragmentActivity activity, LifecycleOwner lifecycleOwner, CreationData creationData, InterfaceC756950Tfu project, MutableLiveData<AbstractC748810TIu> copyStatusResult, C694510R5y<Unit> replaceEvent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(copyStatusResult, "copyStatusResult");
        Intrinsics.checkNotNullParameter(replaceEvent, "replaceEvent");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = creationData;
        this.LIZJ = project;
        this.LIZLLL = copyStatusResult;
        replaceEvent.observe(C0R66.LJII(lifecycleOwner, activity, true), new AObjectS287S0100000_17(this, 104));
    }
}

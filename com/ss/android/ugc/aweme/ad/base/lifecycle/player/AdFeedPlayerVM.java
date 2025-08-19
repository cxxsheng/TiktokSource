package com.ss.android.ugc.aweme.ad.base.lifecycle.player;

import X.C01LG;
import X.C01O0;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C18RZ;
import X.C18UZ;
import X.C2133008Hd;
import X.C501040Je7;
import X.C951810alc;
import X.InterfaceC21325918Ra;
import com.ss.android.ugc.aweme.ad.base.settings.FeedComponentSchedulerExp;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdFeedPlayerVM extends QViewModel {
    public int B;
    public C18UZ C;
    public final C1673830tYA<String> a = new C1673830tYA<>("onBufferingStart");
    public final C1673830tYA<String> b = new C1673830tYA<>("onBufferingEnd");
    public final C1673830tYA<String> c = new C1673830tYA<>("originRenderFirstFrame");
    public final C1673830tYA<String> d = new C1673830tYA<>("onRenderFirstFrame");
    public final C1673830tYA<String> e = new C1673830tYA<>("onPlaying");
    public final C1673830tYA<String> f = new C1673830tYA<>("onResumePlay");
    public final C1673830tYA<String> g = new C1673830tYA<>("onPausePlay");
    public final C1673830tYA<C1674810tZk> h = new C1673830tYA<>("onPlayProgressChanged");
    public final C1673830tYA<C951810alc> i = new C1673830tYA<>("onPlayComplete");
    public final C1673830tYA<String> j = new C1673830tYA<>("onPlayCompleteFirstTime");
    public final C1673830tYA<C01O0> k = new C1673830tYA<>("onPlayFailed");
    public final C1673830tYA<Boolean> l = new C1673830tYA<>("onSeekBarDrag");

    /* renamed from: m, reason: collision with root package name */
    public final C1673830tYA<String> f8460m = new C1673830tYA<>("playVideo");
    public final C1673830tYA<String> n = new C1673830tYA<>("pauseVideo");
    public final C1673830tYA<String> o = new C1673830tYA<>("resumeVideo");
    public final C1673830tYA<C01LG> p = new C1673830tYA<>("seekToPosition");
    public final C1673830tYA<String> q = new C1673830tYA<>("muteVideo");
    public final C1673830tYA<String> r = new C1673830tYA<>("unMuteVideo");
    public final C1673830tYA<String> s = new C1673830tYA<>("onSlidesRenderFirstFrame");

    /* renamed from: t, reason: collision with root package name */
    public final C1673830tYA<Integer> f8461t = new C1673830tYA<>("onSlidesVideoPlayStart");
    public final C1673830tYA<Integer> u = new C1673830tYA<>("onSlidesVideoPlayComplete");
    public final C1673830tYA<InterfaceC21325918Ra> v = new C1673830tYA<>("adFeedComponentShowSchedulerDesc");
    public final C1673830tYA<Pair<Integer, Long>> w = new C1673830tYA<>("onSlidesVideoPlayProgress");
    public final C1673830tYA<C2133008Hd> x = new C1673830tYA<>("adVideoSpeed");
    public final QLiveData<Pair<Float, Float>> y = new QLiveData<>();
    public final QLiveData<Float> z = new QLiveData<>();
    public final QLiveData<Boolean> A = new QLiveData<>();

    public final C1674810tZk Zk1(String str) {
        C18UZ c18uz = this.C;
        if (c18uz != null) {
            return c18uz.Y0(str);
        }
        return null;
    }

    public final void Yk1(C501040Je7 taskInfo, boolean z) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if (z && FeedComponentSchedulerExp.LIZ()) {
            this.v.setValue(new C18RZ(new ALambdaS843S0100000_12(taskInfo, 38), new ALambdaS896S0100000_12(taskInfo, 94)));
            return;
        }
        C18UZ c18uz = this.C;
        if (c18uz != null) {
            c18uz.c1(taskInfo);
        }
    }
}

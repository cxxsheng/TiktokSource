package com.ss.android.ugc.aweme.familiar.presenter;

import X.C500310Jcw;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class AvatarStoryPublishClickPresenter {
    public final String LIZ;
    public final Lazy LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public AvatarStoryPublishClickPresenter(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = shootWay;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(141));
    }

    public static void LIZ(long j, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("duration", j);
        eventMapBuilder.appendParam("type", "profile_photo");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter", "com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter", "mobDuration", "(Ljava/lang/String;J)V", "0");
    }

    public final void LIZIZ(final FragmentActivity activity, final String str, final Bitmap originAvatar, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(originAvatar, "originAvatar");
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            iExternalService.asyncService(this.LIZ, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$publishAsync$1$1
                public final /* synthetic */ boolean LIZLLL = false;

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                    FragmentActivity fragmentActivity = activity;
                    String str2 = str;
                    boolean z2 = this.LIZLLL;
                    Bitmap bitmap = originAvatar;
                    AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = this;
                    C500310Jcw.LIZ(bitmap, fragmentActivity, str2, z2, true, new ALambdaS44S1300000_12(iVideoComposerServiceVideoComposerService, fragmentActivity, str2, avatarStoryPublishClickPresenter, 10), avatarStoryPublishClickPresenter.LIZ, z, false);
                }
            });
        }
    }
}

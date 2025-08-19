package com.ss.android.ugc.aweme.album;

import X.C527990KgU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.api.IMomentAlbumLauncher;
import com.bytedance.alligator.tools.now.camera.api.MomentAlbumLauncherConfig;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MomentAlbumLauncher implements IMomentAlbumLauncher, IFlowResultCallback {
    public FragmentActivity a;
    public IComposerService b;
    public MomentAlbumLauncherConfig c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final String getCallbackTag() {
        return "moment_calendar_callback_tag";
    }

    @Override // com.bytedance.alligator.tools.now.camera.api.IMomentAlbumLauncher
    public final void openAlbum(FragmentActivity activity, MomentAlbumLauncherConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        activity.getLifecycle().addObserver(new C527990KgU(this));
        this.c = config;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(this, activity, config, 11)).onFailure(AFLambdaS365S0000000_12.get$arr$(138));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        String shootWay;
        IMAlbumFlowResult iMAlbumFlowResult;
        List<AlbumFlowItem> result;
        AlbumFlowItem albumFlowItem;
        String uri;
        MomentAlbumLauncherConfig momentAlbumLauncherConfig;
        Function1<String, Unit> onPhotoSelected;
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        MomentAlbumLauncherConfig momentAlbumLauncherConfig2 = this.c;
        FragmentActivity fragmentActivity = null;
        if (momentAlbumLauncherConfig2 != null) {
            shootWay = momentAlbumLauncherConfig2.getShootWay();
        } else {
            shootWay = null;
        }
        if (Intrinsics.areEqual(str, shootWay) && flowPage == FlowPage.ALBUM) {
            if (Intrinsics.areEqual(actionTag, "SingleFileFlowControlNextService")) {
                if ((iFlowResult instanceof IMAlbumFlowResult) && (iMAlbumFlowResult = (IMAlbumFlowResult) iFlowResult) != null && (result = iMAlbumFlowResult.getResult()) != null && (albumFlowItem = (AlbumFlowItem) CollectionsKt___CollectionsKt.firstOrNull((List) result)) != null && (uri = albumFlowItem.getUri()) != null && uri.length() > 0 && (momentAlbumLauncherConfig = this.c) != null && (onPhotoSelected = momentAlbumLauncherConfig.getOnPhotoSelected()) != null) {
                    onPhotoSelected.invoke(uri);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(actionTag, "AlbumEmptyInitFlowControl")) {
                return;
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            }
            this.a = fragmentActivity;
            if (fragmentActivity == null) {
                return;
            }
            fragmentActivity.getLifecycle().addObserver(new C527990KgU(this));
        }
    }
}

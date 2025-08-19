package com.ss.android.ugc.aweme.social.relation.avatar.composer;

import X.C1066003zT;
import X.C536370Ku0;
import X.C536390Ku2;
import X.C536420Ku5;
import X.C539720KzP;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AvatarFileAlbumChooser extends BaseCameraComposerLauncher implements IFlowResultCallback {
    public final LifecycleOwner i;
    public final C536420Ku5 j;
    public Disposable k;

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher
    public final IFlowResultCallback LIZ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final String getCallbackTag() {
        return "AvatarFileAlbumChooser";
    }

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher
    public final void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        super.LIZLLL(scene);
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarFileAlbumChooser(LifecycleOwner lifecycleOwner, C536420Ku5 mobParam) {
        super(lifecycleOwner, "AvatarFileAlbumChooser", "AvatarFileAlbumChooser");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.i = lifecycleOwner;
        this.j = mobParam;
    }

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher
    public final void LIZIZ(Activity context, IComposerService composerService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(composerService, "composerService");
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = C1066003zT.LIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(this, 877), 96), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(798), 96));
        Creation creation = CreationDslKt.creation(AFLambdaS365S0000000_12.get$arr$(797));
        AlbumComposer album = creation.getAlbum();
        if (album == null) {
            album = new AlbumComposer(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        IComposerService.DefaultImpls.startAlbum$default(composerService, context, album, new EditComposerCompat(), creation.getPublish(), creation.getBizData(), creation.getFeatureConfig(), creation.getFlowConfig(), null, 128, null);
        C536420Ku5 c536420Ku5 = this.j;
        C539720KzP.LIZIZ(c536420Ku5.LIZ, c536420Ku5.LIZIZ, "to_album");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        IMAlbumFlowResult iMAlbumFlowResult;
        List<AlbumFlowItem> result;
        AlbumFlowItem albumFlowItem;
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("albumLauncher onResult, flowPage=");
        sb.append(flowPage);
        sb.append(", actionTag=");
        sb.append(actionTag);
        sb.append(", success=");
        sb.append(z);
        LIZJ(StringBuilderCache.release(sb));
        if (flowPage == FlowPage.ALBUM) {
            FragmentActivity fragmentActivity = null;
            uri = null;
            uri = null;
            uri = null;
            String uri = null;
            if (Intrinsics.areEqual(actionTag, "SingleFileFlowControlNextService")) {
                if ((iFlowResult instanceof IMAlbumFlowResult) && (iMAlbumFlowResult = (IMAlbumFlowResult) iFlowResult) != null && (result = iMAlbumFlowResult.getResult()) != null && (albumFlowItem = (AlbumFlowItem) CollectionsKt___CollectionsKt.firstOrNull((List) result)) != null) {
                    uri = albumFlowItem.getUri();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FlowPage.ALBUM, photoUri:");
                sb2.append(uri);
                C536390Ku2.LIZ(StringBuilderCache.release(sb2));
                if (uri != null && uri.length() != 0) {
                    C536370Ku0 c536370Ku0 = new C536370Ku0(0, 0, "", uri);
                    Function1<? super C536370Ku0, Unit> function1 = this.d;
                    if (function1 != null) {
                        function1.invoke(c536370Ku0);
                        return;
                    }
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
            LJ(fragmentActivity);
        }
    }
}

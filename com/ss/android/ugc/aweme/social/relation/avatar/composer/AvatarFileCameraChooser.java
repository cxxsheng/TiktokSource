package com.ss.android.ugc.aweme.social.relation.avatar.composer;

import X.C1921080zyx;
import X.C536370Ku0;
import X.C536390Ku2;
import X.C536420Ku5;
import X.C539720KzP;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.experiment.DefaultAvatarSetOptSettings;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AvatarFileCameraChooser extends BaseCameraComposerLauncher implements IFlowResultCallback {
    public final LifecycleOwner i;
    public final C536420Ku5 j;
    public final boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12714m;

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher
    public final IFlowResultCallback LIZ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final String getCallbackTag() {
        return "AvatarFileCameraChooser";
    }

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.social.relation.avatar.composer.BaseCameraComposerLauncher
    public final void LIZIZ(Activity context, IComposerService composerService) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(composerService, "composerService");
        Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12((C1921080zyx) DefaultAvatarSetOptSettings.LIZIZ.getValue(), this, 305));
        CameraComposer camera = creation.getCamera();
        if (camera == null) {
            camera = new CameraComposer(null, null, null, null, null, null, null, null);
        }
        IComposerService.DefaultImpls.startCamera$default(composerService, context, camera, new EditComposerCompat(), creation.getPublish(), creation.getBizData(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
        if (this.f12714m) {
            if (this.l == 0) {
                str = "album_page";
            } else {
                str = this.j.LIZIZ;
            }
            C539720KzP.LIZIZ(this.j.LIZ, str, "to_shoot");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarFileCameraChooser(LifecycleOwner lifecycleOwner, C536420Ku5 mobParam, boolean z, int i) {
        super(lifecycleOwner, "AvatarFileCameraChooser", "AvatarFileCameraChooser");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.i = lifecycleOwner;
        this.j = mobParam;
        this.k = z;
        this.l = i;
        this.f12714m = true;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        IMAlbumFlowResult iMAlbumFlowResult;
        List<AlbumFlowItem> result;
        AlbumFlowItem albumFlowItem;
        RecordPhotoResult recordPhotoResult;
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cameraLauncher onResult, flowPage=");
        sb.append(flowPage);
        sb.append(", actionTag=");
        sb.append(actionTag);
        sb.append(", success=");
        sb.append(z);
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
        FragmentActivity fragmentActivity = null;
        String localPath = null;
        uri = null;
        uri = null;
        uri = null;
        String uri = null;
        if (flowPage == FlowPage.CAMERA) {
            if (Intrinsics.areEqual(actionTag, "RecordPhotoFlowConfig")) {
                if (iFlowResult instanceof RecordPhotoResult) {
                    recordPhotoResult = (RecordPhotoResult) iFlowResult;
                } else {
                    recordPhotoResult = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FlowPage.CAMERA, localPath:");
                if (recordPhotoResult != null) {
                    localPath = recordPhotoResult.getLocalPath();
                }
                sb2.append(localPath);
                C536390Ku2.LIZ(StringBuilderCache.release(sb2));
                if (recordPhotoResult != null) {
                    C536370Ku0 c536370Ku0 = new C536370Ku0(this.l, 1, recordPhotoResult.getLocalPath(), "");
                    String secureFramePath = recordPhotoResult.getSecureFramePath();
                    Intrinsics.checkNotNullParameter(secureFramePath, "<set-?>");
                    c536370Ku0.LJ = secureFramePath;
                    Function1<? super C536370Ku0, Unit> function1 = this.d;
                    if (function1 != null) {
                        function1.invoke(c536370Ku0);
                    }
                }
                LIZLLL("camera_take_photo");
                return;
            }
            if (!Intrinsics.areEqual(actionTag, "RecordBackFlowControl")) {
                return;
            }
            LIZLLL("camera_back_flow");
            return;
        }
        if (flowPage != FlowPage.ALBUM || !this.k) {
            return;
        }
        if (Intrinsics.areEqual(actionTag, "SingleFileFlowControlNextService")) {
            if ((iFlowResult instanceof IMAlbumFlowResult) && (iMAlbumFlowResult = (IMAlbumFlowResult) iFlowResult) != null && (result = iMAlbumFlowResult.getResult()) != null && (albumFlowItem = (AlbumFlowItem) CollectionsKt___CollectionsKt.firstOrNull((List) result)) != null) {
                uri = albumFlowItem.getUri();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cameraLauncher -> album, ");
            sb3.append(z);
            sb3.append(' ');
            sb3.append(uri);
            C536390Ku2.LIZ(StringBuilderCache.release(sb3));
            if (uri == null || uri.length() == 0) {
                return;
            }
            C536370Ku0 c536370Ku02 = new C536370Ku0(this.l, 0, "", uri);
            Function1<? super C536370Ku0, Unit> function12 = this.d;
            if (function12 == null) {
                return;
            }
            function12.invoke(c536370Ku02);
            return;
        }
        if (!Intrinsics.areEqual(actionTag, "AlbumEmptyInitFlowControl")) {
            return;
        }
        C539720KzP.LIZIZ(this.j.LIZ, "shoot", "to_album");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        }
        LJ(fragmentActivity);
    }
}

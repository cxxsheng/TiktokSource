package com.ss.android.ugc.aweme.album.flow.common;

import X.C042H;
import X.C1041603vX;
import Y.ACListenerS6S0400000_9;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ImageSearchFlowControlUIAlbum implements IFlowControlUIAlbum {
    public final ShortVideoContext LIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "ImageSearchFlowControlUIAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
    }

    public ImageSearchFlowControlUIAlbum(ShortVideoContext shortVideoContext) {
        this.LIZ = shortVideoContext;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C042H(context);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1041603vX(context);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        Creation creation;
        Intrinsics.checkNotNullParameter(context, "context");
        ShortVideoContext shortVideoContext = this.LIZ;
        if (shortVideoContext != null) {
            creation = shortVideoContext.U6;
        } else {
            creation = null;
        }
        SmartImageView smartImageView = new SmartImageView(context);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080d24);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS6S0400000_9(smartImageView, context, creation, this, 0));
        return smartImageView;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }
}

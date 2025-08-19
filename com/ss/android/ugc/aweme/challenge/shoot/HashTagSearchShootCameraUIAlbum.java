package com.ss.android.ugc.aweme.challenge.shoot;

import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import java.lang.ref.Reference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HashTagSearchShootCameraUIAlbum implements IFlowControlUIAlbum {
    public final Reference<Activity> LIZ;
    public final Creation LIZIZ;
    public final LazySuspend<ShootAlbumCallback> LIZJ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "HashTagSearchShootCameraUIAlbum";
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

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1525, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ni2);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SmartImageView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (smartImageView != null) {
            CoroutinesUtilsKt.LJIIJJI(new HashTagSearchShootCameraUIAlbum$onViewCreated$1(this, smartImageView, null));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS18S0200000_4(viewInflate, this, 94));
        }
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }

    public HashTagSearchShootCameraUIAlbum(Reference<Activity> activity, Creation outCreation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outCreation, "outCreation");
        this.LIZ = activity;
        this.LIZIZ = outCreation;
        this.LIZJ = new LazySuspend<>(new HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1(this, null));
    }
}

package com.ss.android.ugc.aweme.album.flow;

import X.C0QPE;
import X.InterfaceC672920QKx;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumEditModeFlowControlUIAlbum implements IFlowControlUIAlbum, C0QPE {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final AvAlbumModel LIZJ;
    public final ShortVideoContext LIZLLL;
    public final ArrayList<MediaModel> LJ;
    public final ChooseMediaViewModel LJFF;
    public AlbumEditModeUIAlbumPreview LJI;
    public AlbumEditModeUIAlbumBottom LJII;
    public InterfaceC672920QKx LJIIIIZZ;
    public final Function1<Long, Unit> LJIIIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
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
        return "AlbumEditModeFlowControlUIAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
    }

    @Override // X.C0QPE
    public final void LIZ(InterfaceC672920QKx interfaceC672920QKx) {
        this.LJIIIIZZ = interfaceC672920QKx;
        AlbumEditModeUIAlbumPreview albumEditModeUIAlbumPreview = this.LJI;
        if (albumEditModeUIAlbumPreview != null) {
            albumEditModeUIAlbumPreview.setController(interfaceC672920QKx);
        }
        AlbumEditModeUIAlbumBottom albumEditModeUIAlbumBottom = this.LJII;
        if (albumEditModeUIAlbumBottom != null) {
            albumEditModeUIAlbumBottom.setController(interfaceC672920QKx);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlbumEditModeUIAlbumBottom albumEditModeUIAlbumBottom = new AlbumEditModeUIAlbumBottom(this.LIZ, this.LIZJ, this.LIZLLL, this.LJFF, this.LJIIIZ);
        this.LJII = albumEditModeUIAlbumBottom;
        albumEditModeUIAlbumBottom.setController(this.LJIIIIZZ);
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlbumEditModeUIAlbumPreview albumEditModeUIAlbumPreview = new AlbumEditModeUIAlbumPreview(this.LIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJIIIZ);
        this.LJI = albumEditModeUIAlbumPreview;
        albumEditModeUIAlbumPreview.setController(this.LJIIIIZZ);
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }

    public AlbumEditModeFlowControlUIAlbum(FragmentActivity activity, LifecycleOwner lifecycleOwner, AvAlbumModel avAlbumModel, ShortVideoContext shortVideoContext, ArrayList<MediaModel> selectMediaModel, ChooseMediaViewModel chooseMediaViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(selectMediaModel, "selectMediaModel");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = avAlbumModel;
        this.LIZLLL = shortVideoContext;
        this.LJ = selectMediaModel;
        this.LJFF = chooseMediaViewModel;
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0JlJ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().unRegisterFlowControlCallback("AlbumEditModeUIAlbumPreview.CallbackTag");
            }
        });
        this.LJIIIZ = new ALambdaS900S0100000_16(this, 118);
    }
}

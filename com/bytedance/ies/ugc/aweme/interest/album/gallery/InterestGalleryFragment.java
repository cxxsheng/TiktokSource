package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import X.C0NQ7;
import X.C1360905Ee;
import X.C565400Lzj;
import X.C847680X7b;
import X.InterfaceC2159108Re;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS141S0201000_13;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class InterestGalleryFragment extends InterestBaseFragment implements InterfaceC2159108Re {
    public C847680X7b k;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 55));
    public final Lazy h = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(InterestAlbumViewModel.class), new ALambdaS838S0100000_7((Fragment) this, 1047), null);
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 54));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 53));

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/interest/album/gallery/InterestGalleryFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InterestGalleryFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.g.getValue();
    }

    public final InterestAlbumViewModel vV() {
        return (InterestAlbumViewModel) this.h.getValue();
    }

    public final RecyclerView getRecyclerView() {
        View view = getView();
        if (view != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l46);
        }
        return null;
    }

    @Override // X.InterfaceC2159108Re
    public final void cs(MediaInfo mediaInfo) {
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_activity_click_save", C1360905Ee.LIZ, "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "mobAlbumDownloadClick", "()V", "0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestGalleryFragment$onDownloadClick$1(mediaInfo, this, null), 3, null);
    }

    @Override // X.InterfaceC2159108Re
    public final void TH(MediaInfo mediaInfo, int i) {
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
        duxAlertDialogBuilder.title("确认删除照片");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f111e60, new ALambdaS141S0201000_13(this, mediaInfo, i, 0));
        duxAlertDialogBuilder.show();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_activity_click_delete", C1360905Ee.LIZ, "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "mobAlbumDeleteClick", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0X7b, androidx.recyclerview.widget.RecyclerView$Adapter, com.bytedance.ies.ezlist.adapter.EzListAdapter, com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterestAlbumViewModel interestAlbumViewModelVV = vV();
        String albumId = (String) this.c.getValue();
        String activityId = getActivityId();
        RecyclerView recyclerView = getRecyclerView();
        interestAlbumViewModelVV.getClass();
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        interestAlbumViewModelVV.j = albumId;
        interestAlbumViewModelVV.k = activityId;
        interestAlbumViewModelVV.l = recyclerView;
        ?? r5 = new EzListAdapter<Long, C565400Lzj>(this) { // from class: X.0X7b
            {
                EzListConfig ezListConfig = new EzListConfig(new C847730X7g(6), null, C305560Brb.class, null, null, null, null, 122);
            }
        };
        r5.getTypePool().getRealPool().register(C565400Lzj.class, InterestPhotoViewHolder.class, null);
        r5.observeViewModel(vV());
        vV().observeLoadSuccess(new InterestGalleryFragment$initView$ezAdapter$1$1(r5, null));
        this.k = r5;
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != 0) {
            recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 3));
            recyclerView2.setAdapter(r5);
            recyclerView2.addItemDecoration(new C0NQ7(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxVacantView duxVacantView = new DuxVacantView(contextRequireContext, null, null, 14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, new ViewGroup.LayoutParams(-1, -1));
            Context context = duxVacantView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f083473));
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setTitle("暂无内容");
            duxVacantView.setDesc("快来分享你的活动照片吧");
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601ae));
            duxVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601c0));
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1117);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(statusView.getContext());
            builder.LIZLLL(R.drawable.__res_0x7f0816fe);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView(duxVacantView);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            statusView.setBuilder(builderCreateDefaultBuilder);
            statusView.setForceDarkTheme(Boolean.FALSE);
            statusView.setForceLightTheme(Boolean.TRUE);
        }
        EzListViewModel.refresh$default(vV(), false, 1, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestGalleryFragment$setListener$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestGalleryFragment$setListener$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InterestGalleryFragment$setListener$3(this, null), 3, null);
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l4z)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1116));
        }
        InterestAlbumViewModel interestAlbumViewModelVV2 = vV();
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 7);
        interestAlbumViewModelVV2.getClass();
        interestAlbumViewModelVV2.f7722m = aLambdaS950S0100000_13;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3534, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object uV(com.bytedance.ies.ugc.aweme.interest.api.MediaInfo r10, int r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment.uV(com.bytedance.ies.ugc.aweme.interest.api.MediaInfo, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene;

import X.C0GO4;
import X.C0GP5;
import X.C0GP7;
import X.C0GPH;
import X.C0GPJ;
import X.C1223780hqH;
import X.C1DRD;
import X.C2260271DSc;
import X.C419900GRt;
import X.C706770RhA;
import X.InterfaceC1223800hqJ;
import X.InterfaceC419370GPs;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS21S2100000_9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import Y.ACListenerS59S1200000_9;
import Y.ACListenerS68S1100000_9;
import Y.ASListenerS4S0100000_9;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionArchivesPageLegalNotice;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitSlotDetailStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.property.PortraitManagerEntranceOpt;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.ItemSelectStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter;
import com.ss.android.ugc.aweme.setting.AiPortraitArchivesPageTitle;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AIProfilePortraitArchivesScene extends UIScene<C0GP5, C0GPJ> {
    public final Lazy A;
    public final Lazy B;
    public long C;
    public boolean D;
    public final C1223780hqH E;
    public final List<Integer> F;
    public final C0GO4 G;
    public final float H;
    public volatile boolean I;

    /* renamed from: J, reason: collision with root package name */
    public ValueAnimator f12258J;
    public Job K;
    public boolean L;
    public final SimpleDateFormat M;
    public final Lazy N;
    public SmartImageView a;
    public ImageView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public ImageView f;
    public TextView g;
    public CollapsingToolbarLayout h;
    public RecyclerView i;
    public AppBarLayout j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f12259m;
    public View n;
    public TextView o;
    public RecyclerView p;
    public DmtStatusView q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f12260t;
    public View u;
    public TextView v;
    public final LifecycleCoroutineScope w;
    public final Lazy x;
    public C419900GRt y;
    public final Lazy z;

    public final LoraHistoryListAdapter LLJJIJIL() {
        return (LoraHistoryListAdapter) this.x.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.I = false;
        this.L = false;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.F).clear();
    }

    public final void LLJJJIL() {
        if (C0GPH.LIZ[getUiStates().getState().LIZ.getFirst().ordinal()] == 1) {
            getUiActions().LIZJ.invoke();
        } else {
            getUiActions().LIZJ.invoke();
        }
    }

    public final void LLJJL() {
        if (!getUiStates().getState().LJI) {
            return;
        }
        RecyclerView recyclerView = this.p;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0GRk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = this.a.p;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
                    recyclerView2 = null;
                }
                if (recyclerView2.getLayoutManager() != null) {
                    this.a.LLL();
                }
            }
        });
    }

    public final void LLLIILIL() {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.f12258J;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        Job job = this.K;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.K = null;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0GO4] */
    public AIProfilePortraitArchivesScene() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.w = LifecycleKt.getCoroutineScope(lifecycle);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 172));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(503));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 173));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 175));
        this.D = true;
        this.E = new C1223780hqH();
        this.F = new ArrayList();
        this.G = new InterfaceC1223800hqJ() { // from class: X.0GO4
            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z) {
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.F).remove(Integer.valueOf(i));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z) {
                AigcGenerationStruct aigcGenerationStruct;
                String str;
                boolean z2;
                boolean z3;
                ArrayList arrayList;
                String str2;
                if (!((ArrayList) this.LIZ.F).contains(Integer.valueOf(i)) && z) {
                    C0GP7 c0gp7 = (C0GP7) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.LLJJIJIL().h, i);
                    Integer numValueOf = null;
                    if (c0gp7 != null && (aigcGenerationStruct = (AigcGenerationStruct) c0gp7.LIZJ) != null) {
                        Map<String, List<AigcResource>> resourceMapImpl = aigcGenerationStruct.getResourceMapImpl();
                        int i2 = 1;
                        if (resourceMapImpl != null && resourceMapImpl.containsKey(AIGCResourceMapKey.VIDEOS.getValue())) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            Map<String, List<AigcResource>> resourceMapImpl2 = aigcGenerationStruct.getResourceMapImpl();
                            if (resourceMapImpl2 != null && resourceMapImpl2.containsKey(AIGCResourceMapKey.LIVE_PHOTOS.getValue())) {
                                str = "live_photo";
                            } else {
                                str = "image";
                            }
                        }
                        String ugcStickerIdImpl = aigcGenerationStruct.getUgcStickerIdImpl();
                        if (ugcStickerIdImpl != null && !StringsKt__StringsKt.isBlank(ugcStickerIdImpl)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            ugcStickerIdImpl = aigcGenerationStruct.getStickerIdImpl();
                            if (ugcStickerIdImpl == null) {
                                ugcStickerIdImpl = "";
                            }
                        } else if (ugcStickerIdImpl == null) {
                            ugcStickerIdImpl = "";
                        }
                        String aiTypeImpl = aigcGenerationStruct.getAiTypeImpl();
                        if (aiTypeImpl == null) {
                            aiTypeImpl = "lora_ai_ugc";
                        }
                        if (this.LIZ.getUiStates().getState().LIZ.getFirst() == AiPortraitTaskStatusEnum.AiPortraitFinished) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i3 = ObjectExtKt.toInt(z3);
                        List<AiPortraitSlotDetailStruct> slotListImpl = aigcGenerationStruct.getSlotListImpl();
                        if (slotListImpl != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(slotListImpl, 10));
                            Iterator<T> it = slotListImpl.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((AiPortraitSlotDetailStruct) it.next()).getModelIdImpl());
                            }
                        } else {
                            arrayList = null;
                        }
                        boolean isMultiPortraitImpl = aigcGenerationStruct.getIsMultiPortraitImpl();
                        Integer taskStatusImpl = aigcGenerationStruct.getTaskStatusImpl();
                        if (taskStatusImpl != null) {
                            if (taskStatusImpl.intValue() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue()) {
                                i2 = 2;
                            } else if (taskStatusImpl.intValue() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()) {
                                i2 = 3;
                            } else if (taskStatusImpl.intValue() != AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue()) {
                                if (taskStatusImpl.intValue() != AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                                    i2 = taskStatusImpl.intValue() == AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusInitiated.getValue() ? 0 : taskStatusImpl.intValue() == AiGenerationTaskStatusEnum.AiMultiPortraitTaskStatusExpired.getValue() ? 4 : -1;
                                }
                            }
                            numValueOf = Integer.valueOf(i2);
                        }
                        Integer roleTypeImpl = aigcGenerationStruct.getRoleTypeImpl();
                        if (this.LIZ.getUiStates().getState().LJI) {
                            str2 = "ai_record";
                        } else {
                            str2 = "lora_ai_page";
                        }
                        AIProfilePortraitMobUtils.LJFF(ugcStickerIdImpl, aiTypeImpl, i3, arrayList, isMultiPortraitImpl, numValueOf, roleTypeImpl, str, str2);
                        ((ArrayList) this.LIZ.F).add(Integer.valueOf(i));
                    }
                }
            }
        };
        this.H = UIUtils.dip2Px(68.0f);
        this.M = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 174));
    }

    public final int LLJJIJIIJIL() {
        int i;
        View viewFindViewByPosition;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int[] iArrFindLastCompletelyVisibleItemPositions;
        int[] iArr = new int[2];
        RecyclerView recyclerView = this.p;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
        RecyclerView recyclerView2 = this.p;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView2 = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        if (layoutManager == null) {
            return 0;
        }
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null)) != null) {
            i = iArrFindLastCompletelyVisibleItemPositions[0];
        } else {
            i = 0;
        }
        int itemCount = layoutManager.getItemCount();
        if (itemCount <= 1) {
            return 0;
        }
        if (i == itemCount - 1 && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
            return (viewFindViewByPosition.getBottom() + iArr[1]) - ((Number) this.B.getValue()).intValue();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final void LLL() {
        View view = this.u;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesBottomContainer");
            view = null;
        }
        if (view.getVisibility() == 0 || (!getUiStates().getState().LJ && LLJJIJIL().getItemCount() - 1 == this.C)) {
            TextView textView = this.l;
            if (textView != null) {
                textView.setVisibility(4);
                return;
            }
            return;
        }
        if (LLJJIJIIJIL() <= UIUtils.dip2Px(30.0f)) {
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.l;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJJJ() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//tools/ai_creation/add/lora");
        smartRouteBuildRoute.withParam("enter_from", "inspiration");
        smartRouteBuildRoute.withParam("ai_entrance", "ai_record_create_more");
        smartRouteBuildRoute.withParam("aigc_type", getUiStates().getState().LJFF.LJ);
        boolean z = false;
        String str = getUiStates().getState().LJFF.LIZIZ;
        if (str == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("create_portrait_only_data", new AICreationLoraCreatePortraitOnly(z, str, getUiStates().getState().LJFF.LIZ, (String) null, (String) (0 == true ? 1 : 0), (IAIGCLoraService.Business) (0 == true ? 1 : 0), 120));
        boolean z2 = false;
        smartRouteBuildRoute.withParam("lora_custom_params", new AICreationLoraCustomBusinessParams(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z2, z2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z2, 0 == true ? 1 : 0, getUiStates().getState().LIZIZ, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7556));
        smartRouteBuildRoute.withParam("ai_role_enter_method", "create_role_more");
        smartRouteBuildRoute.open();
    }

    public final void LLLIIL() {
        int i;
        TextView textView = null;
        if (this.L) {
            this.L = false;
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesMultiSelectedBtn");
            } else {
                textView = textView2;
            }
            Activity activityRequireActivity = requireActivity();
            if (getUiStates().getState().LJI) {
                i = R.string.__res_0x7f11048c;
            } else {
                i = R.string.__res_0x7f1104a2;
            }
            textView.setText(activityRequireActivity.getString(i));
            LLJLLL(false);
        } else {
            this.L = true;
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesMultiSelectedBtn");
            } else {
                textView = textView3;
            }
            textView.setText(requireActivity().getString(R.string.__res_0x7f1104a4));
        }
        LoraHistoryListAdapter loraHistoryListAdapterLLJJIJIL = LLJJIJIL();
        if (this.L) {
            Iterator it = ((ArrayList) loraHistoryListAdapterLLJJIJIL.h).iterator();
            while (it.hasNext()) {
                C0GP7 c0gp7 = (C0GP7) it.next();
                ItemSelectStatus itemSelectStatus = ItemSelectStatus.UNSELECT;
                c0gp7.getClass();
                Intrinsics.checkNotNullParameter(itemSelectStatus, "<set-?>");
                c0gp7.LIZ = itemSelectStatus;
            }
            ((ArrayList) loraHistoryListAdapterLLJJIJIL.i).clear();
            loraHistoryListAdapterLLJJIJIL.f12265m.invoke(Integer.valueOf(((ArrayList) loraHistoryListAdapterLLJJIJIL.i).size()));
        } else {
            Iterator it2 = ((ArrayList) loraHistoryListAdapterLLJJIJIL.h).iterator();
            while (it2.hasNext()) {
                C0GP7 c0gp72 = (C0GP7) it2.next();
                ItemSelectStatus itemSelectStatus2 = ItemSelectStatus.IDLE;
                c0gp72.getClass();
                Intrinsics.checkNotNullParameter(itemSelectStatus2, "<set-?>");
                c0gp72.LIZ = itemSelectStatus2;
            }
            ((ArrayList) loraHistoryListAdapterLLJJIJIL.i).clear();
        }
        loraHistoryListAdapterLLJJIJIL.p = TuplesKt.to(Boolean.FALSE, loraHistoryListAdapterLLJJIJIL.p.getSecond());
        loraHistoryListAdapterLLJJIJIL.notifyItemRangeChanged(0, loraHistoryListAdapterLLJJIJIL.getItemCount(), "select");
    }

    public final void LLLII(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            DmtStatusView dmtStatusView2 = this.q;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesLoadingStatus");
                dmtStatusView2 = null;
            }
            dmtStatusView2.reset();
            DmtStatusView dmtStatusView3 = this.q;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesLoadingStatus");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showLoading();
            return;
        }
        DmtStatusView dmtStatusView4 = this.q;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesLoadingStatus");
            dmtStatusView4 = null;
        }
        dmtStatusView4.reset();
        DmtStatusView dmtStatusView5 = this.q;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesLoadingStatus");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.setVisibility(8);
    }

    public final void LLLILZ(final boolean z) {
        if (!getUiStates().getState().LJI) {
            return;
        }
        RecyclerView recyclerView = this.p;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0GRi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBarLayout.LayoutParams layoutParams;
                StaggeredGridLayoutManager staggeredGridLayoutManager;
                int[] iArrFindFirstCompletelyVisibleItemPositions;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (z) {
                    RecyclerView recyclerView2 = this.p;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
                        recyclerView2 = null;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    if (layoutManager == null) {
                        return;
                    }
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (iArrFindFirstCompletelyVisibleItemPositions = staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null)) != null && iArrFindFirstCompletelyVisibleItemPositions[0] != 0) {
                        return;
                    }
                }
                if (this.LLJJIJIIJIL() <= 0) {
                    CollapsingToolbarLayout collapsingToolbarLayout = this.h;
                    if (collapsingToolbarLayout != null) {
                        layoutParams2 = collapsingToolbarLayout.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.setScrollFlags(0);
                    }
                    AppBarLayout appBarLayout = this.j;
                    if (appBarLayout != null) {
                        appBarLayout.setExpanded(true, false);
                    }
                }
            }
        });
    }

    public final void LLJLLL(boolean z) {
        int i;
        ConstraintLayout constraintLayout;
        View view = this.u;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesBottomContainer");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = getView();
        if ((view2 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view2) != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.clear(R.id._3_res_0x7f0a0698, 4);
            if (z) {
                constraintSet.connect(R.id._3_res_0x7f0a0698, 4, R.id._o_res_0x7f0a0689, 3);
            } else {
                constraintSet.connect(R.id._3_res_0x7f0a0698, 4, 0, 4);
            }
            constraintSet.applyTo(constraintLayout);
        }
    }

    public final void LLJZIJLIL(boolean z) {
        View view = null;
        if (z) {
            View view2 = this.r;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListImageView");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.s;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListTextView");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.f12260t;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListNoMoreView");
            } else {
                view = view4;
            }
            view.setVisibility(0);
            return;
        }
        View view5 = this.r;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListImageView");
            view5 = null;
        }
        view5.setVisibility(8);
        View view6 = this.s;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListTextView");
            view6 = null;
        }
        view6.setVisibility(8);
        View view7 = this.f12260t;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesEmptyListNoMoreView");
        } else {
            view = view7;
        }
        view.setVisibility(8);
    }

    public final void LLLFF(boolean z) {
        int i = 0;
        TextView textView = null;
        if (z) {
            View view = this.n;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesAvatarRecordTv");
                view = null;
            }
            view.setVisibility(0);
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("archivesMultiSelectedBtn");
            } else {
                textView = textView2;
            }
            textView.setVisibility(0);
            return;
        }
        View view2 = this.n;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesAvatarRecordTv");
            view2 = null;
        }
        if (!getUiStates().getState().LJI) {
            i = 8;
        }
        view2.setVisibility(i);
        TextView textView3 = this.o;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesMultiSelectedBtn");
        } else {
            textView = textView3;
        }
        textView.setVisibility(8);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        String text;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean zIsNightMode;
        Intent intent;
        super.onActivityCreated(bundle);
        if (AigcUgcFusionMainConfig.LIZ() && getUiStates().getState().LJI) {
            requireViewById(R.id.aae);
            AppBarLayout appBarLayout = (AppBarLayout) requireViewById(R.id._n_res_0x7f0a0688);
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.A.getValue());
            this.j = appBarLayout;
            this.h = (CollapsingToolbarLayout) requireViewById(R.id.aal);
            this.i = (RecyclerView) requireViewById(R.id.vqu);
            Activity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                zIsNightMode = intent.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
            } else {
                zIsNightMode = TiktokSkinHelper.isNightMode();
            }
            C419900GRt c419900GRt = new C419900GRt(UGFileUtilsKt.getContext(), zIsNightMode, new InterfaceC419370GPs() { // from class: X.0GPj
                @Override // X.InterfaceC419370GPs
                public final void LIZIZ(String modelId) {
                    Intrinsics.checkNotNullParameter(modelId, "modelId");
                }

                @Override // X.InterfaceC419370GPs
                public final void LJ(String modelId) {
                    Intrinsics.checkNotNullParameter(modelId, "modelId");
                }

                @Override // X.InterfaceC419370GPs
                public final void LIZLLL() {
                    int iIntValue;
                    AiPortraitUserModelStruct modelInfoImpl;
                    Integer dailyRemainingCreateTimesImpl;
                    AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene = this.LIZ;
                    aIProfilePortraitArchivesScene.getClass();
                    if (!NetworkStateManager.getInstance().LIZ()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                        return;
                    }
                    AiPortraitModelListResponse aiPortraitModelListResponse = aIProfilePortraitArchivesScene.getUiStates().getState().LIZIZ;
                    if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl()) != null) {
                        iIntValue = dailyRemainingCreateTimesImpl.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    String str = aIProfilePortraitArchivesScene.getUiStates().getState().LJFF.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    if (iIntValue >= ((C0GSS) aIProfilePortraitArchivesScene.z.getValue()).LIZ()) {
                        aIProfilePortraitArchivesScene.LLJJJ();
                        AIGCMobUtils.LJJJ(str, "create_more");
                        return;
                    }
                    ViewGroup viewGroup = null;
                    if (iIntValue <= 0) {
                        ViewGroup viewGroup2 = aIProfilePortraitArchivesScene.f12259m;
                        if (viewGroup2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        } else {
                            viewGroup = viewGroup2;
                        }
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C677850Qbc c677850Qbc = new C677850Qbc();
                        c677850Qbc.LIZ.LIZ = String.valueOf(aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103f9));
                        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                        return;
                    }
                    ViewGroup viewGroup3 = aIProfilePortraitArchivesScene.f12259m;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    } else {
                        viewGroup = viewGroup3;
                    }
                    Context context2 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103e0);
                    c1drd.LIZ.LIZ = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103de, Integer.valueOf(iIntValue));
                    c1drd.LIZ(aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f110402), new DialogInterface.OnClickListener() { // from class: X.0GPl
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    c1drd.LIZIZ(aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103df), new ACListenerS68S1100000_9(aIProfilePortraitArchivesScene, str, 1));
                    c1drd.LIZ.LJFF = 0;
                    CreativeStyleDialogFactory.LIZ(context2, 1433, c1drd).show();
                }

                @Override // X.InterfaceC419370GPs
                public final void LJFF(String modelId) {
                    Intrinsics.checkNotNullParameter(modelId, "modelId");
                    AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene = this.LIZ;
                    String str = aIProfilePortraitArchivesScene.getUiStates().getState().LJFF.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    String string = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041b);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    aIProfilePortraitArchivesScene.LLJLIL(str, string, string2, modelId);
                }

                @Override // X.InterfaceC419370GPs
                public final void LIZ(AiPortraitModelStruct model) {
                    AiPortraitUserModelStruct modelInfoImpl;
                    Integer dailyRemainingCreateTimesImpl;
                    String string;
                    String string2;
                    AiPortraitUserModelStruct modelInfoImpl2;
                    Integer dailyRemainingCreateTimesImpl2;
                    Intrinsics.checkNotNullParameter(model, "model");
                    String aigcServerCodeImpl = null;
                    String str = "";
                    int iIntValue = -1;
                    if (AIGCRetryConfig.LIZ()) {
                        AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene = this.LIZ;
                        aIProfilePortraitArchivesScene.getClass();
                        String modeIdImpl = model.getModeIdImpl();
                        if (modeIdImpl != null) {
                            if (!NetworkStateManager.getInstance().LIZ()) {
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                                return;
                            }
                            AiPortraitModelListResponse aiPortraitModelListResponse = aIProfilePortraitArchivesScene.getUiStates().getState().LIZIZ;
                            if (aiPortraitModelListResponse != null && (modelInfoImpl2 = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl2 = modelInfoImpl2.getDailyRemainingCreateTimesImpl()) != null) {
                                iIntValue = dailyRemainingCreateTimesImpl2.intValue();
                            }
                            if (iIntValue < 0) {
                                String string3 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041e);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                String str2 = aIProfilePortraitArchivesScene.getUiStates().getState().LJFF.LIZ;
                                if (str2 != null) {
                                    str = str2;
                                }
                                aIProfilePortraitArchivesScene.LLJLLIL(modeIdImpl, string3, str);
                                return;
                            }
                            if (C0GH3.LIZ(model)) {
                                AigcRetryDetail retryDetailImpl = model.getRetryDetailImpl();
                                if (retryDetailImpl == null || (string2 = retryDetailImpl.getToastContentyImpl()) == null || string2.length() == 0) {
                                    string2 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue));
                                }
                                String string4 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041e);
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                aIProfilePortraitArchivesScene.LLLIIIIL(model, string4, string2);
                                return;
                            }
                            AigcTaskCodeInfo codeInfoImpl = model.getCodeInfoImpl();
                            if (codeInfoImpl != null) {
                                aigcServerCodeImpl = codeInfoImpl.getAigcServerCodeImpl();
                            }
                            if (Intrinsics.areEqual(aigcServerCodeImpl, "3002418")) {
                                String string5 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041e);
                                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                aIProfilePortraitArchivesScene.LLLIIIIL(model, string5, aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue)));
                                return;
                            }
                            AigcRetryDetail retryDetailImpl2 = model.getRetryDetailImpl();
                            if (retryDetailImpl2 == null || (string = retryDetailImpl2.getToastContentyImpl()) == null || string.length() == 0) {
                                string = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041b);
                            }
                            String str3 = aIProfilePortraitArchivesScene.getUiStates().getState().LJFF.LIZ;
                            if (str3 != null) {
                                str = str3;
                            }
                            String string6 = aIProfilePortraitArchivesScene.getString(R.string.__res_0x7f11041e);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            aIProfilePortraitArchivesScene.LLJLIL(str, string6, string, modeIdImpl);
                            return;
                        }
                        return;
                    }
                    AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene2 = this.LIZ;
                    aIProfilePortraitArchivesScene2.getClass();
                    String modeIdImpl2 = model.getModeIdImpl();
                    if (modeIdImpl2 == null) {
                        return;
                    }
                    if (!NetworkStateManager.getInstance().LIZ()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, UGFileUtilsKt.getContext());
                        return;
                    }
                    AiPortraitModelListResponse aiPortraitModelListResponse2 = aIProfilePortraitArchivesScene2.getUiStates().getState().LIZIZ;
                    if (aiPortraitModelListResponse2 != null && (modelInfoImpl = aiPortraitModelListResponse2.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl()) != null) {
                        iIntValue = dailyRemainingCreateTimesImpl.intValue();
                    }
                    String str4 = aIProfilePortraitArchivesScene2.getUiStates().getState().LJFF.LIZ;
                    if (str4 != null) {
                        str = str4;
                    }
                    if (iIntValue >= ((C0GSS) aIProfilePortraitArchivesScene2.z.getValue()).LIZ()) {
                        String string7 = aIProfilePortraitArchivesScene2.getString(R.string.__res_0x7f11041c);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        aIProfilePortraitArchivesScene2.LLLIIIIL(model, string7, null);
                    } else if (iIntValue > 0) {
                        String string8 = aIProfilePortraitArchivesScene2.getString(R.string.__res_0x7f11041c);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        aIProfilePortraitArchivesScene2.LLLIIIIL(model, string8, aIProfilePortraitArchivesScene2.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iIntValue)));
                    } else {
                        String string9 = aIProfilePortraitArchivesScene2.getString(R.string.__res_0x7f11041c);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        aIProfilePortraitArchivesScene2.LLJLLIL(modeIdImpl2, string9, str);
                    }
                }

                @Override // X.InterfaceC419370GPs
                public final void LIZJ(Long l, String str, String str2, String str3) {
                    boolean zIsNightMode2;
                    int iIntValue;
                    AiPortraitUserModelStruct modelInfoImpl;
                    Integer dailyRemainingCreateTimesImpl;
                    Intent intent2;
                    Activity activity2 = this.LIZ.getActivity();
                    if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                        zIsNightMode2 = intent2.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                    } else {
                        zIsNightMode2 = TiktokSkinHelper.isNightMode();
                    }
                    boolean z = false;
                    if (str3 != null && str3.length() != 0 && str3.equals(C0GJP.LIZIZ())) {
                        z = true;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getActivity(), "//tools/ai_creation/lora/portrait/save");
                    smartRouteBuildRoute.withParam("force_dark", zIsNightMode2);
                    smartRouteBuildRoute.withParam("portrait_img_url", str);
                    smartRouteBuildRoute.withParam("portrait_img_watermark_url", str2);
                    smartRouteBuildRoute.withParam("model_id", str3);
                    smartRouteBuildRoute.withParam("create_time", l);
                    smartRouteBuildRoute.withParam("from_portrait_archives_page", true);
                    smartRouteBuildRoute.withParam("is_default_portrait", z);
                    AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZ.getUiStates().getState().LIZIZ;
                    if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl()) != null) {
                        iIntValue = dailyRemainingCreateTimesImpl.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    smartRouteBuildRoute.withParam("daily_remaining_times", iIntValue);
                    smartRouteBuildRoute.open();
                }
            });
            c419900GRt.i = true;
            this.y = c419900GRt;
            RecyclerView recyclerView = this.i;
            if (recyclerView != null) {
                recyclerView.setAdapter(c419900GRt);
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(1, 0);
            RecyclerView recyclerView2 = this.i;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(staggeredGridLayoutManager);
            }
            C419900GRt c419900GRt2 = this.y;
            if (c419900GRt2 != null) {
                c419900GRt2.h = this.i;
            }
            this.k = requireViewById(R.id._5_res_0x7f0a069a);
            View viewRequireViewById = requireViewById(R.id._4_res_0x7f0a0699);
            Intrinsics.checkNotNull(viewRequireViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById, new ACListenerS16S0200000_2(viewRequireViewById, this, 991));
            View viewRequireViewById2 = requireViewById(R.id._3_res_0x7f0a0698);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
            RecyclerView recyclerView3 = (RecyclerView) viewRequireViewById2;
            recyclerView3.addOnScrollListener(new ASListenerS4S0100000_9(this, 1));
            this.p = recyclerView3;
            TextView textView = (TextView) requireViewById(R.id._5);
            textView.setText(new SpannableStringBuilder().append(requireActivity().getString(R.string.__res_0x7f1104b0), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060332)), 33).append(requireActivity().getString(R.string.__res_0x7f1103a6), new ClickableSpan() { // from class: X.05JE
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    Activity activityRequireActivity = this.a.requireActivity();
                    super.updateDrawState(ds);
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activityRequireActivity, R.color.__res_0x7f060335));
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    C2249161Ctr c2249161CtrLJI = C2268221DjV.LIZ().LJI();
                    String strLIZ = AigcUgcFusionArchivesPageLegalNotice.LIZ();
                    HashMap<String, String> map = new HashMap<>();
                    map.put("hide_nav_bar", ProfileManager.VERSION);
                    c2249161CtrLJI.LIZLLL(strLIZ, map);
                }
            }, 33));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            ViewCompat.enableAccessibleClickableSpanSupport(textView);
            this.l = textView;
        } else {
            this.a = (SmartImageView) requireViewById(R.id._8_res_0x7f0a069d);
            this.b = (ImageView) requireViewById(R.id.___res_0x7f0a06a1);
            this.c = (ImageView) requireViewById(R.id.aab);
            this.d = (TextView) requireViewById(R.id.aad);
            this.e = (TextView) requireViewById(R.id.___res_0x7f0a069f);
            this.f = (ImageView) requireViewById(R.id._9_res_0x7f0a069e);
            this.g = (TextView) requireViewById(R.id.___res_0x7f0a06a2);
            View viewRequireViewById3 = requireViewById(R.id._3_res_0x7f0a0698);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
            this.p = (RecyclerView) viewRequireViewById3;
        }
        View viewRequireViewById4 = requireViewById(R.id.aag);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.n = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._7_res_0x7f0a069c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.o = (TextView) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.aah);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.q = (DmtStatusView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id._r_res_0x7f0a068c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.r = viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.aaf);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.s = viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id._q_res_0x7f0a068b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.f12260t = viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id._o_res_0x7f0a0689);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.u = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id._p_res_0x7f0a068a);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.v = (TextView) viewRequireViewById11;
        int iLJIILIIL = C706770RhA.LJIILIIL(requireActivity());
        if (!AigcUgcFusionMainConfig.LIZ() || !getUiStates().getState().LJI) {
            View viewRequireViewById12 = requireViewById(R.id.___res_0x7f0a06a0);
            final int i = (int) this.H;
            viewRequireViewById12.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0LsL
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    int i2 = i;
                    outline.setOval(0, 0, i2, i2);
                }
            });
            viewRequireViewById12.setClipToOutline(true);
            Intrinsics.checkNotNull(viewRequireViewById12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById12, new ACListenerS16S0200000_2(viewRequireViewById12, this, 992));
            View viewRequireViewById13 = requireViewById(R.id.aac);
            Intrinsics.checkNotNull(viewRequireViewById13);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById13, new ACListenerS16S0200000_2(viewRequireViewById13, this, 993));
        }
        ViewGroup.LayoutParams layoutParams = requireViewById(R.id.aai).getLayoutParams();
        View view = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = iLJIILIIL;
        }
        View viewRequireViewById14 = requireViewById(R.id.aaj);
        Intrinsics.checkNotNull(viewRequireViewById14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById14, new ACListenerS16S0200000_2(viewRequireViewById14, this, 989));
        TextView textView2 = (TextView) requireViewById(R.id.aak);
        if (getUiStates().getState().LJI) {
            text = requireActivity().getString(R.string.__res_0x7f1104a1);
        } else {
            text = AiPortraitArchivesPageTitle.INSTANCE.getText();
            if (text.length() == 0) {
                text = requireActivity().getString(R.string.__res_0x7f1104b2);
                Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
            }
        }
        textView2.setText(text);
        ImageView imageView = this.f;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 983));
        }
        TextView textView3 = this.o;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesMultiSelectedBtn");
            textView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 3747));
        RecyclerView recyclerView4 = this.p;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView4 = null;
        }
        LoraHistoryListAdapter loraHistoryListAdapterLLJJIJIL = LLJJIJIL();
        loraHistoryListAdapterLLJJIJIL.q = getUiStates().getState().LJI;
        loraHistoryListAdapterLLJJIJIL.notifyDataSetChanged();
        recyclerView4.setAdapter(loraHistoryListAdapterLLJJIJIL);
        RecyclerView recyclerView5 = this.p;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView5 = null;
        }
        recyclerView5.getRecycledViewPool().setMaxRecycledViews(0, 20);
        LoraHistoryListAdapter loraHistoryListAdapterLLJJIJIL2 = LLJJIJIL();
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 433);
        loraHistoryListAdapterLLJJIJIL2.getClass();
        loraHistoryListAdapterLLJJIJIL2.f12265m = aLambdaS893S0100000_9;
        RecyclerView recyclerView6 = this.p;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView6 = null;
        }
        recyclerView6.setLayoutManager(new StaggeredGridLayoutManager(3, 1));
        C1223780hqH c1223780hqH = this.E;
        RecyclerView recyclerView7 = this.p;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesListView");
            recyclerView7 = null;
        }
        c1223780hqH.LIZJ(recyclerView7, this.G);
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesLoadingStatus");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(requireActivity()));
        TextView textView4 = this.g;
        if (textView4 != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(4.0f));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.white));
            textView4.setBackground(gradientDrawable);
        }
        TextView textView5 = this.g;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS40S0100000_2(this, 3748));
        }
        TextView textView6 = this.v;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesDeleteBtn");
            textView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS46S0100000_9(this, 21));
        TextView textView7 = this.v;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("archivesDeleteBtn");
        } else {
            view = textView7;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(8.0f));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060338));
        view.setBackground(gradientDrawable2);
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP5) obj).LIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 429));
        if (PortraitManagerEntranceOpt.LIZ()) {
            if (AigcUgcFusionMainConfig.LIZ() && getUiStates().getState().LJI) {
                getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$5
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GP5) obj).LIZIZ;
                    }
                }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 431));
            } else {
                getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GP5) obj).LIZIZ;
                    }
                }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 430));
            }
        }
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP5) obj).LIZLLL;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 432));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0GP5) obj).LJ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 427));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GP5) obj).LJII;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 428));
        getUiActions().LJFF.invoke();
    }

    public final void LLJLLIL(String str, String str2, String str3) {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = str2;
        c1drd.LIZ.LIZ = getString(R.string.__res_0x7f1103e1);
        c1drd.LIZ(getString(R.string.__res_0x7f110403), new ACListenerS21S2100000_9(str3, this, str, 1));
        c1drd.LIZIZ(getString(R.string.__res_0x7f11247f), null);
        CreativeStyleDialogFactory.LIZ(activity, 1434, c1drd).show();
    }

    public final void LLLIIIIL(AiPortraitModelStruct aiPortraitModelStruct, String str, String str2) {
        String modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
        if (modeIdImpl == null) {
            return;
        }
        String str3 = getUiStates().getState().LJFF.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = str;
        if (str2 != null) {
            c2260271DSc.LIZ = str2;
        }
        c1drd.LIZ(getString(R.string.__res_0x7f110403), new ACListenerS21S2100000_9(str3, this, modeIdImpl, 2));
        c1drd.LIZIZ(getString(R.string.__res_0x7f110419), new ACListenerS59S1200000_9(this, aiPortraitModelStruct, str3, 0));
        c1drd.LIZ.LJIIIIZZ = 1;
        c1drd.LIZ.LJFF = 0;
        CreativeStyleDialogFactory.LIZ(activity, 1434, c1drd).show();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (AigcUgcFusionMainConfig.LIZ() && getUiStates().getState().LJI) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d70, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d72, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        this.f12259m = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }

    public final void LLJLIL(String str, String str2, String str3, String str4) {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = str2;
        c2260271DSc.LIZ = str3;
        c1drd.LIZ(getString(R.string.__res_0x7f11041a), new ACListenerS21S2100000_9(str, this, str4, 0));
        CreativeStyleDialogFactory.LIZ(activity, 1436, c1drd).show();
    }
}

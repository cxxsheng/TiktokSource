package com.ss.android.ugc.gamora.editor.image;

import X.AbstractC2274651Dts;
import X.C05CX;
import X.C0R1K;
import X.C0R7N;
import X.C0RDZ;
import X.C0RIN;
import X.C0S51;
import X.C0S5B;
import X.C0S5Y;
import X.C0SDU;
import X.C0SFP;
import X.C0TAY;
import X.C0TDB;
import X.C0TKI;
import X.C0TKL;
import X.C0TMS;
import X.C1370670lfC;
import X.C1776250wDM;
import X.C1894850zIe;
import X.C1DRD;
import X.C1G59;
import X.C2268221DjV;
import X.C23659098s;
import X.C410370FwG;
import X.C416000GCt;
import X.C428370GkC;
import X.C693630R2o;
import X.C701690RXo;
import X.C709120Rkx;
import X.C715650RvU;
import X.C719830S5i;
import X.C721380SBh;
import X.C727590SZe;
import X.C732490ShY;
import X.C734120SkB;
import X.C734710Sl8;
import X.C742870SyI;
import X.C744800T3j;
import X.C745360T5n;
import X.C748930TJg;
import X.C750130TNw;
import X.C756580TfJ;
import X.C756630TfO;
import X.InterfaceC680210QfQ;
import X.InterfaceC709100Rkv;
import X.InterfaceC715670RvW;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.InterfaceC716890RxU;
import X.InterfaceC719750S5a;
import X.InterfaceC719760S5b;
import X.InterfaceC719780S5d;
import X.InterfaceC719860S5l;
import X.InterfaceC720500S7x;
import X.InterfaceC727360SYh;
import Y.ACListenerS544S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.ImageAdjustViewModel;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.image.next.ImageNextStepWorkMobHelper;
import com.ss.android.ugc.gamora.editor.image.task.ImagePreviewCoverTask;
import com.ss.android.ugc.gamora.editor.image.ui.DotIndicatorView;
import com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog;
import com.ss.android.ugc.gamora.editor.image.util.FilterWaiter;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import com.ss.android.vesdk.VEImageCacheManager;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.ALambdaS77S0210000_9;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class ImageEditingRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ, InterfaceC715670RvW, C0RDZ {
    public static final /* synthetic */ int H1 = 0;
    public final Lazy A;
    public final Lazy B;
    public int C;
    public final Lazy C1;
    public int D;
    public boolean E;
    public float F;
    public boolean G;
    public final Lazy H;
    public final Lazy H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13838J;
    public final Lazy K;
    public final CompositeDisposable L;
    public final Lazy L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13839O;
    public final Lazy P;
    public FilterWaiter P0;
    public boolean Q;
    public final Lazy R;
    public final Lazy S;
    public boolean T;
    public boolean U;
    public VideoPublishEditModel V;
    public final Lazy V0;
    public ViewGroup W;

    /* renamed from: X, reason: collision with root package name */
    public C1894850zIe f13840X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13841Y;
    public final Lazy Z;
    public final ObjectContainer a;
    public final Lazy b;
    public int b1;
    public List<ImageEditBean> c;
    public VideoPublishEditModel d;
    public final Lazy e;
    public C732490ShY f;
    public EditPermissionModule g;
    public int g1;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public C721380SBh l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f13842m;
    public long n;
    public C744800T3j o;
    public DMTBottomListDialog p;
    public final Lazy p1;
    public int q;
    public VEImagePublishEditPresenter r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13843t;
    public final Lazy u;
    public boolean u1;
    public final Lazy v;
    public boolean v1;
    public final Lazy w;
    public final Lazy x;
    public final Lazy x1;
    public final Lazy y;
    public final Lazy y1;
    public final Lazy z;

    @Override // X.InterfaceC715670RvW
    public final void LLILZ(String path, int i, int i2, AVMusic aVMusic, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // X.C0RDZ
    public final boolean u6() {
        return this.u1;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final ImageEditItemScene LLJLLL() {
        return LLLIIIIL().getCurrentScene();
    }

    public final InterfaceC716300RwX LLJZIJLIL() {
        return (InterfaceC716300RwX) this.M.getValue();
    }

    public final C0S5B LLL() {
        return (C0S5B) this.H.getValue();
    }

    public final InterfaceC719860S5l LLLFF() {
        return (InterfaceC719860S5l) this.I.getValue();
    }

    public final InterfaceC719760S5b LLLII() {
        return (InterfaceC719760S5b) this.h.getValue();
    }

    public final C719830S5i LLLIIIIL() {
        return (C719830S5i) this.v.getValue();
    }

    public final VideoPublishEditModel LLLIIL() {
        return (VideoPublishEditModel) this.e.getValue();
    }

    public final InterfaceC716890RxU LLLIILIL() {
        return (InterfaceC716890RxU) this.V0.getValue();
    }

    public final LottieAnimationView LLLILZ() {
        return (LottieAnimationView) this.A.getValue();
    }

    public final ViewGroup LLLILZJ() {
        return (ViewGroup) this.B.getValue();
    }

    public final InterfaceC719780S5d LLLILZLLLI() {
        return (InterfaceC719780S5d) this.i.getValue();
    }

    public final List<ImageEditBean> getItems() {
        return LLLIIL().getImageAlbumData().getImageAlbumItems();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.y.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        InterfaceC719760S5b interfaceC719760S5bLLLII = LLLII();
        if (interfaceC719760S5bLLLII != null) {
            interfaceC719760S5bLLLII.resume();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        LLLJIL(null);
        InterfaceC719760S5b interfaceC719760S5bLLLII = LLLII();
        if (interfaceC719760S5bLLLII != null) {
            interfaceC719760S5bLLLII.pause(false);
        }
        C721380SBh c721380SBh = this.l;
        if (c721380SBh != null) {
            ValueAnimator valueAnimator = c721380SBh.LIZIZ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c721380SBh.LIZIZ = null;
        }
    }

    public final void LLJJIJIL() {
        LLLFF().Ay0(1);
        if (!C715650RvU.LIZ()) {
            ((InterfaceC716750RxG) this.N.getValue()).LIZ(true);
        } else {
            LLLIILIL().e6(false, 0, null);
        }
        LLJZIJLIL().tc(false, false, false);
        VideoEditPageMobHelper.LJJIJIIJIL(LLLIIL());
    }

    public final void XG0() {
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (this.g == null) {
            this.g = new EditPermissionModule(fragmentActivity, LLLIIL());
        }
        EditPermissionModule editPermissionModule = this.g;
        if (editPermissionModule != null) {
            editPermissionModule.LIZLLL(new C0TAY() { // from class: X.0S5p
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            }, new ALambdaS901S0100000_17(this, 806), new ALambdaS848S0100000_17(this, 926));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        Disposable disposable;
        super.onDestroyView();
        C1894850zIe c1894850zIe = this.f13840X;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        if (!ABManager.getInstance().getBooleanValue(true, "enable_image_preview_quality_optimize", 31744, false)) {
            String creationId = LLLIIL().getEditContextModel().getCreationId();
            if (creationId != null) {
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                VEImageBufferManager.LJIIIIZZ(creationId);
            }
            VEImageBufferManager vEImageBufferManager2 = VEImageBufferManager.LIZ;
            VEImageBufferManager.LIZ();
        }
        FilterWaiter filterWaiter = this.P0;
        if (filterWaiter != null && (disposable = filterWaiter.LJ) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        ((View) this.s.getValue()).requestLayout();
        EditUiConfigSessionReference editUiConfigSessionReference = LLLIIL().editUiConfig;
        if (editUiConfigSessionReference != null && editUiConfigSessionReference.getDropDraftOnExit()) {
            return;
        }
        C2268221DjV.LIZ().LJJJJJ().saveCheckPoint(null, LLLIIL().getEditContextModel().getCreationId(), 1, false);
    }

    public final void LLJLIL() {
        EditorMobHelper.LJ(LLLIIL(), "direct_quit", LLLIZZ(), true);
        C701690RXo.LJ().LJI(C709120Rkx.LIZ, C701690RXo.LJ().LIZJ);
        Activity activity = getActivity();
        if (activity != null) {
            LLLLJ();
            C0TKL c0tkl = new C0TKL(LLLIIL().mStickerID, LLLIIL().contributionHotSpot, null, null);
            if (VideoPublishEditModelExtKt.LJFF(LLLIIL())) {
                C0TKI.LIZIZ(LLLIIL(), AnchorStage.ENTER_ALBUM, "lose", c0tkl);
                VideoPublishEditModelExtKt.LJIJJ(LLLIIL());
            } else {
                C0TKI.LIZIZ(LLLIIL(), AnchorStage.START_RECORD, "lose", c0tkl);
            }
            LLJJL(activity);
        }
    }

    public final void LLLLJ() {
        VideoPublishEditModel videoPublishEditModelLLLIIL = LLLIIL();
        EditPermissionModel editPermissionModel = videoPublishEditModelLLLIIL.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        int iLJ = C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.EDIT_PAGE_BACK, C0TDB.LJIILIIL(videoPublishEditModelLLLIIL).LIZ), editPermissionModel);
        CommerceModel commerceModel = LLLIIL().getCommerceModel();
        boolean z = LLLIIL().needCleanMusicWhenBackToRecord;
        VideoPublishEditModel videoPublishEditModelLLLIIL2 = LLLIIL();
        EditPermissionModel editPermissionModel2 = videoPublishEditModelLLLIIL2.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        C428370GkC.LIZ(new C0RIN(commerceModel, z, null, iLJ, C748930TJg.LIZIZ(new C745360T5n(AwemePermissionDependScene.OLD_EDIT_BACK_RECORD, C0TDB.LJIILIIL(videoPublishEditModelLLLIIL2).LIZ), editPermissionModel2), LLLIIL().getEditPermissionModel().getAllowRecommend(), LLLIIL().getEditReportModel().isQuickSaveLocal(), LLLIIL().nearbyModel, LLLIIL().getAnchorNoteModel()));
    }

    public final C05CX LLLLLILLIL() {
        LLLIIL().getSaveLocalModel().setStartLoadingTime(Long.valueOf(System.currentTimeMillis()));
        InterfaceC716300RwX interfaceC716300RwXLLJZIJLIL = LLJZIJLIL();
        if (interfaceC716300RwXLLJZIJLIL != null) {
            interfaceC716300RwXLLJZIJLIL.Cp0(LLLIIL().getQuickSaveType(), true);
        }
        if (LLLIIL().getSaveLocalModel().getNeedMockSuccess()) {
            ((EditSaveLocalHelper) this.S.getValue()).LIZJ(LLLIIL().getQuickSaveType(), this.n);
            return null;
        }
        return null;
    }

    public final void LLLLLJLJLL() {
        if (!VideoPublishEditModelExtKt.LJLLJ(LLLIIL())) {
            Activity activity = getActivity();
            if (activity == null || !C2268221DjV.LIZ().LJLJLLL().LJJJLL()) {
                return;
            }
            C2268221DjV.LIZ().LJLJLLL().LJIJ(false);
            C2268221DjV.LIZ().LJLJLLL().LJJIIZ(activity, VideoPublishEditModelExtKt.LJII(LLLIIL()), new ALambdaS848S0100000_17(this, 966));
            return;
        }
        if (C2268221DjV.LIZ().LJLJLLL().LJIL()) {
            C2268221DjV.LIZ().LJLJLLL().LJJIIZI(false);
            LLJJIJIL();
        }
    }

    public final void LLJJJ() {
        InterfaceC719760S5b interfaceC719760S5bLLLII = LLLII();
        if (interfaceC719760S5bLLLII != null) {
            interfaceC719760S5bLLLII.pause(true);
        }
        Map<Integer, AbstractC2274651Dts> map = LLLIIIIL().g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Number) entry.getKey()).intValue() == this.C) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Object objFirst = CollectionsKt___CollectionsKt.first(linkedHashMap.values());
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.image.ImageEditItemScene");
        boolean zLLLILZ = ((ImageEditItemScene) objFirst).LLLILZ();
        List<View> listXs = LLLILZLLLI().Xs();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listXs) {
            View view = (View) obj;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.interact.view.InteractStickerBaseView");
            Integer num = ((C742870SyI) view).getInteractStickerStruct().imageIndex;
            int i = this.C;
            if (num != null && num.intValue() == i) {
                arrayList.add(obj);
            }
        }
        boolean z = !arrayList.isEmpty();
        CoverPublishModel coverPublishModel = LLLIIL().getCoverPublishModel();
        Intrinsics.checkNotNullExpressionValue(coverPublishModel, "getCoverPublishModel(...)");
        boolean hasCoverText = coverPublishModel.getEffectTextModel().getHasCoverText();
        ArrayList<ImageStickerItemModel> stickers = getItems().get(this.C).getStickerInfo().getStickers();
        if ((stickers == null || stickers.isEmpty()) && !hasCoverText && !zLLLILZ && !z) {
            LLLLIILL(false);
            return;
        }
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = contextRequireSceneContext.getString(R.string.__res_0x7f1107cc);
        c1drd.LIZIZ(contextRequireSceneContext.getString(R.string.__res_0x7f1107cb), new ACListenerS544S0100000_17(this, 38));
        c1drd.LIZ(contextRequireSceneContext.getString(R.string.__res_0x7f1107ca), new ACListenerS544S0100000_17(this, 39));
        CreativeStyleDialogFactory.LIZ(contextRequireSceneContext, 1302, c1drd).show();
    }

    public final boolean LLLIZZ() {
        String str;
        String str2;
        boolean zEquals$default;
        Float fValueOf;
        Float fValueOf2;
        VideoPublishEditModel videoPublishEditModel;
        VideoPublishEditModel videoPublishEditModel2;
        boolean z;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        MainBusinessContext mainBusinessContext;
        Integer numValueOf3;
        String str3;
        String str4;
        ImageAlbumData imageAlbumData;
        ImageEditBean imageEditBean;
        ImageEditBean imageEditBean2;
        EditImportModel editImportModel;
        ImageBeatModel imageBeatModel;
        if (this.Q) {
            return true;
        }
        Map<Integer, AbstractC2274651Dts> map = LLLIIIIL().g;
        if (!map.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (entry.getValue() instanceof ImageEditItemScene) {
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.image.ImageEditItemScene");
                    if (((ImageEditItemScene) value).oa1()) {
                        return true;
                    }
                }
            }
        }
        VideoPublishEditModel videoPublishEditModel3 = this.d;
        if (videoPublishEditModel3 != null) {
            str = videoPublishEditModel3.musicId;
        } else {
            str = null;
        }
        VideoPublishEditModel videoPublishEditModelLLLIIL = LLLIIL();
        if (videoPublishEditModelLLLIIL != null) {
            str2 = videoPublishEditModelLLLIIL.musicId;
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str)) {
            zEquals$default = TextUtils.isEmpty(str2);
        } else {
            zEquals$default = StringsKt__StringsJVMKt.equals$default(str, str2, false, 2, null);
        }
        if (zEquals$default) {
            VideoPublishEditModel videoPublishEditModel4 = this.d;
            if (videoPublishEditModel4 != null) {
                fValueOf = Float.valueOf(videoPublishEditModel4.voiceVolume);
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, LLLIIL().voiceVolume)) {
                VideoPublishEditModel videoPublishEditModel5 = this.d;
                if (videoPublishEditModel5 != null) {
                    fValueOf2 = Float.valueOf(videoPublishEditModel5.musicVolume);
                } else {
                    fValueOf2 = null;
                }
                if (Intrinsics.areEqual(fValueOf2, LLLIIL().musicVolume) && (videoPublishEditModel = this.d) != null && videoPublishEditModel.mMusicStart == LLLIIL().mMusicStart && (videoPublishEditModel2 = this.d) != null && videoPublishEditModel2.mMusicEnd == LLLIIL().mMusicEnd) {
                    VideoPublishEditModel videoPublishEditModel6 = this.d;
                    if (videoPublishEditModel6 != null && (editImportModel = videoPublishEditModel6.getEditImportModel()) != null && (imageBeatModel = editImportModel.getImageBeatModel()) != null && imageBeatModel.getImageBeatState() > 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageBeatModel imageBeatModel2 = LLLIIL().getEditImportModel().getImageBeatModel();
                    if (imageBeatModel2 != null && imageBeatModel2.getImageBeatState() > 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z == z2) {
                        if (LLLIIL().getImageAlbumData() != null && !C410370FwG.LIZ(LLLIIL().getImageAlbumData().getImageAlbumItems())) {
                            List<ImageEditBean> imageAlbumItems = LLLIIL().getImageAlbumData().getImageAlbumItems();
                            if (imageAlbumItems != null) {
                                numValueOf = Integer.valueOf(imageAlbumItems.size());
                            } else {
                                numValueOf = null;
                            }
                            List<ImageEditBean> list = this.c;
                            if (list != null) {
                                numValueOf2 = Integer.valueOf(((ArrayList) list).size());
                            } else {
                                numValueOf2 = null;
                            }
                            if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                return true;
                            }
                            VideoPublishEditModel videoPublishEditModel7 = this.V;
                            VideoPublishEditModel mModel = LLLIIL();
                            Intrinsics.checkNotNullParameter(mModel, "mModel");
                            if (videoPublishEditModel7 != null) {
                                mainBusinessContext = videoPublishEditModel7.getMainBusinessContext();
                            } else {
                                mainBusinessContext = null;
                            }
                            InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
                            List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 19, interactTrackPage);
                            List<InteractStickerStruct> listLJIIJJI2 = C0TMS.LJIIJJI(mModel.getMainBusinessContext(), 19, interactTrackPage);
                            if (listLJIIJJI == null) {
                                if (listLJIIJJI2 != null) {
                                    return true;
                                }
                            } else {
                                if (listLJIIJJI2 == null) {
                                    return true;
                                }
                                Integer numValueOf4 = Integer.valueOf(listLJIIJJI.size());
                                if (listLJIIJJI2 != null) {
                                    numValueOf3 = Integer.valueOf(listLJIIJJI2.size());
                                } else {
                                    numValueOf3 = null;
                                }
                                if (!Intrinsics.areEqual(numValueOf4, numValueOf3)) {
                                    return true;
                                }
                                int size = listLJIIJJI2.size();
                                for (int i = 0; i < size; i++) {
                                    TagInteractionStickerStruct tagInteractionStickerStruct = listLJIIJJI.get(i).tagInteraction;
                                    if (tagInteractionStickerStruct != null) {
                                        str3 = tagInteractionStickerStruct.title;
                                    } else {
                                        str3 = null;
                                    }
                                    TagInteractionStickerStruct tagInteractionStickerStruct2 = listLJIIJJI2.get(i).tagInteraction;
                                    if (tagInteractionStickerStruct2 != null) {
                                        str4 = tagInteractionStickerStruct2.title;
                                    } else {
                                        str4 = null;
                                    }
                                    if (!Intrinsics.areEqual(str3, str4) || !Intrinsics.areEqual(listLJIIJJI.get(i).getTrackList(), listLJIIJJI2.get(i).getTrackList())) {
                                        return true;
                                    }
                                }
                            }
                            VideoPublishEditModel videoPublishEditModel8 = this.V;
                            if (videoPublishEditModel8 != null) {
                                imageAlbumData = videoPublishEditModel8.getImageAlbumData();
                            } else {
                                imageAlbumData = null;
                            }
                            if (VideoPublishEditModelExt.LJII(imageAlbumData, LLLIIL().getImageAlbumData())) {
                                return true;
                            }
                            int size2 = LLLIIL().getImageAlbumData().getImageAlbumItems().size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                List<ImageEditBean> list2 = this.c;
                                if (list2 != null) {
                                    imageEditBean = (ImageEditBean) ((ArrayList) list2).get(i2);
                                } else {
                                    imageEditBean = null;
                                }
                                List<ImageEditBean> imageAlbumItems2 = LLLIIL().getImageAlbumData().getImageAlbumItems();
                                if (imageAlbumItems2 != null) {
                                    imageEditBean2 = imageAlbumItems2.get(i2);
                                } else {
                                    imageEditBean2 = null;
                                }
                                if (C0S51.LIZIZ(imageEditBean, imageEditBean2)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final String LLJLLIL(FilterBean filterBean) {
        if (filterBean == null) {
            return null;
        }
        String resId = filterBean.getResId();
        Intrinsics.checkNotNullExpressionValue(resId, "getResId(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resId);
        sb.append(LLLIIL().getImageAlbumData().getImageAlbumItems().get(this.C).getOriginalImageInfo().getFilePath());
        return StringBuilderCache.release(sb);
    }

    public final void LLLJIL(final Function0<Unit> function0) {
        if (LLLILZJ() != null && LLLILZ() != null) {
            ViewGroup viewGroupLLLILZJ = LLLILZJ();
            Intrinsics.checkNotNull(viewGroupLLLILZJ);
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewGroupLLLILZJ.animate().alpha(0.0f);
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAlpha, "alpha(...)");
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator());
            viewPropertyAnimatorAlpha.setDuration(200L);
            viewPropertyAnimatorAlpha.setListener(new AnimatorListenerAdapter() { // from class: X.0S5k
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Activity activity = this.a.getActivity();
                    if (activity != null && activity.isFinishing()) {
                        return;
                    }
                    LottieAnimationView lottieAnimationViewLLLILZ = this.a.LLLILZ();
                    Intrinsics.checkNotNull(lottieAnimationViewLLLILZ);
                    lottieAnimationViewLLLILZ.removeAllAnimatorListeners();
                    LottieAnimationView lottieAnimationViewLLLILZ2 = this.a.LLLILZ();
                    Intrinsics.checkNotNull(lottieAnimationViewLLLILZ2);
                    lottieAnimationViewLLLILZ2.removeAllUpdateListeners();
                    ViewGroup viewGroupLLLILZJ2 = this.a.LLLILZJ();
                    Intrinsics.checkNotNull(viewGroupLLLILZJ2);
                    viewGroupLLLILZJ2.setVisibility(8);
                    LottieAnimationView lottieAnimationViewLLLILZ3 = this.a.LLLILZ();
                    Intrinsics.checkNotNull(lottieAnimationViewLLLILZ3);
                    if (lottieAnimationViewLLLILZ3.isAnimating()) {
                        LottieAnimationView lottieAnimationViewLLLILZ4 = this.a.LLLILZ();
                        Intrinsics.checkNotNull(lottieAnimationViewLLLILZ4);
                        lottieAnimationViewLLLILZ4.cancelAnimation();
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final void LLLJL(boolean z) {
        String str;
        LLLIIL().getPublishSafeModel().setClickStoryPublishBtnTime(Long.valueOf(System.currentTimeMillis()));
        VideoPublishEditModel videoPublishEditModelLLLIIL = LLLIIL();
        if (LLLIIL().isEditPageIMShare()) {
            str = "send_message";
        } else {
            str = "quick_publish";
        }
        EditorMobHelper.LJ(videoPublishEditModelLLLIIL, str, LLLIZZ(), true);
        LLLL(new ALambdaS130S0110000_17(this, z, 10), true);
    }

    public final void LLJJL(Activity activity) {
        ShareContext shareContext;
        Intent intent;
        Activity activity2 = getActivity();
        Serializable serializableExtra = null;
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            serializableExtra = intent.getSerializableExtra("extra_share_context");
        }
        if ((serializableExtra instanceof ShareContext) && (shareContext = (ShareContext) serializableExtra) != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(getActivity(), shareContext);
        }
        C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void LLLLIILLL(DraftSaveFrom draftSaveFrom) {
        boolean z;
        VideoEditPageMobHelper.LJJZZI(LLLIIL(), draftSaveFrom);
        LLLIIL().getPublishSafeModel().setClickSaveDraftBtnTime(Long.valueOf(System.currentTimeMillis()));
        DraftSaveFrom draftSaveFrom2 = DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT;
        if (draftSaveFrom == draftSaveFrom2) {
            LLLIIL().setSaveDraftFromBegForStay();
        } else {
            LLLIIL().setQuickSaveDraft();
        }
        if (draftSaveFrom != draftSaveFrom2 && draftSaveFrom != DraftSaveFrom.IMAGE_EDIT_CLICK_SAVE) {
            z = false;
        } else {
            z = true;
        }
        EditorMobHelper.LJ(LLLIIL(), "save_draft", LLLIZZ(), z);
        LLLL(new ALambdaS77S0210000_9(this, draftSaveFrom, z, 2), true);
    }

    public final void LLLLLIL(boolean z) {
        Drawable drawable;
        int i;
        Activity activity;
        int i2;
        InterfaceC719860S5l interfaceC719860S5lLLLFF = LLLFF();
        if (z) {
            Activity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            drawable = ContextCompat.getDrawable(activity2, EditToolbarIconProvider.LIZ(9, 1));
            Intrinsics.checkNotNull(drawable);
        } else {
            Activity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            drawable = ContextCompat.getDrawable(activity3, EditToolbarIconProvider.LIZ(9, 2));
            Intrinsics.checkNotNull(drawable);
        }
        interfaceC719860S5lLLLFF.L80(drawable);
        InterfaceC719860S5l interfaceC719860S5lLLLFF2 = LLLFF();
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4);
        if (z) {
            i = R.string.__res_0x7f110764;
        } else {
            i = R.string.__res_0x7f110763;
        }
        String string = activity4.getString(i);
        Intrinsics.checkNotNull(string);
        interfaceC719860S5lLLLFF2.Zz(string);
        InterfaceC719860S5l interfaceC719860S5lLLLFF3 = LLLFF();
        if (z) {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            i2 = R.string.__res_0x7f110762;
        } else {
            activity = getActivity();
            Intrinsics.checkNotNull(activity);
            i2 = R.string.__res_0x7f110761;
        }
        String string2 = activity.getString(i2);
        Intrinsics.checkNotNull(string2);
        interfaceC719860S5lLLLFF3.jH(string2);
    }

    public final void LLLLLLLLL(int i) {
        Object value = this.y1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(String.valueOf(i + 1));
        Object value2 = this.y1.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setContentDescription(getResources().getString(R.string.__res_0x7f1107d4, Integer.valueOf(i)));
        Object value3 = this.x1.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((DotIndicatorView) value3).setSelectedIndex(i);
        InterfaceC719750S5a interfaceC719750S5a = (InterfaceC719750S5a) this.j.getValue();
        if (interfaceC719750S5a != null) {
            interfaceC719750S5a.fJ0(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public final void LLJJIJIIJIL(VideoPublishEditModel model) {
        ?? EmptyList;
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(model, "model");
        C719830S5i c719830S5iLLLIIIIL = LLLIIIIL();
        c719830S5iLLLIIIIL.getClass();
        c719830S5iLLLIIIIL.c = model;
        c719830S5iLLLIIIIL.a.clear();
        c719830S5iLLLIIIIL.a.addAll(model.getImageAlbumData().getImageAlbumItems());
        c719830S5iLLLIIIIL.notifyDataSetChanged();
        this.Z.getValue().getClass();
        String creationId = model.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        VEImageCacheManager vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(creationId);
        if (vEImageCacheManagerLJIIIIZZ != null) {
            ImageAlbumData imageAlbumData = model.getImageAlbumData();
            if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                for (ImageEditBean imageEditBean : imageAlbumItems) {
                    String originFilePath = imageEditBean.getOriginalImageInfo().getOriginFilePath();
                    if (originFilePath == null) {
                        originFilePath = imageEditBean.getOriginalImageInfo().getOriginPath();
                    }
                    EmptyList.add(originFilePath);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            vEImageCacheManagerLJIIIIZZ.LIZIZ(C0SDU.LJIIL(EmptyList));
        }
    }

    public final void LLLLIILL(boolean z) {
        ImageEditBean imageEditBean = LLLIIL().getImageAlbumData().getImageAlbumItems().get(this.C);
        if (imageEditBean.getImageAdjustInfo() == null) {
            C1G59.LJIILIIL(C1776250wDM.LIZIZ, "ImageAdjust: showPanel imageAdjustInfo is null generate new instance");
            imageEditBean.setImageAdjustInfo(new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f));
        }
        if (z) {
            LLLIIL().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
        }
        ImageAdjustViewModel imageAdjustViewModel = (ImageAdjustViewModel) this.R.getValue();
        String creationId = LLLIIL().getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        int i = this.C;
        String originFilePathBeforeCheck = imageEditBean.getOriginalImageInfo().getOriginFilePathBeforeCheck();
        ImageAdjustInfo imageAdjustInfo = imageEditBean.getImageAdjustInfo();
        Intrinsics.checkNotNull(imageAdjustInfo);
        imageAdjustViewModel.Zk1(i, creationId, imageAdjustInfo, originFilePathBeforeCheck);
        ImageAdjustMobClick.LIZ(this.C, LLLIIL());
    }

    public final void LLLLIL(VideoPublishEditModel videoPublishEditModel) {
        ArrayList<AVChallenge> arrayList;
        ChallengeModel challenge;
        List<AVChallenge> challengeList;
        AVChallenge aVChallenge;
        ChallengeCenter challengeCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveDraft]: save draft creation id = ");
        sb.append(videoPublishEditModel.getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        ChallengeCenter challengeCenter2 = videoPublishEditModel.getChallengeCenter();
        if (challengeCenter2 == null || (arrayList = challengeCenter2.getNonRedundantChallenges()) == null) {
            arrayList = new ArrayList<>();
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && (aVChallenge = aVMusic.challenge) != null && !arrayList.contains(aVChallenge) && (challengeCenter = videoPublishEditModel.getChallengeCenter()) != null) {
            challengeCenter.offerChallenge(IChallengeCenter.Type.MUSIC, IChallengeCenter.Status.SHOOT, aVChallenge);
        }
        if (C416000GCt.LIZ()) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new ImageEditingRootScene$saveDraft$2(videoPublishEditModel, arrayList, null), 2, null);
            return;
        }
        AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(videoPublishEditModel);
        awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
        if (awemeDraftLIZLLL.LJJIJ().getChallenge() == null) {
            awemeDraftLIZLLL.LJJIJ().setChallenge(new ChallengeModel(null, null, null, new ArrayList(), new ArrayList()));
        }
        AwemeDraftModel awemeDraftModelLJJIJ = awemeDraftLIZLLL.LJJIJ();
        if (awemeDraftModelLJJIJ != null && (challenge = awemeDraftModelLJJIJ.getChallenge()) != null && (challengeList = challenge.getChallengeList()) != null) {
            challengeList.addAll(arrayList);
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
        DraftSaveFrom draftSaveFrom = DraftSaveFrom.EDIT_ROOT_SCENE;
        Intrinsics.checkNotNull(awemeDraftLIZLLL);
        draftServiceOld2.LIZ(draftSaveFrom, awemeDraftLIZLLL, true, null);
    }

    public ImageEditingRootScene(ObjectContainer activityIOCContainer) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        this.a = activityIOCContainer;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 963));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 940));
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC719780S5d.class);
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC719750S5a.class);
        this.o = new C744800T3j(null, 7);
        this.q = -1;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 747));
        this.f13843t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 946));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 942));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 939));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 932));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 965));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 967));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(829));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 961));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 962));
        this.E = true;
        this.F = 1.0f;
        this.G = true;
        this.H = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
        this.I = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.f13838J = GamoraAlsExtKt.LIZ(this, C0R7N.class);
        this.K = GamoraAlsExtKt.LIZ(this, InterfaceC720500S7x.class);
        this.L = new CompositeDisposable();
        this.M = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.N = GamoraAlsExtKt.LIZ(this, InterfaceC716750RxG.class);
        this.f13839O = GamoraAlsExtKt.LIZIZ(this, InterfaceC727360SYh.class);
        this.P = GamoraAlsExtKt.LIZ(this, InterfaceC709100Rkv.class);
        this.R = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 964));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 931));
        this.f13841Y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 936));
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 935));
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 933));
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 934));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 941));
        this.b1 = -1;
        this.g1 = -1;
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 955));
        this.u1 = true;
        this.v1 = true;
        this.x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 930));
        this.y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 943));
        this.C1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 944));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene.LLJJJIL(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0229  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLLLLL(MultiImageSelectionDialog multiImageSelectionDialog, IntRange intRange) {
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(LLLIIL());
        VEImagePublishEditPresenter vEImagePublishEditPresenter = this.r;
        if (vEImagePublishEditPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVEImagePresenter");
            vEImagePublishEditPresenter = null;
        }
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
        VEImagePublishEditPresenter.LJ(vEImagePublishEditPresenter, videoPublishEditModelMakeCopy, intRange, null, new ALambdaS593S0200000_17(multiImageSelectionDialog, intRange, 7), 188);
    }

    public final void LLLL(Function0 function0, boolean z) {
        boolean z2;
        Iterator it = ((LinkedHashMap) LLLIIIIL().g).entrySet().iterator();
        while (it.hasNext()) {
            AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) ((Map.Entry) it.next()).getValue();
            if (abstractC2274651Dts instanceof ImageEditItemScene) {
                ((ImageEditItemScene) abstractC2274651Dts).LLLLLLLLLL();
            }
        }
        LLLILZLLLI().rZ();
        if (!z) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Context sceneContext = getSceneContext();
        if (sceneContext == null) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.W;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        int width = viewGroup.getWidth();
        ViewGroup viewGroup2 = this.W;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup2 = null;
        }
        int height = viewGroup2.getHeight();
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            width = (viewPager.getWidth() - viewPager.getPaddingLeft()) - viewPager.getPaddingRight();
            height = (viewPager.getHeight() - viewPager.getPaddingTop()) - viewPager.getPaddingBottom();
        }
        Pair pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
        ((Number) pair.getFirst()).intValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        ImageNextStepWorkMobHelper imageNextStepWorkMobHelper = (ImageNextStepWorkMobHelper) this.u.getValue();
        imageNextStepWorkMobHelper.LIZIZ = 0L;
        imageNextStepWorkMobHelper.LIZJ = 0;
        imageNextStepWorkMobHelper.LIZLLL = 0L;
        imageNextStepWorkMobHelper.LJ = 0L;
        imageNextStepWorkMobHelper.LIZIZ = System.currentTimeMillis();
        int i = 0;
        for (Object obj : LLLIIL().getImageAlbumData().getImageAlbumItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageEditBean imageEditBean = (ImageEditBean) obj;
            Iterator<ImageStickerItemModel> it2 = imageEditBean.getStickerInfo().getStickers().iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                ImageStickerItemModel next = it2.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ImageStickerItemModel imageStickerItemModel = next;
                if (imageStickerItemModel.getType() == 2) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TextStickerViewV2 textStickerViewV2 = new TextStickerViewV2(sceneContext, new C0SFP(C734120SkB.LJI(imageStickerItemModel)), new C734710Sl8(new StickerContainer(sceneContext, null, 6, 0)));
                    textStickerViewV2.LJIIL(imageStickerItemModel.getOffsetX(), imageStickerItemModel.getOffsetY());
                    textStickerViewV2.LJIILJJIL(imageStickerItemModel.getScale());
                    textStickerViewV2.LJIILIIL(imageStickerItemModel.getAngle());
                    String strLIZ = C727590SZe.LIZ(i3, C2268221DjV.LIZ().LJJIJL().LIZIZ(LLLIIL().getEditContextModel().getCreationId(), DraftResourceType.STICKER));
                    Bitmap bitmapLIZIZ = C727590SZe.LIZIZ(textStickerViewV2, imageEditBean.getWidth(), iIntValue, imageEditBean.getWidth(), iIntValue);
                    if (imageEditBean.getWidth() > bitmapLIZIZ.getWidth()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), Integer.valueOf(bitmapLIZIZ.getWidth()));
                    Integer numValueOf = Integer.valueOf(imageEditBean.getWidth());
                    if (objLIZ == null) {
                        objLIZ = numValueOf;
                    }
                    int iIntValue2 = ((Number) objLIZ).intValue();
                    if (iIntValue > imageEditBean.getHeight()) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZIZ, 0, (int) ((iIntValue - imageEditBean.getHeight()) * 0.5f), iIntValue2, imageEditBean.getHeight());
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        C727590SZe.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strLIZ);
                    } else {
                        C727590SZe.LIZJ(bitmapLIZIZ, strLIZ);
                    }
                    imageStickerItemModel.setFilePath(strLIZ);
                    ImageNextStepWorkMobHelper imageNextStepWorkMobHelper2 = (ImageNextStepWorkMobHelper) this.u.getValue();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    imageNextStepWorkMobHelper2.LIZJ++;
                    imageNextStepWorkMobHelper2.LIZLLL += jCurrentTimeMillis2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ImageNextStep:compileText] compile ");
                    sb.append(1);
                    sb.append(" text cost ");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(", total compile ");
                    sb.append(imageNextStepWorkMobHelper2.LIZJ);
                    sb.append(" cost ");
                    sb.append(imageNextStepWorkMobHelper2.LIZLLL);
                    StringBuilderCache.release(sb);
                    C1370670lfC tag = C1370670lfC.LIZIZ;
                    int i5 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }
                i3 = i4;
            }
            if (i == LLLIIL().getCoverPublishModel().getImageCurrentIndex()) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                new ImagePreviewCoverTask(LLLIIL(), imageEditBean, i).run();
                ImageNextStepWorkMobHelper imageNextStepWorkMobHelper3 = (ImageNextStepWorkMobHelper) this.u.getValue();
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                imageNextStepWorkMobHelper3.LJ = jCurrentTimeMillis4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[ImageNextStep:compileCover] compile cover cost ");
                sb2.append(jCurrentTimeMillis4);
                StringBuilderCache.release(sb2);
                C1370670lfC tag2 = C1370670lfC.LIZIZ;
                int i6 = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag2, "tag");
            }
            i = i2;
        }
        ((ImageNextStepWorkMobHelper) this.u.getValue()).LIZ();
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dfb, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.W = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hf7);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = C0S5Y.LIZ(context, viewGroup2);
        ViewGroup viewGroup3 = this.W;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return viewGroup3;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}

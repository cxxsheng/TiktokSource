package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.AbstractC1660530tCi;
import X.C1656730t6a;
import X.C1659950tBm;
import X.C1660350tCQ;
import X.C1660540tCj;
import X.C1660560tCl;
import X.C1661950tF0;
import X.C1662890tGW;
import X.C1665420tKb;
import X.C1665620tKv;
import X.C1665820tLF;
import X.C1748690vUu;
import X.C506910Jna;
import X.InterfaceC1028620clV;
import X.InterfaceC1659940tBl;
import X.InterfaceC1660550tCk;
import X.InterfaceC1661880tEt;
import X.RunnableC1664380tIv;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.StickerVHPresenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.adaptation.AdaptationVnStickerStrategyExp;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.setting.TagGroupOptResize;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.TagBean;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StickerVHPresenter extends CommonVHPresenter implements InterfaceC1661880tEt {
    public final ExtendVideoHolderAbility p;
    public final Lazy q;
    public final InteractTagViewGroup r;
    public final InteractStickerContainer s;

    /* renamed from: t, reason: collision with root package name */
    public final InteractStickerContainer f7806t;
    public InteractStickerParams u;
    public final C1661950tF0 v;
    public final C1656730t6a w;
    public boolean x;
    public RunnableC1664380tIv y;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        this.x = false;
    }

    @Override // X.InterfaceC1661880tEt
    public final void tryDismissInteractStickerPop() {
        InteractStickerLayoutManager layoutManager = this.s.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.LIZ();
        }
        InteractStickerLayoutManager layoutManager2 = this.f7806t.getLayoutManager();
        if (layoutManager2 != null) {
            layoutManager2.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJJI() {
        AbstractC1660530tCi abstractC1660530tCi;
        CommonHorizonParams commonHorizonParams = this.k;
        String str = C1660560tCl.LIZIZ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(C1660560tCl.LIZJ);
        if (interfaceC1659940tBlLIZ instanceof C1660540tCj) {
            abstractC1660530tCi = (AbstractC1660530tCi) interfaceC1659940tBlLIZ;
        } else {
            abstractC1660530tCi = null;
        }
        if (abstractC1660530tCi == null || !((Boolean) abstractC1660530tCi.LIZ).booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    public final void LJIIIZ() {
        ArrayList arrayList;
        CommonHorizonStruct commonHorizonStruct = this.l;
        if (commonHorizonStruct == null) {
            return;
        }
        List<InteractStickerStruct> list = commonHorizonStruct.getUrlStruct().interactionStickers;
        if (StickersContainerUnify.isOpen()) {
            ArrayList arrayList2 = null;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                    Intrinsics.checkNotNull(interactStickerStruct);
                    if (StickersContainerUnify.useNewStickerPosition(interactStickerStruct)) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) obj2;
                    Intrinsics.checkNotNull(interactStickerStruct2);
                    if (!StickersContainerUnify.useNewStickerPosition(interactStickerStruct2)) {
                        arrayList2.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            InteractStickerContainer interactStickerContainer = this.f7806t;
            ArrayList arrayListEmptyList = arrayList;
            if (arrayList == null) {
                arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            InteractStickerParams interactStickerParams = this.u;
            InteractSceneType interactSceneType = InteractSceneType.INTERACT;
            interactStickerContainer.bindSticker(arrayListEmptyList, interactStickerParams, interactSceneType, this.k.getAweme(), 0);
            InteractStickerContainer interactStickerContainer2 = this.s;
            ArrayList arrayListEmptyList2 = arrayList2;
            if (arrayList2 == null) {
                arrayListEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            interactStickerContainer2.bindSticker(arrayListEmptyList2, this.u, interactSceneType, this.k.getAweme(), 0);
            return;
        }
        if (list != null && (!list.isEmpty())) {
            this.s.bindSticker(list, this.u, InteractSceneType.INTERACT, this.k.getAweme(), 0);
        }
    }

    public final void LJIIJ() {
        InterfaceC1028620clV interfaceC1028620clV;
        C1660560tCl c1660560tCl;
        List<InteractStickerStruct> list;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        List<TagBean> list3;
        CommonHorizonStruct commonHorizonStruct = this.l;
        if (commonHorizonStruct == null) {
            return;
        }
        InteractTagViewGroup interactTagViewGroup = this.r;
        C1661950tF0 c1661950tF0 = this.v;
        InteractStickerParams.InteractSceneType interactSceneType = null;
        if (c1661950tF0 != null) {
            interfaceC1028620clV = c1661950tF0.LIZ;
        } else {
            interfaceC1028620clV = null;
        }
        interactTagViewGroup.setListener(interfaceC1028620clV);
        String str = C1660560tCl.LIZIZ;
        String str2 = C1660560tCl.LIZIZ;
        InterfaceC1660550tCk bizData = commonHorizonStruct.getBizData(str2);
        if ((bizData instanceof C1660560tCl) && bizData != null) {
            InterfaceC1660550tCk bizData2 = commonHorizonStruct.getBizData(str2);
            if (bizData2 instanceof C1660560tCl) {
                c1660560tCl = (C1660560tCl) bizData2;
            } else {
                c1660560tCl = null;
            }
        } else {
            c1660560tCl = new C1660560tCl();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-KEY>(...)");
            commonHorizonStruct.putBizData(str2, c1660560tCl);
        }
        List<InteractStickerStruct> list4 = commonHorizonStruct.getUrlStruct().interactionStickers;
        if (list4 != null && C1748690vUu.LIZIZ(list4)) {
            list = commonHorizonStruct.getUrlStruct().interactionStickers;
        } else {
            Aweme aweme = this.k.getAweme();
            if (aweme != null && (list2 = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, this.h)) != null) {
                list = imageUrlStruct.interactionStickers;
            } else {
                list = null;
            }
        }
        if ((c1660560tCl == null || (list3 = c1660560tCl.LIZ) == null || list3.isEmpty()) && list != null && (!list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((InteractStickerStruct) obj).getType() == 19) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
                Intrinsics.checkNotNull(interactStickerStruct);
                TagBean tagBeanLIZ = C1665820tLF.LIZ(interactStickerStruct, this.k.getAweme(), this.k.getEventType());
                if (tagBeanLIZ != null) {
                    arrayList.add(tagBeanLIZ);
                }
            }
            if (c1660560tCl != null) {
                c1660560tCl.LIZ = arrayList;
            }
        }
        InteractTagViewGroup interactTagViewGroup2 = this.r;
        Aweme aweme2 = this.k.getAweme();
        String eventType = this.k.getEventType();
        InteractStickerParams interactStickerParams = this.u;
        if (interactStickerParams != null) {
            interactSceneType = interactStickerParams.LJIL;
        }
        interactTagViewGroup2.LIZJ(commonHorizonStruct, aweme2, eventType, interactSceneType);
    }

    public final void LJIILIIL() {
        List<InteractStickerStruct> interactStickerStructs;
        ViewGroup.LayoutParams layoutParams = ((View) this.q.getValue()).getLayoutParams();
        StickerUtils stickerUtils = StickerUtils.INSTANCE;
        Aweme aweme = this.k.getAweme();
        stickerUtils.getClass();
        NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme);
        Context context = ((View) this.q.getValue()).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fLJ = StickerUtils.LJ(normalTrackTimeStampLIZLLL, context);
        Context context2 = ((View) this.q.getValue()).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fLIZJ = StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, context2);
        if (layoutParams != null) {
            int i = layoutParams.width;
            int i2 = (int) ((i * fLIZJ) / fLJ);
            if (layoutParams != null) {
                ViewGroup.LayoutParams layoutParams2 = this.r.getLayoutParams();
                if (layoutParams2 != null) {
                    Aweme aweme2 = this.k.getAweme();
                    if (aweme2 != null) {
                        interactStickerStructs = aweme2.getInteractStickerStructs();
                    } else {
                        interactStickerStructs = null;
                    }
                    if (StickersContainerUnify.useNewTagViewGroupSize(interactStickerStructs)) {
                        layoutParams2.width = layoutParams.width;
                        layoutParams2.height = i2;
                        this.r.setUseNewTagViewGroupSize(true);
                    } else {
                        layoutParams2.width = layoutParams.width;
                        layoutParams2.height = layoutParams.height;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams2);
                    this.r.setImageWidth(Integer.valueOf(layoutParams.width));
                    this.r.setImageHeight(Integer.valueOf(layoutParams.height));
                    if (TagGroupOptResize.isOpen() && AdaptationVnStickerStrategyExp.LIZ() == 2 && AdaptationOptimizeVnExperiment.LIZ()) {
                        this.r.setPadding(0, ScreenUtils.getStatusBarHeight(), 0, 0);
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = this.s.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = layoutParams.width;
                    layoutParams3.height = layoutParams.height;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams3);
                    this.s.LIZJ(this.u, new C1665620tKv(layoutParams.width, layoutParams.height, 0, 0), AFLambdaS300S0000000_4.get$arr$(120));
                }
                ViewGroup.LayoutParams layoutParams4 = this.f7806t.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = i;
                    layoutParams4.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f7806t, layoutParams4);
                    this.f7806t.LIZJ(this.u, new C1665620tKv(i, i2, 0, 0), AFLambdaS300S0000000_4.get$arr$(BuildConfig.VERSION_CODE));
                    return;
                }
                return;
            }
            return;
        }
        ScreenUtils.getScreenWidth(((View) this.q.getValue()).getContext());
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        this.x = true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        RunnableC1664380tIv runnableC1664380tIv = this.y;
        if (runnableC1664380tIv != null) {
            QmiHandler.removeCallbacks2(HorizonExecutors.LIZ, runnableC1664380tIv);
            this.y = null;
        }
        InteractTagViewGroup interactTagViewGroup = this.r;
        interactTagViewGroup.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactTagViewGroup);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        InteractStickerLayoutManager layoutManager = this.s.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.LIZ();
        }
        InteractStickerLayoutManager layoutManager2 = this.f7806t.getLayoutManager();
        if (layoutManager2 != null) {
            layoutManager2.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0tIv, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(final CommonHorizonStruct struct, final int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (C1660350tCQ.LIZ.optimizeStickerBind) {
            ?? r1 = new Runnable() { // from class: X.0tIv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StickerVHPresenter stickerVHPresenter = this.a;
                    stickerVHPresenter.y = null;
                    stickerVHPresenter.LJIIL(struct, i);
                }
            };
            this.y = r1;
            HorizonExecutors.LIZ.post(r1);
            return;
        }
        LJIIL(struct, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerVHPresenter(C1662890tGW vhContext, ExtendVideoHolderAbility ability) {
        C1661950tF0 c1661950tF0;
        Object objLIZ;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.p = ability;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 131));
        this.r = (InteractTagViewGroup) this.e.LIZIZ(R.id.lq4);
        this.s = (InteractStickerContainer) this.e.LIZIZ(R.id.l3n);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.j24);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f7806t = (InteractStickerContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CommonHorizonParams commonHorizonParams = this.k;
        String str = C1661950tF0.LIZIZ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(C1661950tF0.LIZIZ);
        if (interfaceC1659940tBlLIZ instanceof C1661950tF0) {
            c1661950tF0 = (C1661950tF0) interfaceC1659940tBlLIZ;
        } else {
            c1661950tF0 = null;
        }
        this.v = c1661950tF0;
        CommonHorizonModel commonHorizonModel = this.k.LJIJ;
        if (commonHorizonModel != null) {
            String str2 = C1656730t6a.LIZIZ;
            objLIZ = commonHorizonModel.LIZ(C1656730t6a.LIZIZ);
        } else {
            objLIZ = null;
        }
        this.w = objLIZ instanceof C1656730t6a ? (C1656730t6a) objLIZ : null;
    }

    public final void LJIIL(CommonHorizonStruct commonHorizonStruct, int i) {
        VideoItemParams videoItemParams;
        C1665420tKb c1665420tKb = new C1665420tKb();
        c1665420tKb.LIZ = this.k.getAweme();
        c1665420tKb.LIZJ = this.k.LJJIIZ;
        C1656730t6a c1656730t6a = this.w;
        if (c1656730t6a != null) {
            videoItemParams = c1656730t6a.LIZ;
        } else {
            videoItemParams = null;
        }
        c1665420tKb.LIZIZ = videoItemParams;
        this.u = c1665420tKb.LIZ();
        if (!ABManager.getInstance().getBooleanValue(true, "sticker_vh_presenter_resize_switch", 31744, false) && LJIIJJI()) {
            LJIILIIL();
            LJIIJ();
            LJIIIZ();
        }
        this.n.b.LIZJ(this.d, new C506910Jna(new ALambdaS917S0100000_33(this, BuildConfig.VERSION_CODE)));
        CleanModeExecutor.INSTANCE.observeHolderClean(C1659950tBm.LIZ(this.k), this.k.getEventType(), new AObjectS170S0100000_33(this, 35));
        this.o.e.LIZJ(this.d, new C506910Jna(new ALambdaS917S0100000_33(this, 122)));
        this.o.g.LIZJ(this.d, new C506910Jna(new ALambdaS917S0100000_33(this, 123)));
        this.o.i.LIZJ(this.d, new C506910Jna(new ALambdaS133S0101000_33(this, i, 2)));
    }
}

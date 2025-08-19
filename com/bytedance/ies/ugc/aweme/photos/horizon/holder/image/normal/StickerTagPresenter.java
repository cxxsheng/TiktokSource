package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal;

import X.AbstractC1660530tCi;
import X.C1656730t6a;
import X.C1660350tCQ;
import X.C1660540tCj;
import X.C1660560tCl;
import X.C1661950tF0;
import X.C1662890tGW;
import X.C1665420tKb;
import X.C1665620tKv;
import X.C1665820tLF;
import X.C1748690vUu;
import X.C418520GMl;
import X.C506880JnX;
import X.InterfaceC1028620clV;
import X.InterfaceC1659940tBl;
import X.InterfaceC1660550tCk;
import X.RunnableC1664370tIu;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.StickerTagPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.TagBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StickerTagPresenter extends CommonVHPresenter {
    public InteractStickerParams p;
    public final InteractTagViewGroup q;
    public final InteractStickerContainer r;
    public final InteractStickerContainer s;

    /* renamed from: t, reason: collision with root package name */
    public final C1661950tF0 f7801t;
    public final C1656730t6a u;
    public boolean v;
    public RunnableC1664370tIu w;

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        this.v = false;
    }

    public final void tryDismissInteractStickerPop() {
        InteractStickerLayoutManager layoutManager;
        InteractStickerLayoutManager layoutManager2;
        InteractStickerContainer interactStickerContainer = this.r;
        if (interactStickerContainer != null && (layoutManager2 = interactStickerContainer.getLayoutManager()) != null) {
            layoutManager2.LIZ();
        }
        InteractStickerContainer interactStickerContainer2 = this.s;
        if (interactStickerContainer2 != null && (layoutManager = interactStickerContainer2.getLayoutManager()) != null) {
            layoutManager.LIZ();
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

    public final void LJIILIIL() {
        ImageUrlStruct urlStruct;
        CommonHorizonStruct commonHorizonStruct = this.l;
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            InteractStickerContainer interactStickerContainer = this.r;
            if (interactStickerContainer != null) {
                interactStickerContainer.LIZJ(this.p, new C1665620tKv(urlStruct.width, urlStruct.height, 0, 0), AFLambdaS331S0000000_33.get$arr$(51));
            }
            StickerUtils stickerUtils = StickerUtils.INSTANCE;
            Aweme aweme = this.k.getAweme();
            stickerUtils.getClass();
            NormalTrackTimeStamp normalTrackTimeStampLIZLLL = StickerUtils.LIZLLL(aweme);
            Context context = this.q.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fLJ = StickerUtils.LJ(normalTrackTimeStampLIZLLL, context);
            Context context2 = this.q.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fLIZJ = StickerUtils.LIZJ(normalTrackTimeStampLIZLLL, context2);
            int i = urlStruct.width;
            int i2 = (int) ((i * fLIZJ) / fLJ);
            InteractStickerContainer interactStickerContainer2 = this.s;
            if (interactStickerContainer2 != null) {
                interactStickerContainer2.LIZJ(this.p, new C1665620tKv(i, i2, 0, 0), AFLambdaS331S0000000_33.get$arr$(52));
            }
            CommonHorizonStruct commonHorizonStruct2 = this.l;
            if (commonHorizonStruct2 != null) {
                LJIIIZ(commonHorizonStruct2);
            }
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        tryDismissInteractStickerPop();
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        this.v = true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        super.LIZLLL(z);
        RunnableC1664370tIu runnableC1664370tIu = this.w;
        if (runnableC1664370tIu != null) {
            QmiHandler.removeCallbacks2(HorizonExecutors.LIZ, runnableC1664370tIu);
            this.w = null;
        }
        InteractTagViewGroup interactTagViewGroup = this.q;
        interactTagViewGroup.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactTagViewGroup);
        tryDismissInteractStickerPop();
        InteractStickerContainer interactStickerContainer = this.s;
        if (interactStickerContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(interactStickerContainer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerTagPresenter(C1662890tGW vhContext) {
        C1661950tF0 c1661950tF0;
        Object objLIZ;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.r = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l3n);
        this.s = (InteractStickerContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.j24);
        CommonHorizonParams commonHorizonParams = this.k;
        String str = C1661950tF0.LIZIZ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(C1661950tF0.LIZIZ);
        if (interfaceC1659940tBlLIZ instanceof C1661950tF0) {
            c1661950tF0 = (C1661950tF0) interfaceC1659940tBlLIZ;
        } else {
            c1661950tF0 = null;
        }
        this.f7801t = c1661950tF0;
        CommonHorizonModel commonHorizonModel = this.k.LJIJ;
        if (commonHorizonModel != null) {
            String str2 = C1656730t6a.LIZIZ;
            objLIZ = commonHorizonModel.LIZ(C1656730t6a.LIZIZ);
        } else {
            objLIZ = null;
        }
        this.u = objLIZ instanceof C1656730t6a ? (C1656730t6a) objLIZ : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    public final void LJIIIZ(CommonHorizonStruct commonHorizonStruct) {
        Integer numValueOf;
        ArrayList arrayList;
        List<InteractStickerStruct> listEmptyList = commonHorizonStruct.getUrlStruct().interactionStickers;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerTagPresenter.kt bindInteractStickers] sticker position, 绑定贴纸个数=");
        ArrayList arrayList2 = null;
        if (listEmptyList != null) {
            numValueOf = Integer.valueOf(listEmptyList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        if (StickersContainerUnify.isOpen()) {
            if (listEmptyList != null) {
                arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                    Intrinsics.checkNotNull(interactStickerStruct);
                    if (StickersContainerUnify.useNewStickerPosition(interactStickerStruct)) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : listEmptyList) {
                    InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) obj2;
                    Intrinsics.checkNotNull(interactStickerStruct2);
                    if (!StickersContainerUnify.useNewStickerPosition(interactStickerStruct2)) {
                        arrayList2.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            InteractStickerContainer interactStickerContainer = this.s;
            ArrayList arrayListEmptyList = arrayList;
            if (interactStickerContainer != null) {
                if (arrayList == null) {
                    arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interactStickerContainer.bindSticker(arrayListEmptyList, this.p, InteractSceneType.INTERACT, this.k.getAweme(), 0);
            }
            InteractStickerContainer interactStickerContainer2 = this.r;
            ArrayList arrayListEmptyList2 = arrayList2;
            if (interactStickerContainer2 != null) {
                if (arrayList2 == null) {
                    arrayListEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                interactStickerContainer2.bindSticker(arrayListEmptyList2, this.p, InteractSceneType.INTERACT, this.k.getAweme(), 0);
                return;
            }
            return;
        }
        InteractStickerContainer interactStickerContainer3 = this.r;
        if (interactStickerContainer3 != null) {
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            interactStickerContainer3.bindSticker(listEmptyList, this.p, InteractSceneType.INTERACT, this.k.getAweme(), 0);
        }
    }

    public final void LJIIJ(CommonHorizonStruct commonHorizonStruct) {
        InterfaceC1028620clV interfaceC1028620clV;
        C1660560tCl c1660560tCl;
        List<InteractStickerStruct> list;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        List<TagBean> list3;
        InteractTagViewGroup interactTagViewGroup = this.q;
        C1661950tF0 c1661950tF0 = this.f7801t;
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
        Aweme aweme2 = this.k.getAweme();
        String eventType = this.k.getEventType();
        InteractStickerParams interactStickerParams = this.p;
        if (interactStickerParams != null) {
            interactSceneType = interactStickerParams.LJIL;
        }
        interactTagViewGroup.LIZJ(commonHorizonStruct, aweme2, eventType, interactSceneType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0tIu, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(final CommonHorizonStruct struct, final int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        if (C1660350tCQ.LIZ.optimizeStickerBind) {
            ?? r1 = new Runnable() { // from class: X.0tIu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StickerTagPresenter stickerTagPresenter = this.a;
                    stickerTagPresenter.w = null;
                    stickerTagPresenter.LJIIL(struct, i);
                }
            };
            this.w = r1;
            HorizonExecutors.LIZ.post(r1);
            return;
        }
        LJIIL(struct, i);
    }

    public final void LJIIL(CommonHorizonStruct commonHorizonStruct, int i) {
        VideoItemParams videoItemParams;
        C1665420tKb c1665420tKb = new C1665420tKb();
        c1665420tKb.LIZ = this.k.getAweme();
        c1665420tKb.LIZJ = this.k.LJJIIZ;
        C1656730t6a c1656730t6a = this.u;
        if (c1656730t6a != null) {
            videoItemParams = c1656730t6a.LIZ;
        } else {
            videoItemParams = null;
        }
        c1665420tKb.LIZIZ = videoItemParams;
        this.p = c1665420tKb.LIZ();
        if (LJIIJJI()) {
            LJIIJ(commonHorizonStruct);
            LJIILIIL();
        }
        this.o.f.LIZJ(this.d, new C506880JnX(new ALambdaS917S0100000_33(this, 109)));
        this.o.e.LIZJ(this.d, new C506880JnX(new ALambdaS917S0100000_33(this, 110)));
        this.o.g.LIZJ(this.d, new C506880JnX(new ALambdaS506S0200000_33(this, commonHorizonStruct, 5)));
        this.o.i.LIZJ(this.d, new C506880JnX(new ALambdaS82S0201000_33(this, commonHorizonStruct, i, 0)));
    }
}

package com.bytedance.android.shopping.anchorv4.voavhs.head.base;

import X.AbstractC321350Cby;
import X.C0CTM;
import X.C0CUM;
import X.C0CUR;
import X.C0CWQ;
import X.C0CWS;
import X.C0CWU;
import X.C0CWX;
import X.C0CXC;
import X.C2399541Ipp;
import X.C320570Cai;
import X.C320640Cap;
import X.C320660Car;
import X.C321160Cbf;
import X.C321260Cbp;
import X.C321460Cc9;
import X.C321550CcI;
import X.C321590CcM;
import X.C325090Ci0;
import X.C329450Cp2;
import X.C333640Cvn;
import X.C337620D5h;
import X.C357840Dtj;
import X.InterfaceC321080CbX;
import X.InterfaceC321340Cbx;
import X.InterfaceC321930Ccu;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.matchpurchase.view.FloatingTagLayout;
import com.bytedance.android.shopping.anchorv4.dto.ImageOCRResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.KolGridComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.CommonFindSameElement;
import com.bytedance.android.shopping.anchorv4.voavhs.head.event.HeadEventSubscribe;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.FindSameHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.TransSmallComponent;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class HeadViewHolderBuilder {
    public final C0CUM LIZ;
    public final List<C321160Cbf> LIZIZ;
    public final InterfaceC321340Cbx LIZJ;
    public final VideoHolderBuilder LIZLLL;
    public List<C320660Car> LJ;
    public final HashMap<C0CXC, List<String>> LJFF;
    public Map<String, ? extends C0CXC> LJI;

    public final CommonFindSameElement LIZ() {
        Object next;
        List<C320660Car> list = this.LJ;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C320660Car) next).LIZ, HeadViewType.FIND_SAME.getType())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C320660Car c320660Car = (C320660Car) next;
        if (c320660Car == null) {
            return null;
        }
        return c320660Car.LJIIZILJ;
    }

    public final void LJ() {
        C0CTM c0ctm;
        for (C0CXC c0cxc : this.LJFF.keySet()) {
            Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
            C0CXC c0cxc2 = c0cxc;
            if ((c0cxc2 instanceof C0CUR) && (c0ctm = (C0CTM) c0cxc2) != null) {
                c0ctm.onPause();
            }
        }
    }

    public final void LJFF() {
        C0CTM c0ctm;
        for (C0CXC c0cxc : this.LJFF.keySet()) {
            Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
            C0CXC c0cxc2 = c0cxc;
            if ((c0cxc2 instanceof C0CUR) && (c0ctm = (C0CTM) c0cxc2) != null) {
                c0ctm.onResume();
            }
        }
    }

    public final int LIZJ() {
        List<C320660Car> listLIZ = C320570Cai.LIZ(this.LIZIZ);
        int i = 0;
        if (!listLIZ.isEmpty()) {
            i = 0;
            for (C320660Car c320660Car : listLIZ) {
                if (Intrinsics.areEqual(c320660Car.LIZ, HeadViewType.VIDEO.getType()) || Intrinsics.areEqual(c320660Car.LIZ, HeadViewType.GOOD_COMMENT.getType())) {
                    i++;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public final void LIZLLL() {
        C320660Car next;
        C0CTM c0ctm;
        String str;
        IECFeedHostService iECFeedHostService;
        Iterator<C320660Car> it = C320570Cai.LIZ(this.LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, HeadViewType.GOOD_COMMENT.getType())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C320660Car c320660Car = next;
        if (c320660Car != null && (str = c320660Car.LJJIJ) != null && (iECFeedHostService = C2399541Ipp.LIZIZ.getIECFeedHostService()) != null) {
            iECFeedHostService.cancelAndClearCache(str);
        }
        C321550CcI c321550CcI = C321550CcI.b;
        c321550CcI.getClass();
        C321550CcI.c.clear();
        C321550CcI.d = null;
        c321550CcI.a.LIZ();
        for (C0CXC c0cxc : this.LJFF.keySet()) {
            Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
            C0CXC c0cxc2 = c0cxc;
            if ((c0cxc2 instanceof C0CUR) && (c0ctm = (C0CTM) c0cxc2) != null) {
                c0ctm.onDestroy();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC321330Cbw> LIZIZ() {
        /*
            r7 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List<X.0Cbf> r0 = r7.LIZIZ
            java.util.Iterator r1 = r0.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            X.0Cbf r0 = (X.C321160Cbf) r0
            java.util.List<X.0Car> r0 = r0.LIZJ
            r3.addAll(r0)
            goto Lb
        L1d:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.HashMap<X.0CXC, java.util.List<java.lang.String>> r0 = r7.LJFF
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L2c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r1 = r0.iterator()
        L46:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r1.next()
            r5.put(r0, r2)
            goto L46
        L54:
            r7.LJI = r5
            r7.LJ = r3
            boolean r0 = com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIIJ()
            r6 = 0
            r4 = 0
            if (r0 == 0) goto Lac
            java.util.List<X.0Cbf> r0 = r7.LIZIZ
            java.util.List r0 = X.C320570Cai.LIZ(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        L6c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lfb
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0Car r0 = (X.C320660Car) r0
            java.lang.String r1 = r0.LIZ
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType r0 = com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType.GOOD_COMMENT
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6c
        L87:
            X.0Car r2 = (X.C320660Car) r2
            if (r2 == 0) goto Lac
            X.0CpK r1 = r2.LJIIIIZZ
            if (r1 == 0) goto L95
            boolean r0 = X.C329630CpK.LJ
            java.lang.String r4 = r1.LIZLLL(r6)
        L95:
            java.lang.String r2 = r2.LJJIJ
            if (r2 == 0) goto Lac
            X.1Ipp r0 = X.C2399541Ipp.LIZIZ
            com.bytedance.android.shopping.api.host.feed.IECFeedHostService r1 = r0.getIECFeedHostService()
            if (r1 == 0) goto Lac
            r0 = 118(0x76, float:1.65E-43)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS359S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS359S0000000_7) r0
            r1.preloadKolHeadFirstResponse(r2, r4, r0)
        Lac:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r3.iterator()
        Lb5:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lfd
            java.lang.Object r3 = r4.next()
            int r2 = r6 + 1
            if (r6 >= 0) goto Lc6
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        Lc6:
            X.0Car r3 = (X.C320660Car) r3
            X.0CbY r0 = X.C321090CbY.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.core.opt.ab.BusinessSample.getIESEC_HEAD_COMPONENT_OPT()
            if (r0 == 0) goto Lea
            java.util.Map<java.lang.String, ? extends X.0CXC> r1 = r7.LJI
            java.lang.String r0 = r3.LIZ
            java.lang.Object r0 = r1.get(r0)
            X.0CXC r0 = (X.C0CXC) r0
            if (r0 == 0) goto Le8
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHoldersV2$2 r0 = r0.LJIILIIL(r3, r6)
        Le3:
            if (r0 == 0) goto Le8
            r5.add(r0)
        Le8:
            r6 = r2
            goto Lb5
        Lea:
            java.util.Map<java.lang.String, ? extends X.0CXC> r1 = r7.LJI
            java.lang.String r0 = r3.LIZ
            java.lang.Object r0 = r1.get(r0)
            X.0CXC r0 = (X.C0CXC) r0
            if (r0 == 0) goto Le8
            com.bytedance.android.shopping.anchorv4.voavhs.head.base.BaseHeadViewHolderBuilder$buildHeadViewHolders$2 r0 = r0.LJIIJ(r3, r6)
            goto Le3
        Lfb:
            r2 = r4
            goto L87
        Lfd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder.LIZIZ():java.util.List");
    }

    public final void LJI(float f) {
        C0CUR c0cur;
        for (C0CXC c0cxc : this.LJFF.keySet()) {
            Intrinsics.checkNotNullExpressionValue(c0cxc, "next(...)");
            C0CXC c0cxc2 = c0cxc;
            if ((c0cxc2 instanceof C0CUR) && (c0cur = (C0CUR) c0cxc2) != null) {
                c0cur.LJFF(f);
            }
        }
    }

    public final void LJII(List<Float> progresses) {
        Intrinsics.checkNotNullParameter(progresses, "progresses");
        VideoHolderBuilder videoHolderBuilder = this.LIZLLL;
        videoHolderBuilder.getClass();
        int i = 0;
        for (Float f : progresses) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            float fFloatValue = f.floatValue();
            if (i < ((ArrayList) videoHolderBuilder.f7064m).size()) {
                if (fFloatValue > 0.0f && fFloatValue < 100.0f) {
                    ((InterfaceC321080CbX) ((ArrayList) videoHolderBuilder.f7064m).get(i)).LIZ(fFloatValue);
                }
                i = i2;
            } else {
                return;
            }
        }
    }

    public final void LJIIIIZZ(List<C321160Cbf> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        ArrayList<C320660Car> arrayList = new ArrayList();
        Iterator<C321160Cbf> it = newList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().LIZJ);
        }
        this.LJ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (C320660Car c320660Car : arrayList) {
            C0CXC c0cxc = this.LJI.get(c320660Car.LIZ);
            if (c0cxc != null) {
                c0cxc.LJIIIZ(c320660Car);
                Unit unit = Unit.INSTANCE;
                if (unit != null) {
                    arrayList2.add(unit);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder$queryIfShownInSmallScreenMode$1] */
    public HeadViewHolderBuilder(final Context context, C0CUM c0cum, List<C321160Cbf> headNodeGroupList, C329450Cp2 c329450Cp2, final InterfaceC321340Cbx interfaceC321340Cbx, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headNodeGroupList, "headNodeGroupList");
        this.LIZ = c0cum;
        this.LIZIZ = headNodeGroupList;
        this.LIZJ = interfaceC321340Cbx;
        VideoHolderBuilder videoHolderBuilder = new VideoHolderBuilder(context, interfaceC321340Cbx, c329450Cp2, z);
        this.LIZLLL = videoHolderBuilder;
        final ?? r3 = new Function0<Boolean>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder$queryIfShownInSmallScreenMode$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z2;
                if (this.this$0.LIZ == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        };
        HashMap<C0CXC, List<String>> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to(videoHolderBuilder, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{HeadViewType.VIDEO.getType(), HeadViewType.GOOD_COMMENT.getType()})), TuplesKt.to(new AbstractC321350Cby<C321590CcM>(context, interfaceC321340Cbx) { // from class: X.0CcJ
            @Override // X.AbstractC321350Cby
            public final /* bridge */ /* synthetic */ View LJIJJLI(C0CWR c0cwr) {
                return null;
            }

            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C321590CcM(nodeVO.LIZIZ, this.e, nodeVO.LJIILLIIL, nodeVO.LJIJJ, nodeVO.LJFF);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC321350Cby
            public final List LJIJJ(C0CWR c0cwr, Function0 rootView) {
                ECUrlModel eCUrlModel;
                String str;
                String str2;
                C321590CcM c321590CcM = (C321590CcM) c0cwr;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                if (c321590CcM != null) {
                    eCUrlModel = c321590CcM.LIZ;
                    str = c321590CcM.LIZJ;
                    str2 = c321590CcM.LIZLLL;
                } else {
                    eCUrlModel = null;
                    str = null;
                    str2 = null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(null, eCUrlModel, null, null, str, str2, false, null, null, 1949));
            }

            @Override // X.AbstractC321350Cby
            public final void LJJI(Context context2, final View rootView, C0CWR c0cwr, int i) {
                GenericDraweeHierarchy genericDraweeHierarchy;
                List<String> urlList;
                Object objFirstOrNull;
                final C321590CcM headNodeVO = (C321590CcM) c0cwr;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
                if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
                    rootView.setContentDescription(C333640Cvn.LIZLLL(R.string.__res_0x7f118284, Integer.valueOf(headNodeVO.LIZIZ + 1)));
                    C0D3L c0d3l = C0D3L.LIZ;
                    ArrayList arrayList = new ArrayList();
                    ECUrlModel eCUrlModel = headNodeVO.LIZ;
                    if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                        arrayList.add(objFirstOrNull);
                    }
                    c0d3l.getClass();
                    C0D3L.LIZ(arrayList).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<ImageOCRResponseDTO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.ImageHolderBuilder$processRootView$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ImageOCRResponseDTO imageOCRResponseDTO) {
                            rootView.setContentDescription(C333640Cvn.LJ(R.string.__res_0x7f118282, Integer.valueOf(headNodeVO.LIZIZ + 1), imageOCRResponseDTO.getOcrTexts()));
                            return Unit.INSTANCE;
                        }
                    }, 46), new AConsumerS95S0100000_7((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.ImageHolderBuilder$processRootView$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            rootView.setContentDescription(C333640Cvn.LIZJ(R.string.__res_0x7f118283));
                            return Unit.INSTANCE;
                        }
                    }, 46));
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() == 0) {
                    numValueOf.intValue();
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ata);
                    if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                        genericDraweeHierarchy.setPlaceholderImage(headNodeVO.LJ);
                    }
                }
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.PICTURE.getType())), TuplesKt.to(new AbstractC321350Cby<C321460Cc9>(context, interfaceC321340Cbx) { // from class: X.0Cbz
            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C321460Cc9(nodeVO.LJIILL, nodeVO.LIZIZ, nodeVO.LIZLLL, nodeVO.LJ, nodeVO.LJIJJ);
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.holder.SimpleLinkHolderBuilder$layerView$1] */
            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                ECUrlModel eCUrlModel;
                String str;
                final C321460Cc9 c321460Cc9 = (C321460Cc9) c0cwr;
                C048R c048r = new C048R(this.b);
                ViewGroup.LayoutParams layoutParams = null;
                if (c321460Cc9 != null) {
                    eCUrlModel = c321460Cc9.LIZJ;
                    str = c321460Cc9.LJ;
                } else {
                    eCUrlModel = null;
                    str = null;
                }
                final ?? r4 = new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.SimpleLinkHolderBuilder$layerView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String linkUrl;
                        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
                        Link link;
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        C321460Cc9 c321460Cc92 = c321460Cc9;
                        String str2 = null;
                        if (c321460Cc92 != null && (link = c321460Cc92.LIZLLL) != null) {
                            linkUrl = link.getLinkUrl();
                        } else {
                            linkUrl = null;
                        }
                        Context context2 = this.b;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                        eCRouterService.openAllSchema(linkUrl, (Activity) context2);
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.c;
                        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                            C321460Cc9 c321460Cc93 = c321460Cc9;
                            if (c321460Cc93 != null) {
                                str2 = c321460Cc93.LIZ;
                            }
                            interfaceC321930CcuLJIILJJIL.LJJIJIL(C337620D5h.LJIIIZ(str2));
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (eCUrlModel != null) {
                    SimpleDraweeView simpleDraweeView = c048r.a;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                    ECFrescoHelper.bindImage(c048r.a, eCUrlModel);
                    SimpleDraweeView simpleDraweeView2 = c048r.a;
                    if (simpleDraweeView2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = simpleDraweeView2.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModel.getWidth()));
                            layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModel.getHeight()));
                            layoutParams = layoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams);
                    }
                    if (!AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
                        SimpleDraweeView simpleDraweeView3 = c048r.a;
                        if (simpleDraweeView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView3, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0CcD
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(null, 0 == true ? 1 : 0, 3);
                                }

                                @Override // X.AbstractViewOnClickListenerC324150CgU
                                public final void LIZ(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                    r4.invoke();
                                }
                            });
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c048r, R.id.rmz), new AbstractViewOnClickListenerC324150CgU() { // from class: X.0CcE
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(null, 0 == true ? 1 : 0, 3);
                            }

                            @Override // X.AbstractViewOnClickListenerC324150CgU
                            public final void LIZ(View v) {
                                Intrinsics.checkNotNullParameter(v, "v");
                                r4.invoke();
                            }
                        });
                        if (str != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c048r, R.id.rmz).setContentDescription(str);
                            return c048r;
                        }
                    }
                } else {
                    SimpleDraweeView simpleDraweeView4 = c048r.a;
                    if (simpleDraweeView4 != null) {
                        simpleDraweeView4.setVisibility(8);
                        return c048r;
                    }
                }
                return c048r;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.SIMPLE_LINK.getType())), TuplesKt.to(new AbstractC321350Cby<C0CWX>(context, interfaceC321340Cbx) { // from class: X.0Caw
            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                C321730Cca c321730Cca = new C321730Cca(this.b);
                c321730Cca.LIZ((C0CWX) c0cwr, this.c, false);
                return c321730Cca;
            }

            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C0CWX(nodeVO.LJIIJJI, nodeVO.LIZIZ, nodeVO.LJIJJ, nodeVO.LJIJJLI);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC321350Cby
            public final List LJIJJ(C0CWR c0cwr, Function0 rootView) {
                String str;
                C0CWX c0cwx = (C0CWX) c0cwr;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                C321730Cca c321730Cca = new C321730Cca(this.b);
                c321730Cca.LIZ(c0cwx, this.c, true);
                if (c0cwx != null) {
                    str = c0cwx.LIZJ;
                } else {
                    str = null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(c321730Cca, null, null, null, null, str, false, null, null, 1982));
            }

            @Override // X.AbstractC321350Cby
            public final void LJJI(Context context2, View rootView, C0CWR headNodeVO, int i) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.COMMENT.getType())), TuplesKt.to(new AbstractC321350Cby<C0CWS>(context, interfaceC321340Cbx) { // from class: X.0Cax
            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C0CWS(nodeVO.LJIIJ, nodeVO.LJIJJ);
            }

            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                C321720CcZ c321720CcZ = new C321720CcZ(this.b);
                c321720CcZ.LIZ((C0CWS) c0cwr, this.c, false);
                return c321720CcZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC321350Cby
            public final List LJIJJ(C0CWR c0cwr, Function0 rootView) {
                String str;
                C0CWS c0cws = (C0CWS) c0cwr;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                C321720CcZ c321720CcZ = new C321720CcZ(this.b);
                c321720CcZ.LIZ(c0cws, this.c, true);
                if (c0cws != null) {
                    str = c0cws.LIZIZ;
                } else {
                    str = null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(c321720CcZ, null, null, null, null, str, false, null, null, 1982));
            }

            @Override // X.AbstractC321350Cby
            public final void LJJI(Context context2, View rootView, C0CWR headNodeVO, int i) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.SHOW.getType())), TuplesKt.to(new AbstractC321350Cby<C320640Cap>(context, interfaceC321340Cbx) { // from class: X.0Cav
            public FloatingTagLayout i;

            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C320640Cap(nodeVO.LIZIZ, nodeVO.LJI, nodeVO.LJIJJ, nodeVO.LJIJJLI);
            }

            @Override // X.AbstractC321350Cby, X.C0CUR
            public void LJFF(float f) {
                FloatingTagLayout floatingTagLayout = this.i;
                if (floatingTagLayout != null) {
                    Iterator it = ((ArrayList) floatingTagLayout.c).iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(Float.valueOf(f));
                    }
                }
            }

            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                C320640Cap c320640Cap = (C320640Cap) c0cwr;
                if (c320640Cap == null || c320640Cap.LIZIZ == null) {
                    return null;
                }
                FloatingTagLayout floatingTagLayout = new FloatingTagLayout(this.b, null, 6);
                floatingTagLayout.LIZ(c320640Cap.LIZIZ, c320640Cap.LIZJ, new InterfaceC2261608mp() { // from class: X.0Caz
                    @Override // X.InterfaceC2261608mp
                    public final void LIZ() {
                        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.LIZ.c;
                        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                            interfaceC321930CcuLJIILJJIL.LIZ();
                        }
                    }

                    @Override // X.InterfaceC2261608mp
                    public final void LJIIIZ(String str) {
                        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.LIZ.c;
                        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                            interfaceC321930CcuLJIILJJIL.LJIIIZ(str);
                        }
                    }

                    @Override // X.InterfaceC2261608mp
                    public final void LJIIJ(String str) {
                        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
                        InterfaceC321340Cbx interfaceC321340Cbx2 = this.LIZ.c;
                        if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                            interfaceC321930CcuLJIILJJIL.LJIILL();
                        }
                    }
                }, c320640Cap.LIZLLL, this.c);
                this.i = floatingTagLayout;
                return floatingTagLayout;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.COMBINATION.getType())), TuplesKt.to(new AbstractC321350Cby<C0CWU>(context, interfaceC321340Cbx, r3) { // from class: X.0Cbh
            public final Function0<Boolean> i;
            public C321710CcY j;

            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C0CWU(nodeVO.LIZIZ, nodeVO.LJIJJ);
            }

            @Override // X.AbstractC321350Cby, X.C0CUR
            public void LJFF(float f) {
                final C321710CcY c321710CcY;
                Device.LIZ.getClass();
                if (Device.LIZ() && (c321710CcY = this.j) != null) {
                    TransSmallComponent.Companion companion = TransSmallComponent.LJIIZILJ;
                    Context context2 = c321710CcY.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    companion.getClass();
                    final float fLIZ = TransSmallComponent.Companion.LIZ(context2) + ((ScreenUtils.getScreenWidth2(c321710CcY.getContext()) - r1) * f);
                    TimonTransmit.android_view_View_post(c321710CcY.a, new Runnable() { // from class: X.0Cc5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C321710CcY c321710CcY2 = c321710CcY;
                            SimpleDraweeView simpleDraweeView = c321710CcY2.a;
                            float f2 = fLIZ;
                            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                            layoutParams.width = (int) f2;
                            layoutParams.height = (int) (c321710CcY2.c * f2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                        }
                    });
                }
            }

            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                ECUrlModel eCUrlModel;
                final int screenWidth2;
                C0CWU c0cwu = (C0CWU) c0cwr;
                final C321710CcY c321710CcY = new C321710CcY(this.b);
                if (c0cwu != null) {
                    eCUrlModel = c0cwu.LIZ;
                } else {
                    eCUrlModel = null;
                }
                Function0<Boolean> smallModeQuery = this.i;
                Intrinsics.checkNotNullParameter(smallModeQuery, "smallModeQuery");
                if (eCUrlModel != null) {
                    final float height = eCUrlModel.getHeight() / eCUrlModel.getWidth();
                    c321710CcY.c = height;
                    if (smallModeQuery.invoke().booleanValue()) {
                        TransSmallComponent.Companion companion = TransSmallComponent.LJIIZILJ;
                        Context context2 = c321710CcY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        companion.getClass();
                        screenWidth2 = TransSmallComponent.Companion.LIZ(context2);
                    } else {
                        screenWidth2 = ScreenUtils.getScreenWidth2(c321710CcY.getContext());
                    }
                    ECFrescoHelper.bindImage(c321710CcY.a, eCUrlModel);
                    TimonTransmit.android_view_View_post(c321710CcY.a, new Runnable() { // from class: X.0Cc3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SimpleDraweeView simpleDraweeView = c321710CcY.a;
                            int i = screenWidth2;
                            float f = height;
                            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                            layoutParams.width = i;
                            layoutParams.height = (int) (i * f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                            c321710CcY.a.setVisibility(0);
                        }
                    });
                    if (eCUrlModel.getWidth() != 0 && height > 1.0f) {
                        TimonTransmit.android_view_View_post(c321710CcY.b, new Runnable() { // from class: X.0Cc7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view = c321710CcY.b;
                                int i = screenWidth2;
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                layoutParams.height = (int) (i * 0.2d);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                                c321710CcY.b.setVisibility(0);
                            }
                        });
                    } else {
                        TimonTransmit.android_view_View_post(c321710CcY.a, new Runnable() { // from class: X.0Cc8
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SimpleDraweeView simpleDraweeView = c321710CcY.a;
                                ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                layoutParams2.gravity = 16;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
                            }
                        });
                        c321710CcY.b.setVisibility(8);
                    }
                }
                this.j = c321710CcY;
                return c321710CcY;
            }

            @Override // X.AbstractC321350Cby
            public final List LJIJJ(C0CWR c0cwr, Function0 rootView) {
                ECUrlModel eCUrlModel;
                String str;
                C0CWU c0cwu = (C0CWU) c0cwr;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                if (c0cwu != null) {
                    eCUrlModel = c0cwu.LIZ;
                    str = c0cwu.LIZIZ;
                } else {
                    eCUrlModel = null;
                    str = null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(null, eCUrlModel, null, null, null, str, false, null, null, 1981));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(r3, "smallModeQuery");
                this.i = r3;
            }

            @Override // X.AbstractC321350Cby
            public final void LJJI(Context context2, View rootView, C0CWR c0cwr, int i) {
                C0CWU headNodeVO = (C0CWU) c0cwr;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
                String str = headNodeVO.LIZIZ;
                if (str == null) {
                    str = "图片，商品尺码";
                }
                rootView.setContentDescription(str);
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.SIZE.getType())), TuplesKt.to(new C321260Cbp(context, interfaceC321340Cbx), CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.SKU.getType())), TuplesKt.to(new FindSameHolderBuilder(context, interfaceC321340Cbx), CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.FIND_SAME.getType())), TuplesKt.to(new AbstractC321350Cby<C0CWQ>(context, interfaceC321340Cbx) { // from class: X.0Cay
            @Override // X.InterfaceC321470CcA
            public final C0CWR LJIIJJI(C320660Car nodeVO) {
                Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
                return new C0CWQ(nodeVO.LJIJJ, this.c, nodeVO.LJJII);
            }

            @Override // X.AbstractC321350Cby
            public final View LJIJJLI(C0CWR c0cwr) {
                C0CWQ c0cwq = (C0CWQ) c0cwr;
                List<KolReviewElement> list = null;
                final KolGridComponentView kolGridComponentView = new KolGridComponentView(this.b, null, 6);
                if (c0cwq != null) {
                    list = c0cwq.LIZJ;
                }
                kolGridComponentView.LIZ(list, new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.PioneerHolderBuilder$layerView$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        KolGridComponentView kolGridComponentView2 = kolGridComponentView;
                        ViewGroup.LayoutParams layoutParams = kolGridComponentView2.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(24);
                            marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(24);
                            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(12);
                            marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(36);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(kolGridComponentView2, marginLayoutParams);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return kolGridComponentView;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC321340Cbx);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        }, CollectionsKt__CollectionsJVMKt.listOf(HeadViewType.PIONEER.getType())));
        this.LJFF = mapHashMapOf;
        this.LJI = MapsKt__MapsKt.emptyMap();
        C321550CcI c321550CcI = C321550CcI.b;
        Set<C0CXC> setKeySet = mapHashMapOf.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List<C0CXC> builder = CollectionsKt___CollectionsKt.toList(setKeySet);
        Function0<List<? extends C320660Car>> function0 = new Function0<List<? extends C320660Car>>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewHolderBuilder.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends C320660Car> invoke() {
                List<C320660Car> list = HeadViewHolderBuilder.this.LJ;
                if (list == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return list;
            }
        };
        c321550CcI.getClass();
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (final C0CXC c0cxc : builder) {
            if (c0cxc.LJIILJJIL()) {
                C321550CcI c321550CcI2 = C321550CcI.b;
                c321550CcI2.getClass();
                Disposable disposableSubscribe = Completable.create(new CompletableOnSubscribe() { // from class: X.0DT2
                    @Override // io.reactivex.CompletableOnSubscribe
                    public final void subscribe(CompletableEmitter it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Iterator it2 = ArrayIteratorKt.iterator(c0cxc.getClass().getDeclaredMethods());
                        while (it2.hasNext()) {
                            Method method = (Method) it2.next();
                            Annotation[] annotations = method.getAnnotations();
                            Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
                            int length = annotations.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                if (annotations[i] instanceof HeadEventSubscribe) {
                                    Class<?>[] parameterTypes = method.getParameterTypes();
                                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                                    Class cls = (Class) ArraysKt___ArraysKt.firstOrNull(parameterTypes);
                                    if (cls != null) {
                                        C0CXC c0cxc2 = c0cxc;
                                        HashMap<String, List<Pair<C0CXC, Method>>> map = C321550CcI.c;
                                        if (map.get(cls.getName()) == null) {
                                            map.put(cls.getName(), new ArrayList());
                                        }
                                        List<Pair<C0CXC, Method>> list = map.get(cls.getName());
                                        if (list != null) {
                                            list.add(new Pair<>(c0cxc2, method));
                                        }
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                        it.onComplete();
                    }
                }).subscribeOn(Schedulers.single()).subscribe();
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C325090Ci0.LIZ(disposableSubscribe, c321550CcI2);
            }
        }
        C321550CcI.d = function0;
    }
}

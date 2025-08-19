package com.bytedance.locallife.host.btm;

import X.AnonymousClass0179;
import X.C028N;
import X.C1008860cFd;
import X.C1014910cPO;
import X.C1014920cPP;
import X.C1015820cQr;
import X.C970380bFZ;
import X.C970520bFn;
import X.C970530bFo;
import X.C970560bFr;
import X.C993650br6;
import X.InterfaceC1015660cQb;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.android.btm.bridge.HybridContainerContextManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LifeBtmService implements InterfaceC1015660cQb {
    public static final LifeBtmService LIZ = new LifeBtmService();

    @Override // X.InterfaceC1015660cQb
    public final void LJI() {
        Map<String, C970380bFZ> map = C993650br6.LIZ;
        C993650br6.LIZIZ();
    }

    @Override // X.InterfaceC1015660cQb
    public final Object LJIILIIL() {
        return BtmSDK.INSTANCE.getCurrentResumedPage();
    }

    @Override // X.InterfaceC1015660cQb
    public final Map<String, Object> LJIILJJIL() {
        return SimpleTrace.LIZ();
    }

    @Override // X.InterfaceC1015660cQb
    public final boolean LJIJI() {
        if (AnonymousClass0179.LIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1015660cQb
    public final boolean LJJIFFI() {
        return C1014910cPO.LIZ();
    }

    @Override // X.InterfaceC1015660cQb
    public final Object LJIIJ() {
        Object currentResumedPage = BtmSDK.INSTANCE.getCurrentResumedPage();
        if (currentResumedPage == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                return null;
            }
            return topActivity;
        }
        return currentResumedPage;
    }

    @Override // X.InterfaceC1015660cQb
    public final boolean LJIILLIIL() {
        C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ != null) {
            return c1014920cPPLIZIZ.LJII();
        }
        return false;
    }

    @Override // X.InterfaceC1015660cQb
    public final String LJIIL() {
        List<BcmRawChain.Item> listEmptyList;
        Object objOpt;
        BcmParams page;
        String str;
        BcmParams unit;
        BcmRawChain bcmRawChainLJII = C1008860cFd.LJII(20, 4, null);
        if (bcmRawChainLJII == null || (listEmptyList = bcmRawChainLJII.getList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (BcmRawChain.Item item : listEmptyList) {
            BcmRawChain.Item.Content content = item.getContent();
            if (content == null || (unit = content.getUnit()) == null || (objOpt = unit.opt("life_req_id")) == null) {
                BcmRawChain.Item.Content content2 = item.getContent();
                if (content2 != null && (page = content2.getPage()) != null) {
                    objOpt = page.opt("life_req_id");
                } else {
                    objOpt = null;
                }
            }
            if ((objOpt instanceof String) && (str = (String) objOpt) != null && str.length() != 0) {
                return str;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1015660cQb
    public final View LIZ(XContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return HybridContainerContextManager.INSTANCE.obtainView(contextProviderFactory);
    }

    @Override // X.InterfaceC1015660cQb
    public final void bind(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        SimpleTrace.LJ(obj, new ALambdaS835S0100000_4(obj, 91));
    }

    public static PageFinder LJJIII(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Fragment) {
            PageFinder pageFinderVia = PageFinder.via((Fragment) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            return pageFinderVia;
        }
        if (obj instanceof View) {
            PageFinder pageFinderVia2 = PageFinder.via((View) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            return pageFinderVia2;
        }
        if (obj instanceof String) {
            PageFinder pageFinderVia3 = PageFinder.via((String) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
            return pageFinderVia3;
        }
        PageFinder pageFinderVia4 = PageFinder.via(obj);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia4, "via(...)");
        return pageFinderVia4;
    }

    @Override // X.InterfaceC1015660cQb
    public final JSONObject LJII(SaasBtmItem btmItem) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(btmItem, "btmItem");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String str = btmItem.LIZ;
        Boolean bool = btmItem.LIZIZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.valueOf(zBooleanValue));
        btmItemBuilder.setAddBtmChain(btmItem.LIZJ);
        btmItemBuilder.setBtmChainLength(btmItem.LJ);
        btmItemBuilder.withView(btmItem.LIZLLL.LIZJ);
        btmItemBuilder.withBtmPage(btmItem.LIZLLL.LIZIZ);
        return btmSDK.createBtmChain(btmItemBuilder.build());
    }

    @Override // X.InterfaceC1015660cQb
    public final String LJIL(Object obj) {
        String str;
        View view;
        PageFinder pageFinder = new PageFinder();
        Fragment fragment = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        pageFinder.btmPageId = str;
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        pageFinder.view = view;
        pageFinder.page = obj;
        if (obj instanceof Fragment) {
            fragment = (Fragment) obj;
        }
        pageFinder.fragment = fragment;
        return BtmSDK.INSTANCE.getPageId(pageFinder);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[PHI: r3
      0x0024: PHI (r3v9 java.lang.String) = (r3v0 java.lang.String), (r3v10 java.lang.String) binds: [B:7:0x001c, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r3 r4
      0x0027: PHI (r3v1 java.lang.String) = (r3v9 java.lang.String), (r3v10 java.lang.String) binds: [B:11:0x0025, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r4v0 java.lang.String) = (r4v8 java.lang.String), (r4v9 java.lang.String) binds: [B:11:0x0025, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r3 r4
      0x002d: PHI (r3v8 java.lang.String) = (r3v1 java.lang.String), (r3v9 java.lang.String) binds: [B:13:0x002b, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r4v7 java.lang.String) = (r4v0 java.lang.String), (r4v8 java.lang.String) binds: [B:13:0x002b, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r3 r4 r5
      0x0030: PHI (r3v7 java.lang.String) = (r3v1 java.lang.String), (r3v8 java.lang.String) binds: [B:13:0x002b, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r4v6 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:13:0x002b, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r5v6 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String) binds: [B:13:0x002b, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[PHI: r3 r4 r5
      0x0036: PHI (r3v2 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String) binds: [B:17:0x0034, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r4v1 java.lang.String) = (r4v6 java.lang.String), (r4v7 java.lang.String) binds: [B:17:0x0034, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r5v1 java.lang.String) = (r5v6 java.lang.String), (r5v7 java.lang.String) binds: [B:17:0x0034, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[PHI: r3 r4 r5 r6
      0x0039: PHI (r3v6 java.lang.String) = (r3v2 java.lang.String), (r3v7 java.lang.String) binds: [B:19:0x0037, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:19:0x0037, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v5 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:19:0x0037, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r6v4 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:19:0x0037, B:17:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[PHI: r3 r4 r5 r6
      0x003f: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:19:0x0037, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:19:0x0037, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r5v4 java.lang.String) = (r5v1 java.lang.String), (r5v5 java.lang.String) binds: [B:19:0x0037, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:19:0x0037, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[PHI: r3 r4 r5 r6 r7
      0x0047: PHI (r3v3 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:23:0x0040, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v2 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:23:0x0040, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r5v2 java.lang.String) = (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:23:0x0040, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r6v1 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String) binds: [B:23:0x0040, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r7v0 java.lang.String) = (r7v2 java.lang.String), (r7v3 java.lang.String) binds: [B:23:0x0040, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r3
      0x001e: PHI (r3v10 java.lang.String) = (r3v0 java.lang.String), (r3v11 java.lang.String) binds: [B:7:0x001c, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1015660cQb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1015670cQc LJIJJ(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.String r0 = "any"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r0 = LJJIII(r10)
            com.bytedance.android.btm.api.model.BtmPageInfo r1 = r1.getBtmPageInfo(r0)
            X.0cQc r2 = new X.0cQc
            java.lang.String r0 = ""
            if (r1 == 0) goto L1b
            java.lang.String r3 = r1.getBtmShowId()
            if (r3 != 0) goto L1e
        L1b:
            r3 = r0
            if (r1 == 0) goto L24
        L1e:
            java.lang.String r4 = r1.getPageBtm()
            if (r4 != 0) goto L27
        L24:
            r4 = r0
            if (r1 == 0) goto L2d
        L27:
            java.lang.String r5 = r1.getPageId()
            if (r5 != 0) goto L30
        L2d:
            r5 = r0
            if (r1 == 0) goto L36
        L30:
            java.lang.String r6 = r1.getInstanceId()
            if (r6 != 0) goto L39
        L36:
            r6 = r0
            if (r1 == 0) goto L3f
        L39:
            java.lang.String r7 = r1.getLastBtmShowId()
            if (r7 != 0) goto L47
        L3f:
            r7 = r0
            if (r1 != 0) goto L47
            r8 = 0
        L43:
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
        L47:
            boolean r8 = r1.getJumpWithToken()
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.btm.LifeBtmService.LJIJJ(java.lang.Object):X.0cQc");
    }

    @Override // X.InterfaceC1015660cQb
    public final String LIZJ(String str, Map<String, ? extends Object> map) {
        return C970560bFr.LIZ(str, map);
    }

    @Override // X.InterfaceC1015660cQb
    public final Map LJIJJLI(int i, String str) {
        return BtmSDK.INSTANCE.generateBtmEventParams(str, i, null);
    }

    @Override // X.InterfaceC1015660cQb
    public final String LJ(View view, Object obj) {
        PageFinder pageFinderVia;
        String pageId;
        if (((obj == null || (pageFinderVia = PageFinder.via(obj)) == null) && (view == null || (pageFinderVia = PageFinder.via(view)) == null)) || (pageId = BtmSDK.INSTANCE.getPageId(pageFinderVia)) == null) {
            return "";
        }
        return pageId;
    }

    @Override // X.InterfaceC1015660cQb
    public final Map<String, Object> LJFF(Object any, String btm) {
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return BtmSDK.INSTANCE.createReportParams(btm, LJJIII(any), SetsKt__SetsJVMKt.setOf("btm_pre_show_id"));
    }

    @Override // X.InterfaceC1015660cQb
    public final void LJIIJJI(Object obj, Map<String, ? extends Object> bcmMap) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(bcmMap, "bcmMap");
        C970520bFn c970520bFn = new C970520bFn(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) bcmMap;
        Object obj2 = linkedHashMap.get("life_req_id");
        if (obj2 != null) {
            c970520bFn.LIZ.put("life_req_id", obj2);
        }
        Object obj3 = linkedHashMap.get("search_id");
        if (obj3 != null) {
            c970520bFn.LIZ.put("life_req_id", obj3);
        }
        if ((!c970520bFn.LIZ.isEmpty()) || (!c970520bFn.LIZIZ.isEmpty())) {
            if (obj instanceof Fragment) {
                SimpleTrace.LJIIIIZZ((Fragment) obj, c970520bFn);
                return;
            }
            if (obj instanceof View) {
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(view, "view");
                SimpleTrace.LJFF(view, c970520bFn, 1);
            } else {
                if (!(obj instanceof Activity)) {
                    return;
                }
                SimpleTrace.LJII((Activity) obj, c970520bFn);
            }
        }
    }

    @Override // X.InterfaceC1015660cQb
    public final void LIZLLL(String str, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        C970530bFo.LIZ(str, sourceBtm, map);
    }

    @Override // X.InterfaceC1015660cQb
    public final void registerBtmPageOnCreate(Fragment page, String pageBtm, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        BtmSDK.INSTANCE.registerBtmPageOnCreate(page, pageBtm, str);
    }

    @Override // X.InterfaceC1015660cQb
    public final void LJIIIIZZ(Object page, String btm, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmSDK.INSTANCE.getDepend().registerPageInstance(page, btm, z);
    }

    @Override // X.InterfaceC1015660cQb
    public final void LJIILL(DitoFragment ditoFragment, Boolean bool, Boolean bool2) {
        boolean zBooleanValue;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        pageShowParams.setReuse(zBooleanValue);
        btmSDK.onPageShow((Fragment) ditoFragment, bool, pageShowParams);
    }

    @Override // X.InterfaceC1015660cQb
    public final void LJIIZILJ(Object page, String bitCode, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bitCode, "bitCode");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(page);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("biz_code", bitCode);
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, z);
    }

    @Override // X.InterfaceC1015660cQb
    public final JSONObject LJJ(int i, Object obj, boolean z) {
        PageFinder pageFinderLJJIII;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (obj != null) {
            pageFinderLJJIII = LJJIII(obj);
        } else {
            pageFinderLJJIII = null;
        }
        BcmRawChain bcmChainByFinder = btmSDK.getBcmChainByFinder(pageFinderLJJIII, i, z);
        if (bcmChainByFinder == null) {
            return null;
        }
        return bcmChainByFinder.toJSON();
    }

    @Override // X.InterfaceC1015660cQb
    public final boolean registerBtmPage(View view, String btm, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return BtmSDK.INSTANCE.registerBtmPage(view, btm, str);
    }

    @Override // X.InterfaceC1015660cQb
    public final void registerBtmPageOnCreate(Activity page, String pageBtm, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        BtmSDK.INSTANCE.registerBtmPageOnCreate(page, pageBtm, str);
    }

    @Override // X.InterfaceC1015660cQb
    public final void LIZIZ(Object any, Map<String, ? extends Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(any, "any");
        BcmParams bcmParams = new BcmParams();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            bcmParams.putIfNull((String) entry.getKey(), entry.getValue());
        }
        BtmSDK.INSTANCE.setBcmPageParams(LJJIII(any), bcmParams, z);
    }

    @Override // X.InterfaceC1015660cQb
    public final String LJIIIZ(Object any, String btmStr, Map<String, ? extends Object> map) {
        BcmParams bcmParams;
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(btmStr, "btmStr");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm(btmStr);
        btmModel.setPageFinder(LJJIII(any));
        if (map.isEmpty()) {
            bcmParams = null;
        } else {
            bcmParams = new BcmParams();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                bcmParams.putIfNull((String) entry.getKey(), entry.getValue());
            }
        }
        btmModel.setBcm(bcmParams);
        return btmSDK.createJumpSourceBtmToken(btmModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // X.InterfaceC1015660cQb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJII(java.lang.String r5, org.json.JSONObject r6, com.bytedance.ies.xbridge.model.context.XContextProviderFactory r7) {
        /*
            r4 = this;
            java.lang.String r0 = "btm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "jsonParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.btm.bridge.BtmBridgeProvider r1 = com.bytedance.android.btm.bridge.BtmBridgeProvider.INSTANCE
            com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl r0 = new com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl
            r0.<init>(r6)
            com.bytedance.android.btm.api.model.BtmItemBuilder r0 = r1.createBtmBuilder(r0, r7, r5)
            r1 = 0
            if (r0 == 0) goto L61
            com.bytedance.android.btm.api.model.BtmItem r3 = r0.build()
            if (r3 == 0) goto L62
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            java.lang.String r2 = r0.createBtmId(r3)
        L24:
            if (r2 == 0) goto L2c
            int r0 = r2.length()
            if (r0 != 0) goto L60
        L2c:
            if (r3 == 0) goto L3e
            com.bytedance.android.btm.api.model.PageFinder r0 = r3.getPageFinder()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.btmPageId
            if (r0 == 0) goto L3e
            int r0 = r0.length()
            if (r0 != 0) goto L60
        L3e:
            if (r7 == 0) goto L46
            com.bytedance.android.btm.bridge.HybridContainerContextManager r0 = com.bytedance.android.btm.bridge.HybridContainerContextManager.INSTANCE
            android.view.View r1 = r0.obtainView(r7)
        L46:
            java.lang.String r1 = X.C1015820cQr.LIZJ(r1)
            boolean r0 = X.C028N.LIZ(r1)
            if (r0 == 0) goto L60
            if (r3 == 0) goto L60
            com.bytedance.android.btm.api.model.PageFinder r0 = r3.getPageFinder()
            if (r0 == 0) goto L5a
            r0.btmPageId = r1
        L5a:
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            java.lang.String r2 = r0.createBtmId(r3)
        L60:
            return r2
        L61:
            r3 = r1
        L62:
            java.lang.String r2 = ""
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.btm.LifeBtmService.LJJII(java.lang.String, org.json.JSONObject, com.bytedance.ies.xbridge.model.context.XContextProviderFactory):java.lang.String");
    }

    @Override // X.InterfaceC1015660cQb
    public final void LJIJ(Context context, String eventName, Map<String, String> params, Function1<? super Map<String, String>, Unit> trackCallback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(trackCallback, "trackCallback");
        C993650br6.LIZJ(context, eventName, params, null, trackCallback, 8);
    }

    @Override // X.InterfaceC1015660cQb
    public final String LJJI(String btm, JSONObject jsonParams, XContextProviderFactory xContextProviderFactory, View view) {
        String strCreateBtmId;
        PageFinder pageFinder;
        String str;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        BtmItemBuilder btmItemBuilderCreateBtmBuilder = BtmBridgeProvider.INSTANCE.createBtmBuilder(new DefaultXReadableMapImpl(jsonParams), xContextProviderFactory, btm);
        BtmItem btmItemBuild = null;
        if (btmItemBuilderCreateBtmBuilder != null && (btmItemBuild = btmItemBuilderCreateBtmBuilder.build()) != null) {
            strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuild);
        } else {
            strCreateBtmId = "";
        }
        if (strCreateBtmId == null || strCreateBtmId.length() == 0) {
            if (btmItemBuild == null || (pageFinder = btmItemBuild.getPageFinder()) == null || (str = pageFinder.btmPageId) == null || str.length() == 0) {
                String strLIZJ = C1015820cQr.LIZJ(view);
                if (C028N.LIZ(strLIZJ) && btmItemBuild != null) {
                    PageFinder pageFinder2 = btmItemBuild.getPageFinder();
                    if (pageFinder2 != null) {
                        pageFinder2.btmPageId = strLIZJ;
                    }
                    return BtmSDK.INSTANCE.createBtmId(btmItemBuild);
                }
                return strCreateBtmId;
            }
            return strCreateBtmId;
        }
        return strCreateBtmId;
    }
}

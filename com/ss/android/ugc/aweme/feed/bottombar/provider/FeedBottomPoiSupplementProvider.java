package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1002310c54;
import X.C1080210e6i;
import X.C1318760kJT;
import X.C1357890lKa;
import X.C1682550tmE;
import X.C1690690tzM;
import X.C16X3;
import X.C369401Ov;
import X.C968580bCf;
import X.InterfaceC20830816Wp;
import X.InterfaceC2159608Rj;
import Y.AConsumerS129S0100000_42;
import Y.AObserverS263S0100000_33;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomPoiSupplementProvider;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.PoiFeedPatchService;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.SearchPoiLynxParams;
import com.ss.android.ugc.aweme.poi.service.IPoiFeedPatchService;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class FeedBottomPoiSupplementProvider implements IBottomBarProvider {

    /* renamed from: t, reason: collision with root package name */
    public static volatile FeedBottomPoiSupplementProvider f9803t;
    public Aweme g;
    public InterfaceC2159608Rj h;
    public VideoItemParams i;
    public C1318760kJT j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f9804m;
    public ValueAnimator n;
    public C16X3 o;
    public Disposable r;
    public DmtLoadingDialog s;
    public final String a = "life_patch_poi";
    public final String b = "poi_supplement_repo";
    public final String c = "poi_supplement_show_times";
    public final String d = "poi_supplement_click_times";
    public final int e = 1;
    public final int f = 2;
    public POIScene p = POIScene.NO_LOCATION;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS873S0100000_42(this, 198));

    public static FeedBottomPoiSupplementProvider LJIJJ() {
        if (f9803t == null) {
            synchronized (FeedBottomPoiSupplementProvider.class) {
                if (f9803t == null) {
                    f9803t = new FeedBottomPoiSupplementProvider();
                }
            }
        }
        return f9803t;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return this.a;
    }

    public final View LJJII() {
        View view = this.k;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void LJIIIZ() {
        int iLIZ;
        C968580bCf c968580bCfLIZ;
        C16X3 c16x3 = this.o;
        if (c16x3 != null && (c968580bCfLIZ = c16x3.LIZ()) != null) {
            iLIZ = c968580bCfLIZ.LIZ();
        } else {
            iLIZ = 1;
        }
        int i = ((Keva) this.q.getValue()).getInt(this.d, 0) + 1;
        if (i >= iLIZ) {
            LJJIIJ(this.e);
        } else {
            ((Keva) this.q.getValue()).storeInt(this.d, i);
        }
    }

    public final void LJJIII() {
        String strLIZIZ;
        Map map;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C16X3 c16x3 = this.o;
        if (c16x3 != null && (strLIZIZ = c16x3.LIZIZ()) != null && (map = (Map) GsonUtil.fromJson(strLIZIZ, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Tf
        }.getType())) != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_add_poi_bar_click", mapBuilder);
    }

    public final void LJJIIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJII(), R.id.etl);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), 0.0f);
        this.n = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 126));
        }
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.setDuration(300L);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(0.0f).setDuration(300L).start();
        ValueAnimator valueAnimator2 = this.n;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public final HashMap<String, String> LJIIZILJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public final HashMap<String, String> LJJIIZI(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public static C16X3 LJ(BottomBarInfo bottomBarInfo) {
        String str = bottomBarInfo.extra;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return (C16X3) GsonUtil.fromJson(str, C16X3.class);
    }

    public final void LJJIIJ(int i) {
        IPoiFeedPatchService iPoiFeedPatchServiceLIZ;
        String aid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_name", "patch_poi_bottom_banner");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            Aweme aweme = this.g;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            jSONObject.put("item_id", aid);
            Result.m1866constructorimpl(jSONObject.put("bottom_bar_banner_ack_type", i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.pro4.FeedBottomPoiSupplementProvider", "reportBarEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        jSONArray.put(jSONObject);
        linkedHashMap.put("data", jSONArray.toString());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiFeedPatchService.class, false);
        if (serviceFromMap != null) {
            iPoiFeedPatchServiceLIZ = (IPoiFeedPatchService) serviceFromMap;
        } else {
            iPoiFeedPatchServiceLIZ = PoiFeedPatchService.LIZ();
        }
        iPoiFeedPatchServiceLIZ.poiEventAck(linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJJIIZI(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJIIZILJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if ((aweme == null || aweme.getPoiStruct() == null) && PrivacyPermissionServiceImpl.LJJLIIIJJIZ().LJJJIL(videoItemParams.getAweme())) {
            return true;
        }
        return false;
    }

    public final void LJJIIJZLJL(int i, View view) {
        int i2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0k);
        if (imageView != null) {
            if (i == 0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            imageView.setVisibility(i2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (i != 0) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
        Disposable disposable = this.r;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = this.r;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.r = null;
        }
        DmtLoadingDialog dmtLoadingDialog = this.s;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
            this.s = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, final View bar, final BottomBarInfo barInfo) {
        POISearchLynxPlatform pOISearchLynxPlatformLJI;
        String strLJFF;
        POIScene pOIScene;
        String strLIZ;
        C369401Ov c369401OvLJI;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJII(videoItemParams, bar, barInfo);
        this.i = videoItemParams;
        this.g = videoItemParams.getAweme();
        C1318760kJT mDataCenter = videoItemParams.mDataCenter;
        Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
        this.j = mDataCenter;
        this.k = bar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.qd__res_0x7f0a6d02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f9804m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        IPoiSearchService iPoiSearchServiceLJII = PoiSearchService.LJII();
        C1318760kJT c1318760kJT = null;
        if (iPoiSearchServiceLJII != null) {
            pOISearchLynxPlatformLJI = iPoiSearchServiceLJII.LJI();
        } else {
            pOISearchLynxPlatformLJI = null;
        }
        this.h = pOISearchLynxPlatformLJI;
        if (pOISearchLynxPlatformLJI != null) {
            pOISearchLynxPlatformLJI.LIZJ();
        }
        if (this.o == null) {
            this.o = LJ(barInfo);
        }
        C1357890lKa c1357890lKa = POIScene.Companion;
        C16X3 c16x3 = this.o;
        if (c16x3 != null) {
            strLJFF = c16x3.LJFF();
        } else {
            strLJFF = null;
        }
        c1357890lKa.getClass();
        if (Intrinsics.areEqual(strLJFF, ProfileManager.VERSION)) {
            pOIScene = POIScene.SPECIAL_LOCATION;
        } else {
            pOIScene = POIScene.NO_LOCATION;
        }
        this.p = pOIScene;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        POIScene pOIScene2 = this.p;
        POIScene pOIScene3 = POIScene.SPECIAL_LOCATION;
        if (pOIScene2 == pOIScene3) {
            marginLayoutParams.leftMargin = C1682550tmE.LJFF;
        } else {
            marginLayoutParams.leftMargin = C1682550tmE.LIZIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams);
        if (this.p == pOIScene3) {
            C16X3 c16x32 = this.o;
            if (c16x32 != null && (c369401OvLJI = c16x32.LJI()) != null) {
                strLIZ = c369401OvLJI.LIZ();
            } else {
                strLIZ = null;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.z0d);
            if (textView != null) {
                textView.setText(strLIZ);
            }
            if (TextUtils.isEmpty(strLIZ)) {
                LJJIIJZLJL(8, bar);
            } else {
                LJJIIJZLJL(0, bar);
            }
        } else {
            LJJIIJZLJL(8, bar);
        }
        if (this.p == pOIScene3) {
            TimonTransmit.android_view_View_post(bar, new Runnable() { // from class: X.16X2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BottomBarContent bottomBarContent;
                    String strReplace;
                    String strLIZLLL;
                    FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.qd__res_0x7f0a6d02);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    feedBottomPoiSupplementProvider.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider2 = this.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    feedBottomPoiSupplementProvider2.f9804m = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    BottomBarInfo bottomBarInfo = barInfo;
                    DuxTextView duxTextView = null;
                    if (bottomBarInfo != null && (bottomBarContent = bottomBarInfo.mainContent) != null && (strReplace = bottomBarContent.text) != null && AwemeRawAdExtensions.LJIIZILJ(strReplace)) {
                        FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider3 = this.a;
                        BottomBarInfo bottomBarInfo2 = barInfo;
                        View view = feedBottomPoiSupplementProvider3.l;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mMainContentArea");
                            view = null;
                        }
                        int width = view.getWidth() - C1682550tmE.LJFF;
                        if (width > 0) {
                            DuxTextView duxTextView2 = feedBottomPoiSupplementProvider3.f9804m;
                            if (duxTextView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                duxTextView2 = null;
                            }
                            int iMeasureText = (int) duxTextView2.getPaint().measureText(strReplace);
                            DuxTextView duxTextView3 = feedBottomPoiSupplementProvider3.f9804m;
                            if (duxTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                duxTextView3 = null;
                            }
                            int paddingLeft = iMeasureText + duxTextView3.getPaddingLeft();
                            DuxTextView duxTextView4 = feedBottomPoiSupplementProvider3.f9804m;
                            if (duxTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                duxTextView4 = null;
                            }
                            int paddingRight = paddingLeft + duxTextView4.getPaddingRight();
                            if (paddingRight > width) {
                                if (feedBottomPoiSupplementProvider3.o == null && bottomBarInfo2 != null) {
                                    feedBottomPoiSupplementProvider3.o = FeedBottomPoiSupplementProvider.LJ(bottomBarInfo2);
                                }
                                int i = paddingRight - width;
                                C16X3 c16x33 = feedBottomPoiSupplementProvider3.o;
                                if (c16x33 != null && (strLIZLLL = c16x33.LIZLLL()) != null && AwemeRawAdExtensions.LJIIZILJ(strLIZLLL)) {
                                    DuxTextView duxTextView5 = feedBottomPoiSupplementProvider3.f9804m;
                                    if (duxTextView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                        duxTextView5 = null;
                                    }
                                    int iMeasureText2 = (int) duxTextView5.getPaint().measureText(strLIZLLL);
                                    int i2 = iMeasureText2 - i;
                                    if (i2 > 0) {
                                        int length = strLIZLLL.length();
                                        String strRelease = strLIZLLL;
                                        while (iMeasureText2 > i2 && length > 1) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            length--;
                                            String strSubstring = strLIZLLL.substring(0, length);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                            sb.append(strSubstring);
                                            sb.append("...");
                                            strRelease = StringBuilderCache.release(sb);
                                            DuxTextView duxTextView6 = feedBottomPoiSupplementProvider3.f9804m;
                                            if (duxTextView6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                                duxTextView6 = null;
                                            }
                                            iMeasureText2 = (int) duxTextView6.getPaint().measureText(strRelease);
                                        }
                                        if (strRelease != null) {
                                            strReplace = StringsKt__StringsJVMKt.replace(strReplace, strLIZLLL, strRelease, true);
                                        }
                                        DuxTextView duxTextView7 = feedBottomPoiSupplementProvider3.f9804m;
                                        if (duxTextView7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mMainContentText");
                                        } else {
                                            duxTextView = duxTextView7;
                                        }
                                        duxTextView.setText(strReplace);
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
        C1318760kJT c1318760kJT2 = this.j;
        if (c1318760kJT2 != null) {
            c1318760kJT = c1318760kJT2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
        }
        c1318760kJT.al1("private_mode_change", new AObserverS263S0100000_33(this, 100), false);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View bar, BottomBarInfo bottomBarInfo) {
        String aid;
        IPoiFeedPatchService iPoiFeedPatchServiceLIZ;
        Map<String, Object> mapLJ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        C1080210e6i.LJIIL(videoItemParams, bar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.g;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", "");
        linkedHashMap2.put("type", 2);
        linkedHashMap2.put("source", 19);
        linkedHashMap.put("anchor", FormatExtensionKtKt.toJSONString(linkedHashMap2));
        C16X3 c16x3 = this.o;
        if (c16x3 != null && (mapLJ = c16x3.LJ()) != null) {
            linkedHashMap.putAll(mapLJ);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiFeedPatchService.class, false);
        if (serviceFromMap != null) {
            iPoiFeedPatchServiceLIZ = (IPoiFeedPatchService) serviceFromMap;
        } else {
            iPoiFeedPatchServiceLIZ = PoiFeedPatchService.LIZ();
        }
        this.r = iPoiFeedPatchServiceLIZ.awemeAddPoi(linkedHashMap).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, bar, 49), 47)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS265S0300000_42(this, bar, videoItemParams, 6), 47), new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(this, bar, 50), 47));
        LJIIIZ();
        LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        if (this.p == POIScene.NO_LOCATION) {
            LJJIII();
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
            InterfaceC2159608Rj interfaceC2159608Rj = this.h;
            if (interfaceC2159608Rj != null) {
                Aweme aweme = this.g;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                if (this.p == POIScene.SPECIAL_LOCATION) {
                    str = "bottom_bar_banner_accurate_add";
                } else {
                    str = "bottom_bar_banner_click_guide_add";
                }
                SearchPoiLynxParams searchPoiLynxParams = new SearchPoiLynxParams(true, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, "", "", "", null, "", aid, "supplement", "", "", false, "", null, null, "click_poi_list_page", "personal_homepage", str, null, "0");
                Context context = LJJII().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((POISearchLynxPlatform) interfaceC2159608Rj).LIZ(context, searchPoiLynxParams, new InterfaceC20830816Wp() { // from class: X.16X1
                    @Override // X.InterfaceC20830816Wp
                    public final /* synthetic */ void LIZIZ(HashMap map) {
                    }

                    @Override // X.InterfaceC20830816Wp
                    public final void onDismiss(String str2) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                    }

                    @Override // X.InterfaceC20830816Wp
                    public final void LIZ(C20831116Ws c20831116Ws) {
                        String str2;
                        PoiStruct poiStruct = c20831116Ws.LIZIZ;
                        VideoItemParams videoItemParams2 = null;
                        if (poiStruct != null) {
                            str2 = poiStruct.poiId;
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.equals("NULL", str2)) {
                            return;
                        }
                        DuxToast.showSuccessToast(this.LIZ.LJJII().getContext(), this.LIZ.LJJII().getContext().getString(R.string.__res_0x7f111bb5));
                        Aweme aweme2 = this.LIZ.g;
                        if (aweme2 != null) {
                            aweme2.setPoiStruct(poiStruct);
                        }
                        FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider = this.LIZ;
                        if (feedBottomPoiSupplementProvider.i != null) {
                            C1318760kJT c1318760kJT = feedBottomPoiSupplementProvider.j;
                            if (c1318760kJT == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
                                c1318760kJT = null;
                            }
                            FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider2 = this.LIZ;
                            Aweme aweme3 = feedBottomPoiSupplementProvider2.g;
                            VideoItemParams videoItemParams3 = feedBottomPoiSupplementProvider2.i;
                            if (videoItemParams3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
                                videoItemParams3 = null;
                            }
                            String eventType = videoItemParams3.getEventType();
                            VideoItemParams videoItemParams4 = this.LIZ.i;
                            if (videoItemParams4 != null) {
                                videoItemParams2 = videoItemParams4;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
                            }
                            c1318760kJT.bl1(new C1354840lFf(aweme3, eventType, videoItemParams2.LJJIJIIJIL()), "update_feeds_anchor");
                        }
                        this.LIZ.LJJIIZ();
                    }
                });
            }
            LJIIIZ();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        int iLIZJ;
        C968580bCf c968580bCfLIZ;
        String strLIZIZ;
        Map map;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C16X3 c16x3 = this.o;
        if (c16x3 != null && (strLIZIZ = c16x3.LIZIZ()) != null && (map = (Map) GsonUtil.fromJson(strLIZIZ, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Tg
        }.getType())) != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_add_poi_bar_show", mapBuilder);
        C16X3 c16x32 = this.o;
        if (c16x32 != null && (c968580bCfLIZ = c16x32.LIZ()) != null) {
            iLIZJ = c968580bCfLIZ.LIZJ();
        } else {
            iLIZJ = 3;
        }
        int i = ((Keva) this.q.getValue()).getInt(this.c, 0) + 1;
        if (i >= iLIZJ) {
            LJJIIJ(this.f);
        } else {
            ((Keva) this.q.getValue()).storeInt(this.c, i);
        }
    }
}

package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C0Y6X;
import X.C0YG6;
import X.C0YG9;
import X.C0YGA;
import X.C0YGB;
import X.C0YGC;
import X.C0YJW;
import X.C0YN0;
import X.C0YRS;
import X.C0YUC;
import X.C869480Xx1;
import X.C869520Xx5;
import X.C873240Y7j;
import X.C876060YIf;
import X.C877270YMw;
import X.C877280YMx;
import X.C879230YUk;
import X.C890720YqB;
import X.InterfaceC1565800qjv;
import X.InterfaceC870620Xyr;
import X.InterfaceC872360Y3z;
import X.InterfaceC874720YDb;
import X.InterfaceC877000YLv;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveDelegate;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveLynxDelegate;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdStaggerButtonDelegate;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.commercialize.service.AdCommonClickExtraParamsService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.live.LabelInfo;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.SpliceLabel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CommercialFlowFeedService implements ICommercialFlowFeedService {
    public static volatile CommercialFlowFeedService LIZ;

    public static CommercialFlowFeedService LIZIZ() {
        if (LIZ == null) {
            synchronized (CommercialFlowFeedService.class) {
                if (LIZ == null) {
                    LIZ = new CommercialFlowFeedService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C890720YqB LJIIJJI() {
        return new C890720YqB();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YG6 LJIILJJIL() {
        return new C0YG6();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final SearchAdStaggerButtonDelegate LJIILLIIL() {
        return new SearchAdStaggerButtonDelegate();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final SearchAdLiveDelegate LJIL() {
        return new SearchAdLiveDelegate();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YIf] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C876060YIf LJJ() {
        return new InterfaceC874720YDb() { // from class: X.0YIf
            public Aweme LIZ;
            public AwemeRawAd LIZIZ;
            public long LIZJ;
            public View LIZLLL;
            public ImageView LJ;
            public SearchAdLynxView LJFF;
            public FrameLayout LJI;

            @Override // X.InterfaceC874720YDb
            public final void LJ() {
                this.LIZJ = System.currentTimeMillis();
                String string = null;
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZIZ, "play", null);
                c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZ), "anchor_id");
                Long lLIZJ = C879230YUk.LIZJ(this.LIZ);
                if (lLIZJ != null) {
                    string = lLIZJ.toString();
                }
                c19818112ZcLJ.LIZJ(string, "room_id");
                c19818112ZcLJ.LJIIIZ();
            }

            @Override // X.InterfaceC874720YDb
            public final void LIZLLL() {
                String aid;
                Aweme aweme = this.LIZ;
                String string = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, C874790YDi.LIZ)) {
                    C874790YDi.LIZ = "";
                }
                long jCurrentTimeMillis = 0;
                if (this.LIZJ != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                }
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZIZ, "break", null);
                c19818112ZcLJ.LIZLLL(Long.valueOf(jCurrentTimeMillis), "duration");
                c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZ), "anchor_id");
                Long lLIZJ = C879230YUk.LIZJ(this.LIZ);
                if (lLIZJ != null) {
                    string = lLIZJ.toString();
                }
                c19818112ZcLJ.LIZJ(string, "room_id");
                c19818112ZcLJ.LJIIIZ();
            }

            @Override // X.InterfaceC874720YDb
            public final void LIZ() {
                String aid;
                String string;
                String creativeIdStr;
                Aweme aweme = this.LIZ;
                Map<String, String> map = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, C874790YDi.LIZ)) {
                    return;
                }
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZIZ, "show", null);
                c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZ), "anchor_id");
                Long lLIZJ = C879230YUk.LIZJ(this.LIZ);
                if (lLIZJ != null) {
                    string = lLIZJ.toString();
                } else {
                    string = null;
                }
                c19818112ZcLJ.LIZJ(string, "room_id");
                if (SearchAdMonitorSetting.INSTANCE.isOpen()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZ);
                    if (awemeRawAdLIZIZ != null) {
                        creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                    } else {
                        creativeIdStr = null;
                    }
                    C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(creativeIdStr);
                    if (StringExtKt.isNotNullOrEmpty(creativeIdStr) && c21403318ii != null) {
                        String str = c21403318ii.LJIJ;
                        if (str == null) {
                            str = "";
                        }
                        c19818112ZcLJ.LIZJ(str, "card_name");
                        c19818112ZcLJ.LIZJ(Integer.valueOf(c21403318ii.LIZIZ), "pricing_type");
                    }
                }
                Aweme aweme2 = this.LIZ;
                if (aweme2 != null) {
                    map = aweme2.searchLogFromServer;
                }
                c19818112ZcLJ.LIZ(map);
                c19818112ZcLJ.LJIIIZ();
                AwemeRawAd awemeRawAd = this.LIZIZ;
                if (awemeRawAd != null) {
                    C875460YFx.LIZJ(awemeRawAd);
                }
            }

            @Override // X.InterfaceC874720YDb
            public final void LJFF(boolean z) {
                String str;
                String string;
                if (z) {
                    str = "card";
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                long jCurrentTimeMillis = 0;
                if (this.LIZJ != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                }
                String string2 = null;
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZIZ, "click", null);
                c19818112ZcLJ.LIZLLL(str, "refer");
                if (!z) {
                    c19818112ZcLJ.LIZLLL(Long.valueOf(jCurrentTimeMillis), "duration");
                }
                c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZ), "anchor_id");
                Long lLIZJ = C879230YUk.LIZJ(this.LIZ);
                if (lLIZJ != null) {
                    string = lLIZJ.toString();
                } else {
                    string = null;
                }
                c19818112ZcLJ.LIZJ(string, "room_id");
                c19818112ZcLJ.LJIIIZ();
                AwemeRawAd awemeRawAd = this.LIZIZ;
                if (awemeRawAd != null) {
                    C875460YFx.LIZ(awemeRawAd);
                }
                C19818112Zc c19818112ZcLJ2 = C21400218iD.LIZIZ().LJ("result_ad", this.LIZIZ, "live_click_source", null);
                c19818112ZcLJ2.LIZJ(C879230YUk.LIZIZ(this.LIZ), "anchor_id");
                Long lLIZJ2 = C879230YUk.LIZJ(this.LIZ);
                if (lLIZJ2 != null) {
                    string2 = lLIZJ2.toString();
                }
                c19818112ZcLJ2.LIZJ(string2, "room_id");
                c19818112ZcLJ2.LJIIIZ();
            }

            @Override // X.InterfaceC874720YDb
            public final void LIZJ(View view, Aweme aweme) {
                LabelInfo labelInfo;
                SpliceLabel spliceLabel;
                LabelInfo labelInfo2;
                LiveImageModel wholeLabel;
                if (aweme != null && view != null) {
                    this.LIZLLL = view;
                    this.LIZ = aweme;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_o_res_0x7f0a6602);
                    final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o0b);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o0l);
                    if (!C879230YUk.LJIIL(aweme)) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                        if (smartImageView != null) {
                            smartImageView.setVisibility(8);
                        }
                        if (textView != null) {
                            textView.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    NewLiveRoomStruct newRoomStruct = aweme.getNewRoomStruct();
                    if (newRoomStruct != null && (labelInfo2 = newRoomStruct.dynamicLabel) != null && (wholeLabel = labelInfo2.getWholeLabel()) != null && smartImageView != null) {
                        smartImageView.setVisibility(0);
                        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                        layoutParams.width = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(wholeLabel.urlList));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.05jw
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view2, Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                                if (imageInfo != null) {
                                    SmartImageView smartImageView2 = smartImageView;
                                    ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
                                    float width = imageInfo.getWidth() / imageInfo.getHeight();
                                    if (layoutParams2 != null) {
                                        layoutParams2.width = (int) (layoutParams2.height * width);
                                    }
                                    layoutParams2.height = DimensUtilKt.LIZIZ(20);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
                                }
                            }
                        });
                    }
                    NewLiveRoomStruct newRoomStruct2 = aweme.getNewRoomStruct();
                    if (newRoomStruct2 != null && (labelInfo = newRoomStruct2.assistLabel) != null && (spliceLabel = labelInfo.getSpliceLabel()) != null && !TextUtils.isEmpty(spliceLabel.getText()) && textView != null) {
                        textView.setVisibility(0);
                        textView.setText(spliceLabel.getText());
                    }
                }
            }

            @Override // X.InterfaceC874720YDb
            public final void LIZIZ(View view, Aweme aweme, String str) throws JSONException {
                AwemeRawAd awemeRawAdLIZIZ;
                ImageView imageView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AwemeRawAd awemeRawAdLIZIZ2;
                String lynxRawData;
                AwemeRawAd awemeRawAdLIZIZ3;
                AwemeRawAd awemeRawAdLIZIZ4;
                AwemeRawAd awemeRawAd;
                Context context;
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Context context2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                Aweme aweme2;
                AwemeRawAd awemeRawAdLIZIZ5;
                ViewGroup viewGroup;
                FrameLayout frameLayout;
                ImageView imageView2;
                this.LIZ = aweme;
                AttributeSet attributeSet = null;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                this.LIZIZ = awemeRawAdLIZIZ;
                this.LIZLLL = view;
                if (this.LJ == null) {
                    if (view != null) {
                        imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w1d);
                    } else {
                        imageView2 = null;
                    }
                    this.LJ = imageView2;
                }
                if (this.LJI == null) {
                    if (view != null) {
                        frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wg7);
                    } else {
                        frameLayout = null;
                    }
                    this.LJI = frameLayout;
                }
                int i = 0;
                if (this.LJFF == null && (aweme2 = this.LIZ) != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ5.isSearchFirstLocalLiveAd() && view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3c)) != null) {
                    Context context3 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    SearchAdLynxView searchAdLynxView = new SearchAdLynxView(context3, attributeSet, 6, i);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 80);
                    layoutParams2.bottomMargin = (int) UIUtils.dip2Px(viewGroup.getContext(), 12.0f);
                    viewGroup.addView(searchAdLynxView, layoutParams2);
                    this.LJFF = searchAdLynxView;
                }
                ImageView imageView3 = this.LJ;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                FrameLayout frameLayout2 = this.LJI;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                AwemeRawAd awemeRawAd2 = this.LIZIZ;
                if (awemeRawAd2 != null && awemeRawAd2.isSearchFirstLocalLiveAd() && (awemeRawAd = this.LIZIZ) != null && awemeRawAd.getLabel() != null) {
                    if (this.LIZLLL != null) {
                        View view2 = this.LIZLLL;
                        if (view2 != null) {
                            context = view2.getContext();
                        } else {
                            context = null;
                        }
                        C877300YMz c877300YMz = new C877300YMz(context);
                        FrameLayout frameLayout3 = this.LJI;
                        if (frameLayout3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
                        }
                        FrameLayout frameLayout4 = this.LJI;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(c877300YMz, new FrameLayout.LayoutParams(-1, -2));
                        }
                        FrameLayout frameLayout5 = this.LJI;
                        if (frameLayout5 != null) {
                            frameLayout5.setVisibility(0);
                        }
                        View view3 = this.LIZLLL;
                        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.o3c)) != null) {
                            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            View view4 = this.LIZLLL;
                            if (view4 != null) {
                                context2 = view4.getContext();
                            } else {
                                context2 = null;
                            }
                            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context2, 30.0f);
                        }
                        c877300YMz.LIZ(this.LIZIZ);
                    }
                } else {
                    AwemeRawAd awemeRawAd3 = this.LIZIZ;
                    if (awemeRawAd3 != null && awemeRawAd3.isShowSearchAdSpot() && (imageView = this.LJ) != null) {
                        imageView.setVisibility(0);
                    }
                }
                View view5 = this.LIZLLL;
                if (view5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.lwb);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                Aweme aweme3 = this.LIZ;
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ2.isSearchFirstLocalLiveAd()) {
                    SearchAdLynxView searchAdLynxView2 = this.LJFF;
                    if (searchAdLynxView2 != null) {
                        searchAdLynxView2.setVisibility(0);
                    }
                    try {
                        Aweme aweme4 = this.LIZ;
                        if (aweme4 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (lynxRawData = awemeRawAdLIZIZ4.getLynxRawData()) == null) {
                            lynxRawData = "";
                        }
                        JSONObject jSONObject = new JSONObject(lynxRawData);
                        String strOptString = jSONObject.optString("local_live_ad_precise_user_search_title");
                        if ((strOptString == null || strOptString.length() == 0) && StringUtilsKt.isNonNullOrEmpty(str)) {
                            jSONObject.put("local_live_ad_precise_user_search_title", str);
                        }
                        Aweme aweme5 = this.LIZ;
                        if (aweme5 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                            awemeRawAdLIZIZ3.setLynxRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.sea324", "bicom16lycar", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    SearchAdLynxView searchAdLynxView3 = this.LJFF;
                    if (searchAdLynxView3 != null) {
                        searchAdLynxView3.LJJI(this.LIZ, null);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        return;
                    }
                    return;
                }
                SearchAdLynxView searchAdLynxView4 = this.LJFF;
                if (searchAdLynxView4 != null) {
                    searchAdLynxView4.setVisibility(8);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YGB] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YGB LJJII() {
        return new InterfaceC872360Y3z() { // from class: X.0YGB
            @Override // X.InterfaceC872360Y3z
            public final void LIZ(long j, Aweme aweme) {
                String creativeIdStr;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                    AdCommonClickExtraParamsService.LJ().LIZIZ(j, creativeIdStr);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YGC LJJIII() {
        return new C0YGC();
    }

    public static ICommercialFlowFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercialFlowFeedService.class, false);
        if (serviceFromMap != null) {
            return (ICommercialFlowFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YN0] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YN0 LJIILIIL(final View view) {
        if (view != null) {
            return new ISearchAdGraphicsCommodityDelegate(view) { // from class: X.0YN0
                public final View LIZ;
                public DmtTextView LIZIZ;
                public AwemeRawAd LIZJ;
                public boolean LIZLLL;
                public String LJ;

                @Override // com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate
                public final void LIZIZ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                    c19818112ZcLJ.LIZLLL("shop", "refer");
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LIZLLL), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZ(awemeRawAd);
                    }
                }

                @Override // com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate
                public final void LIZJ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LIZLLL), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZ(awemeRawAd);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.LIZ = view;
                    this.LJ = "";
                }

                @Override // com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate
                public final void LIZLLL(List<String> list) {
                    String string;
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    StringBuilder sb = new StringBuilder();
                    if (list != null) {
                        try {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                String strOptString = new JSONObject((String) it.next()).optString("activity_id");
                                if (strOptString != null && strOptString.length() != 0) {
                                    sb.append(strOptString);
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.sea96", "lads", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    if (sb.length() > 0) {
                        string = sb.subSequence(0, sb.toString().length() - 1).toString();
                    } else {
                        string = "";
                    }
                    this.LJ = string;
                    if (string != null && string.length() != 0) {
                        ((HashMap) mapLIZLLL).put("mete_id", this.LJ);
                    }
                    Unit unit = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "show", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LIZLLL), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZJ(awemeRawAd);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                }

                @Override // com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate
                public final void LJ(AwemeRawAd awemeRawAd, String refer) {
                    Intrinsics.checkNotNullParameter(refer, "refer");
                    Aweme aweme = new Aweme();
                    AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
                    aweme.setAd(true);
                    C1554520qRj c1554520qRjLIZ = C1550910qLu.LIZ(aweme, null);
                    IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
                    Context context = this.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LJIIJJI(c1554520qRjLIZ, context).execute();
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                    if (refer.length() > 0) {
                        c19818112ZcLJ.LIZLLL(refer, "refer");
                    }
                    String str = this.LJ;
                    if (str != null && str.length() != 0 && Intrinsics.areEqual(refer, "coupon_card")) {
                        c19818112ZcLJ.LIZJ(this.LJ, "mete_id");
                    }
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LIZLLL), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd2 = this.LIZJ;
                    if (awemeRawAd2 != null) {
                        C875460YFx.LIZ(awemeRawAd2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate
                public final void LJFF(AwemeRawAd awemeRawAd, int i, boolean z) {
                    AwemeTextLabelModel commodityAdLabel;
                    boolean zIsNightMode;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    String bgColor;
                    String textColor;
                    if (!z) {
                        this.LIZIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ejd);
                    }
                    this.LIZJ = awemeRawAd;
                    this.LIZLLL = z;
                    int i2 = 8;
                    if (i == 0 && !z) {
                        DmtTextView dmtTextView = this.LIZIZ;
                        Drawable background = null;
                        if (dmtTextView != null) {
                            if (awemeRawAd != null && awemeRawAd.getCommodityAdLabel() != null) {
                                i2 = 0;
                            }
                            dmtTextView.setVisibility(i2);
                        }
                        if (awemeRawAd != null && (commodityAdLabel = awemeRawAd.getCommodityAdLabel()) != null) {
                            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                            if (interfaceC1572150quALIZ != null) {
                                zIsNightMode = interfaceC1572150quALIZ.isNightMode();
                            } else {
                                zIsNightMode = true;
                            }
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                            try {
                                if (!zIsNightMode) {
                                    textColor = commodityAdLabel.getWhiteTextColor();
                                } else {
                                    textColor = commodityAdLabel.getTextColor();
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.sea96", "biadtag", "java/lang/Exception", ProfileManager.VERSION);
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                            }
                            try {
                                if (!zIsNightMode) {
                                    bgColor = commodityAdLabel.getWhiteBgColor();
                                } else {
                                    bgColor = commodityAdLabel.getBgColor();
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.sea96", "biadtag", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            DmtTextView dmtTextView2 = this.LIZIZ;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                            DmtTextView dmtTextView3 = this.LIZIZ;
                            if (dmtTextView3 != null) {
                                background = dmtTextView3.getBackground();
                            }
                            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                            ((GradientDrawable) background).setStroke(UnitUtils.dp2px(0.5d), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                            DmtTextView dmtTextView4 = this.LIZIZ;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(commodityAdLabel.getLabelName());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    DmtTextView dmtTextView5 = this.LIZIZ;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setVisibility(8);
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final SearchAdLiveLynxDelegate LJIJ(View view) {
        if (view != null) {
            return new SearchAdLiveLynxDelegate(view);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YG9] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YG9 LJJIFFI(final Context context) {
        if (context != null) {
            return new C0YGA(context) { // from class: X.0YG9
                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C085A.LIZIZ(3);
                    C085A.LIZIZ(1);
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C869520Xx5 LJIILL(C869480Xx1 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup viewGroup = params.LIZ;
        if (viewGroup != null) {
            return new C869520Xx5(viewGroup);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Y7j] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C873240Y7j LJJI(C0Y6X params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final View view = params.LIZ;
        if (view != null) {
            return new InterfaceC870620Xyr(view) { // from class: X.0Y7j
                public final View a;

                {
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.a = view;
                }

                @Override // X.InterfaceC870620Xyr
                public final void LLLJ(AwemeRawAd awemeRawAd) {
                    String creativeIdStr;
                    String microAppUrl = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "show", null);
                    if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
                    c19818112ZcLJ.LJIIIZ();
                    if (awemeRawAd != null) {
                        microAppUrl = awemeRawAd.getMicroAppUrl();
                    }
                    C1678590tfq.LIZJ(microAppUrl, "show");
                }

                @Override // X.InterfaceC870620Xyr
                public final void l(AwemeRawAd awemeRawAd) {
                    String creativeIdStr;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
                    if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
                    c19818112ZcLJ.LJIIIZ();
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C0YRS LJIIL(Context context, View view) {
        if (context != null && view != null) {
            return new C0YRS(context, view);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final Uri.Builder LJIIZILJ(Aweme aweme, String str) {
        if (str != null && str.length() > 0) {
            return C879230YUk.LJ(aweme, str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YMw] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C877270YMw LJIJI(final Context context, final View view) {
        if (view != null && context != null) {
            return new C0YJW(context, view) { // from class: X.0YMw
                public final View LIZ;
                public DmtTextView LIZIZ;
                public ImageView LIZJ;
                public AwemeRawAd LIZLLL;
                public Aweme LJ;
                public boolean LJFF;

                @Override // X.C0YJW
                public final void LIZLLL() {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "break", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ.LJIIIZ();
                }

                @Override // X.C0YJW
                public final void LJ() {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "play", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ.LJIIIZ();
                }

                @Override // X.C0YJW
                public final void LIZ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZLLL);
                    String string = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "show", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LJ), "anchor_id");
                    Long lLIZJ = C879230YUk.LIZJ(this.LJ);
                    if (lLIZJ != null) {
                        string = lLIZJ.toString();
                    }
                    c19818112ZcLJ.LIZJ(string, "room_id");
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZLLL;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZJ(awemeRawAd);
                    }
                }

                @Override // X.C0YJW
                public final void LIZIZ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZLLL);
                    AwemeRawAd awemeRawAd = this.LIZLLL;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZ(awemeRawAd);
                    }
                    String string = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "click", null);
                    c19818112ZcLJ.LIZLLL("shop", "refer");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LJ), "anchor_id");
                    Long lLIZJ = C879230YUk.LIZJ(this.LJ);
                    if (lLIZJ != null) {
                        string = lLIZJ.toString();
                    }
                    c19818112ZcLJ.LIZJ(string, "room_id");
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ.LJIIIZ();
                }

                @Override // X.C0YJW
                public final void LIZJ() {
                    String string;
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZLLL);
                    String string2 = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "click", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LJ), "anchor_id");
                    Long lLIZJ = C879230YUk.LIZJ(this.LJ);
                    if (lLIZJ != null) {
                        string = lLIZJ.toString();
                    } else {
                        string = null;
                    }
                    c19818112ZcLJ.LIZJ(string, "room_id");
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZLLL;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZ(awemeRawAd);
                    }
                    C19818112Zc c19818112ZcLJ2 = C21400218iD.LIZIZ().LJ("result_ad", this.LIZLLL, "live_click_source", null);
                    c19818112ZcLJ2.LIZJ(C879230YUk.LIZIZ(this.LJ), "anchor_id");
                    Long lLIZJ2 = C879230YUk.LIZJ(this.LJ);
                    if (lLIZJ2 != null) {
                        string2 = lLIZJ2.toString();
                    }
                    c19818112ZcLJ2.LIZJ(string2, "room_id");
                    c19818112ZcLJ2.LIZJ(C879230YUk.LIZ(this.LJFF), "format");
                    c19818112ZcLJ2.LJIIIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.LIZ = view;
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
                @Override // X.C0YJW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJFF(int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, boolean r16) {
                    /*
                        Method dump skipped, instructions count: 279
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C877270YMw.LJFF(int, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
                }
            };
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YMx] */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final C877280YMx LJIJJLI(final Context context, final View view) {
        if (view != null && context != null) {
            return new InterfaceC877000YLv(context, view) { // from class: X.0YMx
                public final View LIZ;
                public DmtTextView LIZIZ;
                public AwemeRawAd LIZJ;
                public Aweme LIZLLL;
                public boolean LJ;

                @Override // X.InterfaceC877000YLv
                public final void LJ() {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "play", null);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                    c19818112ZcLJ.LJIIIZ();
                }

                @Override // X.InterfaceC877000YLv
                public final void LIZ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "show", null);
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZJ(awemeRawAd);
                    }
                }

                @Override // X.InterfaceC877000YLv
                public final void LIZIZ() {
                    Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                    c19818112ZcLJ.LIZLLL("shop", "refer");
                    c19818112ZcLJ.LIZ(mapLIZLLL);
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                    c19818112ZcLJ.LJIIIZ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        C875460YFx.LIZ(awemeRawAd);
                    }
                }

                @Override // X.InterfaceC877000YLv
                public final void LIZJ() {
                    Integer numValueOf;
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        numValueOf = Integer.valueOf(awemeRawAd.getAdStyleType());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 25) {
                            Map mapLIZLLL = C879230YUk.LIZLLL(this.LIZJ);
                            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                            c19818112ZcLJ.LIZ(mapLIZLLL);
                            c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                            c19818112ZcLJ.LJIIIZ();
                            AwemeRawAd awemeRawAd2 = this.LIZJ;
                            if (awemeRawAd2 != null) {
                                C875460YFx.LIZ(awemeRawAd2);
                                return;
                            }
                            return;
                        }
                        if (numValueOf.intValue() != 27) {
                            return;
                        }
                        Map mapLIZLLL2 = C879230YUk.LIZLLL(this.LIZJ);
                        C19818112Zc c19818112ZcLJ2 = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "click", null);
                        c19818112ZcLJ2.LIZ(mapLIZLLL2);
                        c19818112ZcLJ2.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                        c19818112ZcLJ2.LJIIIZ();
                        AwemeRawAd awemeRawAd3 = this.LIZJ;
                        if (awemeRawAd3 == null) {
                            return;
                        }
                        C875460YFx.LIZ(awemeRawAd3);
                    }
                }

                @Override // X.InterfaceC877000YLv
                public final void LIZLLL(long j) {
                    String creativeIdStr;
                    IAdCommonClickExtraParamsService iAdCommonClickExtraParamsServiceLJ = AdCommonClickExtraParamsService.LJ();
                    AwemeRawAd awemeRawAd = this.LIZJ;
                    if (awemeRawAd != null) {
                        creativeIdStr = awemeRawAd.getCreativeIdStr();
                    } else {
                        creativeIdStr = null;
                    }
                    iAdCommonClickExtraParamsServiceLJ.LIZIZ(j, creativeIdStr);
                }

                @Override // X.InterfaceC877000YLv
                public final void LJI(long j) {
                    Video video;
                    Integer numValueOf = null;
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.LIZJ, "break", null);
                    c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
                    Aweme aweme = this.LIZLLL;
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        numValueOf = Integer.valueOf(video.getDuration());
                    }
                    c19818112ZcLJ.LIZLLL(numValueOf, "video_length");
                    c19818112ZcLJ.LIZJ(C879230YUk.LIZ(this.LJ), "format");
                    c19818112ZcLJ.LJIIIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    this.LIZ = view;
                }

                @Override // X.InterfaceC877000YLv
                public final void LJFF(int i, Aweme aweme, boolean z) {
                    AwemeRawAd awemeRawAdLIZIZ;
                    AwemeTextLabelModel commodityAdLabel;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    String bgColor;
                    String textColor;
                    DmtTextView dmtTextView;
                    boolean zIsNightMode = true;
                    if (!z) {
                        if (i != 1) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ejc);
                        } else {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ejd);
                        }
                        this.LIZIZ = dmtTextView;
                    }
                    this.LJ = z;
                    this.LIZLLL = aweme;
                    Drawable background = null;
                    if (aweme != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    this.LIZJ = awemeRawAdLIZIZ;
                    int i2 = 8;
                    if (i == 0 && !this.LJ) {
                        DmtTextView dmtTextView2 = this.LIZIZ;
                        if (dmtTextView2 != null) {
                            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getCommodityAdLabel() != null) {
                                i2 = 0;
                            }
                            dmtTextView2.setVisibility(i2);
                        }
                        if (awemeRawAdLIZIZ != null && (commodityAdLabel = awemeRawAdLIZIZ.getCommodityAdLabel()) != null) {
                            InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                            if (interfaceC1572150quALIZ != null) {
                                zIsNightMode = interfaceC1572150quALIZ.isNightMode();
                            }
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                            try {
                                if (!zIsNightMode) {
                                    textColor = commodityAdLabel.getWhiteTextColor();
                                } else {
                                    textColor = commodityAdLabel.getTextColor();
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.sea144", "biadtag", "java/lang/Exception", ProfileManager.VERSION);
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                            }
                            try {
                                if (!zIsNightMode) {
                                    bgColor = commodityAdLabel.getWhiteBgColor();
                                } else {
                                    bgColor = commodityAdLabel.getBgColor();
                                }
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.sea144", "biadtag", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            DmtTextView dmtTextView3 = this.LIZIZ;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                            DmtTextView dmtTextView4 = this.LIZIZ;
                            if (dmtTextView4 != null) {
                                background = dmtTextView4.getBackground();
                            }
                            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                            ((GradientDrawable) background).setStroke(UnitUtils.dp2px(0.5d), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                            DmtTextView dmtTextView5 = this.LIZIZ;
                            if (dmtTextView5 != null) {
                                dmtTextView5.setText(commodityAdLabel.getLabelName());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    DmtTextView dmtTextView6 = this.LIZIZ;
                    if (dmtTextView6 != null) {
                        dmtTextView6.setVisibility(8);
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final void LJJIIJ(AwemeRawAd awemeRawAd, Boolean bool, Boolean bool2, InterfaceC1565800qjv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0YUC.LIZ(awemeRawAd, bool, bool2, callback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService
    public final CommercialFlowFeedDelegateV2 LJIJJ(Context context, View itemView, View videoLayout, ICommercializeFlowFeedCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new CommercialFlowFeedDelegateV2(context, itemView, callback);
    }
}

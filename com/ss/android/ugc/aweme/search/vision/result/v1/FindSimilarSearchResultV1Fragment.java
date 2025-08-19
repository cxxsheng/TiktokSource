package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C0CX3;
import X.C1184050goC;
import X.C1189180gwT;
import X.C1197930hAa;
import X.C1197950hAc;
import X.C1198090hAq;
import X.C1198670hBm;
import X.C1199050hCO;
import X.C1199380hCv;
import X.C515240K2l;
import X.C526720KeR;
import Y.ACallableS121S0200000_26;
import Y.AConsumerS113S0100000_26;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.search.vision.model.data.BackIconStyle;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.model.data.ToolBarStyle;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchSortV2770AB;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FindSimilarSearchResultV1Fragment extends PhotoSearchResultV1Fragment {
    public View C2;

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/result/v1/FindSimilarSearchResultV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindSimilarSearchResultV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment
    public final void MV() {
        PhotoEnterModel photoEnterModel;
        PhotoSearchModelV1 photoSearchModelV1;
        super.MV();
        PhotoSearchModelV1 photoSearchModelV12 = this.g;
        if (photoSearchModelV12 != null) {
            ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
            photoSearchModelV12.G = PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), RV());
        }
        PhotoSearchModelV1 photoSearchModelV13 = this.g;
        if (photoSearchModelV13 != null) {
            photoEnterModel = photoSearchModelV13.e;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIIJJI(photoEnterModel) && (photoSearchModelV1 = this.g) != null) {
            photoSearchModelV1.G = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment
    public final void HV() {
        ToolBarStyle toolBarStyle;
        PhotoEnterModel photoEnterModel;
        List<String> searchImageUrlList;
        MutableLiveData<C0CX3> mutableLiveData;
        String productId;
        PhotoEnterModel photoEnterModel2;
        String str;
        PhotoEnterModel photoEnterModel3;
        List<String> productIdList;
        PhotoEnterModel photoEnterModel4;
        ResultPanelStatus resultPanelPattern;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        String bgColor;
        PhotoSearchUIConfig photoSearchUIConfig3;
        PhotoSearchUIConfig photoSearchUIConfig4;
        PhotoSearchUIConfig photoSearchUIConfig5;
        LinearLayout linearLayout;
        String titleName;
        BackIconStyle backIconStyle;
        PhotoSearchUIConfig photoSearchUIConfig6;
        PhotoSearchUIConfig photoSearchUIConfig7;
        PhotoSearchUIConfig photoSearchUIConfig8;
        PhotoSearchUIConfig photoSearchUIConfig9;
        PhotoEnterModel photoEnterModel5;
        Integer specialInteractionType;
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        if (photoSearchModelV1 != null && (photoEnterModel5 = photoSearchModelV1.e) != null && (specialInteractionType = photoEnterModel5.getSpecialInteractionType()) != null && specialInteractionType.intValue() == 1) {
            super.HV();
            return;
        }
        C1189180gwT c1189180gwT2 = this.h;
        String bgColor2 = null;
        if (c1189180gwT2 != null && (photoSearchUIConfig9 = c1189180gwT2.b) != null) {
            toolBarStyle = photoSearchUIConfig9.getToolBarStyle();
        } else {
            toolBarStyle = null;
        }
        if (toolBarStyle == ToolBarStyle.WHITE) {
            boolean zRV = RV();
            if (!zRV) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
                C1189180gwT c1189180gwT3 = this.h;
                if (c1189180gwT3 == null || (photoSearchUIConfig8 = c1189180gwT3.b) == null || photoSearchUIConfig8.getBgColor() == null) {
                    View view = getView();
                    if (view != null) {
                        view.setBackgroundColor(-1);
                    }
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        StatusBarUtil.setStatusBarColor(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.white));
                    }
                }
            }
            ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
            if (!PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), zRV)) {
                View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d27da, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0u5_res_0x7f0aaec8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                C1197950hAc.LIZ(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS96S0110000_26(zRV, this, 5));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v02);
                C1189180gwT c1189180gwT4 = this.h;
                if (c1189180gwT4 != null && (photoSearchUIConfig7 = c1189180gwT4.b) != null) {
                    titleName = photoSearchUIConfig7.getTitleName();
                } else {
                    titleName = null;
                }
                textView.setText(titleName);
                C1189180gwT c1189180gwT5 = this.h;
                if (c1189180gwT5 != null && (photoSearchUIConfig6 = c1189180gwT5.b) != null) {
                    backIconStyle = photoSearchUIConfig6.getBackIconStyle();
                } else {
                    backIconStyle = null;
                }
                if (backIconStyle == BackIconStyle.BACK) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0u5_res_0x7f0aaec8)).setImageDrawable(AppCompatResources.getDrawable(viewInflate.getContext(), R.drawable.__res_0x7f085615));
                }
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                LinearLayout linearLayout2 = this.n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
                }
            }
            C1189180gwT c1189180gwT6 = this.h;
            if (c1189180gwT6 != null && (photoSearchUIConfig5 = c1189180gwT6.b) != null && photoSearchUIConfig5.getHasOriginCard() && (linearLayout = this.l) != null) {
                linearLayout.addView(this.u);
            }
        } else {
            super.HV();
            C1189180gwT c1189180gwT7 = this.h;
            if (c1189180gwT7 != null) {
                photoEnterModel = c1189180gwT7.a;
            } else {
                photoEnterModel = null;
            }
            if (Utils.LJI(photoEnterModel)) {
                ArrayList arrayList2 = new ArrayList();
                PhotoSearchModelV1 photoSearchModelV12 = this.g;
                if (photoSearchModelV12 != null && (photoEnterModel4 = photoSearchModelV12.e) != null) {
                    searchImageUrlList = photoEnterModel4.getSearchImageUrlList();
                } else {
                    searchImageUrlList = null;
                }
                Intrinsics.checkNotNull(searchImageUrlList);
                int i = 0;
                for (String str2 : searchImageUrlList) {
                    int i2 = i + 1;
                    PhotoSearchModelV1 photoSearchModelV13 = this.g;
                    if (photoSearchModelV13 != null && (photoEnterModel3 = photoSearchModelV13.e) != null && (productIdList = photoEnterModel3.getProductIdList()) != null) {
                        str = productIdList.get(i);
                    } else {
                        str = null;
                    }
                    arrayList2.add(new C1197930hAa(str2, str));
                    i = i2;
                }
                C1199050hCO c1199050hCO = this.e;
                if (c1199050hCO != null && (mutableLiveData = c1199050hCO.f) != null) {
                    PhotoSearchModelV1 photoSearchModelV14 = this.g;
                    if (photoSearchModelV14 != null && (photoEnterModel2 = photoSearchModelV14.e) != null) {
                        productId = photoEnterModel2.getProductId();
                    } else {
                        productId = null;
                    }
                    mutableLiveData.setValue(new C0CX3(productId, arrayList2));
                }
            }
        }
        C1189180gwT c1189180gwT8 = this.h;
        if (c1189180gwT8 != null && (photoSearchUIConfig4 = c1189180gwT8.b) != null) {
            resultPanelPattern = photoSearchUIConfig4.getResultPanelPattern();
        } else {
            resultPanelPattern = null;
        }
        if (resultPanelPattern != ResultPanelStatus.FULLSCREEN || (c1189180gwT = this.h) == null || (photoSearchUIConfig = c1189180gwT.b) == null || photoSearchUIConfig.getBgColor() == null) {
            return;
        }
        try {
            View view2 = getView();
            if (view2 != null) {
                C1189180gwT c1189180gwT9 = this.h;
                if (c1189180gwT9 != null && (photoSearchUIConfig3 = c1189180gwT9.b) != null) {
                    bgColor = photoSearchUIConfig3.getBgColor();
                } else {
                    bgColor = null;
                }
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor));
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                return;
            }
            C1189180gwT c1189180gwT10 = this.h;
            if (c1189180gwT10 != null && (photoSearchUIConfig2 = c1189180gwT10.b) != null) {
                bgColor2 = photoSearchUIConfig2.getBgColor();
            }
            StatusBarUtil.setStatusBarColor(activity2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.fin2", "sebgcol", "java/lang/Exception", ProfileManager.VERSION);
            View view3 = getView();
            if (view3 != null) {
                view3.setBackgroundColor(-1);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 == null) {
                return;
            }
            StatusBarUtil.setStatusBarColor(activity3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity3, R.color.white));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment
    public final void JV(View view) {
        ToolBarStyle toolBarStyle;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        Intrinsics.checkNotNullParameter(view, "view");
        C1189180gwT c1189180gwT2 = this.h;
        if (c1189180gwT2 != null && (photoSearchUIConfig2 = c1189180gwT2.b) != null) {
            toolBarStyle = photoSearchUIConfig2.getToolBarStyle();
        } else {
            toolBarStyle = null;
        }
        if (toolBarStyle == ToolBarStyle.TRANSPARENT && (c1189180gwT = this.h) != null && (photoSearchUIConfig = c1189180gwT.b) != null && !photoSearchUIConfig.getNoCropImage()) {
            super.JV(view);
            return;
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout = this.o;
        if (photoSearchAppbarLayout != null) {
            photoSearchAppbarLayout.setBackgroundColor(0);
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackgroundResource(R.drawable.__res_0x7f085685);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void aW(com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r7) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchResultV1Fragment.aW(com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        Integer specialInteractionType;
        MutableLiveData mutableLiveData;
        final String searchImageUrl;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        String localFilePath;
        PhotoEnterModel photoEnterModel5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: onViewCreated Start");
        PhotoSearchModelV1 photoSearchModelV1 = this.g;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (photoSearchModelV1 != null) {
            photoEnterModel = photoSearchModelV1.e;
        } else {
            photoEnterModel = null;
        }
        if (!Utils.LJIIIIZZ(photoEnterModel)) {
            C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: onViewCreated sendSimilarSearchRequest");
            C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendSimilarSearchRequest Start");
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null && (photoEnterModel4 = c1189180gwT.a) != null && photoEnterModel4.getLocalFilePath() != null) {
                C1189180gwT c1189180gwT2 = this.h;
                if (c1189180gwT2 != null && (photoEnterModel5 = c1189180gwT2.a) != null) {
                    localFilePath = photoEnterModel5.getLocalFilePath();
                } else {
                    localFilePath = null;
                }
                searchImageUrl = C526720KeR.LIZ(localFilePath);
            } else {
                C1189180gwT c1189180gwT3 = this.h;
                if (c1189180gwT3 == null || (photoEnterModel3 = c1189180gwT3.a) == null || (searchImageUrl = photoEnterModel3.getSearchImageUrl()) == null) {
                    searchImageUrl = "";
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FindSimilarSearchResultV1Fragment: sendSimilarSearchRequest imageUrl: ");
            sb.append(searchImageUrl);
            C1184050goC.LIZIZ(StringBuilderCache.release(sb));
            if (getActivity() != null) {
                if (C1198090hAq.LIZ) {
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendSimilarSearchRequest sendRequestAsync");
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRequestAsync Start");
                    C1198670hBm.LIZ.getClass();
                    ExecutorService executorServiceLIZ = C1198670hBm.LIZ();
                    if (executorServiceLIZ != null) {
                        executorServiceLIZ.execute(new Runnable() { // from class: X.0hBL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData2;
                                C1197710hAE<ECSearchCommodityResponse> value;
                                Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(searchImageUrl), this.getContext());
                                if (bitmapLJ != null) {
                                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRequestAsync Execute");
                                    Task.call(new ACallableS121S0200000_26(this, C1218180hhF.LIZJ(95, bitmapLJ), 13), Task.UI_THREAD_EXECUTOR);
                                    return;
                                }
                                PhotoSearchModelV1 photoSearchModelV12 = this.g;
                                if (photoSearchModelV12 == null || (mutableLiveData2 = photoSearchModelV12.l) == null || (value = mutableLiveData2.getValue()) == null) {
                                    return;
                                }
                                value.LIZ(Status.Failed);
                            }
                        });
                    }
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRequestAsync End");
                } else {
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendSimilarSearchRequest sendRequestSync");
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRequestSync Start");
                    PhotoSearchModelV1 photoSearchModelV12 = this.g;
                    if (photoSearchModelV12 != null) {
                        Observable observableEl1 = photoSearchModelV12.el1(getContext(), Uri.parse(searchImageUrl));
                        if (observableEl1 != null) {
                            observableEl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 603), 45), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 604), 45));
                        }
                    }
                    C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendRequestSync End");
                }
            }
            C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: sendSimilarSearchRequest End");
        }
        PhotoSearchModelV1 photoSearchModelV13 = this.g;
        if (photoSearchModelV13 != null && (photoEnterModel2 = photoSearchModelV13.e) != null && (specialInteractionType = photoEnterModel2.getSpecialInteractionType()) != null && specialInteractionType.intValue() == 1) {
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.setAlpha(0.0f);
            }
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xdy);
            }
            this.C2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            }
            View view3 = this.C2;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.C2;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.__res_0x7f084b9e);
            }
            C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: initObserver Start");
            try {
                C1199380hCv c1199380hCv = (C1199380hCv) ViewModelProviders.of(requireParentFragment().requireParentFragment()).get(C1199380hCv.class);
                if (c1199380hCv != null && (mutableLiveData = c1199380hCv.d) != null) {
                    mutableLiveData.observe(this, new C515240K2l(new ALambdaS910S0100000_26(this, 602)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.fin2", "inobs1", "java/lang/Exception", ProfileManager.VERSION);
                C1184050goC.LIZ("FindSimilarSearchResultV1Fragment: initObserver", e);
            }
            C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: initObserver End");
        }
        C1184050goC.LIZIZ("FindSimilarSearchResultV1Fragment: onViewCreated End");
    }
}

package com.ss.android.ugc.aweme.search.vision;

import X.C0CX3;
import X.C1189180gwT;
import X.C1197930hAa;
import X.C1197950hAc;
import X.C1198090hAq;
import X.C1198670hBm;
import X.C1199050hCO;
import X.C1199380hCv;
import X.C515200K2h;
import X.C526720KeR;
import X.C877210YMq;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.BackIconStyle;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.ResultPanelStatus;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.model.data.ToolBarStyle;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchSortV2770AB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FindSimilarSearchResultFragment extends PhotoSearchResultFragment {
    public View G3;

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/FindSimilarSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindSimilarSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void hW() {
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void OV() {
        PhotoEnterModel photoEnterModel;
        PhotoSearchModel photoSearchModel;
        super.OV();
        PhotoSearchModel photoSearchModel2 = this.g;
        if (photoSearchModel2 != null) {
            ArrayList<String> arrayList = PhotoSearchSortV2770AB.LIZ;
            photoSearchModel2.f12164O = PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), VV());
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        if (photoSearchModel3 != null) {
            photoEnterModel = photoSearchModel3.d;
        } else {
            photoEnterModel = null;
        }
        if (Utils.LJIIJJI(photoEnterModel) && (photoSearchModel = this.g) != null) {
            photoSearchModel.f12164O = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void JV() {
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
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null && (photoEnterModel5 = photoSearchModel.d) != null && (specialInteractionType = photoEnterModel5.getSpecialInteractionType()) != null && specialInteractionType.intValue() == 1) {
            super.JV();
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
            boolean zVV = VV();
            if (!zVV) {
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
            if (!PhotoSearchSortV2770AB.LIZ(getSearchEntrance(), zVV)) {
                View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d27da, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0u5_res_0x7f0aaec8);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                C1197950hAc.LIZ(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS96S0110000_26(zVV, this, 4));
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
                LinearLayout linearLayout2 = this.o;
                if (linearLayout2 != null) {
                    linearLayout2.addView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
                }
            }
            C1189180gwT c1189180gwT6 = this.h;
            if (c1189180gwT6 != null && (photoSearchUIConfig5 = c1189180gwT6.b) != null && photoSearchUIConfig5.getHasOriginCard() && (linearLayout = this.f12171m) != null) {
                linearLayout.addView(this.v);
            }
        } else {
            super.JV();
            C1189180gwT c1189180gwT7 = this.h;
            if (c1189180gwT7 != null) {
                photoEnterModel = c1189180gwT7.a;
            } else {
                photoEnterModel = null;
            }
            if (Utils.LJI(photoEnterModel)) {
                ArrayList arrayList2 = new ArrayList();
                PhotoSearchModel photoSearchModel2 = this.g;
                if (photoSearchModel2 != null && (photoEnterModel4 = photoSearchModel2.d) != null) {
                    searchImageUrlList = photoEnterModel4.getSearchImageUrlList();
                } else {
                    searchImageUrlList = null;
                }
                Intrinsics.checkNotNull(searchImageUrlList);
                int i = 0;
                for (String str2 : searchImageUrlList) {
                    int i2 = i + 1;
                    PhotoSearchModel photoSearchModel3 = this.g;
                    if (photoSearchModel3 != null && (photoEnterModel3 = photoSearchModel3.d) != null && (productIdList = photoEnterModel3.getProductIdList()) != null) {
                        str = productIdList.get(i);
                    } else {
                        str = null;
                    }
                    arrayList2.add(new C1197930hAa(str2, str));
                    i = i2;
                }
                C1199050hCO c1199050hCO = this.e;
                if (c1199050hCO != null && (mutableLiveData = c1199050hCO.f) != null) {
                    PhotoSearchModel photoSearchModel4 = this.g;
                    if (photoSearchModel4 != null && (photoEnterModel2 = photoSearchModel4.d) != null) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.fin3", "sebgcol", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void MV(View view) {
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
            super.MV(view);
            return;
        }
        PhotoSearchAppbarLayout photoSearchAppbarLayout = this.p;
        if (photoSearchAppbarLayout != null) {
            photoSearchAppbarLayout.setBackgroundColor(0);
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackgroundResource(R.drawable.__res_0x7f085685);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void fW(CommodityResultParam commodityResultParam) {
        ToolBarStyle toolBarStyle;
        String searchImageUrl;
        PhotoEnterModel photoEnterModel;
        String searchImageUrl2;
        PhotoSearchModel photoSearchModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        String str;
        String str2;
        String str3;
        String str4;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchPhotoRequest searchPhotoRequest;
        SearchPhotoRequest searchPhotoRequest2;
        SearchPhotoRequest searchPhotoRequest3;
        SearchPhotoRequest searchPhotoRequest4;
        PhotoEnterModel photoEnterModel5;
        String searchImageUrl3;
        PhotoEnterModel photoEnterModel6;
        C1189180gwT c1189180gwT;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        C1189180gwT c1189180gwT2 = this.h;
        String localFilePath = null;
        if (c1189180gwT2 != null && (photoSearchUIConfig2 = c1189180gwT2.b) != null) {
            toolBarStyle = photoSearchUIConfig2.getToolBarStyle();
        } else {
            toolBarStyle = null;
        }
        if (toolBarStyle == ToolBarStyle.TRANSPARENT && (c1189180gwT = this.h) != null && (photoSearchUIConfig = c1189180gwT.b) != null && !photoSearchUIConfig.getNoCropImage()) {
            super.fW(commodityResultParam);
            return;
        }
        C1189180gwT c1189180gwT3 = this.h;
        if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
            searchImageUrl = photoEnterModel6.getSearchImageUrl();
        } else {
            searchImageUrl = null;
        }
        String strLIZ = "";
        if (searchImageUrl != null) {
            PhotoSearchModel photoSearchModel2 = this.g;
            if (photoSearchModel2 != null) {
                photoEnterModel4 = photoSearchModel2.d;
            } else {
                photoEnterModel4 = null;
            }
            if (Utils.LJIIIIZZ(photoEnterModel4)) {
                PhotoSearchModel photoSearchModel3 = this.g;
                if (photoSearchModel3 != null) {
                    SearchPhotoRequest searchPhotoRequest5 = new SearchPhotoRequest();
                    C1189180gwT c1189180gwT4 = this.h;
                    if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null && (searchImageUrl3 = photoEnterModel5.getSearchImageUrl()) != null) {
                        strLIZ = searchImageUrl3;
                    }
                    searchPhotoRequest5.LIZJ = strLIZ;
                    PhotoSearchModel photoSearchModel4 = this.g;
                    if (photoSearchModel4 != null && (searchPhotoRequest4 = photoSearchModel4.h) != null) {
                        str = searchPhotoRequest4.LIZIZ;
                    } else {
                        str = null;
                    }
                    searchPhotoRequest5.LIZIZ = str;
                    if (photoSearchModel4 != null && (searchPhotoRequest3 = photoSearchModel4.h) != null) {
                        str2 = searchPhotoRequest3.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    searchPhotoRequest5.LIZLLL = str2;
                    searchPhotoRequest5.LJ = 0;
                    PhotoSearchModel photoSearchModel5 = this.g;
                    if (photoSearchModel5 != null && (searchPhotoRequest2 = photoSearchModel5.h) != null) {
                        str3 = searchPhotoRequest2.LJI;
                    } else {
                        str3 = null;
                    }
                    searchPhotoRequest5.LJI = str3;
                    if (photoSearchModel5 != null && (searchPhotoRequest = photoSearchModel5.h) != null) {
                        str4 = searchPhotoRequest.LJFF;
                    } else {
                        str4 = null;
                    }
                    searchPhotoRequest5.LJFF = str4;
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) != null) {
                        localFilePath = searchEnterParamLJJJZ.getEnterFromSecond();
                    }
                    searchPhotoRequest5.LJIIIZ = localFilePath;
                    photoSearchModel3.ol1(searchPhotoRequest5, commodityResultParam);
                    return;
                }
                return;
            }
        }
        C1189180gwT c1189180gwT5 = this.h;
        if (c1189180gwT5 != null && (photoEnterModel2 = c1189180gwT5.a) != null && photoEnterModel2.getLocalFilePath() != null) {
            C1189180gwT c1189180gwT6 = this.h;
            if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null) {
                localFilePath = photoEnterModel3.getLocalFilePath();
            }
            strLIZ = C526720KeR.LIZ(localFilePath);
        } else {
            C1189180gwT c1189180gwT7 = this.h;
            if (c1189180gwT7 != null && (photoEnterModel = c1189180gwT7.a) != null && (searchImageUrl2 = photoEnterModel.getSearchImageUrl()) != null) {
                strLIZ = searchImageUrl2;
            }
        }
        if (getActivity() == null || (photoSearchModel = this.g) == null) {
            return;
        }
        Observable observableFl1 = photoSearchModel.fl1(getContext(), Uri.parse(strLIZ));
        if (observableFl1 == null) {
            return;
        }
        observableFl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, commodityResultParam, 91), 37), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 560), 37));
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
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
        PhotoSearchModel photoSearchModel = this.g;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (photoSearchModel != null) {
            photoEnterModel = photoSearchModel.d;
        } else {
            photoEnterModel = null;
        }
        if (!Utils.LJIIIIZZ(photoEnterModel)) {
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
            if (getActivity() != null) {
                if (C1198090hAq.LIZ) {
                    C1198670hBm.LIZ.getClass();
                    ExecutorService executorServiceLIZ = C1198670hBm.LIZ();
                    if (executorServiceLIZ != null) {
                        executorServiceLIZ.execute(new Runnable() { // from class: X.0hBR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData2;
                                C1197710hAE<C1197550h9y> value;
                                Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(searchImageUrl), this.getContext());
                                if (bitmapLJ != null) {
                                    Task.call(new ACallableS121S0200000_26(this, C1218180hhF.LIZJ(95, bitmapLJ), 11), Task.UI_THREAD_EXECUTOR);
                                    return;
                                }
                                PhotoSearchModel photoSearchModel2 = this.g;
                                if (photoSearchModel2 == null || (mutableLiveData2 = photoSearchModel2.k) == null || (value = mutableLiveData2.getValue()) == null) {
                                    return;
                                }
                                value.LIZ(Status.Failed);
                            }
                        });
                    }
                } else {
                    PhotoSearchModel photoSearchModel2 = this.g;
                    if (photoSearchModel2 != null) {
                        Observable observableFl1 = photoSearchModel2.fl1(getContext(), Uri.parse(searchImageUrl));
                        if (observableFl1 != null) {
                            observableFl1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 558), 37), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 559), 37));
                        }
                    }
                }
            }
        }
        PhotoSearchModel photoSearchModel3 = this.g;
        if (photoSearchModel3 != null && (photoEnterModel2 = photoSearchModel3.d) != null && (specialInteractionType = photoEnterModel2.getSpecialInteractionType()) != null && specialInteractionType.intValue() == 1) {
            LinearLayout linearLayout = this.f12171m;
            if (linearLayout != null) {
                linearLayout.setAlpha(0.0f);
            }
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xdy);
            }
            this.G3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
            }
            View view3 = this.G3;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.G3;
            if (view4 != null) {
                view4.setBackgroundResource(R.drawable.__res_0x7f084b9e);
            }
            try {
                C1199380hCv c1199380hCv = (C1199380hCv) ViewModelProviders.of(requireParentFragment().requireParentFragment()).get(C1199380hCv.class);
                if (c1199380hCv != null && (mutableLiveData = c1199380hCv.d) != null) {
                    mutableLiveData.observe(this, new C515200K2h(new ALambdaS910S0100000_26(this, 557)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.fin3", "inobs1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}

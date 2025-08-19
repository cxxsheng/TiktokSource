package com.ss.android.ugc.aweme.search.vision.result.v1;

import X.C0XNL;
import X.C1164630gIs;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1189180gwT;
import X.C1197790hAM;
import X.C1197800hAN;
import X.C1197900hAX;
import X.C1197910hAY;
import X.C1197920hAZ;
import X.C1197930hAa;
import X.C2289708rM;
import X.C526720KeR;
import X.C8398039t;
import X.C877210YMq;
import X.InterfaceC1198180hAz;
import X.InterfaceC1992507kW;
import Y.ACListenerS2S0310000_26;
import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIFixAB;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CornerBorderBackgroundView;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityClick;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityShow;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchModuleEvent;
import com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchCostExperiment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.vision.widget.RoundedImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class CropImagesCardV1 extends HorizontalScrollView {
    public LinearLayout a;
    public C1197790hAM b;
    public C1197920hAZ c;
    public PhotoSearchModelV1 d;
    public C1189180gwT e;
    public InterfaceC1198180hAz f;
    public final List<CropImageViewV1> g;
    public CropImageViewV1 h;
    public Function2<? super Integer, ? super Boolean, Unit> i;
    public String j;
    public String k;

    public final int getItemCount() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    public final CropImageViewV1 getSelectedEntityModel() {
        List<CropImageViewV1> list = this.g;
        ArrayList arrayList = new ArrayList();
        for (CropImageViewV1 cropImageViewV1 : list) {
            if (cropImageViewV1.LJFF) {
                arrayList.add(cropImageViewV1);
            }
        }
        return (CropImageViewV1) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MutableLiveData<C1197800hAN> mutableLiveData;
        MutableLiveData<C1197800hAN> mutableLiveData2;
        MutableLiveData<String> mutableLiveData3;
        super.onAttachedToWindow();
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null) {
            C1197790hAM c1197790hAM = this.b;
            if (c1197790hAM != null && (mutableLiveData3 = c1197790hAM.a) != null) {
                mutableLiveData3.observe(lifecycleOwner, new C2289708rM(new ALambdaS910S0100000_26(this, 599)));
            }
            C1197790hAM c1197790hAM2 = this.b;
            if (c1197790hAM2 != null && (mutableLiveData2 = c1197790hAM2.b) != null) {
                mutableLiveData2.observe(lifecycleOwner, new C2289708rM(new ALambdaS910S0100000_26(this, 600)));
            }
            C1197790hAM c1197790hAM3 = this.b;
            if (c1197790hAM3 != null && (mutableLiveData = c1197790hAM3.c) != null) {
                mutableLiveData.observe(lifecycleOwner, new C2289708rM(new ALambdaS910S0100000_26(this, 601)));
            }
        }
    }

    public final void setCropImageCountChange(Function2<? super Integer, ? super Boolean, Unit> cropImageCountChange) {
        Intrinsics.checkNotNullParameter(cropImageCountChange, "cropImageCountChange");
        this.i = cropImageCountChange;
    }

    public final void LIZLLL(String str) {
        String searchEnterFrom;
        PhotoEnterModel photoEnterModel;
        PicSearchModuleEvent picSearchModuleEvent = new PicSearchModuleEvent();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        picSearchModuleEvent.LJ("words_num", str, c8398039t);
        picSearchModuleEvent.LJ("words_source", "photo_search", c8398039t);
        picSearchModuleEvent.LJ("group_id", this.j, c8398039t);
        C1189180gwT c1189180gwT = this.e;
        if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
            searchEnterFrom = photoEnterModel.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        picSearchModuleEvent.LJ("search_position", searchEnterFrom, c8398039t);
        picSearchModuleEvent.LJ("photo_source", "comment_find_similar", c8398039t);
        picSearchModuleEvent.post();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.CropImagesCardV1", "com_ss_android_ugc_aweme_search_vision_result_v1_CropImagesCardV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPriceBidData(String str) {
        int childCount;
        this.k = str;
        if (str != null) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            ((ArrayList) this.g).clear();
            LIZ(this, 0, 0, "", false, false, null, null, 112);
        }
        boolean z = false;
        setCropImageSelected(0);
        Function2<? super Integer, ? super Boolean, Unit> function2 = this.i;
        if (function2 != null) {
            LinearLayout linearLayout2 = this.a;
            if (linearLayout2 != null) {
                childCount = linearLayout2.getChildCount();
            } else {
                childCount = 0;
            }
            Integer numValueOf = Integer.valueOf(childCount);
            if (this.h != null) {
                z = true;
            }
            function2.invoke(numValueOf, Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropImagesCardV1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1164630gIs c1164630gIsLJJJJZI = null;
        this.g = new ArrayList();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d31a7, this);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        if (getContext() instanceof FragmentActivity) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.b = C1197900hAX.LIZ((FragmentActivity) context2);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.c = C1197910hAY.LIZ((FragmentActivity) context3);
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                Context context4 = getContext();
                c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI(context4 instanceof FragmentActivity ? (FragmentActivity) context4 : null);
            }
            this.f = c1164630gIsLJJJJZI;
        }
        if (PhotoSearchUIRefactorAB.LIZ()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setPadding(0, 0, 0, 0);
    }

    public final void setData(List<String> list) {
        int childCount;
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond;
        SearchEnterParam searchEnterParamNa0;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            if (((ArrayList) this.g).size() == 0) {
                PicSearchModuleEvent picSearchModuleEvent = new PicSearchModuleEvent();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                picSearchModuleEvent.LJ("words_source", "photo_search", c8398039t);
                C1189180gwT c1189180gwT = this.e;
                String str = null;
                if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                    searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
                } else {
                    searchEnterFrom = null;
                }
                picSearchModuleEvent.LJ("search_position", searchEnterFrom, c8398039t);
                C1189180gwT c1189180gwT2 = this.e;
                if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                    enterFrom = photoEnterModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                    InterfaceC1198180hAz interfaceC1198180hAz = this.f;
                    if (interfaceC1198180hAz != null && (searchEnterParamNa0 = interfaceC1198180hAz.na0()) != null) {
                        enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    picSearchModuleEvent.LIZLLL("enter_from_second", enterFromSecond);
                }
                C1189180gwT c1189180gwT3 = this.e;
                if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                    enterMethod = photoEnterModel.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                picSearchModuleEvent.LJ("photo_source", enterMethod, c8398039t);
                PhotoSearchModelV1 photoSearchModelV1 = this.d;
                if (photoSearchModelV1 != null) {
                    str = photoSearchModelV1.k;
                }
                picSearchModuleEvent.LJ("raw_pic", str, c8398039t);
                picSearchModuleEvent.LJ("words_num", String.valueOf(list.size()), c8398039t);
                picSearchModuleEvent.post();
            }
            ((ArrayList) this.g).clear();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LIZ(this, i, i, (String) obj, false, false, null, null, 112);
                i = i2;
            }
            setCropImageSelected(0);
            Function2<? super Integer, ? super Boolean, Unit> function2 = this.i;
            if (function2 != null) {
                LinearLayout linearLayout2 = this.a;
                if (linearLayout2 != null) {
                    childCount = linearLayout2.getChildCount();
                } else {
                    childCount = 0;
                }
                Integer numValueOf = Integer.valueOf(childCount);
                if (this.h == null) {
                    z = false;
                }
                function2.invoke(numValueOf, Boolean.valueOf(z));
            }
        }
    }

    public static final class CropImageViewV1 {
        public static final /* synthetic */ int LJIIZILJ = 0;
        public final View LIZ;
        public final C1197920hAZ LIZIZ;
        public final PhotoSearchModelV1 LIZJ;
        public final C1189180gwT LIZLLL;
        public final InterfaceC1198180hAz LJ;
        public boolean LJFF;
        public int LJI;
        public int LJII;
        public String LJIIIIZZ;
        public String LJIIIZ;
        public String LJIIJ;
        public String LJIIJJI;
        public C1197930hAa LJIIL;
        public final ImageView LJIILIIL;
        public final CornerBorderBackgroundView LJIILJJIL;
        public final View LJIILL;
        public boolean LJIILLIIL;

        public final void LIZ(String detection) {
            String searchEnterFrom;
            String enterFrom;
            String enterMethod;
            String str;
            String str2;
            String searchImageUrl;
            PhotoEnterModel photoEnterModel;
            PhotoEnterModel photoEnterModel2;
            PhotoEnterModel photoEnterModel3;
            PhotoEnterModel photoEnterModel4;
            String enterFromSecond;
            SearchEnterParam searchEnterParamNa0;
            PhotoEnterModel photoEnterModel5;
            PhotoEnterModel photoEnterModel6;
            Intrinsics.checkNotNullParameter(detection, "detection");
            this.LJIIIIZZ = detection;
            int i = this.LJI;
            boolean z = this.LJIILLIIL;
            PicSearchEntityShow picSearchEntityShow = new PicSearchEntityShow();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityShow.LJ("words_source", "photo_search", c8398039t);
            C1189180gwT c1189180gwT = this.LIZLLL;
            String localFilePath = null;
            if (c1189180gwT != null && (photoEnterModel6 = c1189180gwT.a) != null) {
                searchEnterFrom = photoEnterModel6.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityShow.LJ("search_position", searchEnterFrom, c8398039t);
            C1189180gwT c1189180gwT2 = this.LIZLLL;
            if (c1189180gwT2 != null && (photoEnterModel5 = c1189180gwT2.a) != null) {
                enterFrom = photoEnterModel5.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                InterfaceC1198180hAz interfaceC1198180hAz = this.LJ;
                if (interfaceC1198180hAz != null && (searchEnterParamNa0 = interfaceC1198180hAz.na0()) != null) {
                    enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                picSearchEntityShow.LIZLLL("enter_from_second", enterFromSecond);
            }
            C1189180gwT c1189180gwT3 = this.LIZLLL;
            if (c1189180gwT3 != null && (photoEnterModel4 = c1189180gwT3.a) != null) {
                enterMethod = photoEnterModel4.getEnterMethod();
            } else {
                enterMethod = null;
            }
            picSearchEntityShow.LJ("photo_source", enterMethod, c8398039t);
            PhotoSearchModelV1 photoSearchModelV1 = this.LIZJ;
            if (photoSearchModelV1 != null) {
                str = photoSearchModelV1.k;
            } else {
                str = null;
            }
            picSearchEntityShow.LJ("raw_pic", str, c8398039t);
            picSearchEntityShow.LJ("entity_coord", detection, c8398039t);
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            picSearchEntityShow.LJ("is_user_add", str2, c8398039t);
            picSearchEntityShow.LJ("words_position", String.valueOf(i), c8398039t);
            picSearchEntityShow.post();
            C1189180gwT c1189180gwT4 = this.LIZLLL;
            if (c1189180gwT4 != null && (photoEnterModel2 = c1189180gwT4.a) != null && photoEnterModel2.getLocalFilePath() != null) {
                C1189180gwT c1189180gwT5 = this.LIZLLL;
                if (c1189180gwT5 != null && (photoEnterModel3 = c1189180gwT5.a) != null) {
                    localFilePath = photoEnterModel3.getLocalFilePath();
                }
                searchImageUrl = C526720KeR.LIZ(localFilePath);
            } else {
                C1189180gwT c1189180gwT6 = this.LIZLLL;
                if (c1189180gwT6 == null || (photoEnterModel = c1189180gwT6.a) == null || (searchImageUrl = photoEnterModel.getSearchImageUrl()) == null) {
                    searchImageUrl = "";
                }
            }
            if (this.LIZIZ != null) {
                Observable observableYk1 = C1197920hAZ.Yk1(10.0f, (int) UIUtils.dip2Px(this.LIZ.getContext(), 40.0f), this.LIZ.getContext(), searchImageUrl, detection);
                if (observableYk1 != null) {
                    observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 595), 44), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 596), 44));
                }
            }
        }

        public CropImageViewV1(View itemView, C1197920hAZ c1197920hAZ, PhotoSearchModelV1 photoSearchModelV1, C1189180gwT c1189180gwT, InterfaceC1198180hAz interfaceC1198180hAz) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LIZ = itemView;
            this.LIZIZ = c1197920hAZ;
            this.LIZJ = photoSearchModelV1;
            this.LIZLLL = c1189180gwT;
            this.LJ = interfaceC1198180hAz;
            this.LJIIIIZZ = "";
            this.LJIIIZ = "";
            this.LJIIJ = "";
            this.LJIIJJI = "";
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image_view);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LJIILIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            CornerBorderBackgroundView cornerBorderBackgroundView = (CornerBorderBackgroundView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
            this.LJIILJJIL = cornerBorderBackgroundView;
            this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ssr);
            if (cornerBorderBackgroundView != null) {
                cornerBorderBackgroundView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(cornerBorderBackgroundView.getContext(), R.color.white));
            }
        }
    }

    public final void setCropImageSelected(int i) {
        boolean z;
        View view;
        RoundedImageView roundedImageView;
        RoundedImageView roundedImageView2;
        Iterator it = ((ArrayList) this.g).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final CropImageViewV1 cropImageViewV1 = (CropImageViewV1) next;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            cropImageViewV1.LJFF = z;
            if (PhotoSearchUIRefactorAB.LIZ()) {
                Drawable drawable = null;
                if (z) {
                    ViewGroup.LayoutParams layoutParams = cropImageViewV1.LJIILIIL.getLayoutParams();
                    float f = 44;
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    cropImageViewV1.LJIILIIL.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageViewV1.LJIILIIL, layoutParams);
                    ImageView imageView = cropImageViewV1.LJIILIIL;
                    Resources resources = imageView.getResources();
                    if (resources != null) {
                        drawable = resources.getDrawable(R.drawable.__res_0x7f084b89);
                    }
                    imageView.setBackground(drawable);
                    ImageView imageView2 = cropImageViewV1.LJIILIIL;
                    if ((imageView2 instanceof RoundedImageView) && (roundedImageView2 = (RoundedImageView) imageView2) != null) {
                        roundedImageView2.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view2 = cropImageViewV1.LJIILL;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    PhotoSearchModelV1 photoSearchModelV1 = cropImageViewV1.LIZJ;
                    if (photoSearchModelV1 != null) {
                        photoSearchModelV1.A.setValue(Integer.valueOf(cropImageViewV1.LJI));
                    }
                    View view3 = cropImageViewV1.LIZ;
                    if (view3 != null) {
                        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0hAR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                HorizontalScrollView horizontalScrollView;
                                ViewParent parent;
                                View view4 = cropImageViewV1.LIZ;
                                ViewParent parent2 = null;
                                if (view4 != null && (parent = view4.getParent()) != null) {
                                    parent2 = parent.getParent();
                                }
                                if ((parent2 instanceof CropImagesCardV1) && (horizontalScrollView = (HorizontalScrollView) parent2) != null) {
                                    horizontalScrollView.requestChildRectangleOnScreen(cropImageViewV1.LIZ, new Rect(0, 0, cropImageViewV1.LIZ.getWidth(), cropImageViewV1.LIZ.getHeight()), false);
                                }
                            }
                        });
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = cropImageViewV1.LJIILIIL.getLayoutParams();
                    float f2 = 42;
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    cropImageViewV1.LJIILIIL.setAlpha(0.9f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageViewV1.LJIILIIL, layoutParams2);
                    ImageView imageView3 = cropImageViewV1.LJIILIIL;
                    Resources resources2 = imageView3.getResources();
                    if (resources2 != null) {
                        drawable = resources2.getDrawable(R.drawable.__res_0x7f084b8a);
                    }
                    imageView3.setBackground(drawable);
                    ImageView imageView4 = cropImageViewV1.LJIILIIL;
                    if ((imageView4 instanceof RoundedImageView) && (roundedImageView = (RoundedImageView) imageView4) != null) {
                        roundedImageView.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view4 = cropImageViewV1.LJIILL;
                    if (view4 != null) {
                        view4.setVisibility(4);
                    }
                }
            } else {
                if (z && PhotoSearchUIFixAB.LIZ() && (view = cropImageViewV1.LIZ) != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hAS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HorizontalScrollView horizontalScrollView;
                            ViewParent parent;
                            View view5 = cropImageViewV1.LIZ;
                            ViewParent parent2 = null;
                            if (view5 != null && (parent = view5.getParent()) != null) {
                                parent2 = parent.getParent();
                            }
                            if ((parent2 instanceof CropImagesCardV1) && (horizontalScrollView = (HorizontalScrollView) parent2) != null) {
                                horizontalScrollView.requestChildRectangleOnScreen(cropImageViewV1.LIZ, new Rect(0, 0, cropImageViewV1.LIZ.getWidth(), cropImageViewV1.LIZ.getHeight()), false);
                            }
                        }
                    });
                }
                CornerBorderBackgroundView cornerBorderBackgroundView = cropImageViewV1.LJIILJJIL;
                if (cornerBorderBackgroundView != null) {
                    cornerBorderBackgroundView.setSeleted(z);
                }
                CornerBorderBackgroundView cornerBorderBackgroundView2 = cropImageViewV1.LJIILJJIL;
                if (cornerBorderBackgroundView2 != null) {
                    cornerBorderBackgroundView2.invalidate();
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1197930hAa r8, java.lang.Integer r9, java.lang.String r10, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r11) {
        /*
            r7 = this;
            if (r9 == 0) goto L5f
            r9.intValue()
            java.util.List<com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1$CropImageViewV1> r1 = r7.g
            int r0 = r9.intValue()
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1$CropImageViewV1 r5 = (com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1.CropImageViewV1) r5
            if (r5 != 0) goto L14
            return
        L14:
            boolean r0 = r5.LJFF
            if (r0 == 0) goto L19
            return
        L19:
            r6 = 0
            if (r11 != 0) goto L22
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r7.d
            if (r0 == 0) goto L22
            r0.k = r6
        L22:
            if (r8 == 0) goto Lc7
            java.lang.String r0 = r8.LIZ
        L26:
            r4 = 4
            r3 = 0
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r7.d
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.e
        L30:
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LJIIIIZZ(r0)
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r2 = r7.d
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r1 = new com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest
            r1.<init>()
            if (r8 == 0) goto L60
            java.lang.String r0 = r8.LIZ
        L43:
            r1.LIZJ = r0
            r1.LJI = r10
            X.0hAz r0 = r7.f
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.na0()
            if (r0 == 0) goto L55
            java.lang.String r6 = r0.getEnterFromSecond()
        L55:
            r1.LJIIIZ = r6
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1.nl1(r2, r1, r11, r3, r4)
        L5a:
            int r0 = r5.LJI
            r7.setCropImageSelected(r0)
        L5f:
            return
        L60:
            r0 = r6
            goto L43
        L62:
            r0 = r6
            goto L30
        L64:
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r2 = r7.d
            if (r2 == 0) goto L5a
            java.lang.String r0 = r2.k
            if (r0 == 0) goto L93
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r1 = new com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest
            r1.<init>()
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1 r0 = r7.d
            if (r0 == 0) goto L91
            java.lang.String r0 = r0.k
        L79:
            r1.LIZIZ = r0
            r1.LJI = r10
            X.0hAz r0 = r7.f
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.na0()
            if (r0 == 0) goto L8b
            java.lang.String r6 = r0.getEnterFromSecond()
        L8b:
            r1.LJIIIZ = r6
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1.nl1(r2, r1, r11, r3, r4)
            goto L5a
        L91:
            r0 = r6
            goto L79
        L93:
            if (r2 == 0) goto L5a
            if (r8 == 0) goto L99
            java.lang.String r6 = r8.LIZ
        L99:
            android.net.Uri r1 = android.net.Uri.parse(r6)
            android.content.Context r0 = r7.getContext()
            io.reactivex.Observable r4 = r2.el1(r0, r1)
            if (r4 == 0) goto L5a
            kotlin.jvm.internal.ALambdaS108S1200000_26 r1 = new kotlin.jvm.internal.ALambdaS108S1200000_26
            r0 = 4
            r1.<init>(r7, r11, r10, r0)
            Y.AConsumerS113S0100000_26 r3 = new Y.AConsumerS113S0100000_26
            r0 = 44
            r3.<init>(r1, r0)
            r0 = 527(0x20f, float:7.38E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
            Y.AConsumerS113S0100000_26 r1 = new Y.AConsumerS113S0100000_26
            r0 = 44
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            goto L5a
        Lc7:
            r0 = r6
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.CropImagesCardV1.LIZJ(X.0hAa, java.lang.Integer, java.lang.String, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    public static void LIZIZ(CropImagesCardV1 cropImagesCardV1, String str, Integer num, String str2, CommodityResultParam commodityResultParam, String str3, int i) {
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        String str4;
        String str5;
        String str6;
        String enterFromSecond;
        C1183050gma c1183050gma;
        SearchEnterParam searchEnterParamNa0;
        C1183050gma c1183050gma2;
        C1183050gma c1183050gma3;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond2;
        SearchEnterParam searchEnterParamNa02;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        if ((i & 8) != 0) {
            commodityResultParam = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        cropImagesCardV1.getClass();
        if (num != null) {
            num.intValue();
            CropImageViewV1 cropImageViewV1 = (CropImageViewV1) CollectionsKt___CollectionsKt.getOrNull(cropImagesCardV1.g, num.intValue());
            if (cropImageViewV1 != null && !cropImageViewV1.LJFF) {
                int iIntValue = num.intValue();
                boolean z = cropImageViewV1.LJIILLIIL;
                PicSearchEntityClick picSearchEntityClick = new PicSearchEntityClick();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                picSearchEntityClick.LJ("words_source", "photo_search", c8398039t);
                C1189180gwT c1189180gwT = cropImagesCardV1.e;
                if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                    searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
                } else {
                    searchEnterFrom = null;
                }
                picSearchEntityClick.LJ("search_position", searchEnterFrom, c8398039t);
                C1189180gwT c1189180gwT2 = cropImagesCardV1.e;
                if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                    enterFrom = photoEnterModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                    InterfaceC1198180hAz interfaceC1198180hAz = cropImagesCardV1.f;
                    if (interfaceC1198180hAz != null && (searchEnterParamNa02 = interfaceC1198180hAz.na0()) != null) {
                        enterFromSecond2 = searchEnterParamNa02.getEnterFromSecond();
                    } else {
                        enterFromSecond2 = null;
                    }
                    picSearchEntityClick.LIZLLL("enter_from_second", enterFromSecond2);
                }
                C1189180gwT c1189180gwT3 = cropImagesCardV1.e;
                if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                    enterMethod = photoEnterModel.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                picSearchEntityClick.LJ("photo_source", enterMethod, c8398039t);
                PhotoSearchModelV1 photoSearchModelV1 = cropImagesCardV1.d;
                if (photoSearchModelV1 != null) {
                    str4 = photoSearchModelV1.k;
                } else {
                    str4 = null;
                }
                picSearchEntityClick.LJ("raw_pic", str4, c8398039t);
                picSearchEntityClick.LJ("entity_coord", str, c8398039t);
                if (z) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
                picSearchEntityClick.LJ("is_user_add", str5, c8398039t);
                picSearchEntityClick.LJ("words_position", String.valueOf(iIntValue), c8398039t);
                picSearchEntityClick.post();
                boolean zLIZ = PhotoSearchCostExperiment.LIZ();
                if (zLIZ) {
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    PhotoSearchModelV1 photoSearchModelV12 = cropImagesCardV1.d;
                    if (photoSearchModelV12 != null) {
                        c1183050gma3 = photoSearchModelV12.f;
                    } else {
                        c1183050gma3 = null;
                    }
                    c1182980gmT.getClass();
                    SearchResultShowEvent searchResultShowEventLJIIJJI = C1182980gmT.LJIIJJI(17, c1183050gma3, null, 0L);
                    if (searchResultShowEventLJIIJJI != null) {
                        searchResultShowEventLJIIJJI.LJJIFFI(Utils.LIZJ(cropImagesCardV1.e));
                    }
                }
                PhotoSearchModelV1 photoSearchModelV13 = cropImagesCardV1.d;
                if (photoSearchModelV13 != null) {
                    SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
                    if (zLIZ) {
                        C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                        PhotoSearchModelV1 photoSearchModelV14 = cropImagesCardV1.d;
                        if (photoSearchModelV14 != null) {
                            c1183050gma2 = photoSearchModelV14.f;
                        } else {
                            c1183050gma2 = null;
                        }
                        SearchResultShowEvent.LJJIJLIJ(C1182980gmT.LJIIIZ(c1183050gma2));
                    }
                    searchPhotoRequest.LIZJ = str3;
                    searchPhotoRequest.LIZLLL = str;
                    searchPhotoRequest.LJ = Integer.valueOf(cropImageViewV1.LJII);
                    searchPhotoRequest.LJI = str2;
                    PhotoSearchModelV1 photoSearchModelV15 = cropImagesCardV1.d;
                    if (photoSearchModelV15 != null) {
                        str6 = photoSearchModelV15.B;
                    } else {
                        str6 = null;
                    }
                    searchPhotoRequest.LIZIZ = str6;
                    InterfaceC1198180hAz interfaceC1198180hAz2 = cropImagesCardV1.f;
                    if (interfaceC1198180hAz2 != null && (searchEnterParamNa0 = interfaceC1198180hAz2.na0()) != null) {
                        enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                    } else {
                        enterFromSecond = null;
                    }
                    searchPhotoRequest.LJIIIZ = enterFromSecond;
                    if (zLIZ) {
                        C1182980gmT c1182980gmT3 = C1182980gmT.LIZ;
                        PhotoSearchModelV1 photoSearchModelV16 = cropImagesCardV1.d;
                        if (photoSearchModelV16 != null) {
                            c1183050gma = photoSearchModelV16.f;
                        } else {
                            c1183050gma = null;
                        }
                        C1182980gmT.LJIIIZ(c1183050gma).LJJIJL(null);
                    }
                    PhotoSearchModelV1.nl1(photoSearchModelV13, searchPhotoRequest, commodityResultParam, 0, 4);
                }
                cropImagesCardV1.setCropImageSelected(cropImageViewV1.LJI);
            }
        }
    }

    public static CropImageViewV1 LIZ(final CropImagesCardV1 cropImagesCardV1, int i, int i2, String str, boolean z, boolean z2, VideoQueryData videoQueryData, C1197930hAa c1197930hAa, int i3) {
        int i4;
        String detection;
        String queryId;
        String imageUri;
        String searchEnterFrom;
        PhotoEnterModel photoEnterModel;
        String tosId;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1197930hAa c1197930hAa2 = c1197930hAa;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i3 & 8) != 0) {
            z4 = false;
        }
        if ((i3 & 16) != 0) {
            z3 = false;
        }
        if ((i3 & 32) != 0) {
            videoQueryData = null;
        }
        if ((i3 & 64) != 0) {
            c1197930hAa2 = null;
        }
        cropImagesCardV1.getClass();
        C1197920hAZ c1197920hAZ = cropImagesCardV1.c;
        PhotoSearchModelV1 photoSearchModelV1 = cropImagesCardV1.d;
        C1189180gwT c1189180gwT = cropImagesCardV1.e;
        InterfaceC1198180hAz interfaceC1198180hAz = cropImagesCardV1.f;
        if (PhotoSearchUIRefactorAB.LIZ()) {
            i4 = R.layout.__res_0x7f0d31a6;
        } else {
            i4 = R.layout.__res_0x7f0d31a5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(cropImagesCardV1.getContext()), i4, cropImagesCardV1, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        CropImageViewV1 cropImageViewV1 = new CropImageViewV1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1197920hAZ, photoSearchModelV1, c1189180gwT, interfaceC1198180hAz);
        cropImageViewV1.LJI = i;
        cropImageViewV1.LJII = i2;
        cropImageViewV1.LJIILLIIL = z4;
        String str2 = "";
        if (c1197930hAa2 != null) {
            cropImageViewV1.LJIIL = c1197930hAa2;
            String str3 = c1197930hAa2.LIZ;
            if (str3 != null) {
                str2 = str3;
            }
            C1197920hAZ c1197920hAZ2 = cropImageViewV1.LIZIZ;
            if (c1197920hAZ2 != null) {
                Context context = cropImageViewV1.LIZ.getContext();
                int iDip2Px = (int) UIUtils.dip2Px(cropImageViewV1.LIZ.getContext(), 40.0f);
                c1197920hAZ2.getClass();
                Observable observableYk1 = C1197920hAZ.Yk1(10.0f, iDip2Px, context, str2, null);
                if (observableYk1 != null) {
                    observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 591), 44), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 592), 44));
                }
            }
        } else if (z3) {
            String str4 = cropImagesCardV1.j;
            if (videoQueryData == null || (detection = videoQueryData.getDetection()) == null) {
                detection = "";
            }
            cropImageViewV1.LJIIIIZZ = detection;
            if (videoQueryData == null || (queryId = videoQueryData.getQueryId()) == null) {
                queryId = "";
            }
            cropImageViewV1.LJIIJ = queryId;
            if (videoQueryData == null || (imageUri = videoQueryData.getImageUri()) == null) {
                imageUri = "";
            }
            cropImageViewV1.LJIIIZ = imageUri;
            if (videoQueryData != null && (tosId = videoQueryData.getTosId()) != null) {
                str2 = tosId;
            }
            cropImageViewV1.LJIIJJI = str2;
            PicSearchEntityShow picSearchEntityShow = new PicSearchEntityShow();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityShow.LJ("words_source", "photo_search", c8398039t);
            picSearchEntityShow.LJ("words_position", String.valueOf(cropImageViewV1.LJI), c8398039t);
            picSearchEntityShow.LJ("key_id", cropImageViewV1.LJIIJ, c8398039t);
            picSearchEntityShow.LJ("group_id", str4, c8398039t);
            C1189180gwT c1189180gwT2 = cropImageViewV1.LIZLLL;
            if (c1189180gwT2 != null && (photoEnterModel = c1189180gwT2.a) != null) {
                searchEnterFrom = photoEnterModel.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityShow.LJ("search_position", searchEnterFrom, c8398039t);
            picSearchEntityShow.LJ("photo_source", "comment_find_similar", c8398039t);
            picSearchEntityShow.post();
            C1197920hAZ c1197920hAZ3 = cropImageViewV1.LIZIZ;
            if (c1197920hAZ3 != null) {
                String str5 = cropImageViewV1.LJIIIZ;
                Context context2 = cropImageViewV1.LIZ.getContext();
                int iDip2Px2 = (int) UIUtils.dip2Px(cropImageViewV1.LIZ.getContext(), 40.0f);
                c1197920hAZ3.getClass();
                Observable observableYk12 = C1197920hAZ.Yk1(10.0f, iDip2Px2, context2, str5, null);
                if (observableYk12 != null) {
                    observableYk12.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 593), 44), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 594), 44));
                }
            }
        } else if (!TextUtils.isEmpty(cropImagesCardV1.k)) {
            String str6 = cropImagesCardV1.k;
            C1197920hAZ c1197920hAZ4 = cropImageViewV1.LIZIZ;
            if (c1197920hAZ4 != null) {
                Context context3 = cropImageViewV1.LIZ.getContext();
                int iDip2Px3 = (int) UIUtils.dip2Px(cropImageViewV1.LIZ.getContext(), 40.0f);
                c1197920hAZ4.getClass();
                Observable observableYk13 = C1197920hAZ.Yk1(10.0f, iDip2Px3, context3, str6, null);
                if (observableYk13 != null) {
                    observableYk13.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 597), 44), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageViewV1, 598), 44));
                }
            }
        } else {
            cropImageViewV1.LIZ(str);
        }
        LinearLayout linearLayout = cropImagesCardV1.a;
        if (linearLayout != null) {
            linearLayout.addView(cropImageViewV1.LIZ);
        }
        if (!PhotoSearchUIRefactorAB.LIZ()) {
            ViewGroup.LayoutParams layoutParams = cropImageViewV1.LIZ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                float f = 4;
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageViewV1.LIZ, marginLayoutParams);
            }
        }
        cropImageViewV1.LIZ.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0hAI
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                float f2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                if (PhotoSearchUIRefactorAB.LIZ()) {
                    f2 = 12.0f;
                } else {
                    f2 = 8.0f;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(this.LIZ.getContext(), f2));
            }
        });
        cropImageViewV1.LIZ.setClipToOutline(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cropImageViewV1.LIZ, new ACListenerS2S0310000_26(cropImageViewV1, c1197930hAa2, cropImagesCardV1, z3, 2));
        ((ArrayList) cropImagesCardV1.g).add(cropImageViewV1);
        return cropImageViewV1;
    }
}

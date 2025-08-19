package com.ss.android.ugc.aweme.search.vision.result.content.card;

import X.C0XNL;
import X.C1164630gIs;
import X.C1182980gmT;
import X.C1183050gma;
import X.C1189180gwT;
import X.C1197550h9y;
import X.C1197730hAG;
import X.C1197790hAM;
import X.C1197800hAN;
import X.C1197900hAX;
import X.C1197910hAY;
import X.C1197920hAZ;
import X.C1197930hAa;
import X.C2289608rL;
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
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIFixAB;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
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
public final class CropImagesCard extends HorizontalScrollView {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12173m = 0;
    public LinearLayout a;
    public C1197790hAM b;
    public C1197920hAZ c;
    public PhotoSearchModel d;
    public C1189180gwT e;
    public InterfaceC1198180hAz f;
    public final List<CropImageView> g;
    public CropImageView h;
    public Function2<? super Integer, ? super Boolean, Unit> i;
    public String j;
    public String k;
    public String l;

    public final int getItemCount() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout.getChildCount();
        }
        return 0;
    }

    public final CropImageView getSelectedEntityModel() {
        List<CropImageView> list = this.g;
        ArrayList arrayList = new ArrayList();
        for (CropImageView cropImageView : list) {
            if (cropImageView.LJFF) {
                arrayList.add(cropImageView);
            }
        }
        return (CropImageView) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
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
                mutableLiveData3.observe(lifecycleOwner, new C2289608rL(new ALambdaS910S0100000_26(this, 586)));
            }
            C1197790hAM c1197790hAM2 = this.b;
            if (c1197790hAM2 != null && (mutableLiveData2 = c1197790hAM2.b) != null) {
                mutableLiveData2.observe(lifecycleOwner, new C2289608rL(new ALambdaS910S0100000_26(this, 587)));
            }
            C1197790hAM c1197790hAM3 = this.b;
            if (c1197790hAM3 != null && (mutableLiveData = c1197790hAM3.c) != null) {
                mutableLiveData.observe(lifecycleOwner, new C2289608rL(new ALambdaS910S0100000_26(this, 588)));
            }
        }
    }

    public final void setCropImageCountChange(Function2<? super Integer, ? super Boolean, Unit> cropImageCountChange) {
        Intrinsics.checkNotNullParameter(cropImageCountChange, "cropImageCountChange");
        this.i = cropImageCountChange;
    }

    public final void LJ(String str) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.con4.car.CropImagesCard", "com_ss_android_ugc_aweme_search_vision_result_content_card_CropImagesCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPriceBidData(String str) {
        int childCount;
        this.l = str;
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
    public CropImagesCard(Context context) {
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
                PhotoSearchModel photoSearchModel = this.d;
                if (photoSearchModel != null) {
                    str = photoSearchModel.j;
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

    public static final class CropImageView {
        public static final /* synthetic */ int LJIIZILJ = 0;
        public final View LIZ;
        public final C1197920hAZ LIZIZ;
        public final PhotoSearchModel LIZJ;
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
            PhotoSearchModel photoSearchModel = this.LIZJ;
            if (photoSearchModel != null) {
                str = photoSearchModel.j;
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
                    observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 582), 43), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 583), 43));
                }
            }
        }

        public CropImageView(View itemView, C1197920hAZ c1197920hAZ, PhotoSearchModel photoSearchModel, C1189180gwT c1189180gwT, InterfaceC1198180hAz interfaceC1198180hAz) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LIZ = itemView;
            this.LIZIZ = c1197920hAZ;
            this.LIZJ = photoSearchModel;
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
            final CropImageView cropImageView = (CropImageView) next;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            cropImageView.LJFF = z;
            if (PhotoSearchUIRefactorAB.LIZ()) {
                Drawable drawable = null;
                if (z) {
                    ViewGroup.LayoutParams layoutParams = cropImageView.LJIILIIL.getLayoutParams();
                    float f = 44;
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    cropImageView.LJIILIIL.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageView.LJIILIIL, layoutParams);
                    ImageView imageView = cropImageView.LJIILIIL;
                    Resources resources = imageView.getResources();
                    if (resources != null) {
                        drawable = resources.getDrawable(R.drawable.__res_0x7f084b89);
                    }
                    imageView.setBackground(drawable);
                    ImageView imageView2 = cropImageView.LJIILIIL;
                    if ((imageView2 instanceof RoundedImageView) && (roundedImageView2 = (RoundedImageView) imageView2) != null) {
                        roundedImageView2.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view2 = cropImageView.LJIILL;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    PhotoSearchModel photoSearchModel = cropImageView.LIZJ;
                    if (photoSearchModel != null) {
                        photoSearchModel.H.setValue(Integer.valueOf(cropImageView.LJI));
                    }
                    View view3 = cropImageView.LIZ;
                    if (view3 != null) {
                        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0hAP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                HorizontalScrollView horizontalScrollView;
                                ViewParent parent;
                                View view4 = cropImageView.LIZ;
                                ViewParent parent2 = null;
                                if (view4 != null && (parent = view4.getParent()) != null) {
                                    parent2 = parent.getParent();
                                }
                                if ((parent2 instanceof CropImagesCard) && (horizontalScrollView = (HorizontalScrollView) parent2) != null) {
                                    horizontalScrollView.requestChildRectangleOnScreen(cropImageView.LIZ, new Rect(0, 0, cropImageView.LIZ.getWidth(), cropImageView.LIZ.getHeight()), false);
                                }
                            }
                        });
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams2 = cropImageView.LJIILIIL.getLayoutParams();
                    float f2 = 42;
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    cropImageView.LJIILIIL.setAlpha(0.9f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageView.LJIILIIL, layoutParams2);
                    ImageView imageView3 = cropImageView.LJIILIIL;
                    Resources resources2 = imageView3.getResources();
                    if (resources2 != null) {
                        drawable = resources2.getDrawable(R.drawable.__res_0x7f084b8a);
                    }
                    imageView3.setBackground(drawable);
                    ImageView imageView4 = cropImageView.LJIILIIL;
                    if ((imageView4 instanceof RoundedImageView) && (roundedImageView = (RoundedImageView) imageView4) != null) {
                        roundedImageView.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view4 = cropImageView.LJIILL;
                    if (view4 != null) {
                        view4.setVisibility(4);
                    }
                }
            } else {
                if (z && PhotoSearchUIFixAB.LIZ() && (view = cropImageView.LIZ) != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hAQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HorizontalScrollView horizontalScrollView;
                            ViewParent parent;
                            View view5 = cropImageView.LIZ;
                            ViewParent parent2 = null;
                            if (view5 != null && (parent = view5.getParent()) != null) {
                                parent2 = parent.getParent();
                            }
                            if ((parent2 instanceof CropImagesCard) && (horizontalScrollView = (HorizontalScrollView) parent2) != null) {
                                horizontalScrollView.requestChildRectangleOnScreen(cropImageView.LIZ, new Rect(0, 0, cropImageView.LIZ.getWidth(), cropImageView.LIZ.getHeight()), false);
                            }
                        }
                    });
                }
                CornerBorderBackgroundView cornerBorderBackgroundView = cropImageView.LJIILJJIL;
                if (cornerBorderBackgroundView != null) {
                    cornerBorderBackgroundView.setSeleted(z);
                }
                CornerBorderBackgroundView cornerBorderBackgroundView2 = cropImageView.LJIILJJIL;
                if (cornerBorderBackgroundView2 != null) {
                    cornerBorderBackgroundView2.invalidate();
                }
            }
            i2 = i3;
        }
    }

    public final void LJFF(String str, String str2, List<VideoQueryData> list) {
        int childCount;
        this.j = str;
        this.k = str2;
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            }
            if (((ArrayList) this.g).size() == 0) {
                LJ(String.valueOf(list.size()));
            }
            ((ArrayList) this.g).clear();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoQueryData videoQueryData = (VideoQueryData) obj;
                String detection = videoQueryData.getDetection();
                if (detection == null) {
                    detection = "";
                }
                LIZ(this, i, i, detection, false, true, videoQueryData, null, 64);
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1197930hAa r7, java.lang.Integer r8, java.lang.String r9, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r10) {
        /*
            r6 = this;
            if (r8 == 0) goto L5d
            r8.intValue()
            java.util.List<com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard$CropImageView> r1 = r6.g
            int r0 = r8.intValue()
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard$CropImageView r5 = (com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard.CropImageView) r5
            if (r5 != 0) goto L14
            return
        L14:
            boolean r0 = r5.LJFF
            if (r0 == 0) goto L19
            return
        L19:
            r3 = 0
            if (r10 != 0) goto L22
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r6.d
            if (r0 == 0) goto L22
            r0.j = r3
        L22:
            if (r7 == 0) goto L62
            java.lang.String r0 = r7.LIZ
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r6.d
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.d
        L2e:
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LJIIIIZZ(r0)
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r2 = r6.d
            if (r2 == 0) goto L58
            com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r1 = new com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest
            r1.<init>()
            if (r7 == 0) goto L5e
            java.lang.String r0 = r7.LIZ
        L41:
            r1.LIZJ = r0
            r1.LJI = r9
            X.0hAz r0 = r6.f
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.na0()
            if (r0 == 0) goto L53
            java.lang.String r3 = r0.getEnterFromSecond()
        L53:
            r1.LJIIIZ = r3
            r2.ol1(r1, r10)
        L58:
            int r0 = r5.LJI
            r6.setCropImageSelected(r0)
        L5d:
            return
        L5e:
            r0 = r3
            goto L41
        L60:
            r0 = r3
            goto L2e
        L62:
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r2 = r6.d
            if (r2 == 0) goto L58
            java.lang.String r0 = r2.j
            if (r0 == 0) goto L91
            if (r2 == 0) goto L58
            com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r1 = new com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest
            r1.<init>()
            com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel r0 = r6.d
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.j
        L77:
            r1.LIZIZ = r0
            r1.LJI = r9
            X.0hAz r0 = r6.f
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.na0()
            if (r0 == 0) goto L89
            java.lang.String r3 = r0.getEnterFromSecond()
        L89:
            r1.LJIIIZ = r3
            r2.ol1(r1, r10)
            goto L58
        L8f:
            r0 = r3
            goto L77
        L91:
            if (r2 == 0) goto L58
            if (r7 == 0) goto L97
            java.lang.String r3 = r7.LIZ
        L97:
            android.net.Uri r1 = android.net.Uri.parse(r3)
            android.content.Context r0 = r6.getContext()
            io.reactivex.Observable r4 = r2.fl1(r0, r1)
            if (r4 == 0) goto L58
            kotlin.jvm.internal.ALambdaS108S1200000_26 r1 = new kotlin.jvm.internal.ALambdaS108S1200000_26
            r0 = 3
            r1.<init>(r6, r10, r9, r0)
            Y.AConsumerS113S0100000_26 r3 = new Y.AConsumerS113S0100000_26
            r0 = 43
            r3.<init>(r1, r0)
            r0 = 526(0x20e, float:7.37E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r2 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r2
            Y.AConsumerS113S0100000_26 r1 = new Y.AConsumerS113S0100000_26
            r0 = 43
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard.LIZJ(X.0hAa, java.lang.Integer, java.lang.String, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam):void");
    }

    public final void LIZIZ(String str, Integer num, String str2, CommodityResultParam commodityResultParam) {
        String searchEnterFrom;
        String enterFrom;
        String enterMethod;
        String str3;
        String str4;
        String imageQueryUri;
        String enterFromSecond;
        C1183050gma c1183050gma;
        SearchEnterParam searchEnterParamNa0;
        C1197550h9y c1197550h9y;
        PhotoSearchBusinessConfig photoSearchBusinessConfig;
        C1183050gma c1183050gma2;
        C1183050gma c1183050gma3;
        PhotoEnterModel photoEnterModel;
        String enterFromSecond2;
        SearchEnterParam searchEnterParamNa02;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        if (num != null) {
            num.intValue();
            CropImageView cropImageView = (CropImageView) CollectionsKt___CollectionsKt.getOrNull(this.g, num.intValue());
            if (cropImageView == null || cropImageView.LJFF) {
                return;
            }
            int iIntValue = num.intValue();
            boolean z = cropImageView.LJIILLIIL;
            PicSearchEntityClick picSearchEntityClick = new PicSearchEntityClick();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityClick.LJ("words_source", "photo_search", c8398039t);
            C1189180gwT c1189180gwT = this.e;
            if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityClick.LJ("search_position", searchEnterFrom, c8398039t);
            C1189180gwT c1189180gwT2 = this.e;
            if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                enterFrom = photoEnterModel2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (Intrinsics.areEqual(enterFrom, "search_order_center")) {
                InterfaceC1198180hAz interfaceC1198180hAz = this.f;
                if (interfaceC1198180hAz != null && (searchEnterParamNa02 = interfaceC1198180hAz.na0()) != null) {
                    enterFromSecond2 = searchEnterParamNa02.getEnterFromSecond();
                } else {
                    enterFromSecond2 = null;
                }
                picSearchEntityClick.LIZLLL("enter_from_second", enterFromSecond2);
            }
            C1189180gwT c1189180gwT3 = this.e;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                enterMethod = photoEnterModel.getEnterMethod();
            } else {
                enterMethod = null;
            }
            picSearchEntityClick.LJ("photo_source", enterMethod, c8398039t);
            PhotoSearchModel photoSearchModel = this.d;
            if (photoSearchModel != null) {
                str3 = photoSearchModel.j;
            } else {
                str3 = null;
            }
            picSearchEntityClick.LJ("raw_pic", str3, c8398039t);
            picSearchEntityClick.LJ("entity_coord", str, c8398039t);
            if (z) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            picSearchEntityClick.LJ("is_user_add", str4, c8398039t);
            picSearchEntityClick.LJ("words_position", String.valueOf(iIntValue), c8398039t);
            picSearchEntityClick.post();
            boolean zLIZ = PhotoSearchCostExperiment.LIZ();
            if (zLIZ) {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                PhotoSearchModel photoSearchModel2 = this.d;
                if (photoSearchModel2 != null) {
                    c1183050gma3 = photoSearchModel2.e;
                } else {
                    c1183050gma3 = null;
                }
                c1182980gmT.getClass();
                SearchResultShowEvent searchResultShowEventLJIIJJI = C1182980gmT.LJIIJJI(17, c1183050gma3, null, 0L);
                if (searchResultShowEventLJIIJJI != null) {
                    searchResultShowEventLJIIJJI.LJJIFFI(Utils.LIZJ(this.e));
                }
            }
            PhotoSearchModel photoSearchModel3 = this.d;
            if (photoSearchModel3 != null) {
                SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
                if (zLIZ) {
                    C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                    PhotoSearchModel photoSearchModel4 = this.d;
                    if (photoSearchModel4 != null) {
                        c1183050gma2 = photoSearchModel4.e;
                    } else {
                        c1183050gma2 = null;
                    }
                    SearchResultShowEvent.LJJIJLIJ(C1182980gmT.LJIIIZ(c1183050gma2));
                }
                searchPhotoRequest.LIZLLL = str;
                searchPhotoRequest.LJ = Integer.valueOf(cropImageView.LJII);
                searchPhotoRequest.LJI = str2;
                PhotoSearchModel photoSearchModel5 = this.d;
                if (photoSearchModel5 != null && (c1197550h9y = photoSearchModel5.g) != null && (photoSearchBusinessConfig = c1197550h9y.D) != null) {
                    imageQueryUri = photoSearchBusinessConfig.getImageQueryUri();
                } else {
                    imageQueryUri = null;
                }
                searchPhotoRequest.LIZIZ = imageQueryUri;
                InterfaceC1198180hAz interfaceC1198180hAz2 = this.f;
                if (interfaceC1198180hAz2 != null && (searchEnterParamNa0 = interfaceC1198180hAz2.na0()) != null) {
                    enterFromSecond = searchEnterParamNa0.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                searchPhotoRequest.LJIIIZ = enterFromSecond;
                if (zLIZ) {
                    C1182980gmT c1182980gmT3 = C1182980gmT.LIZ;
                    PhotoSearchModel photoSearchModel6 = this.d;
                    if (photoSearchModel6 != null) {
                        c1183050gma = photoSearchModel6.e;
                    } else {
                        c1183050gma = null;
                    }
                    C1182980gmT.LJIIIZ(c1183050gma).LJJIJL(null);
                }
                photoSearchModel3.ol1(searchPhotoRequest, commodityResultParam);
            }
            setCropImageSelected(cropImageView.LJI);
        }
    }

    public final void LIZLLL(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, CommodityResultParam commodityResultParam) {
        String searchEnterFrom;
        String enterFrom;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        if (num != null) {
            num.intValue();
            CropImageView cropImageView = (CropImageView) CollectionsKt___CollectionsKt.getOrNull(this.g, num.intValue());
            if (cropImageView == null || cropImageView.LJFF) {
                return;
            }
            int iIntValue = num.intValue();
            String str8 = cropImageView.LJIIJ;
            PicSearchEntityClick picSearchEntityClick = new PicSearchEntityClick();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityClick.LJ("words_source", "photo_search", c8398039t);
            picSearchEntityClick.LJ("words_position", String.valueOf(iIntValue), c8398039t);
            picSearchEntityClick.LJ("key_id", str8, c8398039t);
            picSearchEntityClick.LJ("group_id", this.j, c8398039t);
            C1189180gwT c1189180gwT = this.e;
            String federationInfo = null;
            if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                searchEnterFrom = photoEnterModel3.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityClick.LJ("search_position", searchEnterFrom, c8398039t);
            picSearchEntityClick.LJ("photo_source", "comment_find_similar", c8398039t);
            picSearchEntityClick.post();
            PhotoSearchModel photoSearchModel = this.d;
            if (photoSearchModel != null) {
                C1197730hAG c1197730hAG = new C1197730hAG();
                c1197730hAG.LIZ = str;
                c1197730hAG.LIZIZ = str2;
                c1197730hAG.LIZLLL = str3;
                c1197730hAG.LIZJ = str4;
                c1197730hAG.LJ = str5;
                c1197730hAG.LJFF = str6;
                C1189180gwT c1189180gwT2 = this.e;
                if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                    enterFrom = photoEnterModel2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c1197730hAG.LJI = enterFrom;
                c1197730hAG.LJII = str7;
                C1189180gwT c1189180gwT3 = this.e;
                if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                    federationInfo = photoEnterModel.getFederationInfo();
                }
                c1197730hAG.LJIIJJI = federationInfo;
                c1197730hAG.LJIILL = num;
                photoSearchModel.pl1(c1197730hAG, commodityResultParam);
            }
            setCropImageSelected(cropImageView.LJI);
        }
    }

    public static CropImageView LIZ(final CropImagesCard cropImagesCard, int i, int i2, String str, boolean z, boolean z2, VideoQueryData videoQueryData, C1197930hAa c1197930hAa, int i3) {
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
        cropImagesCard.getClass();
        C1197920hAZ c1197920hAZ = cropImagesCard.c;
        PhotoSearchModel photoSearchModel = cropImagesCard.d;
        C1189180gwT c1189180gwT = cropImagesCard.e;
        InterfaceC1198180hAz interfaceC1198180hAz = cropImagesCard.f;
        if (PhotoSearchUIRefactorAB.LIZ()) {
            i4 = R.layout.__res_0x7f0d31a6;
        } else {
            i4 = R.layout.__res_0x7f0d31a5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(cropImagesCard.getContext()), i4, cropImagesCard, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        CropImageView cropImageView = new CropImageView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1197920hAZ, photoSearchModel, c1189180gwT, interfaceC1198180hAz);
        cropImageView.LJI = i;
        cropImageView.LJII = i2;
        cropImageView.LJIILLIIL = z4;
        String str2 = "";
        if (c1197930hAa2 != null) {
            cropImageView.LJIIL = c1197930hAa2;
            String str3 = c1197930hAa2.LIZ;
            if (str3 != null) {
                str2 = str3;
            }
            C1197920hAZ c1197920hAZ2 = cropImageView.LIZIZ;
            if (c1197920hAZ2 != null) {
                Context context = cropImageView.LIZ.getContext();
                int iDip2Px = (int) UIUtils.dip2Px(cropImageView.LIZ.getContext(), 40.0f);
                c1197920hAZ2.getClass();
                Observable observableYk1 = C1197920hAZ.Yk1(10.0f, iDip2Px, context, str2, null);
                if (observableYk1 != null) {
                    observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 578), 43), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 579), 43));
                }
            }
        } else if (z3) {
            String str4 = cropImagesCard.j;
            if (videoQueryData == null || (detection = videoQueryData.getDetection()) == null) {
                detection = "";
            }
            cropImageView.LJIIIIZZ = detection;
            if (videoQueryData == null || (queryId = videoQueryData.getQueryId()) == null) {
                queryId = "";
            }
            cropImageView.LJIIJ = queryId;
            if (videoQueryData == null || (imageUri = videoQueryData.getImageUri()) == null) {
                imageUri = "";
            }
            cropImageView.LJIIIZ = imageUri;
            if (videoQueryData != null && (tosId = videoQueryData.getTosId()) != null) {
                str2 = tosId;
            }
            cropImageView.LJIIJJI = str2;
            PicSearchEntityShow picSearchEntityShow = new PicSearchEntityShow();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            picSearchEntityShow.LJ("words_source", "photo_search", c8398039t);
            picSearchEntityShow.LJ("words_position", String.valueOf(cropImageView.LJI), c8398039t);
            picSearchEntityShow.LJ("key_id", cropImageView.LJIIJ, c8398039t);
            picSearchEntityShow.LJ("group_id", str4, c8398039t);
            C1189180gwT c1189180gwT2 = cropImageView.LIZLLL;
            if (c1189180gwT2 != null && (photoEnterModel = c1189180gwT2.a) != null) {
                searchEnterFrom = photoEnterModel.getSearchEnterFrom();
            } else {
                searchEnterFrom = null;
            }
            picSearchEntityShow.LJ("search_position", searchEnterFrom, c8398039t);
            picSearchEntityShow.LJ("photo_source", "comment_find_similar", c8398039t);
            picSearchEntityShow.post();
            C1197920hAZ c1197920hAZ3 = cropImageView.LIZIZ;
            if (c1197920hAZ3 != null) {
                String str5 = cropImageView.LJIIIZ;
                Context context2 = cropImageView.LIZ.getContext();
                int iDip2Px2 = (int) UIUtils.dip2Px(cropImageView.LIZ.getContext(), 40.0f);
                c1197920hAZ3.getClass();
                Observable observableYk12 = C1197920hAZ.Yk1(10.0f, iDip2Px2, context2, str5, null);
                if (observableYk12 != null) {
                    observableYk12.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 580), 43), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 581), 43));
                }
            }
        } else if (!TextUtils.isEmpty(cropImagesCard.l)) {
            String str6 = cropImagesCard.l;
            C1197920hAZ c1197920hAZ4 = cropImageView.LIZIZ;
            if (c1197920hAZ4 != null) {
                Context context3 = cropImageView.LIZ.getContext();
                int iDip2Px3 = (int) UIUtils.dip2Px(cropImageView.LIZ.getContext(), 40.0f);
                c1197920hAZ4.getClass();
                Observable observableYk13 = C1197920hAZ.Yk1(10.0f, iDip2Px3, context3, str6, null);
                if (observableYk13 != null) {
                    observableYk13.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 584), 43), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(cropImageView, 585), 43));
                }
            }
        } else {
            cropImageView.LIZ(str);
        }
        LinearLayout linearLayout = cropImagesCard.a;
        if (linearLayout != null) {
            linearLayout.addView(cropImageView.LIZ);
        }
        if (!PhotoSearchUIRefactorAB.LIZ()) {
            ViewGroup.LayoutParams layoutParams = cropImageView.LIZ.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                float f = 4;
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cropImageView.LIZ, marginLayoutParams);
            }
        }
        cropImageView.LIZ.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0hAH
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
        cropImageView.LIZ.setClipToOutline(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cropImageView.LIZ, new ACListenerS2S0310000_26(cropImageView, c1197930hAa2, cropImagesCard, z3, 1));
        ((ArrayList) cropImagesCard.g).add(cropImageView);
        return cropImageView;
    }
}

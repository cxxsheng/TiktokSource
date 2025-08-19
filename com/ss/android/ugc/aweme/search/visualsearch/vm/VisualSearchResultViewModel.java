package com.ss.android.ugc.aweme.search.visualsearch.vm;

import X.C1194990h5q;
import X.C1195050h5w;
import X.C1195120h63;
import X.C1195150h66;
import X.C1195710h70;
import X.C1195720h71;
import X.C881030YaY;
import X.C963840b51;
import X.InterfaceC1198170hAy;
import X.InterfaceC500160Jch;
import Y.AComparatorS803S0100000_20;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchTransferBitmapEvent;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.QuestionIntentionDetectWhitelist;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS439S0000000_26;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VisualSearchResultViewModel extends ViewModel implements InterfaceC1198170hAy {
    public static final /* synthetic */ int x = 0;
    public String f;
    public String g;
    public C963840b51 h;
    public String j;
    public boolean k;
    public CountDownTimer l;
    public String o;
    public boolean p;
    public Map<String, Map<String, String>> q;
    public String r;
    public Integer s;
    public String u;
    public boolean v;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Bitmap> b = new MutableLiveData<>();
    public final Map<String, C1195120h63> c = MapsKt__MapsKt.mapOf(TuplesKt.to("vision_general", new C1195120h63()), TuplesKt.to("vision_question", new C1195120h63()));
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public long i = -1;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f12215m = new MutableLiveData<>();
    public final MutableLiveData<C1195050h5w> n = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12216t = new MutableLiveData<>();
    public boolean w = true;

    @Override // X.InterfaceC1198170hAy
    public final String dQ() {
        return this.g;
    }

    public final LiveData<Integer> cl1() {
        return dl1("vision_general");
    }

    public final void bl1() {
        CountDownTimer countDownTimer = this.l;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.l = null;
    }

    @Override // X.InterfaceC1198170hAy
    public final void ME(String str) {
        this.g = str;
    }

    public final MutableLiveData dl1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LIZ;
    }

    public final List<RectF> gl1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LIZJ;
    }

    public final MutableLiveData<List<C1195150h66>> hl1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LJ;
    }

    public final MutableLiveData il1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LJI;
    }

    public final MutableLiveData<List<C1194990h5q>> jl1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LJIILIIL;
    }

    public final String kl1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LJIIL;
    }

    public final Integer ll1(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return fl1(tabType).LJIIIZ;
    }

    public final void ul1(CountDownTimer timer) {
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.l = timer;
        timer.start();
    }

    public final C1195120h63 fl1(String str) {
        C1195120h63 c1195120h63 = this.c.get(str);
        if (c1195120h63 == null) {
            C1195120h63 c1195120h632 = this.c.get("vision_general");
            Intrinsics.checkNotNull(c1195120h632);
            return c1195120h632;
        }
        return c1195120h63;
    }

    public final int Zk1(BitmapFactory.Options options) {
        int i = options.outHeight;
        int i2 = options.outWidth;
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        int i3 = 1;
        if (screenWidth <= 0) {
            return 1;
        }
        if (screenWidth < 720) {
            screenWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        int i4 = i >> 1;
        for (int i5 = i2 >> 1; i4 >= 720 && i5 >= screenWidth; i5 >>= 1) {
            i3 <<= 1;
            i4 >>= 1;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String el1(String tabType) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Integer num = (Integer) dl1(tabType).getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        List<RectF> listGl1 = gl1(tabType);
        if (listGl1 != null && (!listGl1.isEmpty())) {
            return C1195720h71.LIZJ(listGl1.get(iIntValue));
        }
        return null;
    }

    public final void vl1(List list) {
        ArrayList arrayList;
        List<C1194990h5q> value = jl1("vision_general").getValue();
        if (value != null) {
            value.isEmpty();
        }
        fl1("vision_general").LIZLLL = gl1("vision_general");
        Integer numValueOf = null;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1195710h70 c1195710h70LIZ = ((C1194990h5q) it.next()).LIZ();
                if (c1195710h70LIZ != null) {
                    arrayList.add(C1195720h71.LJI(c1195710h70LIZ));
                }
            }
        }
        fl1("vision_general").LIZJ = arrayList;
        if (list != null) {
            MutableLiveData<List<C1194990h5q>> mutableLiveData = fl1("vision_general").LJIILIIL;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            mutableLiveData.setValue(arrayList2);
        }
        if (ll1("vision_general") == null) {
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            fl1("vision_general").LJIIIZ = numValueOf;
        }
    }

    public final void rl1(String tabType, boolean z) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        fl1(tabType).LJIILJJIL = Boolean.valueOf(z);
    }

    public static boolean Yk1(RectF rectF, RectF rectF2) {
        if (rectF != null && rectF2 != null && Math.abs(rectF.left - rectF2.left) < 1.0E-4f && Math.abs(rectF.top - rectF2.top) < 1.0E-4f && Math.abs(rectF.right - rectF2.right) < 1.0E-4f && Math.abs(rectF.bottom - rectF2.bottom) < 1.0E-4f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ql1(Integer num, String tabType) {
        Integer num2;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        MutableLiveData mutableLiveDataDl1 = dl1(tabType);
        if (mutableLiveDataDl1 != null) {
            num2 = (Integer) mutableLiveDataDl1.getValue();
        } else {
            num2 = null;
        }
        fl1(tabType).LIZIZ = num2;
        fl1(tabType).LIZ.setValue(num);
    }

    public final void tl1(String tabType, List<? extends C1195150h66> list) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (list != null) {
            Collections.sort(list, new AComparatorS803S0100000_20(AFLambdaS439S0000000_26.get$arr$(12), 2));
            fl1(tabType).LJI.setValue(new ArrayList<>(list));
        }
    }

    public final void wl1(String tabType, boolean z) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Boolean value = fl1(tabType).LJIILLIIL.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue == z) {
            return;
        }
        fl1(tabType).LJIILLIIL.setValue(Boolean.valueOf(z));
    }

    public final void nl1(Bitmap bitmap, VisualSearchParams schemaParams) throws Throwable {
        String srcImage;
        Integer rotateDegree;
        Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
        ScanHistory scanData = schemaParams.getScanData();
        if (scanData != null && (srcImage = scanData.getSrcImage()) != null) {
            String str = "";
            if (!Intrinsics.areEqual(srcImage, this.a.getValue())) {
                Uri uri = Uri.parse(srcImage);
                if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
                    ol1(uri, schemaParams);
                } else {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(srcImage, options);
                        options.inSampleSize = Zk1(options);
                        options.inJustDecodeBounds = false;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(srcImage, options);
                        ScanHistory scanData2 = schemaParams.getScanData();
                        if (scanData2 != null) {
                            rotateDegree = scanData2.getRotateDegree();
                        } else {
                            rotateDegree = null;
                        }
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && rotateDegree != null && rotateDegree.intValue() > 0) {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(rotateDegree.intValue());
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, false);
                        }
                        this.a.setValue(srcImage);
                        pl1(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, schemaParams);
                        if (StringUtilsKt.isNonNullOrEmpty(srcImage) && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                            VisualSearchTransferBitmapEvent visualSearchTransferBitmapEvent = new VisualSearchTransferBitmapEvent();
                            visualSearchTransferBitmapEvent.LJLJL(3);
                            visualSearchTransferBitmapEvent.LJLJLJ(5);
                            String enterFrom = schemaParams.getEnterFrom();
                            if (enterFrom == null) {
                                enterFrom = "";
                            }
                            visualSearchTransferBitmapEvent.LJJIJIIJI(enterFrom);
                            String enterFromSecond = schemaParams.getEnterFromSecond();
                            if (enterFromSecond == null) {
                                enterFromSecond = "";
                            }
                            visualSearchTransferBitmapEvent.LJJJLL(enterFromSecond);
                            String searchFrom = schemaParams.getSearchFrom();
                            if (searchFrom == null) {
                                searchFrom = "";
                            }
                            visualSearchTransferBitmapEvent.LJJJLZIJ(searchFrom);
                            visualSearchTransferBitmapEvent.LJJI("url", srcImage);
                            visualSearchTransferBitmapEvent.post();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.vm.vis2", "sebaim", "java/lang/Exception", ProfileManager.VERSION);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String enterFrom2 = schemaParams.getEnterFrom();
                        if (enterFrom2 == null) {
                            enterFrom2 = "";
                        }
                        linkedHashMap.put("enter_from", enterFrom2);
                        String enterFromSecond2 = schemaParams.getEnterFromSecond();
                        if (enterFromSecond2 == null) {
                            enterFromSecond2 = "";
                        }
                        linkedHashMap.put("enter_from_second", enterFromSecond2);
                        C881030YaY.LIZ.report("VisualSearchResultViewModel", linkedHashMap, e);
                        VisualSearchTransferBitmapEvent visualSearchTransferBitmapEvent2 = new VisualSearchTransferBitmapEvent();
                        visualSearchTransferBitmapEvent2.LJLJL(3);
                        visualSearchTransferBitmapEvent2.LJLJLJ(4);
                        String enterFrom3 = schemaParams.getEnterFrom();
                        if (enterFrom3 == null) {
                            enterFrom3 = "";
                        }
                        visualSearchTransferBitmapEvent2.LJJIJIIJI(enterFrom3);
                        String enterFromSecond3 = schemaParams.getEnterFromSecond();
                        if (enterFromSecond3 == null) {
                            enterFromSecond3 = "";
                        }
                        visualSearchTransferBitmapEvent2.LJJJLL(enterFromSecond3);
                        String searchFrom2 = schemaParams.getSearchFrom();
                        if (searchFrom2 != null) {
                            str = searchFrom2;
                        }
                        visualSearchTransferBitmapEvent2.LJJJLZIJ(str);
                        visualSearchTransferBitmapEvent2.LJJI("url", srcImage);
                        visualSearchTransferBitmapEvent2.post();
                    }
                }
            }
        }
        String srcImageUri = schemaParams.getSrcImageUri();
        if (srcImageUri != null) {
            ol1(Uri.parse(srcImageUri), schemaParams);
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            pl1(bitmap, schemaParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol1(android.net.Uri r14, com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel.ol1(android.net.Uri, com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pl1(final Bitmap bitmap, VisualSearchParams visualSearchParams) throws JSONException {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = bitmap;
        if (Intrinsics.areEqual(visualSearchParams.getScanType(), "scan") && AvOutsideServiceImpl.LIZ().abTestService().abSearchVisionQuestionTabEnable() && CollectionsKt___CollectionsKt.contains((List) QuestionIntentionDetectWhitelist.LIZIZ.getValue(), visualSearchParams.getSearchFrom())) {
            Lazy lazy = VisualSearchPitayaUtils.LIZ;
            Bitmap bitmap2 = (Bitmap) objectRef.element;
            final ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 644);
            if (bitmap2 == null) {
                aLambdaS910S0100000_26.invoke(Boolean.FALSE);
            } else if (!VisualSearchPitayaUtils.LIZ().isReady()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("type", 1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_search_question_intention_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils", "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils", "runQuestionIntentionDetect", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function1;)V", "0");
            } else {
                PTYCvMat pTYCvMat = new PTYCvMat(bitmap2, null);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("image", pTYCvMat);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ut.vis10", "ruqueint21det1", "java/lang/Exception", ProfileManager.VERSION);
                }
                VisualSearchPitayaUtils.LIZ().runTask(new SearchSmartInData("vision_general", "question_intention", "VisualSearch_Cls_Edu", jSONObject, 0.0f, true, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0gwi
                    @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
                    public final void onResult(SearchSmartOutData searchSmartOutData) throws JSONException {
                        JSONObject jSONObject2;
                        Integer numValueOf;
                        JSONArray jSONArray;
                        Intrinsics.checkNotNullParameter(searchSmartOutData, "searchSmartOutData");
                        if (searchSmartOutData.getSuccess()) {
                            try {
                                JSONObject resultData = searchSmartOutData.getResultData();
                                Object obj = null;
                                if (resultData != null && (jSONArray = JSONObjectProtectorUtils.getJSONArray(resultData, "predictions")) != null) {
                                    obj = jSONArray.get(0);
                                }
                                if ((obj instanceof JSONObject) && (jSONObject2 = (JSONObject) obj) != null && (numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject2, "class_id"))) != null && numValueOf.intValue() == 1) {
                                    aLambdaS910S0100000_26.invoke(Boolean.TRUE);
                                    return;
                                } else {
                                    aLambdaS910S0100000_26.invoke(Boolean.FALSE);
                                    return;
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.ut.VisualSearchPitayaUtils$runQuestionIntentionDetect$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                aLambdaS910S0100000_26.invoke(Boolean.FALSE);
                                return;
                            }
                        }
                        aLambdaS910S0100000_26.invoke(Boolean.FALSE);
                    }
                });
            }
        }
        if (this.p || Intrinsics.areEqual(visualSearchParams.getScanType(), "question")) {
            Lazy lazy2 = VisualSearchPitayaUtils.LIZ;
            final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 763);
            if (bitmap != 0) {
                if (!VisualSearchPitayaUtils.LIZ().isReady()) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("type", 1);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_search_image_rotate_monitor", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils", "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils", "runImageRotateDetect", "(Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function1;)V", "0");
                } else {
                    PTYCvMat pTYCvMat2 = new PTYCvMat(bitmap, null);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("image", pTYCvMat2);
                        jSONObject2.put("type", 1);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.ut.vis10", "ruimrot1det1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    VisualSearchPitayaUtils.LIZ().runTask(new SearchSmartInData("vision_general", "image_rotate", "image_search_orientation_detect", jSONObject2, 0.0f, true, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0gwg
                        @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
                        public final void onResult(SearchSmartOutData searchSmartOutData) {
                            Integer numValueOf;
                            float f;
                            Intrinsics.checkNotNullParameter(searchSmartOutData, "searchSmartOutData");
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                            if (searchSmartOutData.getSuccess()) {
                                JSONObject resultData = searchSmartOutData.getResultData();
                                if (resultData != null && (numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(resultData, "orientation"))) != null) {
                                    if (numValueOf.intValue() == 1) {
                                        f = 90.0f;
                                    } else if (numValueOf.intValue() == 2) {
                                        f = 180.0f;
                                    } else if (numValueOf.intValue() == 3) {
                                        f = 270.0f;
                                    }
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(f);
                                    Bitmap bitmap3 = bitmap;
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), bitmap.getHeight(), matrix, false);
                                }
                            } else {
                                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder3.appendParam("type", 2);
                                eventMapBuilderNewBuilder3.appendParam("error_code", searchSmartOutData.getPtyErrorCode());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_search_image_rotate_monitor", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils", "com.ss.android.ugc.aweme.search.visualsearch.utils.VisualSearchPitayaUtils$runImageRotateDetect$1", "onResult", "(Lcom/ss/android/ugc/aweme/search/smart/task/SearchSmartOutData;)V", "0");
                            }
                            aLambdaS896S0100000_12.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    });
                }
            }
        }
        Bitmap bitmap3 = (Bitmap) objectRef.element;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.b.setValue(objectRef.element);
        }
    }

    public static boolean al1(PointF pointF, RectF rectF, C1195710h70 c1195710h70) {
        if (c1195710h70 != null) {
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            return new Region((int) (rectF.left + (c1195710h70.LIZJ() * fWidth)), (int) (rectF.top + (c1195710h70.LJ() * fHeight)), (int) (rectF.left + (fWidth * c1195710h70.LIZIZ())), (int) (rectF.top + (fHeight * c1195710h70.LIZLLL()))).contains((int) pointF.x, (int) pointF.y);
        }
        return false;
    }

    public final void sl1(String tabType, boolean z, boolean z2, List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        List<C1195150h66> value = hl1(tabType).getValue();
        if (value == null || value.isEmpty() || z) {
            ArrayList arrayList3 = null;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C1195150h66) obj).LIZJ() == 0) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            fl1(tabType).LIZLLL = gl1(tabType);
            if (arrayList == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1195710h70 c1195710h70LIZIZ = ((C1195150h66) it.next()).LIZIZ();
                    if (c1195710h70LIZIZ != null) {
                        arrayList2.add(C1195720h71.LJI(c1195710h70LIZIZ));
                    }
                }
            }
            fl1(tabType).LIZJ = arrayList2;
            hl1(tabType).setValue(arrayList);
            if (ll1(tabType) == null) {
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                } else {
                    numValueOf = null;
                }
                fl1(tabType).LJIIIZ = numValueOf;
            }
            if (z2) {
                if (list != null) {
                    arrayList3 = new ArrayList();
                    for (Object obj2 : list) {
                        if (((C1195150h66) obj2).LIZJ() == 1) {
                            arrayList3.add(obj2);
                        }
                    }
                }
                fl1(tabType).LJFF = arrayList3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1195150h66 ml1(java.lang.String r13, android.graphics.PointF r14, android.graphics.RectF r15, android.graphics.RectF r16) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel.ml1(java.lang.String, android.graphics.PointF, android.graphics.RectF, android.graphics.RectF):X.0h66");
    }
}

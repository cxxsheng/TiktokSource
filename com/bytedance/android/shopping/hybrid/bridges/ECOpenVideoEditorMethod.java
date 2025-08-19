package com.bytedance.android.shopping.hybrid.bridges;

import X.C01OL;
import X.C15XU;
import X.C20588815ad;
import X.C20588915ae;
import X.C20589115ag;
import X.C20589215ah;
import X.C20589415aj;
import X.C20590015ap;
import X.C303020BnV;
import X.C396401Zf;
import X.C407550Fri;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.model.share.ShareInfoRequestParam;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS0S2511000_7;
import kotlin.jvm.internal.ALambdaS55S2200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ECOpenVideoEditorMethod extends ECBaseBridgeMethod {
    public final TransmitHandler a;
    public boolean b;

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec_openVideoPostEditer";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public ECOpenVideoEditorMethod() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECOpenVideoEditorMethod_<init>_handler");
        this.a = transmitHandler;
        this.b = true;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(final JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException, NumberFormatException {
        List<String> list;
        int i;
        List listMutableListOf;
        final String string;
        long j;
        List<String> listLJII;
        final Integer numValueOf;
        Activity currentActivity;
        List<String> listLJII2;
        String string2;
        HashMap map;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (!ECAppInfoService.INSTANCE.isDouyinAndDefault()) {
            iReturn.onFailed(-1, "only support douyin");
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("comment_info");
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            iReturn.onRawSuccess(jSONObject);
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("comments");
            if (jSONArrayOptJSONArray != null) {
                Iterator it = ((ArrayList) C396401Zf.LIZ(jSONArrayOptJSONArray)).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof HashMap) {
                        map = (HashMap) next;
                    } else {
                        map = null;
                    }
                    arrayList.add(C20588915ae.LIZ(map));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.eco8", "h", "org/json/JSONException", ProfileManager.VERSION);
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("anonymous");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("rank_shop");
        long jOptLong3 = jSONObjectOptJSONObject.optLong("rank_logistic");
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("post_material");
        final C20589115ag c20589115ag = (C20589115ag) arrayList.get(0);
        if (jSONObjectOptJSONObject2 == null || ((list = c20589115ag.LJIIIZ) != null && list.isEmpty())) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", -1);
            iReturn.onRawSuccess(jSONObject2);
            return;
        }
        final String strOptString = jSONObjectOptJSONObject2.optString("video_path");
        if (strOptString == null) {
            strOptString = "";
        }
        final ArrayList arrayList2 = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("image_path");
            if (jSONArrayOptJSONArray2 != null) {
                Iterator it2 = ((ArrayList) C396401Zf.LIZ(jSONArrayOptJSONArray2)).iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (next2 instanceof String) {
                        arrayList2.add(next2);
                    }
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.hy.bri.eco8", "h", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (strOptString.length() == 0) {
            listMutableListOf = arrayList2;
            i = 0;
        } else {
            i = 0;
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(strOptString);
            listMutableListOf.addAll(arrayList2);
        }
        String[] strArr = (String[]) listMutableListOf.toArray(new String[i]);
        if (arrayList.isEmpty()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", -1);
            iReturn.onRawSuccess(jSONObject3);
            return;
        }
        final int iOptInt = params.optInt("ec_scene");
        final boolean zOptBoolean = params.optBoolean("publish_support_image");
        final String strOptString2 = params.optString(MiPushMessage.KEY_TOPIC);
        final String strOptString3 = params.optString("enter_from");
        Long l = c20589115ag.LIZ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        final ShareInfoRequestParam shareInfoRequestParam = new ShareInfoRequestParam(c20589115ag.LIZ, c20589115ag.LIZIZ, c20589115ag.LIZJ, Long.valueOf(jOptLong2), Long.valueOf(jOptLong3), c20589115ag.LJ, null, null, null, 448, null);
        final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C20589115ag c20589115ag2 = (C20589115ag) it3.next();
            Long l2 = c20589115ag2.LIZ;
            Long l3 = c20589115ag.LIZIZ;
            String str = c20589115ag2.LIZJ;
            Long lValueOf = Long.valueOf(jOptLong2);
            Long lValueOf2 = Long.valueOf(jOptLong3);
            Long l4 = c20589115ag2.LJ;
            Json json = Json.INSTANCE;
            arrayList3.add(new C20588815ad(l2, l3, str, lValueOf, lValueOf2, l4, json.list2json(c20589115ag2.LJFF), json.list2json(c20589115ag2.LJI), Long.valueOf(jOptLong), c20589115ag2.LIZLLL, c20589115ag2.LJII, c20589115ag2.LJIIIIZZ, c20589115ag2.LJIIIZ, c20589115ag2.LJIIJ, strOptString2, Boolean.FALSE));
        }
        Long lValueOf3 = Long.valueOf(Long.parseLong(ECUserService.INSTANCE.getCurrentUserId()));
        String appId = ECBaseHostService.INSTANCE.getIECHostAppInfo().getAppId();
        if (appId != null) {
            j = Long.parseLong(appId);
        } else {
            j = 0;
        }
        final C20590015ap c20590015ap = new C20590015ap(lValueOf3, Long.valueOf(j), 12L, arrayList3);
        if (iOptInt == 1 && strArr.length != 0) {
            final String str2 = strOptString;
            Disposable disposableSubscribe = PublishUtil.LJ(shareInfoRequestParam).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<C407550Fri, Unit>() { // from class: com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod$handle$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C407550Fri c407550Fri) throws JSONException {
                    String strLIZJ;
                    String string3;
                    long jLongValue;
                    String strLIZIZ;
                    C407550Fri c407550Fri2 = c407550Fri;
                    JSONObject jSONObject4 = new JSONObject();
                    C20589115ag c20589115ag3 = c20589115ag;
                    C20589215ah c20589215ahLIZ = c407550Fri2.LIZ();
                    String str3 = "";
                    if (c20589215ahLIZ == null || (strLIZJ = c20589215ahLIZ.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    jSONObject4.put("anchor_title", strLIZJ);
                    C20589215ah c20589215ahLIZ2 = c407550Fri2.LIZ();
                    if (c20589215ahLIZ2 != null && (strLIZIZ = c20589215ahLIZ2.LIZIZ()) != null) {
                        str3 = strLIZIZ;
                    }
                    jSONObject4.put("anchor_description", str3);
                    jSONObject4.put("product_id", c20589115ag3.LIZIZ);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    Bundle bundle = new Bundle();
                    List<String> list2 = arrayList2;
                    String str4 = str2;
                    C20589115ag c20589115ag4 = c20589115ag;
                    List<C20588815ad> list3 = arrayList3;
                    JSONObject jSONObject5 = params;
                    bundle.putStringArray("image_paths", (String[]) list2.toArray(new String[0]));
                    bundle.putString("video_path", str4);
                    Long l5 = c20589115ag4.LIZIZ;
                    if (l5 != null) {
                        string3 = l5.toString();
                    } else {
                        string3 = null;
                    }
                    bundle.putString("anchor_id", string3);
                    bundle.putString(MiPushMessage.KEY_CONTENT, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    C20588815ad c20588815ad = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) list3);
                    if (c20588815ad != null) {
                        bundle.putString("product_title", c20588815ad.LJIIIIZZ());
                        Long lLJIIIZ = c20588815ad.LJIIIZ();
                        if (lLJIIIZ != null) {
                            jLongValue = lLJIIIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        bundle.putLong("rank_good", jLongValue);
                        bundle.putString(MiPushMessage.KEY_CONTENT, c20588815ad.LIZ());
                    }
                    bundle.putString("anchor_icon", jSONObject5.optString("anchor_icon"));
                    ECOrderShowOffService.INSTANCE.startComposerEditor(this.this$0.getContext(), bundle, false);
                    return Unit.INSTANCE;
                }
            }, 18));
            Context context = getContext();
            Intrinsics.checkNotNull(disposableSubscribe);
            C303020BnV.LIZ(context, disposableSubscribe);
            return;
        }
        final C20588815ad c20588815ad = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3);
        if (strArr.length == 0) {
            Intrinsics.checkNotNull(strOptString2);
            final ArrayList arrayList4 = new ArrayList();
            if (c20588815ad == null || (listLJII = c20588815ad.LJII()) == null || (numValueOf = Integer.valueOf(listLJII.size())) == null || numValueOf.intValue() <= 0 || (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) == null || (listLJII2 = c20588815ad.LJII()) == null) {
                return;
            }
            final int i2 = 0;
            for (Object obj : listLJII2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final String str3 = (String) obj;
                C15XU c15xu = new C15XU("ec_order_video_download_image");
                Long lLJI = c20588815ad.LJI();
                if (lLJI != null) {
                    string2 = lLJI.toString();
                } else {
                    string2 = null;
                }
                c15xu.a = string2;
                c15xu.b = numValueOf;
                c15xu.post(null, null);
                ECFrescoService.INSTANCE.downloadImageToCache(currentActivity, str3, new DownloadImageToCacheCallback() { // from class: X.15ab
                    @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                    public final void onError(String str4) {
                        String string3;
                        final ECOpenVideoEditorMethod eCOpenVideoEditorMethod = this;
                        TransmitHandler transmitHandler = eCOpenVideoEditorMethod.a;
                        final int i4 = i2;
                        final Integer num = numValueOf;
                        final List<String> list2 = arrayList4;
                        transmitHandler.post(new Runnable() { // from class: X.0DYM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Context context2;
                                if (i4 == num.intValue() - 1 && list2.isEmpty() && (context2 = eCOpenVideoEditorMethod.getContext()) != null) {
                                    UIUtils.displayToast(context2, PluginResourcesKt.pluginResources(context2).getString(R.string.__res_0x7f11192a));
                                }
                            }
                        });
                        C15XU c15xu2 = new C15XU("ec_order_video_download_image_fail");
                        C20588815ad c20588815ad2 = c20588815ad;
                        Integer num2 = numValueOf;
                        String str5 = str3;
                        Long lLJI2 = c20588815ad2.LJI();
                        if (lLJI2 != null) {
                            string3 = lLJI2.toString();
                        } else {
                            string3 = null;
                        }
                        c15xu2.a = string3;
                        c15xu2.b = num2;
                        c15xu2.d = str5;
                        c15xu2.c = str4;
                        c15xu2.post(null, null);
                    }

                    @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                    public final void onFinish(String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        arrayList4.add(path);
                        if (i2 == numValueOf.intValue() - 1 && (!arrayList4.isEmpty())) {
                            this.LIZ(shareInfoRequestParam, c20590015ap, arrayList2, strOptString, (String[]) arrayList4.toArray(new String[0]), c20588815ad, zOptBoolean, iOptInt, strOptString2, string, strOptString3);
                        }
                    }
                });
                i2 = i3;
            }
            return;
        }
        Intrinsics.checkNotNull(strOptString2);
        LIZ(shareInfoRequestParam, c20590015ap, arrayList2, strOptString, null, c20588815ad, zOptBoolean, iOptInt, strOptString2, string, strOptString3);
    }

    public final void LIZIZ(int i, C01OL c01ol, String str) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", str);
        if (c01ol != null) {
            try {
                jSONObject.put("data", FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), c01ol));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.eco8", "senres1e", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        IECHostAppInfo iECHostAppInfo = ECBaseHostService.INSTANCE.getIECHostAppInfo();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", "ecPostCommentResponse");
        jSONObject2.put("data", jSONObject);
        iECHostAppInfo.notifyRnAndH5(jSONObject2);
        this.a.post(new Runnable() { // from class: X.15an
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONObject;
                jSONObject3.put("eventName", "ecPostCommentResponse");
                jSONObject3.put("data", jSONObject4);
                ECLiveHybridUtil.enqueueEvent("notification", jSONObject3);
            }
        });
    }

    public final Observable<Object> LIZJ(C407550Fri c407550Fri, List<String> list, String str, String[] strArr, C20588815ad c20588815ad, boolean z, int i, String str2) throws Resources.NotFoundException {
        String string;
        String strLIZJ;
        String strLIZIZ;
        String strLJFF;
        String strLJIIL;
        String strLJIIIIZZ;
        long jLongValue;
        Long lLJI;
        String string2;
        Long lLJIIIZ;
        Resources resourcesPluginResources;
        TransmitHandler transmitHandler = PublishUtil.LIZ;
        final Context context = getContext();
        final Bundle bundle = new Bundle();
        Context context2 = getContext();
        String strLIZ = null;
        if (context2 != null && (resourcesPluginResources = PluginResourcesKt.pluginResources(context2)) != null) {
            string = resourcesPluginResources.getString(R.string.__res_0x7f1182d2);
        } else {
            string = null;
        }
        bundle.putString("share_tag", string);
        C20589215ah c20589215ahLIZ = c407550Fri.LIZ();
        String str3 = "";
        if (c20589215ahLIZ == null || (strLIZJ = c20589215ahLIZ.LIZJ()) == null) {
            strLIZJ = "";
        }
        bundle.putString("share_title", strLIZJ);
        C20589215ah c20589215ahLIZ2 = c407550Fri.LIZ();
        if (c20589215ahLIZ2 == null || (strLIZIZ = c20589215ahLIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        bundle.putString("share_content", strLIZIZ);
        bundle.putStringArray("image_paths", (String[]) list.toArray(new String[0]));
        bundle.putString("video_path", str);
        if (c20588815ad == null || (strLJFF = c20588815ad.LJFF()) == null) {
            strLJFF = "";
        }
        bundle.putString("product_price", strLJFF);
        if (c20588815ad == null || (strLJIIL = c20588815ad.LJIIL()) == null) {
            strLJIIL = "";
        }
        bundle.putString("product_sales", strLJIIL);
        if (c20588815ad != null) {
            strLJIIIIZZ = c20588815ad.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        bundle.putString("product_title", strLJIIIIZZ);
        if (c20588815ad != null && (lLJIIIZ = c20588815ad.LJIIIZ()) != null) {
            jLongValue = lLJIIIZ.longValue();
        } else {
            jLongValue = 0;
        }
        bundle.putLong("rank_good", jLongValue);
        if (c20588815ad != null) {
            strLIZ = c20588815ad.LIZ();
        }
        bundle.putString(MiPushMessage.KEY_CONTENT, strLIZ);
        if (c20588815ad != null && (lLJI = c20588815ad.LJI()) != null && (string2 = lLJI.toString()) != null) {
            str3 = string2;
        }
        bundle.putString("product_id", str3);
        bundle.putString("activity_extra_json", PublishUtil.LIZIZ(c20588815ad));
        bundle.putString("shaidan_source_page", "comment_edit_page");
        bundle.putString(MiPushMessage.KEY_TOPIC, str2);
        if (strArr != null && strArr.length != 0) {
            bundle.putStringArray("product_images", strArr);
        }
        if (i == 1) {
            bundle.putInt("publish_type", 4);
            this.b = false;
        } else if (z) {
            if (list.isEmpty() && str.length() == 0) {
                bundle.putInt("publish_type", 0);
            } else if ((!list.isEmpty()) && str.length() == 0) {
                bundle.putInt("publish_type", 2);
            } else {
                bundle.putInt("publish_type", 1);
            }
        } else {
            bundle.putInt("publish_type", 0);
        }
        Observable<Object> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.order.PublishUtil$getStartVideoEditActivityObservable$1
            public final /* synthetic */ int LIZJ = 1002;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Object> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                ECOrderShowOffService.INSTANCE.startVideoEditActivity(context, bundle, this.LIZJ, new Function2<Integer, Object, Unit>() { // from class: com.bytedance.android.shopping.order.PublishUtil$getStartVideoEditActivityObservable$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Object obj) {
                        int iIntValue = num.intValue();
                        if (iIntValue != -1) {
                            if (iIntValue == 0) {
                                emitter.onComplete();
                            }
                        } else if (obj != null) {
                            emitter.onNext(obj);
                        } else {
                            emitter.onError(new Throwable("videoPublishEditModel为空"));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void LIZ(ShareInfoRequestParam shareInfoRequestParam, final C20590015ap c20590015ap, List<String> list, String str, String[] strArr, final C20588815ad c20588815ad, boolean z, int i, String str2, final String str3, final String str4) {
        Disposable disposableSubscribe;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (this.b) {
            disposableSubscribe = PublishUtil.LJ(shareInfoRequestParam).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS474S0100000_42(new ALambdaS0S2511000_7(objectRef2, this, list, str, strArr, c20588815ad, z, i, str2, 0), 5)).observeOn(Schedulers.io()).flatMap(new Function() { // from class: X.15ai
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Function
                public final Object apply(Object editModel) {
                    Intrinsics.checkNotNullParameter(editModel, "editModel");
                    objectRef.element = editModel;
                    TransmitHandler transmitHandler = PublishUtil.LIZ;
                    return PublishUtil.LIZJ(c20590015ap, c20588815ad);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<C01OL, Unit>() { // from class: com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod$enterVideoEditActivity$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C01OL c01ol) {
                    TransmitHandler transmitHandler = PublishUtil.LIZ;
                    PublishUtil.LJFF(this.this$0.getContext(), new C20589415aj(objectRef2.element, c20588815ad, null, null, objectRef.element, new ALambdaS55S2200000_42(str3, str4, this.this$0, c01ol, 0)), false);
                    return Unit.INSTANCE;
                }
            }, 18), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 90), 18));
        } else {
            disposableSubscribe = PublishUtil.LJ(shareInfoRequestParam).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS474S0100000_42(new ALambdaS0S2511000_7(objectRef2, this, list, str, strArr, c20588815ad, z, i, str2, 1), 5)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer(this) { // from class: com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod$enterVideoEditActivity$6
                public final /* synthetic */ ECOpenVideoEditorMethod b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    objectRef.element = obj;
                    TransmitHandler transmitHandler = PublishUtil.LIZ;
                    Context context = this.b.getContext();
                    C20589215ah c20589215ah = objectRef2.element;
                    C20588815ad c20588815ad2 = c20588815ad;
                    Object obj2 = objectRef.element;
                    final String str5 = str3;
                    final String str6 = str4;
                    PublishUtil.LJFF(context, new C20589415aj(c20589215ah, c20588815ad2, null, null, obj2, new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.shopping.hybrid.bridges.ECOpenVideoEditorMethod$enterVideoEditActivity$6.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str7) {
                            bool.booleanValue();
                            TransmitHandler transmitHandler2 = PublishUtil.LIZ;
                            PublishUtil.LIZ(str7, str5, str6);
                            return Unit.INSTANCE;
                        }
                    }), false);
                }
            }, new AConsumerS129S0100000_42((Function1) AFLambdaS377S0000000_19.get$arr$(95), 18));
        }
        if (disposableSubscribe != null) {
            C303020BnV.LIZ(getContext(), disposableSubscribe);
        }
    }
}

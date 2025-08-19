package kotlin.jvm.internal;

import X.C03WC;
import X.C16MR;
import X.C1723450uqC;
import X.C1744080vNT;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1835810xlQ;
import X.C1914680zod;
import X.C20605015dF;
import X.C20719415vh;
import Y.AComparatorS92S0000000_42;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.ActionBarMiniSchemaCommonChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeRefluxController;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.BaseLibDependImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.publish.PublishAnchorExtensionMobServiceImpl;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class ALambdaS69S1300000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        DitoPage ditoPage;
        C1914680zod c1914680zod = (C1914680zod) obj;
        if (c1914680zod != null && (ditoPage = c1914680zod.LIZ) != null) {
            ((C16MR) aLambdaS69S1300000_42.l1).LJ(aLambdaS69S1300000_42.s0, (DetailEnterPage) aLambdaS69S1300000_42.l2, (Map) aLambdaS69S1300000_42.l3, ditoPage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypt group id fail, ");
        Intrinsics.checkNotNull(th);
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        IMLog.i(StringBuilderCache.release(sb));
        ActionBarMiniSchemaCommonChannel actionBarMiniSchemaCommonChannel = (ActionBarMiniSchemaCommonChannel) aLambdaS69S1300000_42.l3;
        Context context = (Context) aLambdaS69S1300000_42.l1;
        String str = aLambdaS69S1300000_42.s0;
        actionBarMiniSchemaCommonChannel.getClass();
        PlatformAbility.LIZIZ.getMiniApp().LIZJ(context, str, actionBarMiniSchemaCommonChannel.LIZ.LIZ);
        ((PopupToast) aLambdaS69S1300000_42.l2).hidePopupToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        Disposable disposable = (Disposable) ((HashMap) ((MultiSelectPanelModel) aLambdaS69S1300000_42.l3).LJI).remove(aLambdaS69S1300000_42.s0);
        if (disposable != null) {
            MultiSelectPanelModel multiSelectPanelModel = (MultiSelectPanelModel) aLambdaS69S1300000_42.l3;
            List list = (List) aLambdaS69S1300000_42.l1;
            Function0 function0 = (Function0) aLambdaS69S1300000_42.l2;
            disposable.dispose();
            multiSelectPanelModel.getClass();
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS92S0000000_42(1));
            }
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "领券接口错误";
        }
        HashMap map = new HashMap();
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = (LiveLocalLifeRoomInfo) aLambdaS69S1300000_42.l2;
        C20719415vh c20719415vh = (C20719415vh) aLambdaS69S1300000_42.l1;
        String str = aLambdaS69S1300000_42.s0;
        map.put("anchor_id", liveLocalLifeRoomInfo.getAnchorId());
        String strLIZJ = c20719415vh.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        map.put("play_share_id", strLIZJ);
        if (str == null) {
            str = "";
        }
        map.put("life_share_id", str);
        ((LiveLocalLifeRefluxController) aLambdaS69S1300000_42.l3).LJIJ(message, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) throws JSONException {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        BaseLibDependImpl baseLibDependImpl = (BaseLibDependImpl) aLambdaS69S1300000_42.l3;
        IMUser iMUser = (IMUser) aLambdaS69S1300000_42.l2;
        String str = aLambdaS69S1300000_42.s0;
        baseLibDependImpl.getClass();
        BaseLibDependImpl.LJIIIZ(iMUser, str);
        if (c1835810xlQ != null) {
            BaseLibDependImpl baseLibDependImpl2 = (BaseLibDependImpl) aLambdaS69S1300000_42.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send default message error: ");
            sb.append(c1835810xlQ.toString());
            String strRelease = StringBuilderCache.release(sb);
            MpResultCallback mpResultCallback = (MpResultCallback) aLambdaS69S1300000_42.l1;
            baseLibDependImpl2.getClass();
            BaseLibDependImpl.LJI(false, strRelease, mpResultCallback);
        } else {
            BaseLibDependImpl baseLibDependImpl3 = (BaseLibDependImpl) aLambdaS69S1300000_42.l3;
            MpResultCallback mpResultCallback2 = (MpResultCallback) aLambdaS69S1300000_42.l1;
            baseLibDependImpl3.getClass();
            BaseLibDependImpl.LJI(true, "send default message succeed!!", mpResultCallback2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) throws JSONException {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = (MiniGameBaseLibDependImpl) aLambdaS69S1300000_42.l3;
        IMUser iMUser = (IMUser) aLambdaS69S1300000_42.l2;
        String str = aLambdaS69S1300000_42.s0;
        miniGameBaseLibDependImpl.getClass();
        MiniGameBaseLibDependImpl.LJII(iMUser, str);
        if (c1835810xlQ != null) {
            MiniGameBaseLibDependImpl miniGameBaseLibDependImpl2 = (MiniGameBaseLibDependImpl) aLambdaS69S1300000_42.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send default message error: ");
            sb.append(c1835810xlQ.toString());
            String strRelease = StringBuilderCache.release(sb);
            MpResultCallback mpResultCallback = (MpResultCallback) aLambdaS69S1300000_42.l1;
            miniGameBaseLibDependImpl2.getClass();
            MiniGameBaseLibDependImpl.LIZLLL(false, strRelease, mpResultCallback);
        } else {
            MiniGameBaseLibDependImpl miniGameBaseLibDependImpl3 = (MiniGameBaseLibDependImpl) aLambdaS69S1300000_42.l3;
            MpResultCallback mpResultCallback2 = (MpResultCallback) aLambdaS69S1300000_42.l1;
            miniGameBaseLibDependImpl3.getClass();
            MiniGameBaseLibDependImpl.LIZLLL(true, "send default message succeed!!", mpResultCallback2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        List results = (List) obj;
        Intrinsics.checkNotNullParameter(results, "results");
        Disposable disposable = (Disposable) ((HashMap) ((MultiSelectPanelModel) aLambdaS69S1300000_42.l3).LJI).remove(aLambdaS69S1300000_42.s0);
        if (disposable != null) {
            disposable.dispose();
            if (results.size() == ((List) aLambdaS69S1300000_42.l1).size()) {
                List list = (List) aLambdaS69S1300000_42.l1;
                int i = 0;
                for (Object obj2 : results) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    C20605015dF c20605015dF = (C20605015dF) CollectionsKt___CollectionsKt.getOrNull(list, i);
                    if (c20605015dF != null) {
                        if (c20605015dF.LIZIZ == null) {
                            c20605015dF.LIZIZ = new Bundle();
                        }
                        Bundle bundle = c20605015dF.LIZIZ;
                        if (bundle != null) {
                            bundle.putBoolean("isOnline", zBooleanValue);
                        }
                    }
                    i = i2;
                }
            }
            MultiSelectPanelModel multiSelectPanelModel = (MultiSelectPanelModel) aLambdaS69S1300000_42.l3;
            List list2 = (List) aLambdaS69S1300000_42.l1;
            multiSelectPanelModel.getClass();
            if (list2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list2, new AComparatorS92S0000000_42(1));
            }
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C03WC.LIZ(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4((Function0) aLambdaS69S1300000_42.l2, (Function0<Unit>) 306), 65)), ((MultiSelectPanelModel) aLambdaS69S1300000_42.l3).LJFF);
            } else {
                ((Function0) aLambdaS69S1300000_42.l2).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        String contentSource;
        String str;
        Map<String, String> eventParams;
        String str2;
        Map<String, String> eventParams2;
        String str3;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ExtensionMisc) aLambdaS69S1300000_42.l1).getMobParam().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((ExtensionMisc) aLambdaS69S1300000_42.l1).getMobParam().getShootWay());
        creativeMobEvent.appendParam("content_type", ((ExtensionMisc) aLambdaS69S1300000_42.l1).getContentType());
        IExtensionEditModelDelegate modelDelegate = ((ExtensionMisc) aLambdaS69S1300000_42.l1).getModelDelegate();
        if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        if (((PublishAnchorExtensionMobServiceImpl) aLambdaS69S1300000_42.l3).LIZ) {
            str = "active";
        } else {
            str = "passive";
        }
        creativeMobEvent.appendParam("category", str);
        creativeMobEvent.appendParam("label_type", (Integer) aLambdaS69S1300000_42.l2);
        creativeMobEvent.appendParam("enter_from", aLambdaS69S1300000_42.s0);
        AnchorTransData value = ((ExtensionMisc) aLambdaS69S1300000_42.l1).getExtensionDataRepo().getUpdateAnchor().getValue();
        if (value != null && (eventParams2 = value.getEventParams()) != null && (str3 = eventParams2.get("is_shoot_position_recommend")) != null) {
            creativeMobEvent.appendParam("is_shoot_position_recommend", str3);
        }
        AnchorTransData value2 = ((ExtensionMisc) aLambdaS69S1300000_42.l1).getExtensionDataRepo().getUpdateAnchor().getValue();
        if (value2 != null && (eventParams = value2.getEventParams()) != null && (str2 = eventParams.get("shoot_position_source")) != null) {
            creativeMobEvent.appendParam("shoot_position_source", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS69S1300000_42 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS69S1300000_42.invoke$7(kotlin.jvm.internal.ALambdaS69S1300000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S1300000_42 aLambdaS69S1300000_42, Object obj) {
        boolean z;
        long jLJ;
        String str;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            String str2 = "im_share_location";
            File file = new File(FileHelper.getCacheDir(AppContextManager.INSTANCE.getApplicationContext()), "picture/im_location");
            if (!file.exists() || file.isDirectory()) {
                file.mkdirs();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(".jpg");
            File file2 = new File(file, StringBuilderCache.release(sb));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int iLIZIZ = UExKt.LIZIZ(300);
            int i = (int) ((iLIZIZ * height) / width);
            if (width > iLIZIZ && height > i) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZIZ, i, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint(1);
                Rect rect = new Rect(0, 0, iLIZIZ, i);
                int width2 = (bitmap.getWidth() - iLIZIZ) / 2;
                canvas.drawBitmap(bitmap, new Rect(width2, (bitmap.getHeight() - i) / 2, iLIZIZ + width2, ((bitmap.getHeight() - i) / 2) + i), rect, paint);
                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
                if (zCompress) {
                    String absolutePath = file2.getAbsolutePath();
                    str2 = absolutePath;
                    if (absolutePath != null) {
                        ShareLocationContent shareLocationContent = new ShareLocationContent();
                        LocationSendActivity locationSendActivity = (LocationSendActivity) aLambdaS69S1300000_42.l3;
                        PoiItem poiItem = (PoiItem) aLambdaS69S1300000_42.l2;
                        HashMap<String, String> map = (HashMap) aLambdaS69S1300000_42.l1;
                        String str3 = aLambdaS69S1300000_42.s0;
                        shareLocationContent.setLatitude(locationSendActivity.v);
                        shareLocationContent.setLongitude(locationSendActivity.w);
                        shareLocationContent.setPoiName(poiItem.b);
                        shareLocationContent.setPoiAddress(poiItem.k);
                        String str4 = poiItem.a;
                        String str5 = "";
                        if (str4 == null) {
                            str4 = "";
                        }
                        shareLocationContent.setAwemePoiId(str4);
                        shareLocationContent.logParams = map;
                        C1744080vNT.LIZ(shareLocationContent, str3, LinkScene.UPLOAD);
                        C1754270vdu.LIZIZ().LJLJLLL(aLambdaS69S1300000_42.s0, shareLocationContent, absolutePath);
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(aLambdaS69S1300000_42.s0);
                        if (conversationLJII != null && conversationLJII.isGroupChat()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String locationFrom = ((LocationSendActivity) aLambdaS69S1300000_42.l3).X3().l;
                        Pair<Integer, IMPoiStruct> pairYk1 = ((LocationSendActivity) aLambdaS69S1300000_42.l3).X3().Yk1((PoiItem) aLambdaS69S1300000_42.l2);
                        LocationSendActivity locationSendActivity2 = (LocationSendActivity) aLambdaS69S1300000_42.l3;
                        String conversationId = aLambdaS69S1300000_42.s0;
                        int i2 = locationSendActivity2.X3().n;
                        int i3 = ((LocationSendActivity) aLambdaS69S1300000_42.l3).X3().f10654m;
                        String str6 = ((PoiItem) aLambdaS69S1300000_42.l2).a;
                        int iIntValue = pairYk1.getFirst().intValue();
                        LocationSendActivity locationSendActivity3 = (LocationSendActivity) aLambdaS69S1300000_42.l3;
                        String str7 = locationSendActivity3.o;
                        int i4 = locationSendActivity3.p;
                        IMPoiStruct second = pairYk1.getSecond();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        Intrinsics.checkNotNullParameter(locationFrom, "locationFrom");
                        if (z) {
                            jLJ = -1;
                        } else {
                            jLJ = C1754620veT.LJ(conversationId);
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("conversation_id", conversationId);
                        if (z) {
                            str = "group";
                        } else {
                            str = "private";
                        }
                        eventMapBuilderNewBuilder.appendParam("chat_type", str);
                        eventMapBuilderNewBuilder.appendParam("location_from", locationFrom);
                        eventMapBuilderNewBuilder.appendParam("map_result_order", i2);
                        if (jLJ > 0) {
                            eventMapBuilderNewBuilder.appendParam("to_user_id", jLJ);
                        }
                        if (i3 != -1) {
                            eventMapBuilderNewBuilder.appendParam("search_result_order", i3);
                        }
                        if (str6 != null) {
                            str5 = str6;
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_id", str5);
                        if (str7 != null) {
                            eventMapBuilderNewBuilder.appendParam("key_word", str7);
                        }
                        if (second != null) {
                            eventMapBuilderNewBuilder.appendParam("poi_device_distance", second.getDistanceMeter());
                        }
                        if (i4 != -1) {
                            eventMapBuilderNewBuilder.appendParam("search_distance_order", i4);
                        }
                        if (iIntValue != -1) {
                            eventMapBuilderNewBuilder.appendParam("map_distance_order", iIntValue);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_location_send_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity", "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity", "logChatLocationSendCLick", "(Ljava/lang/String;ZLjava/lang/String;IILjava/lang/String;ILjava/lang/String;ILcom/ss/android/ugc/aweme/im/sdk/chat/location/impoi/IMPoiStruct;)V", "0");
                        str2 = i4;
                    }
                } else {
                    IMLog.e("im_share_location", "save location image failed!");
                    str2 = str2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.loc2.ut.loc67", "sabit", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(str2, "save location image failed! " + th);
            }
        }
        ((LocationSendActivity) aLambdaS69S1300000_42.l3).finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1300000_42(ActionBarMiniSchemaCommonChannel actionBarMiniSchemaCommonChannel, Context context, String str, PopupToast popupToast, int i) {
        super(1);
        this.$t = i;
        this.l3 = actionBarMiniSchemaCommonChannel;
        this.l1 = context;
        this.s0 = str;
        this.l2 = popupToast;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S1300000_42(String str, String str2, LocationSendActivity locationSendActivity, PoiItem poiItem, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = locationSendActivity;
        this.l1 = poiItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1300000_42(ExtensionMisc extensionMisc, PublishAnchorExtensionMobServiceImpl publishAnchorExtensionMobServiceImpl, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = extensionMisc;
        this.l3 = publishAnchorExtensionMobServiceImpl;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S1300000_42(C16MR c16mr, C16MR c16mr2, String str, DetailEnterPage detailEnterPage, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = c16mr;
        this.s0 = c16mr2;
        this.l2 = str;
        this.l3 = detailEnterPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1300000_42(MiniGameBaseLibDependImpl miniGameBaseLibDependImpl, IMUser iMUser, String str, MpResultCallback mpResultCallback, int i) {
        super(1);
        this.$t = i;
        this.l3 = miniGameBaseLibDependImpl;
        this.l2 = iMUser;
        this.s0 = str;
        this.l1 = mpResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1300000_42(LiveLocalLifeRefluxController liveLocalLifeRefluxController, LiveLocalLifeRoomInfo liveLocalLifeRoomInfo, C20719415vh c20719415vh, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = liveLocalLifeRefluxController;
        this.l2 = liveLocalLifeRoomInfo;
        this.l1 = c20719415vh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1300000_42(BaseLibDependImpl baseLibDependImpl, IMUser iMUser, String str, MpResultCallback mpResultCallback, int i) {
        super(1);
        this.$t = i;
        this.l3 = baseLibDependImpl;
        this.l2 = iMUser;
        this.s0 = str;
        this.l1 = mpResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS69S1300000_42(MultiSelectPanelModel multiSelectPanelModel, MultiSelectPanelModel multiSelectPanelModel2, String str, List<C20605015dF> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = multiSelectPanelModel;
        this.s0 = multiSelectPanelModel2;
        this.l1 = str;
        this.l2 = list;
    }
}

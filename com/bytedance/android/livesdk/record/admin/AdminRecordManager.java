package com.bytedance.android.livesdk.record.admin;

import X.AnonymousClass0707;
import X.C04T1;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1952607e5;
import X.C197309121o;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289860BHp;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.message.model.AdminRecordHandleResultMessage;
import com.bytedance.android.livesdk.message.model.AdminRecordMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS13S0010000_2;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AdminRecordManager {
    public static final AdminRecordManager LIZ = new AdminRecordManager();
    public static final ArrayList<AdminRecordMessage> LIZIZ = new ArrayList<>();
    public static WeakReference<AdminRecordAnchorPreviewDialog> LIZJ = new WeakReference<>(null);
    public static WeakReference<DataCenter> LIZLLL = new WeakReference<>(null);
    public static WeakReference<Activity> LJ = new WeakReference<>(null);
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(326));
    public static final long LJI = 3;

    public static void LJI() {
        boolean z;
        String str;
        Resources resources;
        Configuration configuration;
        DataCenter dataCenter = LIZLLL.get();
        if (dataCenter != null) {
            String idString = null;
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null) {
                Activity activity = LJ.get();
                if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
                    z = true;
                } else {
                    z = false;
                }
                HashMap map = new HashMap();
                IUser iUserAuthor = room.author();
                if (iUserAuthor != null) {
                    idString = iUserAuthor.getIdString();
                }
                map.put("anchor_id", String.valueOf(idString));
                map.put("room_id", String.valueOf(room.getId()));
                map.put("is_anchor", "2");
                if (z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("room_orientation", str);
                map.put("enter_way", "manager_record_pop");
                C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
            }
        }
    }

    @JvmStatic
    public static final void LJIIJ() {
        DataCenter dataCenter;
        Room room;
        IShareGuideService iShareGuideService;
        C04T1 c04t1LIZIZ;
        IShareGuideService iShareGuideService2;
        Lazy lazy = LJFF;
        if (!((Boolean) ((C289860BHp) lazy.getValue()).LIZ()).booleanValue()) {
            return;
        }
        if ((!LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() || ((c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ()) != null && (iShareGuideService2 = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null && iShareGuideService2.canShowGuide())) && (dataCenter = LIZLLL.get()) != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null && LJ.get() != null && C1952607e5.LJFF(room, false)) {
            ALogger.d("AdminRecordManager", "show record tip dialog");
            Activity activity = LJ.get();
            Intrinsics.checkNotNull(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdminRecordTipDialog(activity));
            C04T1 c04t1LIZIZ2 = C1713006gX.LIZLLL().LIZIZ();
            if (c04t1LIZIZ2 != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ2.LIZ(IShareGuideService.class)) != null) {
                iShareGuideService.markShow(true);
            }
            if (((Boolean) ((C289860BHp) lazy.getValue()).LIZ()).booleanValue()) {
                ((C289860BHp) lazy.getValue()).LIZIZ(Boolean.FALSE);
            }
        }
    }

    @JvmStatic
    public static final boolean LIZJ(Context context) {
        ILiveRecordService iLiveRecordServiceLJ;
        if (context == null || !LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() || !LivePluginProperties.LIVE_CAN_AUTO_RECORD.LIZ().booleanValue() || !C197309121o.LJ(context, "android.permission.RECORD_AUDIO") || (iLiveRecordServiceLJ = C1713006gX.LIZLLL().LJ()) == null || iLiveRecordServiceLJ.LIZ() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(BaseLiveMessage baseLiveMessage) {
        int i;
        if (baseLiveMessage != null && (baseLiveMessage instanceof AdminRecordHandleResultMessage)) {
            ALogger.d("AdminRecordManager", "receive AdminRecordHandleResultMessage");
            if (((AdminRecordHandleResultMessage) baseLiveMessage).handleType == 1) {
                i = R.string.__res_0x7f118e07;
            } else {
                i = R.string.__res_0x7f118e06;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIII(i));
        }
    }

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter) {
        User user;
        Room room;
        List<String> fansGroupAdminUserIdStrList;
        if (dataCenter != null && (user = (User) dataCenter.get("data_user_in_room", (String) null)) != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null && (fansGroupAdminUserIdStrList = room.getFansGroupAdminUserIdStrList()) != null) {
            Iterator<String> it = fansGroupAdminUserIdStrList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(user.getIdStr(), it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJII(String str) {
        DataCenter dataCenter = LIZLLL.get();
        if (dataCenter != null) {
            String idString = null;
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null) {
                HashMap map = new HashMap();
                IUser iUserAuthor = room.author();
                if (iUserAuthor != null) {
                    idString = iUserAuthor.getIdString();
                }
                map.put("anchor_id", String.valueOf(idString));
                map.put("room_id", String.valueOf(room.getId()));
                map.put("action_type", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_manager_live_record_anchor_pop", map, new C274780Aj3(), Room.class);
            }
        }
    }

    @JvmStatic
    public static final void LJIIIZ(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        DataCenter dataCenter = LIZLLL.get();
        if (dataCenter == null) {
            return;
        }
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        User user = (User) dataCenter.get("data_user_in_room", (String) null);
        if (bool.booleanValue()) {
            map.put("is_anchor", ProfileManager.VERSION);
        } else if (user != null && user.getUserAttr().isAdmin()) {
            map.put("is_anchor", "2");
        } else {
            map.put("is_anchor", "0");
        }
    }

    public static void LJIIJJI(final LifecycleOwner lifecycleOwner) {
        AdminRecordAnchorPreviewDialog adminRecordAnchorPreviewDialog;
        Activity activity = LJ.get();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ArrayList<AdminRecordMessage> arrayList = LIZIZ;
        if (arrayList.isEmpty()) {
            return;
        }
        if (LIZJ.get() != null && (adminRecordAnchorPreviewDialog = LIZJ.get()) != null && adminRecordAnchorPreviewDialog.isShowing()) {
            return;
        }
        AdminRecordMessage adminRecordMessageRemove = arrayList.remove(0);
        Intrinsics.checkNotNullExpressionValue(adminRecordMessageRemove, "removeAt(...)");
        ALogger.d("AdminRecordManager", "show record preview dialog");
        WeakReference<AdminRecordAnchorPreviewDialog> weakReference = new WeakReference<>(new AdminRecordAnchorPreviewDialog(activity, adminRecordMessageRemove, new AnonymousClass0707() { // from class: com.bytedance.android.livesdk.record.admin.AdminRecordManager$tryShowRecordPostPreviewDialog$actionListener$1
            @Override // X.AnonymousClass0707
            public final void onDismiss() {
                Observable<Long> observableTimer = Observable.timer(AdminRecordManager.LJI, TimeUnit.SECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC918970Zue) observableTimer.compose(new C945080aal()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(lifecycleOwner, 838), 542));
            }

            @Override // X.AnonymousClass0707
            public final void LIZ(AdminRecordMessage updatedMsg) {
                Intrinsics.checkNotNullParameter(updatedMsg, "updatedMsg");
                AdminRecordManager.LIZ.getClass();
                AdminRecordManager.LJIIIIZZ(false, updatedMsg);
                AdminRecordManager.LJII("publish");
            }

            @Override // X.AnonymousClass0707
            public final void LIZIZ(AdminRecordMessage updatedMsg) {
                Intrinsics.checkNotNullParameter(updatedMsg, "updatedMsg");
                AdminRecordManager.LIZ.getClass();
                AdminRecordManager.LJIIIIZZ(true, updatedMsg);
                AdminRecordManager.LJII("cancel");
            }
        }));
        LIZJ = weakReference;
        AdminRecordAnchorPreviewDialog adminRecordAnchorPreviewDialog2 = weakReference.get();
        if (adminRecordAnchorPreviewDialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(adminRecordAnchorPreviewDialog2);
        }
        LJII("show");
    }

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, DataCenter dataCenter) {
        if (dataCenter != null && fragmentActivity != null) {
            LIZLLL = new WeakReference<>(dataCenter);
            LJ = new WeakReference<>(fragmentActivity);
        } else {
            LIZLLL = new WeakReference<>(null);
            LJ = new WeakReference<>(null);
        }
    }

    @JvmStatic
    public static final void LIZIZ(FragmentActivity fragmentActivity, DataCenter dataCenter) {
        if (dataCenter != null && fragmentActivity != null) {
            LIZLLL = new WeakReference<>(dataCenter);
            LJ = new WeakReference<>(fragmentActivity);
            if (!LiveFlavorUtils.isDouyin) {
                return;
            }
            ALogger.d("AdminRecordManager", "bindRoomInfoForAudience init success");
            return;
        }
        LIZLLL = new WeakReference<>(null);
        LJ = new WeakReference<>(null);
    }

    @JvmStatic
    public static final void LJ(BaseLiveMessage baseLiveMessage, LifecycleOwner lifeOwner) {
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        if (baseLiveMessage != null && (baseLiveMessage instanceof AdminRecordMessage)) {
            ALogger.d("AdminRecordManager", "receive AdminRecordMessage");
            LIZIZ.add(baseLiveMessage);
            C1713006gX.LIZLLL().getClass();
            ((InterfaceC918970Zue) ((AdminRecordApiService) LiveClient.get().getService(AdminRecordApiService.class)).getSecretPlayAddress(String.valueOf(((AdminRecordMessage) baseLiveMessage).draft_id)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LJFF(lifeOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(baseLiveMessage, lifeOwner, 114), 542), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(lifeOwner, 837), 542));
        }
    }

    public static void LJIIIIZZ(boolean z, AdminRecordMessage adminRecordMessage) {
        LifecycleOwner lifecycleOwner;
        DataCenter dataCenter;
        Room room;
        int i;
        ComponentCallbacks2 componentCallbacks2 = LJ.get();
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (dataCenter = LIZLLL.get()) != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyServerPostOperate action type : ");
            sb.append(i);
            ALogger.d("AdminRecordManager", StringBuilderCache.release(sb));
            HashMap<String, String> map = new HashMap<>();
            map.put("draft_id", String.valueOf(adminRecordMessage.draft_id));
            map.put("admin_id", adminRecordMessage.admin.getUidStr());
            map.put("action_type", String.valueOf(i));
            map.put("room_id", String.valueOf(room.getId()));
            map.put("item_id", String.valueOf(adminRecordMessage.item_id));
            String str = adminRecordMessage.videoText;
            if (str == null) {
                str = "";
            }
            map.put("text", str);
            map.put("text_extra_json", GsonProtectorUtils.toJson(new Gson(), adminRecordMessage.textDescInfos));
            C1713006gX.LIZLLL().getClass();
            ((InterfaceC918970Zue) ((AdminRecordApiService) LiveClient.get().getService(AdminRecordApiService.class)).notifyItemOperation(map).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS13S0010000_2(z, 0), 542), new AConsumerS91S0100000_3((Function1) new ALambdaS13S0010000_2(z, 1), 542));
        }
    }
}

package com.bytedance.timon.douyin.service;

import X.C1242880iL5;
import X.C1242890iL6;
import X.C1248770iUa;
import X.C1248830iUg;
import X.InterfaceC1248840iUh;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerRecordService;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timon.douyin.transmit.JSBNode;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.bytedance.timonbase.scene.PageDataManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UITrackerServiceImpl implements IUITrackerService {
    public static volatile UITrackerServiceImpl LIZ;

    public static UITrackerServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (UITrackerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UITrackerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void endViewClick() {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void removeJSBInfo() {
        TransmitDataHolder.restore();
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableClickHook() {
        boolean z = UITrackerConfig.LIZ;
        return UITrackerConfig.LJIIJ;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableJsbHook() {
        boolean z = UITrackerConfig.LIZ;
        return UITrackerConfig.LJIIJJI;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final boolean enableLocaltestCheck() {
        boolean z = UITrackerConfig.LIZ;
        return UITrackerConfig.LJIIL;
    }

    public static IUITrackerService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUITrackerService.class, false);
        if (serviceFromMap != null) {
            return (IUITrackerService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final JSBInfoData getJSBInfo() {
        Object obj = null;
        if (ConfigCenter.enableNodeMode) {
            AsyncContext farthestNode = TransmitDataHolder.getFarthestNode("transmit_jsb");
            if (farthestNode instanceof AsyncContextLegacy) {
                Object data = farthestNode.getData("transmit_jsb");
                if (data instanceof JSBInfoData) {
                    obj = data;
                }
                return (JSBInfoData) obj;
            }
            if (!(farthestNode instanceof JSBNode)) {
                farthestNode = null;
            }
            JSBNode jSBNode = (JSBNode) farthestNode;
            if (jSBNode == null) {
                return null;
            }
            return jSBNode.getJsbInfo();
        }
        Object farthest = TransmitDataHolder.getFarthest("transmit_jsb");
        if (farthest instanceof JSBInfoData) {
            obj = farthest;
        }
        return (JSBInfoData) obj;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void setPageUrlGetter(InterfaceC1248840iUh interfaceC1248840iUh) {
        C1248830iUg.LIZ = interfaceC1248840iUh;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Activity activity, String str) {
        if (UITrackerConfig.LIZIZ()) {
            UIActionData uIActionDataLIZ = C1248830iUg.LIZ(activity, str, new LinkedHashMap());
            if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                C1248770iUa.LIZ(uIActionDataLIZ);
                return;
            }
            IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
            iUITrackerRecordService.record(uIActionDataLIZ, activity);
            iUITrackerRecordService.getStatusData(uIActionDataLIZ);
        }
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Fragment fragment, String str) {
        FragmentActivity activity;
        if (UITrackerConfig.LIZIZ() && fragment.getActivity() != null && (activity = fragment.getActivity()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sub_page_name_source", fragment.getClass().getName());
            UIActionData uIActionDataLIZ = C1248830iUg.LIZ(activity, str, linkedHashMap);
            if (uIActionDataLIZ != null) {
                if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                    C1248770iUa.LIZ(uIActionDataLIZ);
                    return;
                }
                IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
                iUITrackerRecordService.recordDialogFragment(uIActionDataLIZ);
                iUITrackerRecordService.getStatusData(uIActionDataLIZ);
            }
        }
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void reportUIActionEvent(Dialog dialog, String str) {
        if (UITrackerConfig.LIZIZ()) {
            Activity ownerActivity = dialog.getOwnerActivity();
            if (ownerActivity == null) {
                Context context = dialog.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "dialog.context");
                if (context instanceof Activity) {
                    ownerActivity = (Activity) context;
                } else if (!(context instanceof ContextWrapper)) {
                    return;
                } else {
                    ownerActivity = C1248830iUg.LIZIZ((ContextWrapper) context);
                }
                if (ownerActivity == null) {
                    return;
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sub_dialog_name_source", dialog.getClass().getName());
            UIActionData uIActionDataLIZ = C1248830iUg.LIZ(ownerActivity, str, linkedHashMap);
            if (uIActionDataLIZ == null) {
                return;
            }
            if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                C1248770iUa.LIZ(uIActionDataLIZ);
                return;
            }
            IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
            iUITrackerRecordService.recordDialogFragment(uIActionDataLIZ);
            iUITrackerRecordService.getStatusData(uIActionDataLIZ);
        }
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void beginViewClick(View view, String str) {
        if (view != null) {
            if ((UITrackerConfig.LIZIZ && UITrackerConfig.LIZ) || UITrackerConfig.LIZJ()) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("name_source", view.getClass().getName());
                    PageDataManager.LJ.getClass();
                    List<C1242880iL5> listLIZ = C1242890iL6.LIZ().LIZ();
                    linkedHashMap.put("page_name_source", listLIZ.get(listLIZ.size() - 1).LIZJ());
                    linkedHashMap.put("view_id", String.valueOf(view.getId()));
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    linkedHashMap.put("frame", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(view.getHeight()), Integer.valueOf(view.getWidth())}).toString());
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put("target_source", str);
                    if (UITrackerConfig.LIZJ && (view instanceof TextView)) {
                        if (!UITrackerConfig.LIZLLL) {
                            try {
                                Field textViewField = TextView.class.getDeclaredField("mTextSetFromXmlOrResourceId");
                                Intrinsics.checkExpressionValueIsNotNull(textViewField, "textViewField");
                                textViewField.setAccessible(true);
                                Object obj = textViewField.get(view);
                                if (obj != null) {
                                    if (((Boolean) obj).booleanValue()) {
                                        linkedHashMap.put(MiPushMessage.KEY_TITLE, ((TextView) view).getText().toString());
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.tim.dou.uitracker.UITrackerUtil", "beginViewClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            linkedHashMap.put(MiPushMessage.KEY_TITLE, ((TextView) view).getText().toString());
                        }
                    }
                    UIActionData uIActionData = new UIActionData("View_Click", System.currentTimeMillis(), linkedHashMap);
                    IUITrackerRecordService iUITrackerRecordService = (IUITrackerRecordService) ServiceManager.get().getService(IUITrackerRecordService.class);
                    if (!UITrackerConfig.LIZ() && !UITrackerConfig.LIZJ()) {
                        C1248770iUa.LIZ(uIActionData);
                    } else {
                        iUITrackerRecordService.recordViewClick(view, uIActionData);
                        iUITrackerRecordService.getStatusData(uIActionData);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.dou.uitracker.UITrackerUtil", "beginViewClick", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void collectJSBInfo(String str, String str2, String str3, String str4) {
        JSBInfoData jSBInfoData = new JSBInfoData(str3, str, str2, str4, null, null, null, null);
        try {
            URL url = new URL(str);
            jSBInfoData.setJsbDomain(url.getHost());
            jSBInfoData.setJsbPath(url.getPath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.dou.se.UITrackerServiceImpl", "collectJSBInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (ConfigCenter.enableNodeMode) {
            TransmitDataHolder.transmitNode(new JSBNode(jSBInfoData));
        } else {
            TransmitDataHolder.transmit("transmit_jsb", jSBInfoData);
        }
    }

    @Override // com.bytedance.timon.douyin.IUITrackerService
    public final void collectMiniAppJSBInfo(String str, String str2, String str3, String str4, String str5) {
        JSBInfoData jSBInfoData = new JSBInfoData(str, str2, str3, null, str4, str5, null, null);
        try {
            URL url = new URL(str2);
            jSBInfoData.setJsbDomain(url.getHost());
            jSBInfoData.setJsbPath(url.getPath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.dou.se.UITrackerServiceImpl", "collectMiniAppJSBInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (ConfigCenter.enableNodeMode) {
            TransmitDataHolder.transmitNode(new JSBNode(jSBInfoData));
        } else {
            TransmitDataHolder.transmit("transmit_jsb", jSBInfoData);
        }
    }
}

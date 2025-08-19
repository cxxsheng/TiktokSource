package com.ss.android.ugc.aweme.feed.multi_device_resume.utils;

import X.C1114080ezL;
import X.C1679480thH;
import X.C1679500thJ;
import X.C1679520thL;
import X.C287560B8t;
import X.C305500BrV;
import X.C407590Frm;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RoomStruct;
import com.ss.android.ugc.aweme.feed.multi_device_resume.network.MultiDeviceResumePostman;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeNewManager;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumePortraitDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumeSearchDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceSearchView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MultiDeviceResumeNewManager {
    public static WeakReference<Aweme> LIZ;
    public static Long LIZIZ;
    public static ScreenMode LIZJ = ScreenMode.PORTRAIT;
    public static final JSONObject LIZLLL = new JSONObject();
    public static JSONObject LJ = new JSONObject();
    public static int LJFF;
    public static final TransmitHandler LJI;

    public static void LIZJ() {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        MultiDeviceResumePostman.LJ(MultiDeviceResumePostman.LIZ, new MultiDeviceResumeNewManager$recordLiveResumeTask$1(longRef, null));
    }

    public static void LJFF() throws JSONException {
        Aweme aweme;
        long jLongValue;
        WeakReference<Aweme> weakReference = LIZ;
        if (weakReference != null && (aweme = weakReference.get()) != null) {
            Long l = LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            JSONObject jSONObject = LJ;
            jSONObject.put("timestamp", C1114080ezL.LIZ());
            jSONObject.put("version_code", AppContextManager.INSTANCE.getBussinessVersionName());
            jSONObject.put("push_system", "android");
            LIZLLL(aweme, jLongValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    static {
        Observer<? super Boolean> observer = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0thB
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws JSONException {
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && MultiDeviceResumeNewManager.LJFF == 0) {
                    MultiDeviceResumeNewManager.LIZIZ = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / 1000);
                    WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
                    MultiDeviceResumeNewManager.LJFF();
                }
                if (bool.booleanValue() && MultiDeviceResumeNewManager.LJFF == 1) {
                    WeakReference<Aweme> weakReference2 = MultiDeviceResumeNewManager.LIZ;
                    MultiDeviceResumeNewManager.LIZJ();
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiDeviceResumeNewManager_<clinit>_handler");
        LJI = transmitHandler;
        Observer<? super Boolean> observer2 = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0thI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ScreenMode screenMode;
                JSONObject jSONObject;
                if (((Boolean) obj).booleanValue()) {
                    MultiDeviceResumeNewManager.LJFF = 1;
                    try {
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (topActivity != null) {
                            FragmentActivity fragmentActivityLJIIJ = CommonUtilsKt.LJIIJ(topActivity);
                            if (C1679510thK.LJ) {
                                screenMode = ScreenMode.LANDSCAPE;
                            } else {
                                screenMode = ScreenMode.PORTRAIT;
                            }
                            MultiDeviceResumeNewManager.LIZJ = screenMode;
                            MultiDeviceSearchView multiDeviceSearchView = new MultiDeviceSearchView(fragmentActivityLJIIJ, null, 0, MultiDeviceResumeNewManager.LIZJ, true);
                            if (MultiDeviceResumeNewManager.LIZJ == ScreenMode.PORTRAIT) {
                                C1679520thL c1679520thL = MultiDeviceResumePortraitDialog.Companion;
                                FragmentManager supportFragmentManager = fragmentActivityLJIIJ.getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                c1679520thL.getClass();
                                C1679520thL.LIZ(multiDeviceSearchView, supportFragmentManager, true);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MultiDeviceResumeSearchDialog(multiDeviceSearchView, fragmentActivityLJIIJ, false, true));
                            }
                            WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
                            String str = C1679510thK.LIZLLL;
                            if (str != null) {
                                jSONObject = new JSONObject(str);
                            } else {
                                jSONObject = null;
                            }
                            MultiDeviceResumeNewManager.LIZIZ(jSONObject);
                            C1679480thH.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(MultiDeviceResumeNewManager.LIZLLL));
                            MultiDeviceResumeNewManager.LIZJ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mul7.ut.MultiDeviceResumeNewManager$liveObserver$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
        Observer<? super Boolean> observer3 = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0th9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                final Boolean bool = (Boolean) obj;
                C287560B8t.a.getClass();
                if (C287560B8t.e) {
                    C287560B8t.e = false;
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_scan_click", new JSONObject(), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "recordScanBtnClick", "()V", "0");
                    int i = 1;
                    do {
                        MultiDeviceResumeNewManager.LJI.postDelayed(new Runnable() { // from class: X.0thA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                if (bool.booleanValue() && MultiDeviceResumeNewManager.LJFF == 0) {
                                    MultiDeviceResumeNewManager.LIZIZ = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() / 1000);
                                    WeakReference<Aweme> weakReference = MultiDeviceResumeNewManager.LIZ;
                                    MultiDeviceResumeNewManager.LJFF();
                                }
                                if (bool.booleanValue() && MultiDeviceResumeNewManager.LJFF == 1) {
                                    WeakReference<Aweme> weakReference2 = MultiDeviceResumeNewManager.LIZ;
                                    MultiDeviceResumeNewManager.LIZJ();
                                }
                            }
                        }, i * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                        i++;
                    } while (i < 11);
                }
            }
        };
        C287560B8t.a.getClass();
        C287560B8t.b.observeForever(observer);
        C287560B8t.c.observeForever(observer2);
        C287560B8t.d.observeForever(observer3);
    }

    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        Integer numValueOf;
        String strOptString4;
        String strOptString5;
        Integer numValueOf2;
        Integer num;
        String aid;
        Aweme aweme;
        RoomStruct room;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        if (jSONObject != null) {
            LJ = jSONObject;
        }
        JSONObject jSONObject2 = LIZLLL;
        if (jSONObject == null || (strOptString = jSONObject.optString(Scene.SCENE_SERVICE)) == null) {
            strOptString = UGCMonitor.TYPE_VIDEO;
        }
        jSONObject2.put(Scene.SCENE_SERVICE, strOptString);
        Object objOptString = null;
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("enter_from_on_cellphone");
        } else {
            strOptString2 = null;
        }
        jSONObject2.put("enter_from", strOptString2);
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("previous_page_on_cellphone");
        } else {
            strOptString3 = null;
        }
        jSONObject2.put("previous_page", strOptString3);
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("is_landscape_status_on_cellphone"));
        } else {
            numValueOf = null;
        }
        jSONObject2.put("is_landscape_status", numValueOf);
        if (jSONObject != null) {
            strOptString4 = jSONObject.optString("enter_method_on_cellphone");
        } else {
            strOptString4 = null;
        }
        jSONObject2.put("enter_method", strOptString4);
        jSONObject2.put("is_support_pc", 1);
        jSONObject2.put("is_support_pad", 1);
        WeakReference<Aweme> weakReference = LIZ;
        if (weakReference == null || (aweme4 = weakReference.get()) == null || (strOptString5 = aweme4.getRequestId()) == null) {
            if (jSONObject != null) {
                strOptString5 = jSONObject.optString("request_id");
            } else {
                strOptString5 = null;
            }
        }
        jSONObject2.put("request_id", strOptString5);
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(jSONObject.optInt("aweme_type"));
        } else {
            numValueOf2 = null;
        }
        jSONObject2.put("aweme_type", numValueOf2);
        WeakReference<Aweme> weakReference2 = LIZ;
        if (weakReference2 != null && (aweme3 = weakReference2.get()) != null) {
            num = aweme3.duration;
        } else {
            num = null;
        }
        jSONObject2.put("item_duration", num);
        WeakReference<Aweme> weakReference3 = LIZ;
        if (weakReference3 != null && (aweme2 = weakReference3.get()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        jSONObject2.put("item_id", aid);
        WeakReference<Aweme> weakReference4 = LIZ;
        if (weakReference4 != null && (aweme = weakReference4.get()) != null && (room = aweme.getRoom()) != null) {
            objOptString = Long.valueOf(room.roomId);
        } else if (jSONObject != null) {
            objOptString = jSONObject.optString("room_id");
        }
        jSONObject2.put("room_id", objOptString);
    }

    public static List LIZ(C407590Frm c407590Frm) {
        int length;
        int length2;
        int length3;
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        try {
            List<C1679500thJ> listLIZ = c407590Frm.LIZ();
            if (listLIZ != null) {
                for (C1679500thJ c1679500thJ : listLIZ) {
                    Integer numLIZJ = c1679500thJ.LIZJ();
                    String strSubstring2 = null;
                    if (numLIZJ != null && numLIZJ.intValue() == 2) {
                        String strLIZIZ = c1679500thJ.LIZIZ();
                        if (strLIZIZ != null) {
                            length3 = strLIZIZ.length();
                        } else {
                            length3 = 0;
                        }
                        if (length3 >= 16) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strLIZIZ2 = c1679500thJ.LIZIZ();
                            if (strLIZIZ2 != null) {
                                strSubstring = strLIZIZ2.substring(0, 16);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            } else {
                                strSubstring = null;
                            }
                            sb.append(strSubstring);
                            sb.append("...");
                            c1679500thJ.LIZLLL(StringBuilderCache.release(sb));
                        }
                        String strLIZ = c1679500thJ.LIZ();
                        if (strLIZ != null) {
                            strSubstring2 = new JSONObject(strLIZ).optString("version_code");
                        }
                        arrayList.add(new C305500BrV(c1679500thJ.LIZIZ(), 2, strSubstring2, c1679500thJ.LIZ()));
                    } else {
                        Integer numLIZJ2 = c1679500thJ.LIZJ();
                        if (numLIZJ2 != null && numLIZJ2.intValue() == 4) {
                            String strLIZIZ3 = c1679500thJ.LIZIZ();
                            if (strLIZIZ3 != null) {
                                length2 = strLIZIZ3.length();
                            } else {
                                length2 = 0;
                            }
                            if (length2 >= 12) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                String strLIZIZ4 = c1679500thJ.LIZIZ();
                                if (strLIZIZ4 != null) {
                                    strSubstring2 = strLIZIZ4.substring(0, 12);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                }
                                sb2.append(strSubstring2);
                                sb2.append("...");
                                c1679500thJ.LIZLLL(StringBuilderCache.release(sb2));
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(c1679500thJ.LIZIZ());
                            sb3.append("-桌面版");
                            arrayList.add(new C305500BrV(StringBuilderCache.release(sb3), 4, c1679500thJ.LIZ(), 8));
                        } else {
                            Integer numLIZJ3 = c1679500thJ.LIZJ();
                            if (numLIZJ3 != null && numLIZJ3.intValue() == 3) {
                                String strLIZIZ5 = c1679500thJ.LIZIZ();
                                if (strLIZIZ5 != null) {
                                    length = strLIZIZ5.length();
                                } else {
                                    length = 0;
                                }
                                if (length >= 12) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    String strLIZIZ6 = c1679500thJ.LIZIZ();
                                    if (strLIZIZ6 != null) {
                                        strSubstring2 = strLIZIZ6.substring(0, 12);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    }
                                    sb4.append(strSubstring2);
                                    sb4.append("...");
                                    c1679500thJ.LIZLLL(StringBuilderCache.release(sb4));
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(c1679500thJ.LIZIZ());
                                sb5.append("-网页版");
                                arrayList.add(new C305500BrV(StringBuilderCache.release(sb5), 3, c1679500thJ.LIZ(), 8));
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.mul106", "gdevli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return arrayList;
    }

    public static void LIZLLL(Aweme aweme, long j, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        MultiDeviceResumePostman.LJ(MultiDeviceResumePostman.LIZ, new MultiDeviceResumeNewManager$recordResumeTask$1(aweme, j, 2, 1, str, longRef, null, null));
    }

    public static void LJ(Context context, WeakReference weakReference, Long l, ScreenMode screenMode, JSONObject jSONObject) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        LIZ = weakReference;
        LIZIZ = l;
        LIZJ = screenMode;
        LJFF = 0;
        MultiDeviceSearchView multiDeviceSearchView = new MultiDeviceSearchView(context, null, 0, screenMode, false);
        if (screenMode == ScreenMode.PORTRAIT) {
            C1679520thL c1679520thL = MultiDeviceResumePortraitDialog.Companion;
            FragmentManager supportFragmentManager = CommonUtilsKt.LJIIJ(context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c1679520thL.getClass();
            C1679520thL.LIZ(multiDeviceSearchView, supportFragmentManager, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MultiDeviceResumeSearchDialog(multiDeviceSearchView, context, false, false));
        }
        LIZIZ(jSONObject);
        C1679480thH.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZLLL));
        Aweme aweme = (Aweme) weakReference.get();
        if (aweme != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            JSONObject jSONObject2 = LJ;
            jSONObject2.put("timestamp", C1114080ezL.LIZ());
            jSONObject2.put("version_code", AppContextManager.INSTANCE.getBussinessVersionName());
            jSONObject2.put("push_system", "android");
            LIZLLL(aweme, jLongValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
    }
}

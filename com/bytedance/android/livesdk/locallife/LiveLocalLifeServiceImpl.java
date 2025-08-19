package com.bytedance.android.livesdk.locallife;

import X.C1923907Ys;
import X.C21694319oY;
import X.InterfaceC921080Zy3;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermState;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermStateListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LiveLocalLifeServiceImpl implements ILiveLocalLifeService {
    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void removeLiveLocalRoomInfo(FragmentActivity activity, String key, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public String getAnchorShelfSchema() {
        String strLIZIZ = C1923907Ys.LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            return String.valueOf(C1923907Ys.LIZ());
        }
        return strLIZIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public Bundle getLiveLocalRoomInfo(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return getLiveLocalRoomInfo(activity, null, false);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public ShortTermState getShortTermState(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class)).j;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public JSONObject getCurrentRoomInfo(FragmentActivity activity) throws JSONException {
        String string;
        String string2;
        String str;
        String string3;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z2 = false;
        Bundle liveLocalRoomInfo = getLiveLocalRoomInfo(activity, null, false);
        if (liveLocalRoomInfo != null) {
            string = liveLocalRoomInfo.getString("data_enter_locallife_live_params");
        } else {
            string = null;
        }
        if (liveLocalRoomInfo != null) {
            string2 = liveLocalRoomInfo.getString("log_enter_params");
        } else {
            string2 = null;
        }
        Room roomBl1 = ((LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class)).bl1("");
        if (roomBl1 != null) {
            str = roomBl1.lifeShareId;
        } else {
            str = null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string2);
            jSONObject.put("locallife_live_params", string);
            if (str != null) {
                jSONObject.put("life_share_id", str);
            }
            if (liveLocalRoomInfo != null) {
                string3 = liveLocalRoomInfo.getString("extra_params");
            } else {
                string3 = null;
            }
            if (string3 != null && string3.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String strOptString = new JSONObject(string3).optString("life_extra_info");
                if (strOptString == null || strOptString.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    jSONObject.put("life_extra_info", strOptString);
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.lo.liv445", "gcuroi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void removeLiveLocalRoomInfo(FragmentActivity activity, String key) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(key, "key");
        removeLiveLocalRoomInfo(activity, key, null);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public Room getRoomInfoByUniqueKey(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class)).bl1(str);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public long getTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            return iLiveUxTracer.getTimeStamp(scene, milestone);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void injectLiveLifeInfoHandler(FragmentActivity activity, InterfaceC921080Zy3 handler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class)).c = handler;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void setLifeShareId(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Room room = ((LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class)).d;
        if (room != null) {
            room.lifeShareId = str;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void addShortTermStateListener(FragmentActivity activity, ShortTermStateListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LiveLocalLifeDataViewModel liveLocalLifeDataViewModel = (LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class);
        liveLocalLifeDataViewModel.getClass();
        if (!((ArrayList) liveLocalLifeDataViewModel.k).contains(listener)) {
            ((ArrayList) liveLocalLifeDataViewModel.k).add(listener);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void removeShortTermStateListener(FragmentActivity activity, ShortTermStateListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LiveLocalLifeDataViewModel liveLocalLifeDataViewModel = (LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class);
        liveLocalLifeDataViewModel.getClass();
        ((ArrayList) liveLocalLifeDataViewModel.k).remove(listener);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void setShortTermState(FragmentActivity activity, ShortTermState state) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(state, "state");
        LiveLocalLifeDataViewModel liveLocalLifeDataViewModel = (LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class);
        liveLocalLifeDataViewModel.getClass();
        liveLocalLifeDataViewModel.j = state;
        Iterator it = ((ArrayList) liveLocalLifeDataViewModel.k).iterator();
        while (it.hasNext()) {
            ((ShortTermStateListener) it.next()).onChange(state);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void removeEnterActionParams(androidx.fragment.app.FragmentActivity r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r5)
            java.lang.Class<com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel> r0 = com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel.class
            androidx.lifecycle.ViewModel r3 = r1.get(r0)
            com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel r3 = (com.bytedance.android.livesdk.locallife.LiveLocalLifeDataViewModel) r3
            r2 = 1
            if (r6 == 0) goto L76
            r3.getClass()
            int r0 = r6.length()
            if (r0 == 0) goto L76
            kotlin.Lazy r0 = r3.b
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r6)
            android.os.Bundle r1 = (android.os.Bundle) r1
        L2b:
            if (r1 == 0) goto L6d
            java.lang.String r0 = "locallife_live_enter_action_params"
            r1.remove(r0)
            if (r6 == 0) goto L6e
            int r0 = r6.length()
            if (r0 == 0) goto L6e
            kotlin.Lazy r0 = r3.b
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r6, r1)
        L45:
            java.lang.Class<com.bytedance.android.livehostapi.business.IHostLiveLocalLife> r0 = com.bytedance.android.livehostapi.business.IHostLiveLocalLife.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IHostLiveLocalLife r0 = (com.bytedance.android.livehostapi.business.IHostLiveLocalLife) r0
            if (r0 == 0) goto L6d
            boolean r0 = r0.getLiveLifeIconButtonOptEnable()
            if (r0 != r2) goto L6d
            java.util.Map<java.lang.String, com.bytedance.android.livesdk.chatroom.room.RoomSession> r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L6d
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r6)
            X.0ZVj r0 = (X.AbstractC904960ZVj) r0
            if (r0 == 0) goto L6d
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.LJI
            if (r1 == 0) goto L6d
            java.lang.String r0 = "data_enter_locallife_live_params"
            r1.lambda$put$1(r0, r2)
        L6d:
            return
        L6e:
            androidx.lifecycle.MutableLiveData r0 = r3.Zk1()
            r0.setValue(r1)
            goto L45
        L76:
            androidx.lifecycle.MutableLiveData r0 = r3.Zk1()
            java.lang.Object r1 = r0.getValue()
            android.os.Bundle r1 = (android.os.Bundle) r1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.locallife.LiveLocalLifeServiceImpl.removeEnterActionParams(androidx.fragment.app.FragmentActivity, java.lang.String):void");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void detachWindow(Activity activity, String str, Window window) {
        C21694319oY.LJI().LIZLLL(activity, str, window);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void toFullScreen(Activity activity, String str, Window window) {
        C21694319oY.LJI().LJIIIZ(activity, str, window);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void toHalfScreen(Activity activity, String str, Window window) {
        C21694319oY.LJI().LJIIJ(activity, str, window);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public Bundle getLiveLocalRoomInfo(FragmentActivity activity, String str, boolean z) {
        Bundle value;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LiveLocalLifeDataViewModel liveLocalLifeDataViewModel = (LiveLocalLifeDataViewModel) ViewModelProviders.of(activity).get(LiveLocalLifeDataViewModel.class);
        if (str == null || str.length() == 0 || (value = (Bundle) ((Map) liveLocalLifeDataViewModel.b.getValue()).get(str)) == null) {
            value = liveLocalLifeDataViewModel.Zk1().getValue();
        }
        Room roomBl1 = liveLocalLifeDataViewModel.bl1(str);
        if (roomBl1 != null && (str2 = roomBl1.lifeShareId) != null && value != null) {
            value.putString("life_share_id", str2);
        }
        return value;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService
    public void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
        C21694319oY.LJI().LIZIZ(activity, str, window, function2);
    }
}

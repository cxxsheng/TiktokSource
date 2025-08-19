package com.minigame.merge.miniapp.monitor;

import X.C021N;
import X.C0JGH;
import X.C0JGN;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameInfoTask extends C0JGN {
    public String d;
    public final HashMap<String, List<Number>> e;

    public enum GameInfoKey {
        GAME_FPS("fps", Float.class),
        GAME_DRAWCALL("drawcall", Float.class),
        GAME_VERT("vert", Float.class),
        GAME_TRI("tri", Float.class),
        GAME_JANK("jank", Integer.class),
        GAME_JANK_DURATION("jank_duration", Integer.class),
        GAME_STUTTER("game_stutter", Float.class);

        public final String mKeyName;
        public final Class<?> mValueType;

        public String getKeyName() {
            return this.mKeyName;
        }

        public Class<?> getValueType() {
            return this.mValueType;
        }

        GameInfoKey(String str, Class cls) {
            this.mKeyName = str;
            this.mValueType = cls;
        }
    }

    @Override // X.C0JGN
    public final void LIZ() {
        int i;
        try {
            JSONObject jSONObject = new JSONObject(this.d);
            if (!(!((MiniAppStatusService) this.a.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ)) {
                for (GameInfoKey gameInfoKey : GameInfoKey.values()) {
                    if (jSONObject.has(gameInfoKey.getKeyName())) {
                        String keyName = gameInfoKey.getKeyName();
                        if (gameInfoKey == GameInfoKey.GAME_FPS) {
                            float f = (float) JSONObjectProtectorUtils.getDouble(jSONObject, keyName);
                            boolean z = C021N.LIZ;
                            if (C021N.LIZ(Float.valueOf(f))) {
                                LIZJ(Float.valueOf(f), keyName);
                            }
                        } else {
                            Class<?> valueType = gameInfoKey.getValueType();
                            if (valueType == Float.class) {
                                float f2 = (float) JSONObjectProtectorUtils.getDouble(jSONObject, keyName);
                                if (f2 >= 0.0f) {
                                    LIZJ(Float.valueOf(f2), keyName);
                                }
                            } else if (valueType == Integer.class && (i = JSONObjectProtectorUtils.getInt(jSONObject, keyName)) >= 0) {
                                LIZJ(Integer.valueOf(i), keyName);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.mon.gam149", "col1dact3", "java/lang/Exception", ProfileManager.VERSION);
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("json format exception: ");
            String str = this.d;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("GameInfoTask", objArr);
        }
    }

    public GameInfoTask(BdpAppContext bdpAppContext) {
        super(bdpAppContext, 1000L);
        this.e = new HashMap<>();
        for (GameInfoKey gameInfoKey : GameInfoKey.values()) {
            this.e.put(gameInfoKey.getKeyName(), new ArrayList());
        }
    }

    public static float LIZLLL(List list) {
        Iterator it = list.iterator();
        int i = 0;
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            Number number = (Number) it.next();
            if (number != null && number.floatValue() >= 0.0f) {
                i++;
                fFloatValue += number.floatValue();
            }
        }
        if (i <= 0) {
            return 0.0f;
        }
        return fFloatValue / i;
    }

    public final void LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            BdpLogger.e("GameInfoTask", "setJsonStr null ", new RuntimeException().getStackTrace());
        }
        this.d = str;
    }

    public final void LJ(C0JGH c0jgh) {
        List<Number> list = this.e.get(GameInfoKey.GAME_FPS.getKeyName());
        if (list != null && list.size() > 0) {
            c0jgh.LJI = LIZLLL(list);
            float fMin = Float.MAX_VALUE;
            float fMax = Float.MIN_VALUE;
            for (Number number : list) {
                fMin = Math.min(fMin, number.floatValue());
                fMax = Math.max(fMax, number.floatValue());
            }
            c0jgh.LJIIJ = fMin;
            c0jgh.LJIIJJI = fMax;
        }
        List<Number> list2 = this.e.get(GameInfoKey.GAME_DRAWCALL.getKeyName());
        if (list2 != null && list2.size() > 0) {
            c0jgh.LJII = LIZLLL(list2);
        }
        List<Number> list3 = this.e.get(GameInfoKey.GAME_VERT.getKeyName());
        if (list3 != null && list3.size() > 0) {
            c0jgh.LJIIIIZZ = LIZLLL(list3);
        }
        List<Number> list4 = this.e.get(GameInfoKey.GAME_TRI.getKeyName());
        if (list4 != null && list4.size() > 0) {
            c0jgh.LJIIIZ = LIZLLL(list4);
        }
        List<Number> list5 = this.e.get(GameInfoKey.GAME_JANK.getKeyName());
        int iIntValue = 0;
        if (list5 != null && list5.size() > 0) {
            Iterator<Number> it = list5.iterator();
            int iIntValue2 = 0;
            while (it.hasNext()) {
                iIntValue2 += it.next().intValue();
            }
            c0jgh.LJIIL = iIntValue2;
        }
        List<Number> list6 = this.e.get(GameInfoKey.GAME_JANK_DURATION.getKeyName());
        if (list6 != null && list6.size() > 0) {
            Iterator<Number> it2 = list6.iterator();
            while (it2.hasNext()) {
                iIntValue += it2.next().intValue();
            }
            c0jgh.LJIILIIL = iIntValue;
        }
        List<Number> list7 = this.e.get(GameInfoKey.GAME_STUTTER.getKeyName());
        if (list7 != null && list7.size() > 0) {
            c0jgh.LJIILJJIL = LIZLLL(list7);
        }
    }

    public final void LIZJ(Number number, String str) {
        List<Number> list;
        if (this.e.containsKey(str) && (list = this.e.get(str)) != null) {
            list.add(number);
        }
    }

    @Override // X.C0JGN
    public final synchronized void LIZIZ(C0JGH c0jgh, C0JGH c0jgh2, boolean z) {
        LJ(c0jgh);
        LJ(c0jgh2);
        Iterator<Map.Entry<String, List<Number>>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
    }
}

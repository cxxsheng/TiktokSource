package com.bytedance.bdp.app.interactgame.biz.monitor;

import X.C0JGK;
import X.C0JGM;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameInfoTask extends C0JGM {
    public String d;
    public final HashMap<String, List<Number>> e;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GAME_FPS' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class GameInfoKey {
        public static final /* synthetic */ GameInfoKey[] $VALUES;
        public static final GameInfoKey GAME_DRAWCALL;
        public static final GameInfoKey GAME_FPS;
        public static final GameInfoKey GAME_JANK;
        public static final GameInfoKey GAME_JANK_DURATION;
        public static final GameInfoKey GAME_STUTTER;
        public static final GameInfoKey GAME_TRI;
        public static final GameInfoKey GAME_VERT;
        public final String keyName;
        public final Class<?> valueType;

        public static GameInfoKey valueOf(String str) {
            return (GameInfoKey) Enum.valueOf(GameInfoKey.class, str);
        }

        public static GameInfoKey[] values() {
            return (GameInfoKey[]) $VALUES.clone();
        }

        public final String getKeyName() {
            return this.keyName;
        }

        public final Class<?> getValueType() {
            return this.valueType;
        }

        static {
            Class cls = Float.TYPE;
            GameInfoKey gameInfoKey = new GameInfoKey("GAME_FPS", 0, "fps", cls);
            GAME_FPS = gameInfoKey;
            GameInfoKey gameInfoKey2 = new GameInfoKey("GAME_DRAWCALL", 1, "drawcall", cls);
            GAME_DRAWCALL = gameInfoKey2;
            GameInfoKey gameInfoKey3 = new GameInfoKey("GAME_VERT", 2, "vert", cls);
            GAME_VERT = gameInfoKey3;
            GameInfoKey gameInfoKey4 = new GameInfoKey("GAME_TRI", 3, "tri", cls);
            GAME_TRI = gameInfoKey4;
            Class cls2 = Integer.TYPE;
            GameInfoKey gameInfoKey5 = new GameInfoKey("GAME_JANK", 4, "jank", cls2);
            GAME_JANK = gameInfoKey5;
            GameInfoKey gameInfoKey6 = new GameInfoKey("GAME_JANK_DURATION", 5, "jank_duration", cls2);
            GAME_JANK_DURATION = gameInfoKey6;
            GameInfoKey gameInfoKey7 = new GameInfoKey("GAME_STUTTER", 6, "game_stutter", cls);
            GAME_STUTTER = gameInfoKey7;
            $VALUES = new GameInfoKey[]{gameInfoKey, gameInfoKey2, gameInfoKey3, gameInfoKey4, gameInfoKey5, gameInfoKey6, gameInfoKey7};
        }

        public GameInfoKey(String str, int i, String str2, Class cls) {
            this.keyName = str2;
            this.valueType = cls;
        }
    }

    @Override // X.C0JGM
    public final void LIZIZ() {
        int i;
        List<Number> list;
        List<Number> list2;
        try {
            JSONObject jSONObject = new JSONObject(this.d);
            for (GameInfoKey gameInfoKey : GameInfoKey.values()) {
                String keyName = gameInfoKey.getKeyName();
                if (jSONObject.has(gameInfoKey.getKeyName())) {
                    Class<?> valueType = gameInfoKey.getValueType();
                    if (Intrinsics.areEqual(valueType, Float.TYPE)) {
                        float f = (float) JSONObjectProtectorUtils.getDouble(jSONObject, keyName);
                        if (f >= 0.0f) {
                            Float fValueOf = Float.valueOf(f);
                            if (this.e.containsKey(keyName) && (list2 = this.e.get(keyName)) != null) {
                                list2.add(fValueOf);
                            }
                        }
                    } else if (Intrinsics.areEqual(valueType, Integer.TYPE) && (i = JSONObjectProtectorUtils.getInt(jSONObject, keyName)) >= 0) {
                        Integer numValueOf = Integer.valueOf(i);
                        if (this.e.containsKey(keyName) && (list = this.e.get(keyName)) != null) {
                            list.add(numValueOf);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.mon.gam149", "col1dact3", "java/lang/Exception", ProfileManager.VERSION);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameInfoTask(BdpAppContext appContext) {
        super(appContext, 1000L);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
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
            if (number.floatValue() >= 0.0f) {
                i++;
                fFloatValue += number.floatValue();
            }
        }
        if (i <= 0) {
            return 0.0f;
        }
        return fFloatValue / i;
    }

    public final void LJ(C0JGK c0jgk) {
        List<Number> list = this.e.get(GameInfoKey.GAME_FPS.getKeyName());
        if (list != null && list.size() > 0) {
            c0jgk.LIZJ = LIZLLL(list);
            Iterator<Number> it = list.iterator();
            float fMin = Float.MAX_VALUE;
            while (it.hasNext()) {
                fMin = Math.min(fMin, it.next().floatValue());
            }
            c0jgk.LJI = fMin;
        }
        List<Number> list2 = this.e.get(GameInfoKey.GAME_DRAWCALL.getKeyName());
        if (list2 != null && list2.size() > 0) {
            c0jgk.LIZLLL = LIZLLL(list2);
        }
        List<Number> list3 = this.e.get(GameInfoKey.GAME_VERT.getKeyName());
        if (list3 != null && list3.size() > 0) {
            c0jgk.LJ = LIZLLL(list3);
        }
        List<Number> list4 = this.e.get(GameInfoKey.GAME_TRI.getKeyName());
        if (list4 != null && list4.size() > 0) {
            c0jgk.LJFF = LIZLLL(list4);
        }
        List<Number> list5 = this.e.get(GameInfoKey.GAME_JANK.getKeyName());
        int iIntValue = 0;
        if (list5 != null && list5.size() > 0) {
            Iterator<Number> it2 = list5.iterator();
            int iIntValue2 = 0;
            while (it2.hasNext()) {
                iIntValue2 += it2.next().intValue();
            }
            c0jgk.LJII = iIntValue2;
        }
        List<Number> list6 = this.e.get(GameInfoKey.GAME_JANK_DURATION.getKeyName());
        if (list6 != null && list6.size() > 0) {
            Iterator<Number> it3 = list6.iterator();
            while (it3.hasNext()) {
                iIntValue += it3.next().intValue();
            }
            c0jgk.LJIIIIZZ = iIntValue;
        }
        List<Number> list7 = this.e.get(GameInfoKey.GAME_STUTTER.getKeyName());
        if (list7 != null && list7.size() > 0) {
            c0jgk.LJIIIZ = LIZLLL(list7);
        }
    }

    @Override // X.C0JGM
    public final synchronized void LIZJ(C0JGK foreground, C0JGK background) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        LJ(foreground);
        LJ(background);
        Iterator<Map.Entry<String, List<Number>>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
    }
}

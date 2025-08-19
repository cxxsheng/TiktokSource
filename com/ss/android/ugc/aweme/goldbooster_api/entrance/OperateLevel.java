package com.ss.android.ugc.aweme.goldbooster_api.entrance;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class OperateLevel {
    public static final Companion Companion = new Companion();
    public static final OperateLevel LIZJ;
    public static final OperateLevel LIZLLL;
    public static final OperateLevel LJ;
    public static final OperateLevel LJFF;
    public static final OperateLevel LJI;
    public static final OperateLevel LJII;
    public static final HashMap<Integer, OperateLevel> LJIIIIZZ;
    public final float LIZ;
    public final String LIZIZ;

    static {
        OperateLevel operateLevel = new OperateLevel(0.0f, "默认UI");
        LIZJ = operateLevel;
        LIZLLL = operateLevel;
        LJ = operateLevel;
        LJFF = operateLevel;
        LJI = new OperateLevel(9.5f, "小游戏回流");
        LJII = new OperateLevel(10.5f, "未登录用户引导激励");
        LJIIIIZZ = new HashMap<>();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperateLevel[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public OperateLevel(float f, String str) {
        this.LIZ = f;
        this.LIZIZ = str;
    }

    public OperateLevel(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }

    public static final class Companion {
        public final OperateLevel createOperateLevel(int i, String str) {
            HashMap<Integer, OperateLevel> map = OperateLevel.LJIIIIZZ;
            OperateLevel operateLevel = map.get(Integer.valueOf(i));
            if (operateLevel != null) {
                return operateLevel;
            }
            OperateLevel operateLevel2 = new OperateLevel(i, str);
            map.put(Integer.valueOf(i), operateLevel2);
            return operateLevel2;
        }
    }
}

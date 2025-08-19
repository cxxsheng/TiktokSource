package com.bytedance.bdp.bdpbase.core;

/* loaded from: classes4.dex */
public class BdpConstant {

    public static class GameEngineType {
    }

    public static class MiniGameType {
    }

    public static class TechType {
        public static boolean isGame(int i) {
            return i == 2 || i == 7 || i == 17 || i == 30;
        }
    }
}

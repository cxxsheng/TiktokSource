package com.bytedance.ug.sdk.luckycat.impl.model;

/* loaded from: classes19.dex */
public final class ProfitRemindModel {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public double LJFF;
    public String LJI;
    public ProfitType LJII;

    public enum ProfitType {
        APPRENTICE("pop_up_apprentice"),
        INVITE_BONUS("pop_up_invite_bonus");

        public String key;

        ProfitType(String str) {
            this.key = str;
        }
    }
}

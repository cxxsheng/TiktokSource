package com.bytedance.ecg_engine.sdk.trace;

import X.C1G6C;
import X.C2212811BcK;
import X.C2214491Bf2;
import X.C2214501Bf3;
import X.InterfaceC2212781BcH;
import java.util.Random;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class RandomIdGenerator implements C1G6C {
    public static final /* synthetic */ RandomIdGenerator[] $VALUES;
    public static final RandomIdGenerator INSTANCE;
    public static final InterfaceC2212781BcH<Random> randomSupplier;

    @Override // java.lang.Enum
    public String toString() {
        return "RandomIdGenerator{}";
    }

    public static RandomIdGenerator[] values() {
        return (RandomIdGenerator[]) $VALUES.clone();
    }

    static {
        RandomIdGenerator randomIdGenerator = new RandomIdGenerator();
        INSTANCE = randomIdGenerator;
        $VALUES = new RandomIdGenerator[]{randomIdGenerator};
        randomSupplier = C2212811BcK.LIZ();
    }

    @Override // X.C1G6C
    public String generateSpanId() {
        long jNextLong;
        Random random = randomSupplier.get();
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        ThreadLocal<char[]> threadLocal = C2214491Bf2.LIZ;
        char[] cArr = threadLocal.get();
        if (cArr == null || cArr.length < 16) {
            cArr = new char[16];
            threadLocal.set(cArr);
        }
        C2214501Bf3.LIZIZ(jNextLong, cArr, 0);
        return new String(cArr, 0, 16);
    }

    @Override // X.C1G6C
    public String generateTraceId() {
        long jNextLong;
        Random random = randomSupplier.get();
        long jNextLong2 = random.nextLong();
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        int i = (jNextLong2 > 0L ? 1 : (jNextLong2 == 0L ? 0 : -1));
        ThreadLocal<char[]> threadLocal = C2214491Bf2.LIZ;
        char[] cArr = threadLocal.get();
        if (cArr == null || cArr.length < 32) {
            cArr = new char[32];
            threadLocal.set(cArr);
        }
        C2214501Bf3.LIZIZ(jNextLong2, cArr, 0);
        C2214501Bf3.LIZIZ(jNextLong, cArr, 16);
        return new String(cArr, 0, 32);
    }

    public static RandomIdGenerator valueOf(String str) {
        return (RandomIdGenerator) Enum.valueOf(RandomIdGenerator.class, str);
    }
}

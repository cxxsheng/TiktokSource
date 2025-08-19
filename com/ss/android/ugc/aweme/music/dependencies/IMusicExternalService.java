package com.ss.android.ugc.aweme.music.dependencies;

import X.C1DNM;
import X.C1DQS;
import X.C1DRW;
import X.C1DRX;
import X.InterfaceC1234170i72;
import X.InterfaceC1346950l2w;
import X.InterfaceC2259521DPf;
import X.InterfaceC2259851DQm;
import X.InterfaceC2260231DRy;
import X.InterfaceC538980KyD;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes44.dex */
public interface IMusicExternalService {
    InterfaceC1234170i72 LIZ();

    InterfaceC2260231DRy LIZIZ();

    InterfaceC2259521DPf LIZJ();

    C1DNM LIZLLL(SPKey sPKey);

    InterfaceC2259851DQm LJ();

    C1DRX LJFF();

    InterfaceC538980KyD LJI();

    InterfaceC1346950l2w LJII();

    C1DRW LJIIIIZZ();

    IMusicSettingConfig LJIIIZ();

    C1DQS LJIIJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class SPKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SPKey[] $VALUES;
        public static final SPKey ChooseMusic;
        public static final SPKey Guide;

        public static EnumEntries<SPKey> getEntries() {
            return $ENTRIES;
        }

        public static SPKey[] values() {
            return (SPKey[]) $VALUES.clone();
        }

        static {
            SPKey sPKey = new SPKey("Guide", 0);
            Guide = sPKey;
            SPKey sPKey2 = new SPKey("ChooseMusic", 1);
            ChooseMusic = sPKey2;
            SPKey[] sPKeyArr = {sPKey, sPKey2};
            $VALUES = sPKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sPKeyArr);
        }

        public static SPKey valueOf(String str) {
            return (SPKey) Enum.valueOf(SPKey.class, str);
        }

        public SPKey(String str, int i) {
        }
    }
}

package com.bytedance.android.livesdk.revenue.service.broadcast;

import X.C1115270f1G;
import X.C1455250nrc;
import X.C1455420nrt;
import X.C1466230o9K;
import X.C941030aUE;
import X.InterfaceC1455400nrr;
import X.InterfaceC926170a6G;
import androidx.fragment.app.Fragment;
import io.reactivex.Observable;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IRevBroadcastService extends InterfaceC926170a6G {
    void H91(BroadcastBizKey broadcastBizKey);

    boolean J41(List<String> list);

    Observable<Integer> Kw();

    C1455420nrt Ln0(Fragment fragment, int i, int i2, int i3, int i4, InterfaceC1455400nrr interfaceC1455400nrr);

    void Qt0(BroadcastBizKey broadcastBizKey);

    void downloadRequirements(List<String> list);

    C1466230o9K getAudienceGameContext();

    C1115270f1G getEffectManager();

    boolean isPlayingGame();

    void markPopupShown(int i);

    boolean r71();

    Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String str);

    C1455250nrc sa0();

    boolean shouldShowGuidePromptBubble(int i);

    void vZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes25.dex */
    public static final class BroadcastBizKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BroadcastBizKey[] $VALUES;
        public static final BroadcastBizKey MONITOR_RANK_ENTRANCE_CREATE_CARD;

        public static EnumEntries<BroadcastBizKey> getEntries() {
            return $ENTRIES;
        }

        public static BroadcastBizKey[] values() {
            return (BroadcastBizKey[]) $VALUES.clone();
        }

        static {
            BroadcastBizKey broadcastBizKey = new BroadcastBizKey();
            MONITOR_RANK_ENTRANCE_CREATE_CARD = broadcastBizKey;
            BroadcastBizKey[] broadcastBizKeyArr = {broadcastBizKey};
            $VALUES = broadcastBizKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(broadcastBizKeyArr);
        }

        public static BroadcastBizKey valueOf(String str) {
            return (BroadcastBizKey) Enum.valueOf(BroadcastBizKey.class, str);
        }
    }
}

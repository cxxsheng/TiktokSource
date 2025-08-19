package com.ss.android.ugc.aweme.im.service;

import X.C2264421DdN;
import X.InterfaceC1731670v3S;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public interface IIMAwemeIdProvider {
    void LIZ(long j);

    void LIZIZ(long j);

    void LIZJ(String str);

    void LIZLLL(TextView textView, long j);

    void LJ(InterfaceC1731670v3S interfaceC1731670v3S);

    Message LJFF();

    List<Message> LJI();

    void LJII(long j);

    void LJIIIIZZ();

    C2264421DdN LJIIIZ();

    Message LJIIJ(String str);

    boolean LJIIJJI();

    Message LJIIL(Aweme aweme);

    Message LJIILIIL(String str);

    Message LJIILJJIL(String str);

    void LJIILL(int i, Aweme aweme);

    void LLIIIZ(Aweme aweme);

    void deleteItem(String str);

    Long getCurrentShowIndex();

    void refresh();

    void unregister();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class DiggScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DiggScene[] $VALUES;
        public static final DiggScene IM_CHAT;
        public static final DiggScene SHARE_FEED;

        public static EnumEntries<DiggScene> getEntries() {
            return $ENTRIES;
        }

        public static DiggScene[] values() {
            return (DiggScene[]) $VALUES.clone();
        }

        static {
            DiggScene diggScene = new DiggScene("SHARE_FEED", 0);
            SHARE_FEED = diggScene;
            DiggScene diggScene2 = new DiggScene("IM_CHAT", 1);
            IM_CHAT = diggScene2;
            DiggScene[] diggSceneArr = {diggScene, diggScene2};
            $VALUES = diggSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(diggSceneArr);
        }

        public static DiggScene valueOf(String str) {
            return (DiggScene) Enum.valueOf(DiggScene.class, str);
        }

        public DiggScene(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class IMAwemeFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IMAwemeFrom[] $VALUES;
        public static final IMAwemeFrom FEED;
        public static final IMAwemeFrom MESSAGE;

        public static EnumEntries<IMAwemeFrom> getEntries() {
            return $ENTRIES;
        }

        public static IMAwemeFrom[] values() {
            return (IMAwemeFrom[]) $VALUES.clone();
        }

        static {
            IMAwemeFrom iMAwemeFrom = new IMAwemeFrom("MESSAGE", 0);
            MESSAGE = iMAwemeFrom;
            IMAwemeFrom iMAwemeFrom2 = new IMAwemeFrom("FEED", 1);
            FEED = iMAwemeFrom2;
            IMAwemeFrom[] iMAwemeFromArr = {iMAwemeFrom, iMAwemeFrom2};
            $VALUES = iMAwemeFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iMAwemeFromArr);
        }

        public static IMAwemeFrom valueOf(String str) {
            return (IMAwemeFrom) Enum.valueOf(IMAwemeFrom.class, str);
        }

        public IMAwemeFrom(String str, int i) {
        }
    }

    /* loaded from: classes18.dex */
    public static final class ImDiggInfo {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ImDiggInfo) {
                return CheckNpe.checkEqual(((ImDiggInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IIMAwemeIdProvider$ImDiggInfo:%s,%s,%s", LIZ());
        }

        public ImDiggInfo(String aid, String channelId, String channelExt) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            Intrinsics.checkNotNullParameter(channelExt, "channelExt");
            this.LIZ = aid;
            this.LIZIZ = channelId;
            this.LIZJ = channelExt;
        }
    }
}

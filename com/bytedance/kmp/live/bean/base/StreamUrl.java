package com.bytedance.kmp.live.bean.base;

import X.C371860EbF;
import X.C371900EbJ;
import X.C371940EbN;
import X.C372770Eci;
import X.C372780Ecj;
import com.bytedance.kmp.live.bean.base.LiveCoreSDKData;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class StreamUrl {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJ;
    public final OpenStreamUrlEncrypt LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public final List<String> LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final LiveCoreSDKData LJIILL;
    public final Map<String, LiveCoreSDKData.PullData> LJIILLIIL;
    public final PlaySetting LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final StreamUrlExtra LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;

    @Serializable
    public static final class OpenStreamUrlEncrypt {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJI;
        public final String LIZ;
        public final Map<String, String> LIZIZ;
        public final Map<String, LiveCoreSDKData.PullData> LIZJ;
        public final String LIZLLL;
        public final List<LiveCoreSDKData.PlayInfo> LJ;
        public final List<LiveCoreSDKData.PlayInfo> LJFF;

        public static final class Companion {
            public final KSerializer<OpenStreamUrlEncrypt> serializer() {
                return C371940EbN.LIZ;
            }
        }

        static {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            C371860EbF c371860EbF = C371860EbF.LIZ;
            LJI = new KSerializer[]{null, new LinkedHashMapSerializer(stringSerializer, stringSerializer), new LinkedHashMapSerializer(stringSerializer, C371900EbJ.LIZ), null, new ArrayListSerializer(c371860EbF), new ArrayListSerializer(c371860EbF)};
        }

        public OpenStreamUrlEncrypt() {
            this.LIZ = "";
            this.LIZIZ = MapsKt__MapsKt.emptyMap();
            this.LIZJ = MapsKt__MapsKt.emptyMap();
            this.LIZLLL = "";
            this.LJ = CollectionsKt__CollectionsKt.emptyList();
            this.LJFF = CollectionsKt__CollectionsKt.emptyList();
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public OpenStreamUrlEncrypt(int i, String str, Map map, Map map2, String str2, List list, List list2) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371940EbN.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = "";
            } else {
                this.LIZ = str;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = MapsKt__MapsKt.emptyMap();
            } else {
                this.LIZIZ = map;
            }
            if ((i & 4) == 0) {
                this.LIZJ = MapsKt__MapsKt.emptyMap();
            } else {
                this.LIZJ = map2;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = "";
            } else {
                this.LIZLLL = str2;
            }
            if ((i & 16) == 0) {
                this.LJ = CollectionsKt__CollectionsKt.emptyList();
            } else {
                this.LJ = list;
            }
            if ((i & 32) == 0) {
                this.LJFF = CollectionsKt__CollectionsKt.emptyList();
            } else {
                this.LJFF = list2;
            }
        }
    }

    @Serializable
    public static final class PlaySetting {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final String LIZIZ;

        public static final class Companion {
            public final KSerializer<PlaySetting> serializer() {
                return C372780Ecj.LIZ;
            }
        }

        public PlaySetting() {
            this.LIZ = "";
            this.LIZIZ = "";
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public PlaySetting(int i, String str, String str2) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C372780Ecj.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = "";
            } else {
                this.LIZ = str;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = "";
            } else {
                this.LIZIZ = str2;
            }
        }
    }

    public static final class Companion {
        public final KSerializer<StreamUrl> serializer() {
            return C372770Eci.LIZ;
        }
    }

    public StreamUrl() {
        this.LIZJ = "";
        this.LJ = "";
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
        this.LJI = "";
        this.LJII = MapsKt__MapsKt.emptyMap();
        this.LJIIIIZZ = MapsKt__MapsKt.emptyMap();
        this.LJIIIZ = MapsKt__MapsKt.emptyMap();
        this.LJIIJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJJI = "";
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIILLIIL = MapsKt__MapsKt.emptyMap();
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJJ = new KSerializer[]{null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, new LinkedHashMapSerializer(stringSerializer, stringSerializer), new LinkedHashMapSerializer(stringSerializer, stringSerializer), new LinkedHashMapSerializer(stringSerializer, stringSerializer), new ArrayListSerializer(stringSerializer), null, null, null, null, null, new LinkedHashMapSerializer(stringSerializer, C371900EbJ.LIZ), null, null, null, null, null, null};
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public StreamUrl(int i, OpenStreamUrlEncrypt openStreamUrlEncrypt, long j, String str, int i2, String str2, List list, String str3, Map map, Map map2, Map map3, List list2, String str4, int i3, String str5, String str6, LiveCoreSDKData liveCoreSDKData, Map map4, PlaySetting playSetting, int i4, int i5, StreamUrlExtra streamUrlExtra, String str7, String str8) {
        List list3 = list;
        Map map5 = map2;
        Map map6 = map;
        Map map7 = map4;
        List list4 = list2;
        Map map8 = map3;
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372770Eci.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = openStreamUrlEncrypt;
        }
        this.LIZIZ = (i & 2) == 0 ? 0L : j;
        if ((i & 4) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = "";
        } else {
            this.LJ = str2;
        }
        this.LJFF = (i & 32) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list3;
        if ((i & 64) == 0) {
            this.LJI = "";
        } else {
            this.LJI = str3;
        }
        this.LJII = (i & 128) == 0 ? MapsKt__MapsKt.emptyMap() : map6;
        this.LJIIIIZZ = (i & 256) == 0 ? MapsKt__MapsKt.emptyMap() : map5;
        this.LJIIIZ = (i & 512) == 0 ? MapsKt__MapsKt.emptyMap() : map8;
        this.LJIIJ = (i & 1024) == 0 ? CollectionsKt__CollectionsKt.emptyList() : list4;
        if ((i & 2048) == 0) {
            this.LJIIJJI = "";
        } else {
            this.LJIIJJI = str4;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = 0;
        } else {
            this.LJIIL = i3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = "";
        } else {
            this.LJIILIIL = str5;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = "";
        } else {
            this.LJIILJJIL = str6;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = liveCoreSDKData;
        }
        this.LJIILLIIL = (65536 & i) == 0 ? MapsKt__MapsKt.emptyMap() : map7;
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = playSetting;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = 0;
        } else {
            this.LJIJ = i4;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = 0;
        } else {
            this.LJIJI = i5;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = streamUrlExtra;
        }
        if ((2097152 & i) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str7;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str8;
        }
    }
}

package com.bytedance.kmp.live.bean.base;

import X.C371830EbC;
import X.C371840EbD;
import X.C371850EbE;
import X.C371860EbF;
import X.C371880EbH;
import X.C371900EbJ;
import X.C371910EbK;
import X.C371920EbL;
import java.util.ArrayList;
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
public final class LiveCoreSDKData {
    public static final Companion Companion = new Companion();
    public final PullData LIZ;
    public final PushData LIZIZ;
    public final String LIZJ;

    @Serializable
    public static final class Display {
        public static final Companion Companion = new Companion();
        public final int LIZ;
        public final int LIZIZ;

        public static final class Companion {
            public final KSerializer<Display> serializer() {
                return C371880EbH.LIZ;
            }
        }

        public Display() {
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public Display(int i, int i2, int i3) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371880EbH.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0;
            } else {
                this.LIZ = i2;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = 0;
            } else {
                this.LIZIZ = i3;
            }
        }
    }

    @Serializable
    public static final class Options {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(C371920EbL.LIZ), null};
        public final Quality LIZ;
        public final List<Quality> LIZIZ;
        public final boolean LIZJ;

        public static final class Companion {
            public final KSerializer<Options> serializer() {
                return C371910EbK.LIZ;
            }
        }

        public Options() {
            this.LIZ = new Quality();
            this.LIZIZ = new ArrayList();
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public Options(int i, Quality quality, List list, boolean z) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371910EbK.LIZIZ);
            }
            this.LIZ = (i & 1) == 0 ? new Quality() : quality;
            if ((i & 2) == 0) {
                this.LIZIZ = new ArrayList();
            } else {
                this.LIZIZ = list;
            }
            if ((i & 4) == 0) {
                this.LIZJ = false;
            } else {
                this.LIZJ = z;
            }
        }
    }

    @Serializable
    public static final class PlayInfo {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final String LIZIZ;

        public static final class Companion {
            public final KSerializer<PlayInfo> serializer() {
                return C371860EbF.LIZ;
            }
        }

        public PlayInfo() {
            this.LIZ = "";
            this.LIZIZ = "";
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public PlayInfo(int i, String str, String str2) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371860EbF.LIZIZ);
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

    @Serializable
    public static final class PullData {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LJIIIZ;
        public final int LIZ;
        public final Options LIZIZ;
        public final String LIZJ;
        public final Map<String, String> LIZLLL;
        public final int LJ;
        public final List<PlayInfo> LJFF;
        public final List<PlayInfo> LJI;
        public final String LJII;
        public final Display LJIIIIZZ;

        public static final class Companion {
            public final KSerializer<PullData> serializer() {
                return C371900EbJ.LIZ;
            }
        }

        static {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            C371860EbF c371860EbF = C371860EbF.LIZ;
            LJIIIZ = new KSerializer[]{null, null, null, new LinkedHashMapSerializer(stringSerializer, stringSerializer), null, new ArrayListSerializer(c371860EbF), new ArrayListSerializer(c371860EbF), null, null};
        }

        public PullData() {
            this.LIZIZ = new Options();
            this.LIZJ = "";
            this.LIZLLL = MapsKt__MapsKt.emptyMap();
            this.LJFF = CollectionsKt__CollectionsKt.emptyList();
            this.LJI = CollectionsKt__CollectionsKt.emptyList();
            this.LJII = "";
            this.LJIIIIZZ = new Display();
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public PullData(int i, int i2, Options options, String str, Map map, int i3, List list, List list2, String str2, Display display) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371900EbJ.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0;
            } else {
                this.LIZ = i2;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = new Options();
            } else {
                this.LIZIZ = options;
            }
            if ((i & 4) == 0) {
                this.LIZJ = "";
            } else {
                this.LIZJ = str;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = MapsKt__MapsKt.emptyMap();
            } else {
                this.LIZLLL = map;
            }
            if ((i & 16) == 0) {
                this.LJ = 0;
            } else {
                this.LJ = i3;
            }
            if ((i & 32) == 0) {
                this.LJFF = CollectionsKt__CollectionsKt.emptyList();
            } else {
                this.LJFF = list;
            }
            if ((i & 64) == 0) {
                this.LJI = CollectionsKt__CollectionsKt.emptyList();
            } else {
                this.LJI = list2;
            }
            if ((i & 128) == 0) {
                this.LJII = "";
            } else {
                this.LJII = str2;
            }
            if ((i & 256) == 0) {
                this.LJIIIIZZ = new Display();
            } else {
                this.LJIIIIZZ = display;
            }
        }
    }

    @Serializable
    public static final class PushData {
        public static final Companion Companion = new Companion();
        public static final KSerializer<Object>[] LIZLLL = {null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, C371840EbD.LIZ), null};
        public final int LIZ;
        public final Map<String, ResolutionParams> LIZIZ;
        public final boolean LIZJ;

        public static final class Companion {
            public final KSerializer<PushData> serializer() {
                return C371830EbC.LIZ;
            }
        }

        public PushData() {
            this.LIZIZ = MapsKt__MapsKt.emptyMap();
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public PushData(int i, int i2, Map map, boolean z) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371830EbC.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0;
            } else {
                this.LIZ = i2;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = MapsKt__MapsKt.emptyMap();
            } else {
                this.LIZIZ = map;
            }
            if ((i & 4) == 0) {
                this.LIZJ = false;
            } else {
                this.LIZJ = z;
            }
        }
    }

    @Serializable
    public static final class Quality {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final String LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final String LJ;
        public final String LJFF;
        public final String LJI;
        public final int LJII;
        public final boolean LJIIIIZZ;

        public static final class Companion {
            public final KSerializer<Quality> serializer() {
                return C371920EbL.LIZ;
            }
        }

        public Quality() {
            this.LIZ = "";
            this.LIZIZ = "";
            this.LJ = "";
            this.LJFF = "";
            this.LJI = "";
            this.LJIIIIZZ = true;
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public Quality(int i, String str, String str2, int i2, int i3, String str3, String str4, String str5, int i4, boolean z) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371920EbL.LIZIZ);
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
            if ((i & 4) == 0) {
                this.LIZJ = 0;
            } else {
                this.LIZJ = i2;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = 0;
            } else {
                this.LIZLLL = i3;
            }
            if ((i & 16) == 0) {
                this.LJ = "";
            } else {
                this.LJ = str3;
            }
            if ((i & 32) == 0) {
                this.LJFF = "";
            } else {
                this.LJFF = str4;
            }
            if ((i & 64) == 0) {
                this.LJI = "";
            } else {
                this.LJI = str5;
            }
            if ((i & 128) == 0) {
                this.LJII = 0;
            } else {
                this.LJII = i4;
            }
            if ((i & 256) == 0) {
                this.LJIIIIZZ = true;
            } else {
                this.LJIIIIZZ = z;
            }
        }
    }

    @Serializable
    public static final class ResolutionParams {
        public static final Companion Companion = new Companion();
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public final int LJFF;
        public final int LJI;

        public static final class Companion {
            public final KSerializer<ResolutionParams> serializer() {
                return C371840EbD.LIZ;
            }
        }

        public ResolutionParams() {
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public ResolutionParams(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (0 != 0) {
                PluginExceptionsKt.throwMissingFieldException(i, 0, C371840EbD.LIZIZ);
            }
            if ((i & 1) == 0) {
                this.LIZ = 0;
            } else {
                this.LIZ = i2;
            }
            if ((i & 2) == 0) {
                this.LIZIZ = 0;
            } else {
                this.LIZIZ = i3;
            }
            if ((i & 4) == 0) {
                this.LIZJ = 0;
            } else {
                this.LIZJ = i4;
            }
            if ((i & 8) == 0) {
                this.LIZLLL = 0;
            } else {
                this.LIZLLL = i5;
            }
            if ((i & 16) == 0) {
                this.LJ = 0;
            } else {
                this.LJ = i6;
            }
            if ((i & 32) == 0) {
                this.LJFF = 0;
            } else {
                this.LJFF = i7;
            }
            if ((i & 64) == 0) {
                this.LJI = 0;
            } else {
                this.LJI = i8;
            }
        }
    }

    public static final class Companion {
        public final KSerializer<LiveCoreSDKData> serializer() {
            return C371850EbE.LIZ;
        }
    }

    public LiveCoreSDKData() {
        this.LIZJ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveCoreSDKData(int i, PullData pullData, PushData pushData, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C371850EbE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = pullData;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = pushData;
        }
        if ((i & 4) == 0) {
            this.LIZJ = "";
        } else {
            this.LIZJ = str;
        }
    }
}

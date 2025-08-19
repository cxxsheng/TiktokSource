package com.ss.ttvideoengine.source.strategy;

import X.C470290IPo;
import X.C470300IPp;
import X.C470320IPr;
import X.C470330IPs;
import X.InterfaceC470380IPx;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.source.Source;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class CodecStrategy {
    public static final List<Dimension> LIZ;
    public static final List<Dimension> LIZIZ;
    public static final List<Dimension> LIZJ;

    static {
        Dimension dimension = Dimension.BYTEVC2_SOFTWARE;
        Dimension dimension2 = Dimension.BYTEVC1_HARDWARE;
        Dimension dimension3 = Dimension.BYTEVC1_SOFTWARE;
        Dimension dimension4 = Dimension.H264_HARDWARE;
        Dimension dimension5 = Dimension.H264_SOFTWARE;
        LIZ = Collections.unmodifiableList(Arrays.asList(dimension, dimension2, dimension3, dimension4, dimension5));
        LIZIZ = Collections.unmodifiableList(Arrays.asList(dimension2, dimension4, dimension, dimension3, dimension5));
        LIZJ = Collections.unmodifiableList(Arrays.asList(dimension5, dimension4, dimension3, dimension2, dimension));
    }

    public static List<Dimension> LIZJ(InterfaceC470380IPx interfaceC470380IPx, List<Dimension> list) {
        List listUnmodifiableList = null;
        if (interfaceC470380IPx.type() == Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE) {
            listUnmodifiableList = Collections.unmodifiableList(null);
        }
        ArrayList arrayList = new ArrayList();
        for (Dimension dimension : list) {
            int[] iArr = C470300IPp.LIZ;
            int i = iArr[dimension.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                int i2 = iArr[dimension.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 != 3 && i2 != 4 && i2 != 5) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("unsupported dimension! ");
                                            sb.append(dimension);
                                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                        }
                                    } else {
                                        throw new UnsupportedOperationException("tob only");
                                    }
                                }
                                if (listUnmodifiableList == null || listUnmodifiableList.contains(dimension.encodeType)) {
                                    arrayList.add(dimension);
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("unsupported dimension! ");
                                sb2.append(dimension);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                            }
                        } else {
                            throw new UnsupportedOperationException("tob only");
                        }
                    } else {
                        throw new UnsupportedOperationException("tob only");
                    }
                } else {
                    throw new UnsupportedOperationException("tob only");
                }
            } else {
                throw new UnsupportedOperationException("tob only");
            }
        }
        return arrayList;
    }

    public static void LIZ(C470330IPs c470330IPs, List list, List list2) {
        if (Collections.unmodifiableList(null).isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Dimension dimension = (Dimension) it.next();
            if (list2 != null) {
                if (!((ArrayList) list2).contains(dimension)) {
                    throw null;
                }
            } else {
                throw null;
            }
        }
    }

    public static C470290IPo LIZIZ(C470320IPr c470320IPr, List<Dimension> list, List<Dimension> list2) {
        for (Dimension dimension : list) {
            if (list2 == null || !((ArrayList) list2).contains(dimension)) {
                return new C470290IPo(c470320IPr, dimension);
            }
        }
        return null;
    }

    public enum Dimension {
        BYTEVC1_HARDWARE(1, "bytevc1"),
        BYTEVC1_SOFTWARE(0, "bytevc1"),
        BYTEVC2_SOFTWARE(0, "bytevc2"),
        H264_HARDWARE(1, "h264"),
        H264_SOFTWARE(0, "h264");

        public final int decoder;
        public final String encodeType;

        Dimension(int i, String str) {
            this.decoder = i;
            this.encodeType = str;
        }
    }
}

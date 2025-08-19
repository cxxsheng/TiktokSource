package com.ss.android.ugc.aweme.search.ai.card.text.model;

import X.C1200500hEj;
import X.C1205890hNQ;
import X.C1209150hSg;
import X.C1209290hSu;
import X.C1209370hT2;
import X.C1209390hT4;
import X.C1209430hT8;
import X.C1209440hT9;
import X.C1209460hTB;
import X.C1209470hTC;
import X.C1209480hTD;
import X.C1209490hTE;
import X.C1209540hTJ;
import X.C409240FuR;
import X.C412750G0g;
import X.InterfaceC1209450hTA;
import X.InterfaceC1209570hTM;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class CachedStreamContent implements InterfaceC1209570hTM {
    public final C1209290hSu LIZ;
    public List<C1205890hNQ> LIZIZ;
    public final List<C1209490hTE> LIZJ;
    public final Map<String, Object> LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;
    public int LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public Function2<? super C1209480hTD, ? super Integer, Unit> LJIIJJI;

    @Override // X.InterfaceC1209570hTM
    public final C1209290hSu LIZJ() {
        return this.LIZ;
    }

    public final String LJ() {
        return LJI(this.LJFF.length());
    }

    @Override // X.InterfaceC1209570hTM
    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LIZLLL).get(key);
    }

    public CachedStreamContent(C1209290hSu model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = "";
        this.LJII = -1;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
    }

    public final void LJIIIIZZ(String suffix) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        String str = this.LJIIIIZZ;
        if (Intrinsics.areEqual(suffix, str)) {
            return;
        }
        this.LJIIIIZZ = suffix;
        if (!this.LJIIJ) {
            if (str.length() > 0) {
                this.LJIIIZ = StringsKt__StringsKt.removeSuffix(this.LJIIIZ, (CharSequence) this.LJIIIIZZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIIIZ);
            sb.append(suffix);
            this.LJIIIZ = StringBuilderCache.release(sb);
        }
    }

    public static String LJFF(CachedStreamContent cachedStreamContent) {
        Integer numValueOf;
        List<C1205890hNQ> list = cachedStreamContent.LIZIZ;
        if (list != null && cachedStreamContent.LJ < list.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StreamContent: handled=");
            sb.append(cachedStreamContent.LJ);
            sb.append(" all=");
            List<C1205890hNQ> list2 = cachedStreamContent.LIZIZ;
            if (list2 != null) {
                numValueOf = Integer.valueOf(list2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            cachedStreamContent.LJII(list);
        }
        String str = cachedStreamContent.LJFF;
        int length = str.length();
        int i = cachedStreamContent.LJII;
        if (i >= 0 && i < length) {
            String strSubstring = cachedStreamContent.LJFF.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    public final void LJII(List<C1205890hNQ> streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        if (streamData == this.LIZIZ) {
            if (streamData.size() == this.LJ) {
                return;
            }
            if (streamData.size() > this.LJ) {
                LIZLLL(streamData, this.LJ, new StringBuilder(this.LJFF));
            }
        } else {
            this.LJII = -1;
            ((ArrayList) this.LIZJ).clear();
            this.LJIIIIZZ = "";
            this.LIZIZ = streamData;
            LIZLLL(streamData, 0, new StringBuilder());
        }
        this.LJIIJ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI(int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent.LJI(int):java.lang.String");
    }

    @Override // X.InterfaceC1209570hTM
    public final void LIZIZ(Object data, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL.put(key, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(List<C1205890hNQ> list, int i, StringBuilder sb) {
        C1209460hTB c1209460hTB;
        C409240FuR c409240FuR;
        Integer numLIZIZ;
        List<C1209430hT8> listLJ;
        List<C1209390hT4> listLJII;
        Object next;
        C1209460hTB c1209460hTB2;
        String strLIZ;
        C1209460hTB c1209460hTB3;
        C409240FuR c409240FuR2;
        List<C1209370hT2> listLIZIZ;
        Integer numLJ;
        String strLIZ2;
        final C1209440hT9 c1209440hT9LIZIZ;
        int size = list.size();
        while (i < size) {
            C1205890hNQ c1205890hNQ = list.get(i);
            C1209150hSg c1209150hSgLIZ = c1205890hNQ.LIZ();
            if (c1209150hSgLIZ != null && (listLIZIZ = c1209150hSgLIZ.LIZIZ()) != null) {
                for (C1209370hT2 c1209370hT2 : listLIZIZ) {
                    if (c1209370hT2 != null && (numLJ = c1209370hT2.LJ()) != null) {
                        if (numLJ.intValue() == 2) {
                            C412750G0g c412750G0gLIZLLL = c1209370hT2.LIZLLL();
                            if (c412750G0gLIZLLL == null || (strLIZ2 = c412750G0gLIZLLL.LIZ()) == null) {
                                strLIZ2 = "";
                            }
                            sb.append(strLIZ2);
                        } else if (numLJ.intValue() == 8) {
                            C409240FuR c409240FuRLIZJ = c1209370hT2.LIZJ();
                            if (c409240FuRLIZJ != null) {
                                Integer numLIZIZ2 = c409240FuRLIZJ.LIZIZ();
                                if (numLIZIZ2 != null) {
                                    numLIZIZ2.intValue();
                                    InterfaceC1209450hTA interfaceC1209450hTA = C1209470hTC.LIZ.get(Integer.valueOf(c409240FuRLIZJ.LIZIZ().intValue()));
                                    if (interfaceC1209450hTA != null) {
                                        C1209540hTJ c1209540hTJLJFF = interfaceC1209450hTA.LJFF(sb.length(), c409240FuRLIZJ, this);
                                        if (c1209540hTJLJFF != null) {
                                            ((ArrayList) this.LIZJ).add(c1209540hTJLJFF);
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("buildInsertTag null ");
                                            sb2.append(c409240FuRLIZJ.LIZ());
                                            C1200500hEj.LJ("StreamContent", StringBuilderCache.release(sb2), null);
                                        }
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("buildInsertTag ");
                                        sb3.append(c409240FuRLIZJ.LIZ());
                                        sb3.append(" 不支持的 富媒体类型: type=");
                                        sb3.append(c409240FuRLIZJ.LIZIZ());
                                        sb3.append(" in ");
                                        sb3.append(sb.length());
                                        C1200500hEj.LJ("StreamContent", StringBuilderCache.release(sb3), null);
                                    }
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("richMediaMeta ");
                                    sb4.append(c409240FuRLIZJ.LIZ());
                                    sb4.append(" mediaType is null");
                                    C1200500hEj.LJ("StreamContent", StringBuilderCache.release(sb4), null);
                                }
                            }
                        } else if (numLJ.intValue() == 13 && (c1209440hT9LIZIZ = c1209370hT2.LIZIZ()) != null) {
                            final int length = sb.length();
                            ((ArrayList) this.LIZJ).add(new C1209460hTB<C1209440hT9>(length, c1209440hT9LIZIZ) { // from class: X.0hTK
                                {
                                    Intrinsics.checkNotNullParameter(c1209440hT9LIZIZ, "placeholder");
                                }
                            });
                        }
                    }
                }
            }
            C1209150hSg c1209150hSgLIZ2 = c1205890hNQ.LIZ();
            if (c1209150hSgLIZ2 != null && (listLJII = c1209150hSgLIZ2.LJII()) != null) {
                for (C1209390hT4 c1209390hT4 : listLJII) {
                    if (c1209390hT4 != null && c1209390hT4.LIZJ() != null) {
                        Iterator it = ((ArrayList) this.LIZJ).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                C1209490hTE c1209490hTE = (C1209490hTE) next;
                                if ((c1209490hTE instanceof C1209540hTJ) && (c1209460hTB3 = (C1209460hTB) c1209490hTE) != null && (c409240FuR2 = (C409240FuR) c1209460hTB3.c) != null) {
                                    strLIZ = c409240FuR2.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                if (Intrinsics.areEqual(strLIZ, c1209390hT4.LIZJ())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1209490hTE c1209490hTE2 = (C1209490hTE) next;
                        boolean z = c1209490hTE2 instanceof C1209540hTJ;
                        if (z) {
                            C1209540hTJ c1209540hTJ = (C1209540hTJ) c1209490hTE2;
                            if (c1209540hTJ != null) {
                                c1209540hTJ.f = c1209390hT4;
                            }
                            if (z && (c1209460hTB2 = (C1209460hTB) c1209490hTE2) != null) {
                                c1209460hTB2.d = c1205890hNQ;
                            }
                        }
                    }
                }
            }
            C1209150hSg c1209150hSgLIZ3 = c1205890hNQ.LIZ();
            if (c1209150hSgLIZ3 != null && (listLJ = c1209150hSgLIZ3.LJ()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
                for (C1209430hT8 c1209430hT8 : listLJ) {
                    arrayList.add(new C1209480hTD(c1209430hT8.LJ() - 1, c1209430hT8.LIZLLL(), c1209430hT8));
                }
                ((ArrayList) this.LIZJ).addAll(arrayList);
            }
            ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(c1205890hNQ, 235);
            Collection<InterfaceC1209450hTA> collectionValues = C1209470hTC.LIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collectionValues) {
                if (((Boolean) aLambdaS910S0100000_26.invoke(obj)).booleanValue()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1209450hTA interfaceC1209450hTA2 = (InterfaceC1209450hTA) it2.next();
                Iterator it3 = ((ArrayList) this.LIZJ).iterator();
                while (it3.hasNext()) {
                    C1209490hTE c1209490hTE3 = (C1209490hTE) it3.next();
                    if ((c1209490hTE3 instanceof C1209540hTJ) && (c1209460hTB = (C1209460hTB) c1209490hTE3) != null && (c409240FuR = (C409240FuR) c1209460hTB.c) != null && (numLIZIZ = c409240FuR.LIZIZ()) != null && ArraysKt___ArraysKt.contains(interfaceC1209450hTA2.getMediaTypes(), numLIZIZ.intValue())) {
                        interfaceC1209450hTA2.LJ(c1205890hNQ, (C1209540hTJ) c1209490hTE3, this);
                    }
                }
            }
            i++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJFF = string;
        this.LJ = list.size();
    }
}

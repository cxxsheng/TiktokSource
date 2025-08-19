package com.bytedance.timon.log.codec_v2;

import X.C1249500iVl;
import X.C1249540iVp;
import X.C1249640iVz;
import X.C1296300jjF;
import X.C1296310jjG;
import X.C1296330jjI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.log.codec_v2.PageTrace;
import com.bytedance.timon.log.codec_v2.PermissionChange;
import com.bytedance.timon.log.codec_v2.Tag;
import com.bytedance.timon.log.codec_v2.TagPacket;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes21.dex */
public final class TagPacket {
    public static TagBody LIZJ;
    public static int LIZLLL;
    public static Primer LJ;
    public static AppModeUpdate LJFF;
    public static C1296310jjG LJI;
    public static PageTrace LJII;
    public static final C1296300jjF LIZ = new C1296300jjF((ByteBuffer) null, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(293));
    public static final Map<String, AppPermission> LJIIIIZZ = new LinkedHashMap();

    public static LinkedList LIZ() {
        LinkedList linkedList = new LinkedList();
        Primer primer = LJ;
        if (primer != null) {
            linkedList.add(primer);
        }
        AppModeUpdate appModeUpdate = LJFF;
        if (appModeUpdate != null) {
            linkedList.add(appModeUpdate);
        }
        PageTrace pageTrace = LJII;
        if (pageTrace != null) {
            linkedList.add(pageTrace);
        }
        C1296310jjG c1296310jjG = LJI;
        if (c1296310jjG != null) {
            linkedList.add(c1296310jjG);
        }
        Iterator it = ((LinkedHashMap) LJIIIIZZ).entrySet().iterator();
        while (it.hasNext()) {
            linkedList.add(((Map.Entry) it.next()).getValue());
        }
        return linkedList;
    }

    public static C1296300jjF LIZJ(TagBody tagBody, boolean z) {
        if (z) {
            LIZ.LIZ.clear();
        }
        if (tagBody.getTag() == Tag.ApiCall) {
            if (LIZJ == null) {
                LIZJ = tagBody;
            } else {
                C1249640iVz c1249640iVz = ApiCall.Companion;
                TagBody tagBody2 = LIZJ;
                c1249640iVz.getClass();
                if ((tagBody2 instanceof ApiCall) && (tagBody instanceof ApiCall)) {
                    ApiCall apiCall = (ApiCall) tagBody2;
                    ApiCall apiCall2 = (ApiCall) tagBody;
                    if (Math.abs(apiCall.getTimestamp() - apiCall2.getTimestamp()) <= 1000 && apiCall.isDowngrade() == apiCall2.isDowngrade() && apiCall.getApiId() == apiCall2.getApiId() && Intrinsics.areEqual(apiCall.getToken(), apiCall2.getToken()) && Intrinsics.areEqual(apiCall.getParams(), apiCall2.getParams()) && apiCall.getAppMode() == apiCall2.getAppMode() && apiCall.getTraceType() == apiCall2.getTraceType() && Arrays.equals(apiCall.getTraceValues(), apiCall2.getTraceValues())) {
                        LIZLLL++;
                        return null;
                    }
                }
                LIZLLL = 0;
                TagBody tagBody3 = LIZJ;
                if (tagBody3 != null) {
                    LIZJ(new ApiGroup(LIZLLL, tagBody3), false);
                }
                LIZJ = null;
            }
        } else if (LIZLLL > 0) {
            LIZLLL = 0;
            TagBody tagBody4 = LIZJ;
            if (tagBody4 != null) {
                LIZJ(new ApiGroup(LIZLLL, tagBody4), false);
            }
            LIZJ = null;
        }
        C1296300jjF c1296300jjF = LIZ;
        int iPosition = c1296300jjF.LIZ.position();
        short sOrdinal = (short) tagBody.getTag().ordinal();
        c1296300jjF.LIZ(2);
        c1296300jjF.LIZ.putShort(sOrdinal);
        c1296300jjF.LIZ(2);
        c1296300jjF.LIZ.putShort((short) 0);
        tagBody.pack(c1296300jjF);
        int iPosition2 = c1296300jjF.LIZ.position();
        int i = (iPosition2 - iPosition) - 4;
        if (i > 32767) {
            return null;
        }
        c1296300jjF.LIZ.position(iPosition + 2);
        c1296300jjF.LIZ(2);
        c1296300jjF.LIZ.putShort((short) i);
        c1296300jjF.LIZ.position(iPosition2);
        if (tagBody.getTag() == Tag.AppLaunch) {
            LIZJ(new Primer(((Number) LIZIZ.getValue()).longValue()), false);
        }
        if (Random.Default.nextDouble(0.0d, 500.0d) <= 1.0d) {
            final int i2 = 234234234;
            LIZJ(new TagBody(i2) { // from class: X.0jjH
                @Override // com.bytedance.timon.log.codec_v2.TagBody
                public final Tag getTag() {
                    return Tag.CRC;
                }

                @Override // com.bytedance.timon.log.codec_v2.TagBody
                public final int length() {
                    return C1250410iXE.LIZ(this);
                }

                @Override // com.bytedance.timon.log.codec_v2.TagBody
                public final void pack(C1296300jjF c1296300jjF2) {
                    C1296300jjF c1296300jjF3 = TagPacket.LIZ;
                    c1296300jjF2.LJI(234234234);
                }
            }, false);
        }
        return c1296300jjF;
    }

    public static List LIZIZ(int i, C1249500iVl c1249500iVl, int i2) {
        short s;
        short s2;
        boolean z;
        boolean z2;
        int iIndexOf;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        C1249540iVp c1249540iVp = new C1249540iVp(null, null, linkedList2, 23);
        while (i > 4) {
            ByteBuffer byteBuffer = c1249500iVl.LIZJ;
            if (byteBuffer != null) {
                s = byteBuffer.getShort();
            } else {
                s = 0;
            }
            ByteBuffer byteBuffer2 = c1249500iVl.LIZJ;
            if (byteBuffer2 != null) {
                s2 = byteBuffer2.getShort();
            } else {
                s2 = 0;
            }
            int i3 = i - 4;
            if (i3 < s2) {
                break;
            }
            ByteBuffer byteBuffer3 = c1249500iVl.LIZJ;
            if (byteBuffer3 == null) {
                Intrinsics.throwNpe();
            }
            C1296300jjF c1296300jjF = new C1296300jjF(byteBuffer3, false);
            if (s == Tag.CRC.ordinal()) {
                int iLIZIZ = c1296300jjF.LIZIZ();
                if (iLIZIZ != 234234234) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CRC(");
                    sb.append(iLIZIZ);
                    sb.append(") check failed, drop the dirty message");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            } else if (s == Tag.Primer.ordinal()) {
                Primer.Companion.getClass();
                Primer primer = new Primer(c1296300jjF.LIZ.getLong());
                linkedList2.add(primer);
                LJ = primer;
            } else {
                if (s == Tag.Page.ordinal()) {
                    PageTrace.Companion.getClass();
                    int iLIZIZ2 = c1296300jjF.LIZIZ();
                    String strLIZJ = c1296300jjF.LIZJ();
                    byte b = c1296300jjF.LIZ.get();
                    for (PageTrace.Lifecycle lifecycle : PageTrace.Lifecycle.values()) {
                        if (lifecycle.ordinal() == b) {
                            PageTrace pageTrace = new PageTrace(iLIZIZ2, strLIZJ, lifecycle);
                            linkedList2.add(pageTrace);
                            LJII = pageTrace;
                        }
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                }
                if (s == Tag.AppModeChange.ordinal()) {
                    AppModeUpdate.Companion.getClass();
                    AppModeUpdate appModeUpdate = new AppModeUpdate(c1296300jjF.LIZIZ(), c1296300jjF.LIZ.get());
                    linkedList2.add(appModeUpdate);
                    LJFF = appModeUpdate;
                } else if (s == Tag.AppPermission.ordinal()) {
                    AppPermission.Companion.getClass();
                    String strLIZJ2 = c1296300jjF.LIZJ();
                    int i4 = c1296300jjF.LIZ.getShort();
                    String[] strArr = new String[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        strArr[i5] = "";
                    }
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < i4) {
                        strArr[i7] = c1296300jjF.LIZJ();
                        i6++;
                        i7++;
                    }
                    byte[] bArr = new byte[c1296300jjF.LIZ.getShort()];
                    c1296300jjF.LIZ.get(bArr);
                    AppPermission appPermission = new AppPermission(strLIZJ2, strArr, bArr);
                    linkedList2.add(appPermission);
                    LJIIIIZZ.put(appPermission.getPermission(), appPermission);
                } else if (s == Tag.PermissionStatus.ordinal()) {
                    byte[] bArr2 = new byte[c1296300jjF.LIZ.getShort()];
                    c1296300jjF.LIZ.get(bArr2);
                    C1296310jjG c1296310jjG = new C1296310jjG(bArr2);
                    linkedList2.add(c1296310jjG);
                    LJI = c1296310jjG;
                } else {
                    if (s == Tag.PermissionChange.ordinal()) {
                        PermissionChange.Companion.getClass();
                        String strLIZJ3 = c1296300jjF.LIZJ();
                        if (c1296300jjF.LIZ.get() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        byte b2 = c1296300jjF.LIZ.get();
                        for (PermissionChange.Type type : PermissionChange.Type.values()) {
                            if (type.ordinal() == b2) {
                                PermissionChange permissionChange = new PermissionChange(strLIZJ3, z2, type, c1296300jjF.LIZJ());
                                linkedList2.add(permissionChange);
                                int i8 = C1296330jjI.LIZ[permissionChange.getType().ordinal()];
                                if (i8 != 1) {
                                    if (i8 == 2) {
                                        AppPermission appPermission2 = (AppPermission) ((LinkedHashMap) LJIIIIZZ).get(permissionChange.getPermission());
                                        if (appPermission2 != null && (iIndexOf = ArraysKt___ArraysKt.indexOf(appPermission2.getScene(), permissionChange.getScene())) != -1) {
                                            appPermission2.getValues()[iIndexOf] = permissionChange.getGranted();
                                        }
                                    }
                                } else {
                                    C1296310jjG c1296310jjG2 = LJI;
                                    if (c1296310jjG2 != null) {
                                        String permission = permissionChange.getPermission();
                                        byte granted = permissionChange.getGranted();
                                        int iIndexOf2 = ArraysKt___ArraysKt.indexOf(C1296310jjG.LIZIZ, permission);
                                        if (iIndexOf2 != -1) {
                                            c1296310jjG2.LIZ[iIndexOf2] = granted;
                                        }
                                    }
                                }
                            }
                        }
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    if (s == Tag.ApiCall.ordinal()) {
                        ApiCall.Companion.getClass();
                        linkedList2.add(C1249640iVz.LIZ(c1296300jjF));
                    } else if (s == Tag.ApiGroup.ordinal()) {
                        ApiGroup.Companion.getClass();
                        int iLIZIZ3 = c1296300jjF.LIZIZ();
                        ApiCall.Companion.getClass();
                        linkedList2.add(new ApiGroup(iLIZIZ3, C1249640iVz.LIZ(c1296300jjF)));
                    } else if (s == Tag.AppLaunch.ordinal()) {
                        AppLaunch.Companion.getClass();
                        linkedList2.add(new AppLaunch(c1296300jjF.LIZ.getLong()));
                    } else if (s == Tag.Shield.ordinal()) {
                        Shield.Companion.getClass();
                        int iLIZIZ4 = c1296300jjF.LIZIZ();
                        int iLIZIZ5 = c1296300jjF.LIZIZ();
                        int iLIZIZ6 = c1296300jjF.LIZIZ();
                        if (c1296300jjF.LIZ.get() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        linkedList2.add(new Shield(iLIZIZ4, iLIZIZ5, iLIZIZ6, z));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unknown tag(");
                        sb2.append((int) s);
                        sb2.append(')');
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                }
            }
            i = i3 - s2;
            if (linkedList2.size() >= i2) {
                linkedList.add(c1249540iVp);
                linkedList2 = new LinkedList();
                Primer primer2 = LJ;
                if (primer2 != null) {
                    linkedList2.add(primer2);
                }
                AppModeUpdate appModeUpdate2 = LJFF;
                if (appModeUpdate2 != null) {
                    linkedList2.add(appModeUpdate2);
                }
                PageTrace pageTrace2 = LJII;
                if (pageTrace2 != null) {
                    linkedList2.add(pageTrace2);
                }
                C1296310jjG c1296310jjG3 = LJI;
                if (c1296310jjG3 != null) {
                    linkedList2.add(c1296310jjG3);
                }
                Iterator it = ((LinkedHashMap) LJIIIIZZ).entrySet().iterator();
                while (it.hasNext()) {
                    linkedList2.add(((Map.Entry) it.next()).getValue());
                }
                c1249540iVp = new C1249540iVp(null, null, linkedList2, 23);
            }
        }
        linkedList.add(c1249540iVp);
        return linkedList;
    }
}

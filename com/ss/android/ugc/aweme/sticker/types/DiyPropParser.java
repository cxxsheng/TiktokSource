package com.ss.android.ugc.aweme.sticker.types;

import X.AbstractC699680RPv;
import X.C0RQX;
import X.C1339120kqJ;
import X.C1FDL;
import X.C1FDM;
import X.C1FDO;
import X.C1FDX;
import X.C1FDY;
import X.C1FDZ;
import X.C1FE2;
import X.C1FE4;
import X.C1G59;
import X.C2307141FCj;
import X.C2307341FDd;
import X.C2307561FDz;
import X.C699860RQn;
import Y.ARunnableS43S0400000_50;
import android.graphics.Bitmap;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMoreAutoCutting;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMoreMaxSize;
import com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationTextInputUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUpdateType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DiyPropParser {
    public static Pair<String, ? extends C2307341FDd> LIZ;
    public static WeakReference<IRecorder> LIZIZ;
    public static final DiyPropParser$effectBridge$1 LIZJ = new DiyPropParser$effectBridge$1();

    public static boolean LIZ(String str) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_TextInput)) != null) {
            C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
            if ((c1fdz instanceof C1FDY) && c1fdz != null && c1fdz.LIZ != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        EffectSdkInfo effectSdkInfoLJIIJ = LJIIJ(str, true);
        if (effectSdkInfoLJIIJ == null) {
            return false;
        }
        if (effectSdkInfoLJIIJ.LIZ || effectSdkInfoLJIIJ.LJFF) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Effect effect) {
        if (C0RQX.LJIJI(effect) && !C699860RQn.LJIILIIL(effect, "is_answer_question")) {
            return true;
        }
        return false;
    }

    public static void LJIILIIL(String str) {
        C1FDZ<?, ?>[] c1fdzArr;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArr = c2307341FDdLJIIIZ.LIZLLL) != null) {
            for (C1FDZ<?, ?> c1fdz : c1fdzArr) {
                c1fdz.LIZLLL();
            }
        }
    }

    public static List LJ(String str) {
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map = c2307341FDdLJIIIZ.LJ;
        if (map != null) {
            Object[] objArr = map.get(UIAnnotationChangedType.UIAnnotationChangedType_Text);
            if (objArr != null && objArr.length > 0 && objArr != null) {
                for (Object obj : objArr) {
                    if ((obj instanceof String) && obj != null) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static List LJFF(String str) {
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map = c2307341FDdLJIIIZ.LJ;
        if (map != null) {
            Object[] objArr = map.get(UIAnnotationChangedType.UIAnnotationChangedType_Video);
            if (objArr != null && objArr.length != 0) {
                for (Object obj : objArr) {
                    if ((obj instanceof String) && obj != null) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    public static int[] LJI(String str) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        T t2;
        T t3;
        UIAnnotationAssetUIMoreAutoCutting autoCutting;
        T t4;
        UIAnnotationAssetUIMoreAutoCutting autoCutting2;
        T t5;
        UIAnnotationAssetUIMoreAutoCutting autoCutting3;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ == null || (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) == null) {
            return null;
        }
        C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
        if (!(c1fdz instanceof C1FDX) || c1fdz == null) {
            return null;
        }
        T t6 = c1fdz.LIZ;
        if ((t6 != 0 && (t5 = t6.LIZ) != 0 && (autoCutting3 = ((UIAnnotationAssetUIMore) t5).getAutoCutting()) != null && !autoCutting3.getEnabled()) || (t2 = c1fdz.LIZ) == 0 || (t3 = t2.LIZ) == 0 || (autoCutting = ((UIAnnotationAssetUIMore) t3).getAutoCutting()) == null) {
            return null;
        }
        int width = (int) autoCutting.getWidth();
        T t7 = c1fdz.LIZ;
        if (t7 == 0 || (t4 = t7.LIZ) == 0 || (autoCutting2 = ((UIAnnotationAssetUIMore) t4).getAutoCutting()) == null) {
            return null;
        }
        return new int[]{width, (int) autoCutting2.getHeight()};
    }

    public static int[] LJIIIIZZ(String str) {
        C1FDZ c1fdz;
        T t2;
        T t3;
        UIAnnotationAssetUIMoreMaxSize maxSize;
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
            c1fdz = (C1FDZ) ArraysKt___ArraysKt.firstOrNull(c1fdzArrLIZJ);
        } else {
            c1fdz = null;
        }
        if (!(c1fdz instanceof C1FDX) || c1fdz == null || (t2 = c1fdz.LIZ) == 0 || (t3 = t2.LIZ) == 0 || (maxSize = ((UIAnnotationAssetUIMore) t3).getMaxSize()) == null) {
            return null;
        }
        return new int[]{(int) maxSize.getWidth(), (int) maxSize.getHeight()};
    }

    public static C2307341FDd LJIIIZ(String str) {
        String first;
        if (str == null || !C1FE4.LIZ()) {
            return null;
        }
        Pair<String, ? extends C2307341FDd> pair = LIZ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, str)) {
            Pair<String, ? extends C2307341FDd> pair2 = LIZ;
            if (pair2 == null) {
                return null;
            }
            return pair2.getSecond();
        }
        C2307341FDd c2307341FDd = new C2307341FDd(str);
        UIAnnotationErrorCode uIAnnotationErrorCodeLJ = c2307341FDd.LJ();
        if (uIAnnotationErrorCodeLJ == UIAnnotationErrorCode.UIAnnotationErrorCode_None) {
            LIZ = new Pair<>(str, c2307341FDd);
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiyPropParser#getParse errorCode:");
        sb.append(uIAnnotationErrorCodeLJ);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        return c2307341FDd;
    }

    public static boolean LJIIJJI(String str) {
        int length;
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ == null) {
            return false;
        }
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map = c2307341FDdLJIIIZ.LJFF;
        if (map != null && (objArr4 = map.get(UIAnnotationChangedType.UIAnnotationChangedType_Sequence)) != null) {
            length = objArr4.length;
        } else {
            length = 0;
        }
        if (length > 0) {
            return true;
        }
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map2 = c2307341FDdLJIIIZ.LJFF;
        if (map2 != null && (objArr3 = map2.get(UIAnnotationChangedType.UIAnnotationChangedType_Texture)) != null && objArr3.length > 0) {
            return true;
        }
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map3 = c2307341FDdLJIIIZ.LJFF;
        if (map3 != null && (objArr2 = map3.get(UIAnnotationChangedType.UIAnnotationChangedType_Text)) != null && objArr2.length > 0) {
            return true;
        }
        c2307341FDdLJIIIZ.LIZIZ();
        Map<UIAnnotationChangedType, Object[]> map4 = c2307341FDdLJIIIZ.LJFF;
        if (map4 == null || (objArr = map4.get(UIAnnotationChangedType.UIAnnotationChangedType_Video)) == null || objArr.length == 0) {
            return false;
        }
        return true;
    }

    public static void LJIILJJIL(IRecorder recorder) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        WeakReference<IRecorder> weakReference = LIZIZ;
        IRecorder iRecorder = null;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<IRecorder> weakReference2 = LIZIZ;
            if (weakReference2 != null) {
                iRecorder = weakReference2.get();
            }
            if (Intrinsics.areEqual(iRecorder, recorder) && Intrinsics.areEqual(C1FDM.LIZ, LIZJ)) {
                return;
            }
        }
        LIZIZ = new WeakReference<>(recorder);
        DiyPropParser$effectBridge$1 diyPropParser$effectBridge$1 = LIZJ;
        if (C1FDM.LIZ != diyPropParser$effectBridge$1) {
            synchronized (C1FDM.class) {
                if (C1FDM.LIZ == diyPropParser$effectBridge$1) {
                    return;
                }
                C1FDM.LIZ = diyPropParser$effectBridge$1;
            }
        }
    }

    public static List LIZLLL(String str) {
        Object[] objArr;
        int length;
        Object[] objArr2;
        int length2;
        Object[] objArr3;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<UIAnnotationChangedType, Object[]> mapLIZ = c2307341FDdLJIIIZ.LJI;
        if (mapLIZ == null) {
            mapLIZ = c2307341FDdLJIIIZ.LIZ(new C1FDL());
            synchronized (c2307341FDdLJIIIZ) {
                Map<UIAnnotationChangedType, Object[]> map = c2307341FDdLJIIIZ.LJI;
                if (map == null) {
                    c2307341FDdLJIIIZ.LJI = mapLIZ;
                } else {
                    mapLIZ = map;
                }
            }
        }
        if (mapLIZ != null) {
            objArr = mapLIZ.get(UIAnnotationChangedType.UIAnnotationChangedType_Sequence);
        } else {
            objArr = null;
        }
        if (objArr != null) {
            length = objArr.length;
        } else {
            length = 0;
        }
        if (length > 0 && objArr != null) {
            for (Object obj : objArr) {
                if (obj instanceof String[]) {
                    objArr3 = (Object[]) obj;
                } else {
                    objArr3 = null;
                }
                if (objArr3 != null) {
                    arrayList.addAll(ArraysKt___ArraysJvmKt.asList(objArr3));
                }
            }
        }
        Map<UIAnnotationChangedType, Object[]> mapLIZLLL = c2307341FDdLJIIIZ.LIZLLL();
        if (mapLIZLLL != null) {
            objArr2 = mapLIZLLL.get(UIAnnotationChangedType.UIAnnotationChangedType_Texture);
        } else {
            objArr2 = null;
        }
        if (objArr2 != null) {
            length2 = objArr2.length;
        } else {
            length2 = 0;
        }
        if (length2 > 0 && objArr2 != null) {
            for (Object obj2 : objArr2) {
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public static EffectSdkInfo LJIIJ(String str, boolean z) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        T t2;
        UIAnnotationAssetType assetType;
        boolean z2;
        boolean z3;
        int minCount;
        int maxCount;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
            boolean z4 = false;
            C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
            if ((c1fdz instanceof C1FDX) && c1fdz != null && (t2 = c1fdz.LIZ) != 0) {
                Intrinsics.checkNotNull(t2);
                T t3 = t2.LIZ;
                if (t3 != 0) {
                    assetType = ((UIAnnotationAssetUIMore) t3).getAssetType();
                } else {
                    assetType = UIAnnotationAssetType.UIAnnotationAssetType_Unknown;
                }
                if (assetType == UIAnnotationAssetType.UIAnnotationAssetType_Video) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    T t4 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t4);
                    T t5 = t4.LIZ;
                    if (t5 != 0) {
                        minCount = ((UIAnnotationAssetUIMore) t5).getMinCount();
                    } else {
                        minCount = 1;
                    }
                    T t6 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t6);
                    T t7 = t6.LIZ;
                    if (t7 != 0) {
                        maxCount = ((UIAnnotationAssetUIMore) t7).getMaxCount();
                    } else {
                        maxCount = 1;
                    }
                    if (minCount == 1 && minCount == maxCount) {
                        maxCount = 1;
                        minCount = 1;
                        z3 = true;
                    } else {
                        if (maxCount >= minCount && minCount >= 1) {
                            z4 = true;
                        }
                        z3 = z4;
                    }
                } else {
                    z3 = false;
                    minCount = 0;
                    maxCount = 0;
                }
                return new EffectSdkInfo(z3, z4, minCount, maxCount, z2, 16);
            }
        }
        return null;
    }

    public static C2307141FCj LJII(Effect effect, String str, String str2) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        int maxCount;
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_TextInput)) != null) {
            C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
            if ((c1fdz instanceof C1FDY) && c1fdz != null) {
                T t2 = c1fdz.LIZ;
                C1FDO c1fdo = (C1FDO) t2;
                if (c1fdo != null) {
                    Intrinsics.checkNotNull(t2);
                    String strLIZ = c1fdo.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentValue(...)");
                    T t3 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t3);
                    T t4 = t3.LIZ;
                    if (t4 != 0) {
                        maxCount = ((UIAnnotationTextInputUIMore) t4).getMaxCount();
                    } else {
                        maxCount = 20;
                    }
                    return new C2307141FCj(strLIZ, maxCount, str, effect, str2);
                }
            }
        }
        return null;
    }

    public static void LJIIL(AbstractC699680RPv updateType, String str, final Bitmap[] images, Function0 function0, final Function0 function02) {
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        C1FDX c1fdx;
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        Intrinsics.checkNotNullParameter(images, "images");
        C2307341FDd c2307341FDdLJIIIZ = LJIIIZ(str);
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
            C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
            if ((c1fdz instanceof C1FDX) && (c1fdx = (C1FDX) c1fdz) != null) {
                if (function0 != null) {
                    function0.invoke();
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DiyPropParser#previewImages startTime:");
                sb.append(jCurrentTimeMillis);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                UIAnnotationUpdateType uIAnnotationUpdateType = updateType.LIZ;
                C1FE2 c1fe2 = new C1FE2() { // from class: X.0w9N
                    @Override // X.C1FE7
                    public final void onSuccess() {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        for (Bitmap bitmap : images) {
                            C540660L2f.LJI(bitmap);
                        }
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DiyPropParser#previewImages onSuccess:");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(" ms");
                        C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
                    }

                    @Override // X.C1FE1
                    public final void LIZ(UIAnnotationErrorCode uIAnnotationErrorCode) {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        for (Bitmap bitmap : images) {
                            C540660L2f.LJI(bitmap);
                        }
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DiyPropParser#previewImages errorCode:");
                        sb2.append(uIAnnotationErrorCode);
                        sb2.append(':');
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(" ms");
                        C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
                    }
                };
                C2307561FDz.LIZ();
                ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS43S0400000_50(c1fdx, images, uIAnnotationUpdateType, c1fe2, 0));
            }
        }
    }
}

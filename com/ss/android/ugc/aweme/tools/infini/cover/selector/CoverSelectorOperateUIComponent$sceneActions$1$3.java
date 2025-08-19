package com.ss.android.ugc.aweme.tools.infini.cover.selector;

import X.AbstractC767230TwU;
import X.C0U20;
import X.C1748690vUu;
import X.C739860StR;
import X.C762120ToF;
import X.C766170Tum;
import X.C766180Tun;
import X.C766190Tuo;
import X.InterfaceC766160Tul;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverSelectorOperateUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function4<Integer, Integer, Integer, Integer, Unit> {
    public CoverSelectorOperateUIComponent$sceneActions$1$3(Object obj) {
        super(4, obj, CoverSelectorOperateUIComponent.class, "triggerFrameExtract", "triggerFrameExtract(IIII)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        invoke(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$triggerFrameExtract$2] */
    public final void invoke(final int i, final int i2, final int i3, int i4) {
        int i5;
        int i6;
        final CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = (CoverSelectorOperateUIComponent) this.receiver;
        coverSelectorOperateUIComponent.getClass();
        final C766170Tum c766170Tum = new C766170Tum(i, i2, i4);
        long j = coverSelectorOperateUIComponent.f13252m;
        long[] jArr = new long[i4];
        if (i4 != 0) {
            long j2 = j / i4;
            for (int i7 = 0; i7 < i4; i7++) {
                jArr[i7] = i7 * j2;
            }
        }
        ArrayList arrayList = new ArrayList(i4);
        for (int i8 = 0; i8 < i4; i8++) {
            arrayList.add(Long.valueOf(jArr[i8]));
        }
        coverSelectorOperateUIComponent.setState(new ALambdaS902S0100000_18(c766170Tum, 517));
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        InterfaceC766160Tul interfaceC766160TulX0 = coverSelectorOperateUIComponent.x0();
        C762120ToF c762120ToF = coverSelectorOperateUIComponent.p;
        if (c762120ToF != null) {
            i5 = c762120ToF.LIZ;
            i6 = c762120ToF.LIZIZ;
        } else {
            i5 = i;
            i6 = i2;
        }
        interfaceC766160TulX0.LJFF(arrayList, i5, i6, new INLEListenerGetImage() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$triggerFrameExtract$2
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
            public final int LIZ(byte[] bArr, int i9, int i10, int i11, float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CoverSelectorOperateUIComponent triggerFrameExtract >>> w = ");
                sb.append(i10);
                sb.append(",h = ");
                sb.append(i11);
                sb.append(" , thread = ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                C739860StR.LIZ(StringBuilderCache.release(sb));
                if (bArr == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CoverSelectorOperateUIComponent triggerFrameExtract - onGetImageData: data is null for pts ");
                    sb2.append(i9);
                    C739860StR.LIZ(StringBuilderCache.release(sb2));
                    coverSelectorOperateUIComponent.x0().LIZLLL();
                    return -1;
                }
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                final C766170Tum c766170Tum2 = c766170Tum;
                final AtomicInteger atomicInteger2 = atomicInteger;
                final CoverSelectorOperateUIComponent coverSelectorOperateUIComponent2 = coverSelectorOperateUIComponent;
                final int i12 = i3;
                final int i13 = i;
                final int i14 = i2;
                ThreadExtensionKt.postOnUIThread(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent$triggerFrameExtract$2$onGetImageData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                        ViewParent parent;
                        ViewGroup viewGroup;
                        ArrayList arrayList2;
                        boolean z;
                        C766180Tun c766180Tun;
                        int size;
                        int iIntValue;
                        int i15;
                        List<RecommendCoverElementBean> coverList;
                        int i16;
                        ViewParent parent2;
                        ViewGroup viewGroup2;
                        SurfaceView surfaceViewLIZIZ;
                        SurfaceView surfaceViewLIZIZ2;
                        C766170Tum c766170Tum3 = c766170Tum2;
                        int i17 = atomicInteger2.get();
                        Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                        c766170Tum3.getClass();
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        Pair<Integer, Bitmap>[] pairArr = c766170Tum3.d;
                        Integer numValueOf = Integer.valueOf(i17);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        int i18 = c766170Tum3.a;
                        int i19 = c766170Tum3.b;
                        int i20 = i19 * width;
                        int i21 = i18 * height;
                        if (i20 < i21) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, (int) ((height - r9) / 2.0f), width, i20 / i18, null, true);
                        } else if (i20 > i21) {
                            bitmap = bitmap;
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (int) ((width - r8) / 2.0f), 0, i21 / i19, height, null, true);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
                        }
                        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        bitmap.recycle();
                        pairArr[i17] = new Pair<>(numValueOf, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        int i22 = 0;
                        if (c766170Tum3.e) {
                            c766170Tum3.e = false;
                            c766170Tum3.notifyDataSetChanged();
                        } else {
                            c766170Tum3.notifyItemChanged(i17);
                        }
                        if (atomicInteger2.get() == 0) {
                            CoverSelectorOperateUIComponent coverSelectorOperateUIComponent3 = coverSelectorOperateUIComponent2;
                            AbstractC767230TwU activeWindow = coverSelectorOperateUIComponent3.z0().FW0().getActiveWindow();
                            if (activeWindow != null && (surfaceViewLIZIZ2 = activeWindow.LIZIZ()) != null) {
                                parent = surfaceViewLIZIZ2.getParent();
                            } else {
                                parent = null;
                            }
                            if (parent instanceof FrameLayout) {
                                viewGroup = (ViewGroup) parent;
                            } else {
                                viewGroup = null;
                            }
                            int i23 = -1;
                            if (viewGroup != null) {
                                SurfaceView surfaceView = coverSelectorOperateUIComponent3.l;
                                Intrinsics.checkNotNull(surfaceView);
                                if (viewGroup.indexOfChild(surfaceView) == -1) {
                                    C762120ToF c762120ToF2 = coverSelectorOperateUIComponent3.p;
                                    if (c762120ToF2 != null) {
                                        i16 = c762120ToF2.LIZ;
                                        i23 = c762120ToF2.LIZIZ;
                                    } else {
                                        i16 = -1;
                                    }
                                    AbstractC767230TwU activeWindow2 = coverSelectorOperateUIComponent3.z0().FW0().getActiveWindow();
                                    if (activeWindow2 != null && (surfaceViewLIZIZ = activeWindow2.LIZIZ()) != null) {
                                        parent2 = surfaceViewLIZIZ.getParent();
                                    } else {
                                        parent2 = null;
                                    }
                                    if ((parent2 instanceof FrameLayout) && (viewGroup2 = (ViewGroup) parent2) != null) {
                                        SurfaceView surfaceView2 = coverSelectorOperateUIComponent3.l;
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i23);
                                        layoutParams.gravity = 17;
                                        viewGroup2.addView(surfaceView2, layoutParams);
                                    }
                                    SurfaceView surfaceView3 = coverSelectorOperateUIComponent3.l;
                                    if (surfaceView3 != null) {
                                        C0U20.LIZJ(surfaceView3, false);
                                    }
                                }
                            }
                            CoverSelectorOperateUIComponent coverSelectorOperateUIComponent4 = coverSelectorOperateUIComponent2;
                            int i24 = i12;
                            int i25 = i13;
                            int i26 = i14;
                            String creationId = coverSelectorOperateUIComponent4.getCreationData().getEditContextModel().getCreationId();
                            String strJoinToString$default = "";
                            if (creationId == null) {
                                creationId = "";
                            }
                            long j3 = coverSelectorOperateUIComponent2.f13252m;
                            ArrayList arrayList3 = new ArrayList();
                            RecommendCoverBean recommendCoverBeanQueryRecommendResult2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().queryRecommendResult2(creationId);
                            if (recommendCoverBeanQueryRecommendResult2 != null && (coverList = recommendCoverBeanQueryRecommendResult2.getCoverList()) != null) {
                                Iterator<T> it = coverList.iterator();
                                while (it.hasNext()) {
                                    float timeStampMs = r12.getTimeStampMs() / j3;
                                    String thumbBitmapPath = ((RecommendCoverElementBean) it.next()).getThumbBitmapPath();
                                    if (thumbBitmapPath == null) {
                                        thumbBitmapPath = "";
                                    }
                                    arrayList3.add(new C766190Tuo(thumbBitmapPath, i25, i26, timeStampMs));
                                }
                            }
                            if (C1748690vUu.LIZIZ(arrayList3)) {
                                Lazy lazy = UtilsKt.LIZ;
                                int iDp2px = UnitUtils.dp2px(30);
                                arrayList2 = new ArrayList();
                                int size2 = arrayList3.size();
                                int i27 = 0;
                                while (i27 < size2) {
                                    C766190Tuo c766190Tuo = (C766190Tuo) arrayList3.get(i27);
                                    float f2 = i24;
                                    float f3 = c766190Tuo.LIZLLL * f2;
                                    ArrayList arrayList4 = new ArrayList();
                                    for (int i28 = 0; i28 < i27; i28++) {
                                        C766180Tun c766180Tun2 = (C766180Tun) arrayList2.get(i28);
                                        C766190Tuo c766190Tuo2 = (C766190Tuo) arrayList3.get(i28);
                                        float f4 = c766180Tun2.LIZIZ;
                                        float f5 = c766190Tuo2.LIZIZ + f4;
                                        float f6 = c766190Tuo.LIZIZ + f3;
                                        if (Math.max(f4, f3) < Math.min(f5, f6)) {
                                            arrayList4.add(Integer.valueOf(i28));
                                            float f7 = f6 - iDp2px;
                                            if (f7 < f5) {
                                                float f8 = f5 - f7;
                                                if (f6 + f8 <= f2) {
                                                    f3 += f8;
                                                } else {
                                                    float f9 = f3 - f8;
                                                    if (f9 >= 0.0f) {
                                                        f3 = f9;
                                                    } else {
                                                        float f10 = f2 - f6;
                                                        if (f10 > 0.0f) {
                                                            f3 += f10;
                                                        } else {
                                                            f3 -= f3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList2.add(new C766180Tun(c766190Tuo.LIZ, f3, f3 / f2, c766190Tuo.LIZLLL, arrayList4));
                                    i27++;
                                    i22 = 0;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("CoverSelectorUtils >>> calculateRecommendViewsPositions >>> *** find recommend frame, recommendArrangedResult = ");
                                sb3.append(arrayList2);
                                sb3.append(" ， recommendFrameList = ");
                                sb3.append(arrayList3);
                                C739860StR.LIZ(StringBuilderCache.release(sb3));
                            } else {
                                arrayList2 = null;
                            }
                            coverSelectorOperateUIComponent4.s = arrayList2;
                            if (C1748690vUu.LIZIZ(coverSelectorOperateUIComponent2.s)) {
                                CoverSelectorOperateUIComponent coverSelectorOperateUIComponent5 = coverSelectorOperateUIComponent2;
                                coverSelectorOperateUIComponent5.setState(new ALambdaS902S0100000_18(coverSelectorOperateUIComponent5, 518));
                                ArrayList arrayList5 = new ArrayList();
                                List<C766180Tun> list = coverSelectorOperateUIComponent2.s;
                                if (list != null) {
                                    Iterator<T> it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (((C766180Tun) it2.next()).LJ.size() > 0) {
                                            i15 = 1;
                                        } else {
                                            i15 = 0;
                                        }
                                        arrayList5.add(Integer.valueOf(i15));
                                    }
                                }
                                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList5, null, "{", "}", i22, null, null, 57, null);
                                List<C766180Tun> list2 = coverSelectorOperateUIComponent2.s;
                                if (list2 != null && !list2.isEmpty()) {
                                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    int i29 = 0;
                                    for (Object obj : list2) {
                                        int i30 = i29 + 1;
                                        if (i29 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        C766180Tun c766180Tun3 = (C766180Tun) obj;
                                        arrayList6.add(new Triple(Float.valueOf(c766180Tun3.LIZLLL), Integer.valueOf(i30), c766180Tun3));
                                        i29 = i30;
                                    }
                                    List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: X.02CH
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t2, T t3) {
                                            return ComparisonsKt__ComparisonsKt.compareValues((Float) ((Triple) t2).getFirst(), (Float) ((Triple) t3).getFirst());
                                        }
                                    });
                                    ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                                    int i31 = 0;
                                    for (Object obj2 : listSortedWith) {
                                        int i32 = i31 + 1;
                                        if (i31 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        arrayList7.add(TuplesKt.to(((Triple) obj2).getSecond(), Integer.valueOf(i32)));
                                        i31 = i32;
                                    }
                                    Map map = MapsKt__MapsKt.toMap(arrayList7);
                                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                    Iterator<T> it3 = list2.iterator();
                                    int i33 = 0;
                                    while (it3.hasNext()) {
                                        it3.next();
                                        int i34 = i33 + 1;
                                        if (i33 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        Integer num = (Integer) map.get(Integer.valueOf(i34));
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        arrayList8.add(Integer.valueOf(iIntValue));
                                        i33 = i34;
                                    }
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList8, null, "{", "}", 0, null, null, 57, null);
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("CoverSelectorOperateUIComponent triggerFrameExtract >>> recommendOverLap = ");
                                sb4.append(strJoinToString$default2);
                                sb4.append("  ,,, picLocations = ");
                                sb4.append(strJoinToString$default);
                                C739860StR.LIZ(StringBuilderCache.release(sb4));
                                NewCoverMob newCoverMobU0 = coverSelectorOperateUIComponent2.u0();
                                List<C766180Tun> list3 = coverSelectorOperateUIComponent2.s;
                                if (list3 != null) {
                                    size = list3.size();
                                } else {
                                    size = 0;
                                }
                                newCoverMobU0.LJJII(size, strJoinToString$default2, strJoinToString$default);
                            }
                            CoverSelectorOperateUIComponent coverSelectorOperateUIComponent6 = coverSelectorOperateUIComponent2;
                            List<C766180Tun> list4 = coverSelectorOperateUIComponent6.s;
                            if (list4 != null) {
                                c766180Tun = (C766180Tun) CollectionsKt___CollectionsKt.getOrNull(list4, 0);
                                z = true;
                            } else {
                                z = true;
                                c766180Tun = null;
                            }
                            coverSelectorOperateUIComponent6.B0(z, c766180Tun);
                        }
                        atomicInteger2.incrementAndGet();
                        return Unit.INSTANCE;
                    }
                });
                return 0;
            }
        });
    }
}

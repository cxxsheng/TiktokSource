package kotlin.jvm.internal;

import O.O;
import X.C0R93;
import X.C0TQ4;
import X.C1376270loE;
import X.C1376990lpO;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Region;
import android.util.Base64;
import android.util.Size;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.net.SplitResultDagNet;
import com.ss.android.ugc.aweme.aigc.net.SplitResultDagNet$analysisGreyBmp$1;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AigcTemplateServiceImpl;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes2.dex */
public class ALambdaS631S0200000_9 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS631S0200000_9(SplitResultDagNet splitResultDagNet, C1376990lpO c1376990lpO, int i) {
        super(3);
        this.$t = i;
        this.l1 = splitResultDagNet;
        this.l0 = c1376990lpO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS631S0200000_9(Context context, AwemeDraft awemeDraft, int i) {
        super(3);
        this.$t = i;
        this.l0 = context;
        this.l1 = awemeDraft;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS631S0200000_9 aLambdaS631S0200000_9, Object obj, Object obj2, Object obj3) {
        C0TQ4.LIZ.LIZIZ((Context) aLambdaS631S0200000_9.l0, (AwemeDraft) aLambdaS631S0200000_9.l1, new DraftLoadFrom(18, true), null, null);
        AigcTemplateServiceImpl.LIZIZ("showAigcAsyncTemplatePopView popTopNotice tailClickListener");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS631S0200000_9 aLambdaS631S0200000_9, Object obj, Object obj2, Object obj3) {
        final int i;
        final String taskTag = (String) obj;
        String binary = (String) obj2;
        final C0R93 nodeCallback = (C0R93) obj3;
        Intrinsics.checkNotNullParameter(taskTag, "taskTag");
        Intrinsics.checkNotNullParameter(binary, "binary");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        final SplitResultDagNet splitResultDagNet = (SplitResultDagNet) aLambdaS631S0200000_9.l1;
        final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((C1376990lpO) aLambdaS631S0200000_9.l0, 89);
        splitResultDagNet.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int i2 = 0;
        byte[] bArrDecode = Base64.decode(binary, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
        ArrayList arrayList = new ArrayList();
        final int i3 = 1;
        if (splitResultDagNet.LJ().LIZLLL.LIZIZ > 0) {
            i = splitResultDagNet.LJ().LIZLLL.LIZIZ;
        } else {
            i = 1;
        }
        if (splitResultDagNet.LJ().LIZLLL.LIZJ > 0) {
            i3 = splitResultDagNet.LJ().LIZLLL.LIZJ;
        }
        final int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth();
        final int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight();
        final int i4 = width / i;
        final int i5 = height / i3;
        final int i6 = 0;
        while (i6 < i) {
            while (i2 < i3) {
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0loJ
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Map<Integer, C1376270loE>> emitter) {
                        int width2;
                        int height2;
                        int i7;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        System.currentTimeMillis();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int i8 = i6;
                        int i9 = i4;
                        int i10 = i8 * i9;
                        int i11 = i2 * i5;
                        if (i8 == i - 1) {
                            width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth();
                        } else {
                            width2 = i10 + i9;
                        }
                        while (i10 < width2) {
                            if (i2 == i3 - 1) {
                                height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight();
                            } else {
                                height2 = i5 + i11;
                            }
                            int i12 = i11;
                            while (i12 < height2) {
                                int iRed = Color.red(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, i10, i12));
                                C1376270loE c1376270loE = (C1376270loE) linkedHashMap.get(Integer.valueOf(iRed));
                                if (c1376270loE == null) {
                                    c1376270loE = new C1376270loE(iRed);
                                    linkedHashMap.put(Integer.valueOf(iRed), c1376270loE);
                                }
                                int i13 = i12 + 1;
                                if (i13 < height2 && Color.red(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, i10, i13)) == iRed) {
                                    i7 = 2;
                                } else {
                                    i13 = i12;
                                    i7 = 1;
                                }
                                c1376270loE.LIZIZ.op(i10 - i7, i13 - i7, i10 + 1, i13 + i7, Region.Op.UNION);
                                c1376270loE.LIZJ++;
                                i12 = i13 + 1;
                            }
                            i10++;
                        }
                        emitter.onNext(linkedHashMap);
                        emitter.onComplete();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                arrayList.add(observableCreate.subscribeOn(Schedulers.newThread()));
                i2++;
            }
            i6++;
            i2 = 0;
        }
        Observable.zip(arrayList, new AFunctionS443S0100000_9((SplitResultDagNet$analysisGreyBmp$1) new Function1<Object[], List<Map<Integer, C1376270loE>>>() { // from class: com.ss.android.ugc.aweme.aigc.net.SplitResultDagNet$analysisGreyBmp$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<Map<Integer, C1376270loE>> invoke(Object[] objArr) {
                Object[] t2 = objArr;
                Intrinsics.checkNotNullParameter(t2, "t");
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList(t2.length);
                for (Object obj4 : t2) {
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Int, com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.ChildRegion>");
                    arrayList2.add(TypeIntrinsics.asMutableMap(obj4));
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
        }, 0)).observeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<List<Map<Integer, C1376270loE>>, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.net.SplitResultDagNet$analysisGreyBmp$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<Map<Integer, C1376270loE>> list) {
                List<Map<Integer, C1376270loE>> list2 = list;
                System.currentTimeMillis();
                HashMap map = new HashMap();
                Intrinsics.checkNotNull(list2);
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    for (Map.Entry entry : ((Map) it.next()).entrySet()) {
                        C1376270loE c1376270loE = (C1376270loE) map.get(entry.getKey());
                        if (c1376270loE == null) {
                            c1376270loE = new C1376270loE(((Number) entry.getKey()).intValue());
                            map.put(entry.getKey(), c1376270loE);
                        }
                        c1376270loE.LIZIZ.op(((C1376270loE) entry.getValue()).LIZIZ, Region.Op.UNION);
                        c1376270loE.LIZJ += ((C1376270loE) entry.getValue()).LIZJ;
                    }
                }
                for (Object obj4 : map.values()) {
                    Intrinsics.checkNotNullExpressionValue(obj4, "next(...)");
                    C1376270loE c1376270loE2 = (C1376270loE) obj4;
                    Path boundaryPath = c1376270loE2.LIZIZ.getBoundaryPath();
                    Intrinsics.checkNotNullExpressionValue(boundaryPath, "getBoundaryPath(...)");
                    c1376270loE2.LIZLLL = boundaryPath;
                    boundaryPath.close();
                }
                Collection collectionValues = map.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                List<C1376270loE> list3 = CollectionsKt___CollectionsKt.toList(collectionValues);
                if (list3.isEmpty()) {
                    aLambdaS893S0100000_9.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    C0R93 c0r93 = nodeCallback;
                    new StringBuilder();
                    c0r93.LIZJ(-10001, new Throwable(O.C(taskTag, " Failed, 识别结果为空")));
                } else {
                    splitResultDagNet.LJ().LJ = new Size(width, height);
                    splitResultDagNet.LJ().LJFF = list3;
                    aLambdaS893S0100000_9.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    nodeCallback.LIZIZ(null, false);
                }
                return Unit.INSTANCE;
            }
        }, 4), new AConsumerS97S0100000_9((Function1) new ALambdaS5S1200100_9((Function1) aLambdaS893S0100000_9, (Function1<? super Long, Unit>) jCurrentTimeMillis, (long) nodeCallback, (C0R93) taskTag, (String) 0), 4));
        return Unit.INSTANCE;
    }
}

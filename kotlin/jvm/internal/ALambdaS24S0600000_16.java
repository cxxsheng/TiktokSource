package kotlin.jvm.internal;

import X.C2252381Cz3;
import X.C695360R9f;
import X.C701330RWe;
import X.InterfaceC708740RkL;
import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImplV2;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.net.MvNetModule;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ALambdaS24S0600000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0600000_16 aLambdaS24S0600000_16, Object obj) {
        ImageView imageView;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ImageView imageView2 = ((RecordRatioImplV2) aLambdaS24S0600000_16.l5).h;
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmap);
            }
        } else if (((RecordRatioImplV2) aLambdaS24S0600000_16.l5).i && ((RatioSupport1TO1.LIZ() || C701330RWe.LJJJZ(((RecordRatioImplV2) aLambdaS24S0600000_16.l5).b) || C2252381Cz3.LIZIZ.LIZIZ().LJI()) && (imageView = ((RecordRatioImplV2) aLambdaS24S0600000_16.l5).h) != null)) {
            imageView.setImageDrawable(new ColorDrawable(-14540254));
        }
        RecordRatioImplV2 recordRatioImplV2 = (RecordRatioImplV2) aLambdaS24S0600000_16.l5;
        recordRatioImplV2.i = false;
        ImageView imageView3 = recordRatioImplV2.h;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ((RecordRatioImplV2) aLambdaS24S0600000_16.l5).LJIJJLI((RoundedCornerMaskView) aLambdaS24S0600000_16.l4, (C695360R9f) aLambdaS24S0600000_16.l0, (C695360R9f) aLambdaS24S0600000_16.l3, (Function1) aLambdaS24S0600000_16.l2, (Function1) aLambdaS24S0600000_16.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS24S0600000_16 r11, java.lang.Object r12) {
        /*
            r6 = r12
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "recommendStickerId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r11.l5
            com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader r0 = (com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader) r0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r0.g
            java.lang.Object r1 = r11.l4
            com.google.common.base.Stopwatch r1 = (com.google.common.base.Stopwatch) r1
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r1.elapsed(r0)
            java.lang.Object r1 = r11.l3
            java.util.List r1 = (java.util.List) r1
            r0 = 0
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L27
            java.lang.String r5 = ""
        L27:
            java.lang.Object r8 = r11.l0
            com.ss.android.ugc.effectmanager.common.task.ExceptionResult r8 = (com.ss.android.ugc.effectmanager.common.task.ExceptionResult) r8
            java.lang.String r9 = ""
            r7 = 0
            java.lang.Object r10 = r11.l3
            java.util.List r10 = (java.util.List) r10
            com.ss.android.ugc.aweme.sticker.preset.RecordPresetLoadMob.LIZ(r2, r3, r5, r6, r7, r8, r9, r10)
            java.lang.Object r3 = r11.l2
            kotlin.jvm.internal.Ref$IntRef r3 = (kotlin.jvm.internal.Ref.IntRef) r3
            java.lang.Object r2 = r11.l1
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L6a
            int r1 = r2.intValue()
            r0 = 2003(0x7d3, float:2.807E-42)
            if (r1 != r0) goto L5e
            r0 = 2131854860(0x7f11860c, float:1.9343407E38)
        L4a:
            r3.element = r0
            java.lang.Object r0 = r11.l5
            com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader r0 = (com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader) r0
            androidx.appcompat.app.AppCompatActivity r1 = r0.a
            java.lang.Object r0 = r11.l2
            kotlin.jvm.internal.Ref$IntRef r0 = (kotlin.jvm.internal.Ref.IntRef) r0
            int r0 = r0.element
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZIZ(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            int r1 = r2.intValue()
            r0 = 2006(0x7d6, float:2.811E-42)
            if (r1 != r0) goto L6a
            r0 = 2131854859(0x7f11860b, float:1.9343405E38)
            goto L4a
        L6a:
            r0 = 2131854858(0x7f11860a, float:1.9343403E38)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S0600000_16.invoke$1(kotlin.jvm.internal.ALambdaS24S0600000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0600000_16 aLambdaS24S0600000_16, Object obj) {
        String str;
        if (((Ref.IntRef) aLambdaS24S0600000_16.l1).element == 0) {
            ((InterfaceC708740RkL) aLambdaS24S0600000_16.l0).LIZ(((MvNetModule) aLambdaS24S0600000_16.l5).LJI);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MvNetModule mvNetModule = (MvNetModule) aLambdaS24S0600000_16.l5;
            long j = jCurrentTimeMillis - mvNetModule.LIZLLL;
            ArrayList<MvNetFileBean> arrayList = mvNetModule.LJI;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<MvNetFileBean> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getAlgorithm());
            }
            String string = arrayList2.toString();
            int size = ((MvNetModule) aLambdaS24S0600000_16.l5).LJ.size();
            MvCreateVideoData mvCreateVideoData = ((MvNetModule) aLambdaS24S0600000_16.l5).LJFF;
            if (mvCreateVideoData != null) {
                str = mvCreateVideoData.mvId;
            } else {
                str = null;
            }
            TemplateMonitor.LJIIJ(string, str, j, "", size, true, 0, "");
        } else {
            ((InterfaceC708740RkL) aLambdaS24S0600000_16.l0).LIZIZ(((MvNetModule) aLambdaS24S0600000_16.l5).LJI, (String) ((Ref.ObjectRef) aLambdaS24S0600000_16.l2).element, ((Ref.IntRef) aLambdaS24S0600000_16.l3).element, (Throwable) ((Ref.ObjectRef) aLambdaS24S0600000_16.l4).element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0600000_16(RecordPresetResourceLoader recordPresetResourceLoader, RecordPresetResourceLoader recordPresetResourceLoader2, Stopwatch stopwatch, List<String> list, ExceptionResult exceptionResult, Ref.IntRef intRef, Integer num) {
        super(1);
        this.$t = num;
        this.l5 = recordPresetResourceLoader;
        this.l4 = recordPresetResourceLoader2;
        this.l3 = stopwatch;
        this.l0 = list;
        this.l2 = exceptionResult;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0600000_16(RecordRatioImplV2 recordRatioImplV2, RecordRatioImplV2 recordRatioImplV22, RoundedCornerMaskView roundedCornerMaskView, C695360R9f c695360R9f, C695360R9f c695360R9f2, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l5 = recordRatioImplV2;
        this.l4 = recordRatioImplV22;
        this.l0 = roundedCornerMaskView;
        this.l3 = c695360R9f;
        this.l2 = c695360R9f2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0600000_16(Ref.IntRef intRef, Ref.IntRef intRef2, InterfaceC708740RkL interfaceC708740RkL, MvNetModule mvNetModule, Ref.ObjectRef<String> objectRef, Ref.IntRef intRef3, Ref.ObjectRef<Throwable> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l1 = intRef;
        this.l0 = intRef2;
        this.l5 = interfaceC708740RkL;
        this.l2 = mvNetModule;
        this.l3 = objectRef;
        this.l4 = intRef3;
    }
}

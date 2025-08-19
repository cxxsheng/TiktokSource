package kotlin.jvm.internal;

import X.C382510EsQ;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerMessageModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ALambdaS170S0400000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.im.core.model.IMError] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS170S0400000_8 aLambdaS170S0400000_8, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ?? r5 = (IMError) obj2;
        ((Ref.BooleanRef) aLambdaS170S0400000_8.l2).element = true;
        ((Ref.BooleanRef) aLambdaS170S0400000_8.l3).element = zBooleanValue;
        if (r5 != 0) {
            ((Ref.ObjectRef) aLambdaS170S0400000_8.l1).element = r5;
        }
        ((Function0) aLambdaS170S0400000_8.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.im.core.model.IMError] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS170S0400000_8 aLambdaS170S0400000_8, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ?? r5 = (IMError) obj2;
        ((Ref.BooleanRef) aLambdaS170S0400000_8.l0).element = true;
        ((Ref.BooleanRef) aLambdaS170S0400000_8.l1).element = zBooleanValue;
        if (r5 != 0) {
            ((Ref.ObjectRef) aLambdaS170S0400000_8.l3).element = r5;
        }
        ((Function0) aLambdaS170S0400000_8.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS170S0400000_8 aLambdaS170S0400000_8, Object obj, Object obj2) {
        ImageResizeState state = (ImageResizeState) obj;
        List<? extends VEFrame> frameList = (List) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        int i = C382510EsQ.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ((UploadPicStickerMessageModule) aLambdaS170S0400000_8.l2).Yk1().setValue(Boolean.FALSE);
                    if (!((List) aLambdaS170S0400000_8.l1).isEmpty()) {
                        IEffectController iEffectControllerN0 = ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).N0();
                        List list = (List) aLambdaS170S0400000_8.l1;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((MediaData) it.next()).LJIIIZ);
                        }
                        iEffectControllerN0.LJJJJLL(arrayList, null);
                    }
                } else {
                    AppCompatActivity appCompatActivity = ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).b;
                    CreativeStyleToastFactory.LIZJ(appCompatActivity, appCompatActivity.getString(R.string.__res_0x7f1100ca));
                    ((UploadPicStickerMessageModule) aLambdaS170S0400000_8.l2).Yk1().setValue(Boolean.FALSE);
                    if (!((List) aLambdaS170S0400000_8.l1).isEmpty()) {
                        IEffectController iEffectControllerN02 = ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).N0();
                        List list2 = (List) aLambdaS170S0400000_8.l1;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((MediaData) it2.next()).LJIIIZ);
                        }
                        iEffectControllerN02.LJJJJLL(arrayList2, null);
                    }
                }
            } else {
                ((UploadPicStickerMessageModule) aLambdaS170S0400000_8.l2).Yk1().setValue(Boolean.FALSE);
                if (((List) aLambdaS170S0400000_8.l0).size() == frameList.size()) {
                    if (!((List) aLambdaS170S0400000_8.l1).isEmpty()) {
                        IEffectController iEffectControllerN03 = ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).N0();
                        List list3 = (List) aLambdaS170S0400000_8.l1;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((MediaData) it3.next()).LJIIIZ);
                        }
                        iEffectControllerN03.LJJJJLL(arrayList3, null);
                    }
                    if (!((List) aLambdaS170S0400000_8.l0).isEmpty()) {
                        IEffectController iEffectControllerN04 = ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).N0();
                        List list4 = (List) aLambdaS170S0400000_8.l0;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        Iterator it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(((MediaData) it4.next()).LJIIIZ);
                        }
                        iEffectControllerN04.LJJJJLL(arrayList4, frameList);
                    }
                    ((RecordStickerLogicComponent) aLambdaS170S0400000_8.l3).b1 = ((List) aLambdaS170S0400000_8.l0).size();
                }
            }
        } else {
            ((UploadPicStickerMessageModule) aLambdaS170S0400000_8.l2).Yk1().setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS170S0400000_8(UploadPicStickerMessageModule uploadPicStickerMessageModule, UploadPicStickerMessageModule uploadPicStickerMessageModule2, List<MediaData> list, List<MediaData> list2, RecordStickerLogicComponent recordStickerLogicComponent) {
        super(2);
        this.$t = recordStickerLogicComponent;
        this.l2 = uploadPicStickerMessageModule;
        this.l0 = uploadPicStickerMessageModule2;
        this.l1 = list;
        this.l3 = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS170S0400000_8(kotlin.jvm.internal.Ref.BooleanRef r3, kotlin.jvm.internal.Ref.BooleanRef r4, kotlin.jvm.internal.Ref.BooleanRef r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.im.core.model.IMError> r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r1.l3 = r6
            r0 = 2
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l3 = r4
            r1.l0 = r5
            r1.l1 = r6
            r0 = 2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS170S0400000_8.<init>(kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.functions.Function0, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}

package kotlin.jvm.internal;

import X.C0T4R;
import X.C2233371CMq;
import X.C545340LKf;
import X.C545480LKt;
import X.C556170Lkq;
import X.C757940ThV;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public class AFLambdaS431S0000000_18 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(19);
    public final int $t;

    public static AFLambdaS431S0000000_18 get$arr$(int i) {
        AFLambdaS431S0000000_18 aFLambdaS431S0000000_18 = (AFLambdaS431S0000000_18) arr$.get(i);
        if (aFLambdaS431S0000000_18 != null) {
            return aFLambdaS431S0000000_18;
        }
        arr$.compareAndSet(i, null, new AFLambdaS431S0000000_18(i));
        return (AFLambdaS431S0000000_18) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS431S0000000_18(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        InfiniMomentEditBottomBarComponent.f13414m.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipCropDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipCropDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        INLEDecoration v = (INLEDecoration) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return Boolean.valueOf(v instanceof ClipCropDecoration);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        String style = (String) obj;
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(from, "from");
        return Boolean.valueOf(Intrinsics.areEqual(style, "PixelImageTemplateStrategy"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        contentEditor.LJIIIZ();
        contentEditor.removeStarAtlas();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        contentEditor.LJIIIZ();
        contentEditor.removeStarAtlas();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        contentEditor.LJIIIZ();
        contentEditor.removeStarAtlas();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        StickerItemModel o1 = (StickerItemModel) obj;
        StickerItemModel o2 = (StickerItemModel) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Integer.valueOf(o1.startTime - o2.startTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        C545340LKf p1 = (C545340LKf) obj;
        C545480LKt p2 = (C545480LKt) obj2;
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return new C757940ThV(p1, p2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        boolean z;
        String style = (String) obj;
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(style, "NoteStructUpdateStrategy") && Intrinsics.areEqual(from, "InfiniWindowPreviewComponent.updateRenderInfo.UnifyEditorCropPreviewComponent.doScale")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        boolean z;
        String style = (String) obj;
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(style, "NoteStructUpdateStrategy") && Intrinsics.areEqual(from, "MVPackComposer2NLEModel.buildNLE")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        boolean z;
        String style = (String) obj;
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(from, "from");
        if ((Intrinsics.areEqual(style, "NoteStructUpdateStrategy") || Intrinsics.areEqual(style, "WYSIWYGRenderInfoStrategy") || Intrinsics.areEqual(style, "CoverEditRenderInfoStrategy")) && Intrinsics.areEqual(from, "PixelTemplateApplyTask")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        boolean z;
        String style = (String) obj;
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(from, "from");
        if ((Intrinsics.areEqual(style, "NoteStructUpdateStrategy") || Intrinsics.areEqual(style, "WYSIWYGRenderInfoStrategy")) && Intrinsics.areEqual(from, "InfiniNoteStructRenderInfoUpdater.adapterCommonEditPageRenderInfo")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        C2233371CMq bind = (C2233371CMq) obj;
        View it = (View) obj2;
        Intrinsics.checkNotNullParameter(bind, "$this$bind");
        Intrinsics.checkNotNullParameter(it, "it");
        bind.LJ = new float[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        int index;
        int index2;
        Integer num;
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
        InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) obj2;
        Integer num2 = interactStickerStruct.imageIndex;
        if (num2 != null && (num = interactStickerStruct2.imageIndex) != null && !Intrinsics.areEqual(num2, num)) {
            Integer num3 = interactStickerStruct.imageIndex;
            Intrinsics.checkNotNull(num3);
            index = num3.intValue();
            Integer num4 = interactStickerStruct2.imageIndex;
            Intrinsics.checkNotNull(num4);
            index2 = num4.intValue();
        } else {
            index = interactStickerStruct.getIndex();
            index2 = interactStickerStruct2.getIndex();
        }
        return Integer.valueOf(index - index2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        C2233371CMq bind = (C2233371CMq) obj;
        View it = (View) obj2;
        Intrinsics.checkNotNullParameter(bind, "$this$bind");
        Intrinsics.checkNotNullParameter(it, "it");
        bind.LJ = new float[]{C556170Lkq.LIZ(15.0f), C556170Lkq.LIZ(15.0f)};
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS431S0000000_18 aFLambdaS431S0000000_18, Object obj, Object obj2) {
        Pair<String, C0T4R> pair;
        String str = (String) obj;
        C0T4R c0t4r = (C0T4R) obj2;
        Pair<String, C0T4R> pair2 = CreationGlobalConfig.LIZ;
        if (str != null && str.length() != 0 && c0t4r != null) {
            pair = new Pair<>(str, c0t4r);
        } else {
            pair = null;
        }
        CreationGlobalConfig.LIZ = pair;
        if (CreationGlobalConfig.LIZ != null) {
            Pair<String, C0T4R> pair3 = CreationGlobalConfig.LIZ;
            Intrinsics.checkNotNull(pair3);
            String first = pair3.getFirst();
            Pair<String, C0T4R> pair4 = CreationGlobalConfig.LIZ;
            Intrinsics.checkNotNull(pair4);
            ThreadExtensionKt.LIZIZ(new ALambdaS194S1100000_18(first, pair4.getSecond(), 2));
        }
        CreationGlobalConfig.LIZIZ.set(false);
        return Unit.INSTANCE;
    }
}

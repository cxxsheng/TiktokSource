package kotlin.jvm.internal;

import X.C0SZZ;
import X.C712410RqG;
import X.C739590St0;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.NonComposerFilterParams;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS7S0200001_17 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0200001_17 aLambdaS7S0200001_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        NonComposerFilterParams nonComposerFilterParams = new NonComposerFilterParams(NonComposerFilterParams.Type.COLOR_NO_COMPOSER);
        FilterBean filterBean = (FilterBean) aLambdaS7S0200001_17.l0;
        FilterBean filterBean2 = (FilterBean) aLambdaS7S0200001_17.l1;
        float f = aLambdaS7S0200001_17.f2;
        nonComposerFilterParams.LIZIZ = filterBean.getFilterFolder();
        nonComposerFilterParams.LJ = filterBean2.getFilterFolder();
        nonComposerFilterParams.LJI = f;
        filterBean.getResId();
        String str = nonComposerFilterParams.LIZIZ;
        if (str != null) {
            nonComposerFilterParams.LIZJ = editorPro.LJ().LIZ().LIZ(str);
        }
        String str2 = nonComposerFilterParams.LJ;
        if (str2 != null) {
            nonComposerFilterParams.LJFF = editorPro.LJ().LIZ().LIZ(str2);
        }
        editorPro.LJI().LJJIII(nonComposerFilterParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0200001_17 aLambdaS7S0200001_17, Object obj) {
        float fFloatValue;
        float fFloatValue2;
        Constraints constraints;
        Float height;
        Constraints constraints2;
        Float height2;
        Float width;
        float fFloatValue3;
        Float height3;
        Constraints constraints3;
        Align left;
        Constraints constraints4;
        Constraints constraints5;
        Float height4;
        Constraints constraints6;
        Float height5;
        Intrinsics.checkNotNull((C0SZZ) obj);
        float f = r15.LIZIZ / 1080.0f;
        float f2 = r15.LIZJ / 1920.0f;
        View viewFindViewById = DynamicLayoutExtKt.findViewById((DynamicLayout) aLambdaS7S0200001_17.l0, "originalUserPortrait");
        if (viewFindViewById == null && (viewFindViewById = DynamicLayoutExtKt.findViewById((DynamicLayout) aLambdaS7S0200001_17.l0, "atPrefix")) == null) {
            viewFindViewById = DynamicLayoutExtKt.findViewById((DynamicLayout) aLambdaS7S0200001_17.l0, "originalUserName");
        }
        View viewFindViewById2 = DynamicLayoutExtKt.findViewById((DynamicLayout) aLambdaS7S0200001_17.l0, "mainShareContent");
        View viewFindViewById3 = DynamicLayoutExtKt.findViewById((DynamicLayout) aLambdaS7S0200001_17.l0, "postscriptText");
        float fFloatValue4 = 0.0f;
        if (viewFindViewById3 != null && (constraints6 = viewFindViewById3.getConstraints()) != null && (height5 = constraints6.getHeight()) != null) {
            fFloatValue = height5.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (fFloatValue == 0.0f) {
            if (viewFindViewById2 != null && (constraints5 = viewFindViewById2.getConstraints()) != null && (height4 = constraints5.getHeight()) != null) {
                fFloatValue4 = height4.floatValue();
            }
        } else {
            if (viewFindViewById2 != null && (constraints2 = viewFindViewById2.getConstraints()) != null && (height2 = constraints2.getHeight()) != null) {
                fFloatValue2 = height2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            if (viewFindViewById3 != null && (constraints = viewFindViewById3.getConstraints()) != null && (height = constraints.getHeight()) != null) {
                fFloatValue4 = height.floatValue();
            }
            fFloatValue4 += fFloatValue2;
        }
        Float offset = null;
        if (viewFindViewById2 != null && (constraints4 = viewFindViewById2.getConstraints()) != null) {
            width = constraints4.getWidth();
        } else {
            width = null;
        }
        Intrinsics.checkNotNull(width);
        float fFloatValue5 = 0.5f - ((width.floatValue() * aLambdaS7S0200001_17.f2) / 2.0f);
        if (viewFindViewById != null && (constraints3 = viewFindViewById.getConstraints()) != null && (left = constraints3.getLeft()) != null) {
            offset = left.getOffset();
        }
        Intrinsics.checkNotNull(offset);
        float fFloatValue6 = offset.floatValue();
        float f3 = aLambdaS7S0200001_17.f2;
        float f4 = fFloatValue5 + (fFloatValue6 * f3);
        float f5 = ((fFloatValue4 * f3) / 2.0f) + 0.5f;
        Constraints constraints7 = viewFindViewById.getConstraints();
        if (constraints7 != null && (height3 = constraints7.getHeight()) != null) {
            fFloatValue3 = height3.floatValue();
        } else {
            fFloatValue3 = 0.04377f;
        }
        float f6 = aLambdaS7S0200001_17.f2;
        float f7 = (f5 - (fFloatValue3 * f6)) - (f6 * 0.0193f);
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS7S0200001_17.l1;
        if (interactStickerStruct != null) {
            NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
            normalTrackTimeStamp.setX(f4);
            normalTrackTimeStamp.setY(f7);
            normalTrackTimeStamp.setWidth(f);
            normalTrackTimeStamp.setHeight(f2);
            normalTrackTimeStamp.setScale(Float.valueOf(1.0f));
            normalTrackTimeStamp.setGlobalWidth(1080.0f);
            normalTrackTimeStamp.setGlobalHeight(1920.0f);
            normalTrackTimeStamp.setGlobalX(normalTrackTimeStamp.getX());
            normalTrackTimeStamp.setGlobalY(normalTrackTimeStamp.getY());
            normalTrackTimeStamp.setGlobalW(normalTrackTimeStamp.getWidth());
            normalTrackTimeStamp.setGlobalH(normalTrackTimeStamp.getHeight());
            C739590St0.LIZLLL(interactStickerStruct, CollectionsKt__CollectionsKt.arrayListOf(normalTrackTimeStamp));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0200001_17(DynamicLayout dynamicLayout, float f, InteractStickerStruct interactStickerStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = dynamicLayout;
        this.f2 = f;
        this.l1 = interactStickerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0200001_17(FilterBean filterBean, FilterBean filterBean2, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = filterBean;
        this.l1 = filterBean2;
        this.f2 = f;
    }
}

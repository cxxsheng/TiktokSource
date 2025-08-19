package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C712320Rq7;
import X.C712880Rr1;
import X.C713020RrF;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.IsolateTrackAdjustmentRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.IsolateTrackAdjustmentUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.IsolateTrackAdjustmentVisibleOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.SwitchTrackAdjustmentUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.aienhance.UpdateAiEnhanceOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.HDREnhanceOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public class NLEFilterTypeEffectsEditorImpl implements INLEFilterTypeEffectsEditor {
    public Function1<? super BaseOperation, Unit> LIZ;
    public FilterParams LIZIZ;
    public final List<FilterParams> LIZJ = new ArrayList();
    public boolean LIZLLL = true;
    public FilterParams LJ = new FilterParams(FilterParams.Type.BEAUTY);
    public FilterParams LJFF = new FilterParams(FilterParams.Type.COLOR_ADJUST);

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final FilterParams LJJJJZI() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final List<FilterParams> LJLJI() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final FilterParams getColorFilter() {
        return this.LIZIZ;
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LJIIIIZZ() {
        FilterParams filterParams = this.LJ;
        if (filterParams != null) {
            if (LLJILJILJ()) {
                if (filterParams.LJ == FilterParams.EnableType.ENABLE) {
                    filterParams.LIZ(FilterParams.EnableType.DISABLE_BEAUTY);
                    LLFII(filterParams);
                }
            } else if (filterParams.LJ == FilterParams.EnableType.DISABLE_BEAUTY) {
                filterParams.LIZ(FilterParams.EnableType.ENABLE);
                LLFII(filterParams);
            }
        }
        LLJILJIL().invoke(new FilterUpdateOperation(this.LJ));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LLIIL() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            LLJILJIL().invoke(new IsolateTrackAdjustmentRemoveOperation((FilterParams) it.next()));
        }
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LLILLIZIL() {
        FilterParams filterParams = this.LJFF;
        if (filterParams != null) {
            if (LLJILJILJ()) {
                if (filterParams.LJ == FilterParams.EnableType.ENABLE) {
                    filterParams.LIZ(FilterParams.EnableType.DISABLE_BEAUTY);
                    LLFII(filterParams);
                }
            } else if (filterParams.LJ == FilterParams.EnableType.DISABLE_BEAUTY) {
                filterParams.LIZ(FilterParams.EnableType.ENABLE);
                LLFII(filterParams);
            }
        }
        LLJILJIL().invoke(new FilterUpdateOperation(this.LJFF));
    }

    public final boolean LLJILJILJ() {
        Iterator<Map.Entry<String, C712320Rq7>> it = this.LJ.LJFF.entrySet().iterator();
        while (it.hasNext()) {
            for (String str : it.next().getValue().LIZIZ.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                if (str2.length() > 0) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "filter", false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LJL(FilterParams.AdjustmentTrackType toTrackType) {
        Intrinsics.checkNotNullParameter(toTrackType, "toTrackType");
        LLJILJIL().invoke(new SwitchTrackAdjustmentUpdateOperation(toTrackType));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LJZL(C713020RrF hdrParams) {
        Intrinsics.checkNotNullParameter(hdrParams, "hdrParams");
        LLJILJIL().invoke(new HDREnhanceOperation(hdrParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LLJI(boolean z) {
        if (z == this.LIZLLL) {
            return;
        }
        this.LIZLLL = z;
        LLJILJIL().invoke(new IsolateTrackAdjustmentVisibleOperation(z));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LLFII(FilterParams filterParams) {
        if (filterParams == null) {
            FilterParams filterParams2 = this.LIZIZ;
            if (filterParams2 != null) {
                LLJILJIL().invoke(new FilterRemoveOperation(filterParams2));
                this.LIZIZ = null;
                return;
            }
            return;
        }
        LLJILJIL().invoke(new FilterUpdateOperation(filterParams));
        this.LIZIZ = filterParams;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LLILL(FilterParams filterParams) {
        String str;
        if (filterParams == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.LIZJ;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C712880Rr1 c712880Rr1 = ((FilterParams) it.next()).LIZIZ;
            String str2 = null;
            if (c712880Rr1 != null) {
                str = c712880Rr1.LIZ;
            } else {
                str = null;
            }
            C712880Rr1 c712880Rr12 = filterParams.LIZIZ;
            if (c712880Rr12 != null) {
                str2 = c712880Rr12.LIZ;
            }
            if (Intrinsics.areEqual(str, str2)) {
                if (i < 0 || i > arrayList.size()) {
                    break;
                } else {
                    ((ArrayList) this.LIZJ).set(i, filterParams);
                }
            } else {
                i++;
            }
        }
        ((ArrayList) this.LIZJ).add(filterParams);
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        LLJILJIL().invoke(new IsolateTrackAdjustmentUpdateOperation(filterParams));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.nle.editor_jni.NLEModel r26) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.NLEFilterTypeEffectsEditorImpl.LJFF(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor
    public final void LJJ(String resId, String resFile, String originPath, float f, String featureTag) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resFile, "resFile");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        LLJILJIL().invoke(new UpdateAiEnhanceOperation(resId, resFile, originPath, f, featureTag));
    }
}

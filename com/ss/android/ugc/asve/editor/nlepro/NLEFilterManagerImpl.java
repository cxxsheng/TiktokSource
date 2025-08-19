package com.ss.android.ugc.asve.editor.nlepro;

import X.AbstractC712450RqK;
import X.C712290Rq4;
import X.C712990RrC;
import X.InterfaceC712350RqA;
import X.InterfaceC712370RqC;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterUpdateOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.HDREnhanceOperation;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class NLEFilterManagerImpl implements InterfaceC712350RqA {
    public final INLEMediaSession LIZ;
    public final Function1<AbstractC712450RqK, Unit> LIZIZ;
    public FilterParams LIZJ;
    public FilterParams LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC712350RqA
    public final FilterParams LJJIIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC712350RqA
    public final FilterParams getColorFilter() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC712350RqA
    public final InterfaceC712370RqC LIZ() {
        return (InterfaceC712370RqC) this.LJ.getValue();
    }

    @Override // X.InterfaceC712350RqA
    public final void LJIIIIZZ() {
        boolean z;
        FilterParams filterParams = this.LIZJ;
        if (filterParams != null) {
            Iterator<Map.Entry<String, C712290Rq4>> it = this.LIZLLL.LIZLLL.entrySet().iterator();
            loop0: while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                for (String str : it.next().getValue().LIZIZ.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                    String str2 = str;
                    if (str2.length() > 0) {
                        String lowerCase = str2.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "filter", false, 2, (Object) null)) {
                            z = true;
                            break loop0;
                        }
                    }
                }
            }
            if (z) {
                if (filterParams.LIZJ == FilterParams.EnableType.ENABLE) {
                    FilterParams.EnableType enableType = FilterParams.EnableType.DISABLE_BEAUTY;
                    Intrinsics.checkNotNullParameter(enableType, "<set-?>");
                    filterParams.LIZJ = enableType;
                    LJJIJIIJI(filterParams);
                }
            } else if (filterParams.LIZJ == FilterParams.EnableType.DISABLE_BEAUTY) {
                FilterParams.EnableType enableType2 = FilterParams.EnableType.ENABLE;
                Intrinsics.checkNotNullParameter(enableType2, "<set-?>");
                filterParams.LIZJ = enableType2;
                LJJIJIIJI(filterParams);
            }
        }
        this.LIZIZ.invoke(new FilterUpdateOperation(this.LIZLLL));
    }

    @Override // X.InterfaceC712350RqA
    public final void LJIILIIL(C712990RrC hdrParams) {
        Intrinsics.checkNotNullParameter(hdrParams, "hdrParams");
        this.LIZIZ.invoke(new HDREnhanceOperation(hdrParams));
    }

    @Override // X.InterfaceC712350RqA
    public final void LJJJLZIJ(FilterParams multiSegmentParams) {
        Intrinsics.checkNotNullParameter(multiSegmentParams, "multiSegmentParams");
        this.LIZIZ.invoke(new FilterUpdateOperation(multiSegmentParams));
    }

    @Override // X.InterfaceC712350RqA
    public final void LJJIJIIJI(FilterParams filterParams) {
        if (filterParams == null) {
            final FilterParams filterParams2 = this.LIZJ;
            if (filterParams2 != null) {
                this.LIZIZ.invoke(new AbstractC712450RqK(filterParams2) { // from class: X.0Rq5
                    public final FilterParams LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(filterParams2, "params");
                        this.LIZIZ = filterParams2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" 0.init ");
                        sb.append(filterParams2);
                        LJFF(StringBuilderCache.release(sb));
                    }

                    @Override // X.AbstractC712450RqK
                    public final void LIZJ(NLEEditor nleEditor) {
                        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
                        NLETrack nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("FilterTrackType", this.LIZIZ.LIZ.name());
                        if (nLETrackLJJJJI != null) {
                            nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
                        }
                    }
                });
                this.LIZJ = null;
                return;
            }
            return;
        }
        this.LIZIZ.invoke(new FilterUpdateOperation(filterParams));
        this.LIZJ = filterParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015e  */
    @Override // X.InterfaceC710030RmQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(com.bytedance.ies.nle.editor_jni.NLEEditor r14) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.editor.nlepro.NLEFilterManagerImpl.LJJJLL(com.bytedance.ies.nle.editor_jni.NLEEditor):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NLEFilterManagerImpl(INLEMediaSession nleSession, Function1<? super AbstractC712450RqK, Unit> handleOperation) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(handleOperation, "handleOperation");
        this.LIZ = nleSession;
        this.LIZIZ = handleOperation;
        this.LIZLLL = new FilterParams(FilterParams.Type.BEAUTY);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 12));
    }
}

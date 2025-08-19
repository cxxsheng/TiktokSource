package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import X.C0GHI;
import X.C0TXW;
import X.C1114420ezt;
import X.C1114520f03;
import X.C1114540f05;
import X.C1G59;
import X.C756300Ter;
import X.C756310Tes;
import X.InterfaceC756320Tet;
import X.InterfaceC756350Tew;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLE_COMPILE_TYPE;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.helper.InfiniCompilerDataCollectUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class InfiniBaseNLECompiler implements C0TXW {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<InfiniPackData> LIZJ;
    public final String LIZLLL;
    public final C756310Tes LJ;
    public final NLEMediaSessionPublic LJFF;
    public Throwable LJI;
    public final ArrayList<InterfaceC756350Tew> LJII;
    public final ArrayList<InterfaceC756320Tet> LJIIIIZZ;
    public Function1<? super NLEVideoEncodeSettings, Unit> LJIIIZ;
    public boolean LJIIJ;
    public final boolean LJIIJJI;

    public void LJFF(C756310Tes nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
    }

    public void LJI(C756310Tes nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
    }

    public abstract NLEVideoEncodeSettings LJIIIZ(String str);

    public final void LJII() {
        ((C1114520f03) this.LJFF.LJI()).LJZL(Boolean.TRUE);
    }

    public final NLEModel LJIIJ() {
        NLEModel nLEModelLJIIIZ = LJIIIZ();
        if (nLEModelLJIIIZ == null) {
            return new NLEModel();
        }
        return nLEModelLJIIIZ;
    }

    @Override // X.C0TXW
    public final void destroy() {
        ((NLEPlayerPublic) this.LJFF.LJIIIIZZ()).destroy();
    }

    @Override // X.C0TXW
    public final void LIZIZ(InterfaceC756320Tet modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.LJIIIIZZ.add(modifier);
    }

    public final void LJ(InterfaceC756350Tew modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.LJII.add(modifier);
    }

    public final void LJIIL(int i) {
        ((C1114540f05) this.LJFF.LJFF()).LJIJJLI(i);
    }

    public final void LIZLLL(INLEListenerCommon listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((NLEPlayerPublic) this.LJFF.LJIIIIZZ()).P0(listener);
    }

    public final void LJIIJJI(INLEListenerCommon listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((NLEPlayerPublic) this.LJFF.LJIIIIZZ()).LLFII(listener);
    }

    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((C1114520f03) this.LJFF.LJI()).LJZI(key, value);
    }

    public NLEVideoEncodeSettings LJIIIIZZ(InfiniPackData pack, boolean z) {
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (ToolsCompileImageHeifEnable.LIZ() && z) {
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_HEIF);
            LJIILIIL(builder, pack, AFLambdaS375S0000000_18.get$arr$(339));
            builder.setResizeMode(2);
            builder.setQP(((Number) ToolsCompileImageHeifConfig.LIZLLL.getValue()).intValue());
            vEVideoEncodeSettingsBuild = builder.build();
        } else {
            VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(2);
            builder2.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_JPEG);
            LJIILIIL(builder2, pack, AFLambdaS375S0000000_18.get$arr$(340));
            builder2.setResizeMode(2);
            vEVideoEncodeSettingsBuild = builder2.build();
            vEVideoEncodeSettingsBuild.setImageCompileQuality(100.0f);
        }
        C756300Ter c756300Ter = C756300Ter.LIZIZ;
        Intrinsics.checkNotNull(vEVideoEncodeSettingsBuild);
        return c756300Ter.LIZ(vEVideoEncodeSettingsBuild);
    }

    @Override // X.C0TXW
    public void LIZ(String outPutPath, INLEListenerCompile iNLEListenerCompile) {
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        LJFF(this.LJ);
        LJI(this.LJ);
        NLEVideoEncodeSettings nLEVideoEncodeSettingsLJIIIZ = LJIIIZ(outPutPath);
        if (nLEVideoEncodeSettingsLJIIIZ.LIZLLL() != NLE_COMPILE_TYPE.COMPILE_TYPE_MP4 && nLEVideoEncodeSettingsLJIIIZ.LIZLLL() != NLE_COMPILE_TYPE.COMPILE_TYPE_WAV) {
            InfiniCompilerDataCollectUtils.LIZ.LIZJ(this.LIZ, this.LIZIZ);
        } else {
            InfiniCompilerDataCollectUtils.LIZ.LIZLLL(this.LIZ, this.LIZIZ);
        }
        Iterator<InterfaceC756350Tew> it = this.LJII.iterator();
        while (it.hasNext()) {
            InterfaceC756350Tew next = it.next();
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("modifySettings from ");
            sb.append(next.LIZ());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            next.LIZIZ(nLEVideoEncodeSettingsLJIIIZ);
        }
        Iterator<InterfaceC756320Tet> it2 = this.LJIIIIZZ.iterator();
        while (it2.hasNext()) {
            InterfaceC756320Tet next2 = it2.next();
            if (next2.LIZIZ()) {
                C0GHI c0ghi2 = C0GHI.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("modifyNLEModel from ");
                sb2.append(next2.LIZ());
                C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb2));
                next2.LIZJ(this.LJ);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.LIZLLL);
        NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_ADD);
        C0GHI c0ghi3 = C0GHI.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("stage:[ve.compile] width:");
        sb3.append(nLEVideoEncodeSettingsLJIIIZ.LJJIJIL());
        sb3.append(" height:");
        sb3.append(nLEVideoEncodeSettingsLJIIIZ.LJJIJL());
        sb3.append(" rotation:");
        sb3.append(nLEVideoEncodeSettingsLJIIIZ.LJJIJLIJ());
        C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb3));
        Function1<? super NLEVideoEncodeSettings, Unit> function1 = this.LJIIIZ;
        if (function1 != null) {
            function1.invoke(nLEVideoEncodeSettingsLJIIIZ);
        }
        ((C1114420ezt) this.LJFF.LJIIJ()).LJJLIIIJLJLI(outPutPath, nLEVideoEncodeSettingsLJIIIZ, iNLEListenerCompile);
        if (this.LJIIJ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ve.compile outFilePath: ");
            sb4.append(outPutPath);
            sb4.append(", ve not generate file");
            C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ve.compile outFilePath: ");
        sb5.append(outPutPath);
        sb5.append(", ve generate file");
        C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb5));
    }

    public static void LJIILIIL(VEVideoEncodeSettings.Builder builder, InfiniPackData infiniPackData, Function1 function1) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(function1, "default");
        if (infiniPackData == null) {
            builder.setVideoRes(1080, 1920);
        } else if (InfiniPackDataReviewerExtKt.LJJIJIL(infiniPackData)) {
            builder.setVideoRes(infiniPackData.getSyntheticData().getCanvasWidthOnSurface(), infiniPackData.getSyntheticData().getCanvasHeightOnSurface());
        } else {
            Pair pair = (Pair) function1.invoke(infiniPackData);
            builder.setVideoRes(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
    }

    public /* synthetic */ InfiniBaseNLECompiler(String str, String str2, String str3, boolean z, List list, int i) {
        this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 32) != 0 ? null : list, (CreationData) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c6, code lost:
    
        kotlin.Result.m1866constructorimpl(kotlin.Unit.INSTANCE);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0179  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Tes, com.bytedance.ies.nle.editor_jni.NLEEditor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InfiniBaseNLECompiler(java.lang.String r12, java.lang.String r13, java.lang.String r14, boolean r15, java.util.List r16, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r17) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, java.util.List, com.ss.android.ugc.aweme.shortvideo.infini.CreationData):void");
    }
}

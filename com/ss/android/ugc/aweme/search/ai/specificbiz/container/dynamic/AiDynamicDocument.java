package com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic;

import X.C1211300hW9;
import X.C319010CVs;
import X.C891930Ys8;
import X.C893060Ytx;
import X.C893190YuA;
import X.C893280YuJ;
import X.C893390YuU;
import X.C893570Yum;
import X.C893660Yuv;
import X.InterfaceC889500YoD;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiDynamicDocument {
    public static final /* synthetic */ int LIZ = 0;

    public static DynamicDocument LIZ(C893280YuJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.LIZ;
        C893060Ytx c893060Ytx = new C893060Ytx() { // from class: X.0YyF
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
            public final Map<String, Object> LIZIZ(Context context, C893960YvP dynamicData) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                Map<String, Object> mapLIZIZ = super.LIZIZ(context, dynamicData);
                mapLIZIZ.put("container", "ai_search");
                return mapLIZIZ;
            }

            @Override // X.C893060Ytx, com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
            public final Object LJII(C893960YvP dynamicData, DynamicCardData dynamicCardData) {
                Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                Object objLIZIZ = C889670YoU.LIZIZ(dynamicData, "logData");
                if (objLIZIZ == null) {
                    return super.LJII(dynamicData, dynamicCardData);
                }
                return objLIZIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r7, X.C893960YvP r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "cardContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "dynamicData"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.dux.window.DuxWindowAdaptManager r1 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
                    android.content.Context r0 = r7.a
                    r1.getClass()
                    com.bytedance.dux.window.bean.AvailableWindowSize r0 = com.bytedance.dux.window.DuxWindowAdaptManager.LJII(r0)
                    float r5 = r0.getWidth()
                    com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r1 = X.C889660YoT.LIZ(r8)
                    boolean r0 = r1 instanceof X.InterfaceC1204960hLv
                    if (r0 != 0) goto L22
                    r1 = 0
                L22:
                    r4 = 0
                    if (r1 == 0) goto L68
                    boolean r0 = r1.isUseClientStyle()
                    r3 = 1
                    if (r0 != r3) goto L68
                L2c:
                    java.lang.String r0 = "render_ui_info"
                    java.lang.Object r2 = X.C889670YoU.LIZIZ(r8, r0)
                    com.ss.ugc.android.cachalot.core.model.UiInfo r2 = (com.ss.ugc.android.cachalot.core.model.UiInfo) r2
                    if (r2 == 0) goto L64
                    java.lang.Integer r0 = r2.LJIIIIZZ()
                    if (r0 == 0) goto L64
                    int r1 = r0.intValue()
                L40:
                    java.lang.Integer r0 = r2.LJII()
                    if (r0 == 0) goto L4a
                    int r4 = r0.intValue()
                L4a:
                    boolean r0 = com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils.LIZJ()
                    if (r0 == 0) goto L59
                    java.lang.Float r0 = java.lang.Float.valueOf(r5)
                    float r0 = com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils.LIZ(r0)
                    float r5 = r5 * r0
                L59:
                    if (r3 == 0) goto L5f
                    float r0 = (float) r1
                    float r5 = r5 - r0
                    float r0 = (float) r4
                    float r5 = r5 - r0
                L5f:
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r5)
                    return r0
                L64:
                    r1 = 0
                    if (r2 == 0) goto L4a
                    goto L40
                L68:
                    r3 = 0
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C895720YyF.LJFF(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):int");
            }

            /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
            @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r11, X.C893960YvP r12) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 423
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C895720YyF.LIZJ(com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext, X.0YvP):java.util.Map");
            }
        };
        InterfaceC889500YoD interfaceC889500YoD = data.LJFF;
        Fragment fragment = data.LIZLLL;
        C891930Ys8 c891930Ys8 = new C891930Ys8();
        C893570Yum c893570YumLIZ = C893660Yuv.LIZ("ai_chat", ThreadStrategyForRendering.ALL_ON_UI);
        c893570YumLIZ.LJIIIIZZ = true;
        c893570YumLIZ.LJIILIIL = true;
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            c893570YumLIZ.LJIJI = true;
        }
        C893390YuU c893390YuU = new C893390YuU(str, "ai_chat", null, AFLambdaS379S0000000_21.get$arr$(63), c893060Ytx, null, null, c893570YumLIZ, false, fragment, null, interfaceC889500YoD, null, false, c891930Ys8, new C319010CVs(null), false, null, 1996132);
        TabDynamicDocumentFactory.LJI(c893390YuU.LJFF);
        TabDynamicDocumentFactory.LJII(c893390YuU.LJFF);
        DynamicDocument dynamicDocument = new DynamicDocument(data.LJ, c893390YuU);
        TabDynamicDocumentFactory.LJ(dynamicDocument, data.LIZLLL);
        dynamicDocument.g = new C893190YuA(data.LJ, dynamicDocument);
        Set<String> set = dynamicDocument.c.LJFF;
        set.add("AiSupportAbility");
        set.add("AiStreamMessageAbility");
        set.add("AiVisionQuestionAbility");
        set.add("AiShareAbility");
        set.add("AiPerfMonitorAbility");
        set.remove("recommendWords");
        dynamicDocument.c.LJIILIIL = true;
        return dynamicDocument;
    }
}

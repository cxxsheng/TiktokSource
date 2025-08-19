package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose;

import X.C04G0;
import android.content.Context;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DiagnoseServiceImpl implements IDiagnoseService {
    public static volatile DiagnoseServiceImpl LIZ;

    public static DiagnoseServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DiagnoseServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DiagnoseServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService
    public final void setItemIds(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService
    public final void dismissDiagnosePanel() {
        DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
        DuxBasicPanel duxBasicPanel2 = CoverDiagnosePanel.LIZ;
        if (duxBasicPanel2 != null) {
            duxBasicPanel2.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService
    public final List<String> getItemIds() {
        String[] stringArray = C04G0.LIZ.getStringArray("diagnose_repo_items", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List<String> list = ArraysKt___ArraysKt.toList(stringArray);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.services.diagnose.IDiagnoseService
    public final void showDiagnosePanel(Context context, Aweme aweme, long j, boolean z, String enterFrom, long j2, String videoTagName, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(videoTagName, "videoTagName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
        CoverDiagnosePanel.LIZIZ(context, aweme, Long.valueOf(j), z, enterFrom, Long.valueOf(j2), videoTagName, null, true, callback, null, 1152);
    }
}

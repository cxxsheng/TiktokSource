package com.ss.android.ugc.aweme.services.diagnose;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public interface IDiagnoseService {
    void dismissDiagnosePanel();

    List<String> getItemIds();

    void setItemIds(List<String> list);

    void showDiagnosePanel(Context context, Aweme aweme, long j, boolean z, String str, long j2, String str2, Function0<Unit> function0);
}

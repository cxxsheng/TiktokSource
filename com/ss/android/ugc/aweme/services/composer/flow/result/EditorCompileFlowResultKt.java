package com.ss.android.ugc.aweme.services.composer.flow.result;

import android.content.Context;
import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EditorCompileFlowResultKt {
    public static final String getAbsPath(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (FileAdapterUtils.LJIJJLI(str)) {
            return BdFileUtils.convertUriToPath(context, Uri.parse(str));
        }
        return str;
    }

    public static final Pair<String, String> getCompileMediaPath(EditorCompileFlowResult editorCompileFlowResult, Context context) {
        String str;
        List<String> second;
        List<String> first;
        Intrinsics.checkNotNullParameter(editorCompileFlowResult, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
        String str2 = null;
        if (result != null && (first = result.getFirst()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) first);
        } else {
            str = null;
        }
        String absPath = getAbsPath(str, context);
        Pair<List<String>, List<String>> result2 = editorCompileFlowResult.getResult();
        if (result2 != null && (second = result2.getSecond()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) second);
        }
        return new Pair<>(absPath, getAbsPath(str2, context));
    }
}

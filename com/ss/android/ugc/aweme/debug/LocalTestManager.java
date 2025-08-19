package com.ss.android.ugc.aweme.debug;

import X.C972160bIR;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.debug.tag.base.LocalTestTag;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* loaded from: classes17.dex */
public final class LocalTestManager {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LocalTestManager();
    }

    @JvmStatic
    public static final boolean isDebug(Class<? extends LocalTestTag> tag, Class<? extends LocalTestTag>... tags) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return false;
    }

    @JvmStatic
    public static final boolean isLocalTest(Class<? extends LocalTestTag> tag, Class<? extends LocalTestTag>... tags) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (!TextUtils.equals(null, "local_test")) {
            return false;
        }
        if (tags.length == 0) {
            C972160bIR.LIZ.getClass();
            return C972160bIR.LIZIZ(tag);
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(tag);
        spreadBuilder.addSpread(tags);
        for (Class cls : (Class[]) spreadBuilder.toArray(new Class[spreadBuilder.size()])) {
            C972160bIR.LIZ.getClass();
            if (C972160bIR.LIZIZ(cls)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOpen(Class<? extends LocalTestTag> tag, Class<? extends LocalTestTag>... tags) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (!TextUtils.equals(null, "local_test")) {
            return false;
        }
        if (tags.length == 0) {
            C972160bIR.LIZ.getClass();
            return C972160bIR.LIZIZ(tag);
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(tag);
        spreadBuilder.addSpread(tags);
        for (Class cls : (Class[]) spreadBuilder.toArray(new Class[spreadBuilder.size()])) {
            C972160bIR.LIZ.getClass();
            if (C972160bIR.LIZIZ(cls)) {
                return true;
            }
        }
        return false;
    }
}

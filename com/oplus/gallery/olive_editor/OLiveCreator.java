package com.oplus.gallery.olive_editor;

import X.C1784750wR4;
import android.content.Context;
import com.oplus.gallery.olive_editor.creator.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public interface OLiveCreator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* renamed from: com.oplus.gallery.olive_editor.OLiveCreator$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static OLiveCreator create(Context context, String str) {
            return OLiveCreator.Companion.create(context, str);
        }
    }

    public static final class DefaultImpls {
    }

    int setVideoData(InputStream inputStream, String str, long j, String str2, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @JvmStatic
        public final OLiveCreator create(Context context, String filePath) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            ArrayList<String> arrayList = C1784750wR4.LIZ;
            Iterator<String> it = C1784750wR4.LIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.endsWith$default(filePath, it.next(), false, 2, null)) {
                    return new a(context, filePath);
                }
            }
            return null;
        }
    }
}

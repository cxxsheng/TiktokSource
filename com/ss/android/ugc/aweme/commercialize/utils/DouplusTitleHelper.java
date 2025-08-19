package com.ss.android.ugc.aweme.commercialize.utils;

import X.C01Z8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DouplusTextStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes.dex */
public final class DouplusTitleHelper {
    public static String LIZ(final int i) {
        String str;
        try {
            List<DouplusTextStruct> douplusEntryTitle = C01Z8.LIZIZ.LIZ.getDouplusEntryTitle();
            Intrinsics.checkNotNull(douplusEntryTitle);
            str = (String) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(CollectionsKt___CollectionsKt.asSequence(douplusEntryTitle)), new Function1<DouplusTextStruct, Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.DouplusTitleHelper$getTitle$found$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(DouplusTextStruct douplusTextStruct) {
                    DouplusTextStruct it = douplusTextStruct;
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean z = false;
                    try {
                        Integer type = it.getType();
                        int i2 = i;
                        if (type != null) {
                            if (type.intValue() == i2) {
                                z = true;
                            }
                        }
                    } catch (NullValueException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.DouplusTitleHelper$getTitle$found$1", "inv1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    }
                    return Boolean.valueOf(z);
                }
            }), (DouplusTitleHelper$getTitle$found$2) new Function1<DouplusTextStruct, String>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.DouplusTitleHelper$getTitle$found$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(DouplusTextStruct douplusTextStruct) {
                    DouplusTextStruct it = douplusTextStruct;
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        return it.getTitle();
                    } catch (NullValueException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.DouplusTitleHelper$getTitle$found$2", "inv1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        return null;
                    }
                }
            })));
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.dou44", "gtit", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
        }
        if (str == null) {
            return null;
        }
        return str;
    }
}

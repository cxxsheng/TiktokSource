package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("tag_relation_label_39384_reverse_scenes")
/* loaded from: classes.dex */
public final class TagRelationLabel39384ReverseScenes {

    @Group(isDefault = true, value = "线上对照")
    public static final String[] LIZ = {"common"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TagRelationLabel39384ReverseScenes$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagRelationLabel39384ReverseScenes$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            String[] strArr = TagRelationLabel39384ReverseScenes.LIZ;
            try {
                objCreateFailure = (String[]) ABManager.getInstance().getValueSafely(true, "tag_relation_label_39384_reverse_scenes", 31744, TagRelationLabel39384ReverseScenes.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.tag.ab.TagRelationLabel39384ReverseScenes$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String[] strArr2 = (String[]) objCreateFailure;
            if (strArr2 == null) {
                String[] strArr3 = TagRelationLabel39384ReverseScenes.LIZ;
                return TagRelationLabel39384ReverseScenes.LIZ;
            }
            return strArr2;
        }
    });
}

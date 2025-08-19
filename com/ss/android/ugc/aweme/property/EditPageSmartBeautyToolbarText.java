package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("smart_beauty_edit_toolbar_text")
/* loaded from: classes.dex */
public final class EditPageSmartBeautyToolbarText {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EditPageSmartBeautyToolbarText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.EditPageSmartBeautyToolbarText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "smart_beauty_edit_toolbar_text", 31744, "一键美化");
        }
    });
}

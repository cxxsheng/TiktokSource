package com.ss.android.ugc.aweme.contact.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("contact_guide_opt_img_url")
/* loaded from: classes.dex */
public final class ContactGuideOptImgUrl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<String>() { // from class: com.ss.android.ugc.aweme.contact.experiment.ContactGuideOptImgUrl$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "contact_guide_opt_img_url", 31744, "https://sf3-ttcdn-tos.pstatp.com/obj/douyin-familiar-activity/friends_contact_guide_img.png");
        }
    });
}

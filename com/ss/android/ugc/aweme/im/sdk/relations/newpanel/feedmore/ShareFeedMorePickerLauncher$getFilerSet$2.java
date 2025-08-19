package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore;

import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class ShareFeedMorePickerLauncher$getFilerSet$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public ShareFeedMorePickerLauncher$getFilerSet$2(Object obj) {
        super(1, obj, EnterRelationParams.GroupTypeFilter.class, "isCurrentTypeSupport", "isCurrentTypeSupport(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        return Boolean.valueOf(((EnterRelationParams.GroupTypeFilter) this.receiver).isCurrentTypeSupport(str));
    }
}

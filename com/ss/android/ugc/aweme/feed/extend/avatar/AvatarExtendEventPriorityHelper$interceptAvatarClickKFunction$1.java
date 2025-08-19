package com.ss.android.ugc.aweme.feed.extend.avatar;

import X.InterfaceC21603719Zw;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class AvatarExtendEventPriorityHelper$interceptAvatarClickKFunction$1 extends FunctionReferenceImpl implements Function5<InterfaceC21603719Zw, View, QContext, QModel, Aweme, Boolean> {
    public static final AvatarExtendEventPriorityHelper$interceptAvatarClickKFunction$1 INSTANCE = new AvatarExtendEventPriorityHelper$interceptAvatarClickKFunction$1();

    public AvatarExtendEventPriorityHelper$interceptAvatarClickKFunction$1() {
        super(5, InterfaceC21603719Zw.class, "interceptAvatarClick", "interceptAvatarClick(Landroid/view/View;Lcom/ss/android/ugc/aweme/kiwi/presenter/QContext;Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Boolean invoke(InterfaceC21603719Zw p0, View view, QContext qContext, QModel qModel, Aweme aweme) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.interceptAvatarClick(view, qContext, qModel, aweme));
    }
}

package com.ss.android.ugc.aweme.feed.extend.avatar;

import X.InterfaceC21603719Zw;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public /* synthetic */ class AvatarExtendEventPriorityHelper$interceptTurnProfileKFunction$1 extends FunctionReferenceImpl implements Function5<InterfaceC21603719Zw, QContext, QModel, Aweme, Integer, Boolean> {
    public static final AvatarExtendEventPriorityHelper$interceptTurnProfileKFunction$1 INSTANCE = new AvatarExtendEventPriorityHelper$interceptTurnProfileKFunction$1();

    public AvatarExtendEventPriorityHelper$interceptTurnProfileKFunction$1() {
        super(5, InterfaceC21603719Zw.class, "interceptTurnProfile", "interceptTurnProfile(Lcom/ss/android/ugc/aweme/kiwi/presenter/QContext;Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)Z", 0);
    }

    public final Boolean invoke(InterfaceC21603719Zw p0, QContext qContext, QModel qModel, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.interceptTurnProfile(qContext, qModel, aweme, i));
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC21603719Zw interfaceC21603719Zw, QContext qContext, QModel qModel, Aweme aweme, Integer num) {
        return invoke(interfaceC21603719Zw, qContext, qModel, aweme, num.intValue());
    }
}

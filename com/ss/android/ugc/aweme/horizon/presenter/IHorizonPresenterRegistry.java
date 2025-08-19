package com.ss.android.ugc.aweme.horizon.presenter;

import X.C786602vV;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public interface IHorizonPresenterRegistry {
    public static final C786602vV LIZ = C786602vV.LIZ;

    IHorizonViewPresenter createPresenter(CommonHorizonParams commonHorizonParams);

    String getId();

    boolean isEnable(CommonHorizonParams commonHorizonParams);

    public static final class DefaultImpls {
        public static String getId(IHorizonPresenterRegistry iHorizonPresenterRegistry) {
            String name = iHorizonPresenterRegistry.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
    }
}

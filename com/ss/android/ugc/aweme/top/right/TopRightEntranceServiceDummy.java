package com.ss.android.ugc.aweme.top.right;

import X.C20517915Ag;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TopRightEntranceServiceDummy implements ITopRightEntranceService {
    public static volatile TopRightEntranceServiceDummy LIZ;

    public static TopRightEntranceServiceDummy LIZIZ() {
        if (LIZ == null) {
            synchronized (TopRightEntranceServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new TopRightEntranceServiceDummy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final View getBtnEntranceInTopRight() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final Drawable getDefaultTopRightEntranceDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final Class<? extends C20517915Ag> getLuckyBagEntrance() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final String getTopRightEntranceUrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final void setEntranceBtnView(ImageView btnView) {
        Intrinsics.checkNotNullParameter(btnView, "btnView");
    }

    @Override // com.ss.android.ugc.aweme.top.right.ITopRightEntranceService
    public final BehaviorSubject<String> skyChangeSubject() {
        BehaviorSubject<String> behaviorSubjectCreateDefault = BehaviorSubject.createDefault("");
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        return behaviorSubjectCreateDefault;
    }

    public static ITopRightEntranceService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopRightEntranceService.class, false);
        if (serviceFromMap != null) {
            return (ITopRightEntranceService) serviceFromMap;
        }
        return LIZIZ();
    }
}

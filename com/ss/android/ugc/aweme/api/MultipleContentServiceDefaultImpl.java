package com.ss.android.ugc.aweme.api;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MultipleContentServiceDefaultImpl implements IMultipleContentService {
    public static volatile MultipleContentServiceDefaultImpl LIZ;

    public static MultipleContentServiceDefaultImpl LJ() {
        if (LIZ == null) {
            synchronized (MultipleContentServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new MultipleContentServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final void LIZ(Bundle param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final void LIZIZ(MainTabStripScrollView parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final DuxPopover showCollectionToast(View view, int i, int i2, String contentType, String contentId, boolean z, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final Fragment LIZJ() {
        return new Fragment();
    }

    public static IMultipleContentService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMultipleContentService.class, false);
        if (serviceFromMap != null) {
            return (IMultipleContentService) serviceFromMap;
        }
        return LJ();
    }
}

package com.ss.android.ugc.aweme.search.common.impl;

import X.C1223940hqX;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.album.ecomapi.EcomAlbumService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EcomAlbumServiceImpl implements EcomAlbumService {
    public static volatile EcomAlbumServiceImpl LIZ;

    public static EcomAlbumServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (EcomAlbumServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EcomAlbumServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.album.ecomapi.EcomAlbumService
    public final void LIZ(Activity albumActivity, int i, Intent data) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(albumActivity, "albumActivity");
        if (i == 45) {
            Activity previousActivity = ActivityStack.getPreviousActivity(albumActivity);
            if ((previousActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) previousActivity) != null) {
                C1223940hqX c1223940hqX = (C1223940hqX) ViewModelProviders.of(fragmentActivity).get(C1223940hqX.class);
                c1223940hqX.getClass();
                c1223940hqX.d.setValue(data);
            }
        }
    }
}

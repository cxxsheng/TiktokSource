package com.ss.android.ugc.aweme.profile.service;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public interface IAvatarService {
    View createAlbumShootEntranceView(Context context);

    boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0);
}

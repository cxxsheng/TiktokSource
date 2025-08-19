package com.ss.ugc.android.editor.components.album;

import X.C0SRA;
import X.C724440SNb;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.base.data.Media;
import com.ss.ugc.android.editor.components.base.api.AlbumPickType;
import com.ss.ugc.android.editor.components.base.api.IAlbumService;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DefaultAlbumService implements IAlbumService {
    @Override // com.ss.ugc.android.editor.components.base.api.IAlbumService
    public final List LIZ(FragmentActivity activity, Intent intent) {
        ArrayList parcelableArrayListExtra;
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("select_result")) == null || parcelableArrayListExtra.size() <= 0) {
            return null;
        }
        if (parcelableArrayListExtra.get(0) instanceof EditMedia) {
            return intent.getParcelableArrayListExtra("select_result");
        }
        ArrayList arrayList = new ArrayList();
        int size = parcelableArrayListExtra.size();
        for (int i = 0; i < size; i++) {
            Object obj = parcelableArrayListExtra.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.ugc.android.editor.base.data.Media");
            Media media = (Media) obj;
            String path = media.path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            if (media.mediaType == 3) {
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new EditMedia(path, z, null, null));
        }
        return arrayList;
    }

    @Override // com.ss.ugc.android.editor.components.base.api.IAlbumService
    public final void LIZIZ(FragmentActivity activity, int i, C724440SNb filterData) {
        String type;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        Intent intent = new Intent(activity, (Class<?>) PickerActivity.class);
        AlbumPickType albumPickType = filterData.LIZLLL;
        if (albumPickType == null) {
            type = null;
        } else {
            int i2 = C0SRA.LIZ[albumPickType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        type = PickType.SELECT.getType();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    type = PickType.REPLACE.getType();
                }
            } else {
                type = PickType.ADD.getType();
            }
        }
        if (type != null) {
            intent.putExtra("pick_type", type);
        }
        intent.putExtra("max_select_size", filterData.LIZ);
        intent.putExtra("max_select_count", filterData.LIZIZ);
        Long l = filterData.LIZJ;
        if (l != null) {
            intent.putExtra("min_video_time_threshold", l.longValue());
        }
        AlbumPickType albumPickType2 = filterData.LIZLLL;
        if (albumPickType2 != null) {
            intent.putExtra("pick_type", albumPickType2);
        }
        if (filterData.LJ) {
            intent.putExtra("select_mode", 103);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }
}

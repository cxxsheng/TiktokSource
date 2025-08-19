package com.ss.android.ugc.aweme.fastpublish.permission;

import X.C0TDB;
import X.C1FTD;
import X.C693740R2z;
import X.C747830TFa;
import X.C748930TJg;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SimpleStepsPermissionViewModel extends JediViewModel<SimpleStepsPermissionState> implements InterfaceC383470Ety {
    public final MutableLiveData<PermissionWrapper> a = new MutableLiveData<>();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SimpleStepsPermissionState(new C693740R2z(), new PermissionWrapper(0, null, 0, null, false, 0, null), false);
    }

    public final void Yk1(int i, int i2, VideoPublishEditModel editModel, List list) {
        List arrayList;
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        EditPermissionModel editPermissionModel = editModel.getEditPermissionModel();
        C747830TFa.LIZ(i);
        Intrinsics.checkNotNull(editPermissionModel);
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_SIMPLE_STEP_PERMISSION_SET;
        C748930TJg.LJIIJ(i, new C1FTD(awemePermissionModifierTag, C0TDB.LJIILIIL(editModel).LIZ, null), editPermissionModel);
        editPermissionModel.setAllowRecommend(i2);
        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, C0TDB.LJIILIIL(editModel).LIZ, null);
        if (list == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList = new ArrayList();
        }
        C748930TJg.LJII(c1ftd, editPermissionModel, arrayList);
        PermissionWrapper permissionWrapper = new PermissionWrapper(i, list, i2, null, false, 0, null);
        setState(new ALambdaS934S0100000_50(permissionWrapper, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.a.setValue(permissionWrapper);
    }
}

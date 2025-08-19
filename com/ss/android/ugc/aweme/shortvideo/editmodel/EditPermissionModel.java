package com.ss.android.ugc.aweme.shortvideo.editmodel;

import X.C1FTD;
import X.C745360T5n;
import X.C745370T5o;
import X.C748930TJg;
import X.C748940TJh;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditPermissionModel extends PermissionModel {
    public final int getAllowDownloadSetting() {
        return getItemDownload();
    }

    public final int getAllowRecommend() {
        return getVideoHideSearch();
    }

    public final int getCommentSetting() {
        return getItemComment();
    }

    public final int getDanType() {
        Integer itemDanmaku = getItemDanmaku();
        if (itemDanmaku != null) {
            return itemDanmaku.intValue();
        }
        return 0;
    }

    public final String getDuetType() {
        if (getItemDuet() == -1) {
            return null;
        }
        return String.valueOf(getItemDuet());
    }

    public final String getShareToDailyType() {
        String itemShare = getItemShare();
        if (itemShare == null) {
            itemShare = getDuetType();
        }
        setItemShare(itemShare);
        return getItemShare();
    }

    public EditPermissionModel() {
        super(0, 0, -1, 0, false, 0, new ArrayList(), null, null, false, 0, new ArrayList(), 0, null, null, new ArrayList());
    }

    public final EditPermissionModel copy() {
        EditPermissionModel editPermissionModel = new EditPermissionModel();
        setItemComment(editPermissionModel.getItemComment());
        setItemDownload(editPermissionModel.getItemDownload());
        setItemDuet(editPermissionModel.getItemDuet());
        setPrivateType(editPermissionModel.getPrivateType());
        setDontShare(editPermissionModel.getDontShare());
        setVideoHideSearch(editPermissionModel.getVideoHideSearch());
        setExcludeUserList(editPermissionModel.getExcludeUserList());
        setDownloadType(editPermissionModel.getDownloadType());
        setItemShare(editPermissionModel.getItemShare());
        setShouldHideInMyWorks(editPermissionModel.getShouldHideInMyWorks());
        setPartSee(editPermissionModel.getPartSee());
        setPartSeeUserList(editPermissionModel.getPartSeeUserList());
        setCommentPermissionStatus(editPermissionModel.getCommentPermissionStatus());
        setXgPrivateType(editPermissionModel.getXgPrivateType());
        setItemDanmaku(editPermissionModel.getItemDanmaku());
        return editPermissionModel;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getItemComment());
        sb.append(getItemDownload());
        sb.append(getItemDuet());
        sb.append(getPrivateType());
        sb.append(getDontShare());
        sb.append(getVideoHideSearch());
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(getExcludeUserList(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        String downloadType = getDownloadType();
        String str = "";
        if (downloadType == null) {
            downloadType = "";
        }
        sb.append(downloadType);
        String itemShare = getItemShare();
        if (itemShare != null) {
            str = itemShare;
        }
        sb.append(str);
        sb.append(getShouldHideInMyWorks());
        sb.append(getDanType());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setAllowDownloadSetting(int i) {
        setItemDownload(i);
    }

    public final void setAllowRecommend(int i) {
        setVideoHideSearch(i);
    }

    public final void setCommentSetting(int i) {
        setItemComment(i);
    }

    public final void setShareToDailyType(String str) {
        setItemShare(str);
    }

    public final void setDanType(int i) {
        setItemDanmaku(Integer.valueOf(i));
    }

    public final void setDuetType(String str) throws NumberFormatException {
        int i;
        if (str != null) {
            i = Integer.parseInt(str);
        } else {
            i = -1;
        }
        setItemDuet(i);
    }

    public final PermissionWrapper toPermissionWrapper(C745370T5o consumerInfo) {
        Intrinsics.checkNotNullParameter(consumerInfo, "consumerInfo");
        C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.TO_PERMISSION_WRAPPER, consumerInfo.LIZ);
        return new PermissionWrapper(C748930TJg.LJ(c745360T5n, this), C748930TJg.LIZIZ(c745360T5n, this), getAllowRecommend(), C748930TJg.LIZLLL(c745360T5n, this), false, 0, null);
    }

    public final void update(PermissionWrapper permissionWrapper, C1FTD trackInfo) {
        List arrayList;
        List arrayList2;
        List arrayList3;
        List listFilterNotNull;
        List listFilterNotNull2;
        List listFilterNotNull3;
        Intrinsics.checkNotNullParameter(permissionWrapper, "permissionWrapper");
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        setAllowRecommend(permissionWrapper.getAllowRecommend());
        int permission = permissionWrapper.getPermission();
        List<User> excludeUserList = permissionWrapper.getExcludeUserList();
        if (excludeUserList == null || (listFilterNotNull3 = CollectionsKt___CollectionsKt.filterNotNull(excludeUserList)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull3)) == null) {
            arrayList = new ArrayList();
        }
        List<User> partSeeUserList = permissionWrapper.getPartSeeUserList();
        if (partSeeUserList == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(partSeeUserList)) == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull2)) == null) {
            arrayList2 = new ArrayList();
        }
        List<String> dontShareUidList = permissionWrapper.getDontShareUidList();
        if (dontShareUidList == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(dontShareUidList)) == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList3 = new ArrayList();
        }
        C748940TJh.LIZIZ.LJIILJJIL(permission, trackInfo, this, arrayList, arrayList2, arrayList3);
        if (permissionWrapper.getXgPermission() == 102 || permissionWrapper.getXgPermission() == 140 || permissionWrapper.getXgPermission() == 145) {
            setXgPrivateType(Integer.valueOf(permissionWrapper.getXgPermission()));
        }
    }
}

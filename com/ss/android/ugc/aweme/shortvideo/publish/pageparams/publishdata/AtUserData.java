package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import X.C739410Ssi;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes11.dex */
public interface AtUserData extends Parcelable, Serializable {
    List<User> getNormalAtUsers();

    List<C739410Ssi> getStickerAtUsers();
}

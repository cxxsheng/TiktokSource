package com.bytedance.kmp.aweme;

import X.C367650EMu;
import X.C368100EOn;
import X.C368210EOy;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProfileInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, new ArrayListSerializer(C368100EOn.LIZ), new ArrayListSerializer(C368210EOy.LIZ), null};
    public final PersonalCenterStruct LIZ;
    public final ServiceCardInfo LIZIZ;
    public final List<PersonalTagStruct> LIZJ;
    public final List<OfflineInfoStructV2> LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<ProfileInfoStruct> serializer() {
            return C367650EMu.LIZ;
        }
    }

    public ProfileInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public ProfileInfoStruct(int i, PersonalCenterStruct personalCenterStruct, ServiceCardInfo serviceCardInfo, List list, List list2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367650EMu.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = personalCenterStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = serviceCardInfo;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
    }
}

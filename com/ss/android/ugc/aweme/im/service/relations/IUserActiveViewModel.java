package com.ss.android.ugc.aweme.im.service.relations;

import X.C09B3;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IUserActiveViewModel {
    void Dz0();

    void Fi1();

    void LLILZIL(boolean z);

    void QE(int i);

    HashSet<String> RG0(List<?> list, UserActiveFetchScene userActiveFetchScene);

    Pair<Boolean, String> SE(String str, int i, UserActiveFetchScene userActiveFetchScene);

    void ei1(int i);

    int getColorMode();

    void l80(List<?> list, UserActiveFetchScene userActiveFetchScene, int i);

    Integer oc0();

    void onDialogDismiss();

    void onFollowSuccess(FollowStatus followStatus);

    void r81(List<?> list, UserActiveFetchScene userActiveFetchScene, int i, Function1<? super List<Boolean>, Unit> function1);

    Integer rJ();

    C09B3<Integer> xu();
}

package com.ss.android.ugc.aweme.closefriends.relation.sk2;

import X.C382480EsN;
import X.InterfaceC19368610jJ;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface ICloseFriendsRelationService {
    boolean LIZ();

    int LIZJ();

    boolean LIZLLL();

    C382480EsN LJFF(String str);

    void LJII(int i, String str);

    long getOnboardingTimeStamp();

    boolean getTwoWayCloseFriendEnable();

    BaseComponent<ViewModel> m8();

    boolean n8();

    boolean needShowPublishObdBlockDialogV2();

    String o8(String str);

    void p8(Long l);

    String q8(String str);

    void r8(Function1 function1);

    void s8(String str, int i, int i2, String str2, String str3, Function1<? super CloseFriendsStatusResponse, Unit> function1, Function1<? super Throwable, Unit> function12, Map<String, String> map);

    DialogFragment showCloseFriendManageDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, boolean z, boolean z2, boolean z3, Function0<Unit> function0);

    DialogFragment showCloseFriendRelationDialogWithPublication(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0, Function0<Unit> function02);

    DialogFragment showRebuildRelationDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0);

    boolean t8();

    InterfaceC19368610jJ u8(String str);

    List<C382480EsN> v8();
}

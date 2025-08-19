package com.ss.android.ugc.aweme.im.group.api.temp;

import X.AbstractC1838200xpH;
import X.C097D;
import X.C0MS1;
import X.C1835810xlQ;
import X.C1839010xqa;
import X.C556930Lm4;
import X.InterfaceC1755020vf7;
import X.InterfaceC1836820xn3;
import X.InterfaceC1837500xo9;
import X.InterfaceC375380Egv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IGroupTempDependAbilityService {
    void LIZ();

    InterfaceC375380Egv LIZIZ();

    void LIZJ(TextView textView, IMContact iMContact, String str);

    void LIZLLL(Activity activity, EnterRelationParams enterRelationParams);

    InterfaceC1836820xn3 LJ(FragmentActivity fragmentActivity);

    List LJFF(String str, List list, boolean z);

    void LJI(TextView textView, IMContact iMContact, String str);

    boolean LJII(FragmentActivity fragmentActivity, Conversation conversation);

    void LJIIIIZZ(Context context, Long l, boolean z, Function1<? super C1835810xlQ, Unit> function1);

    void LJIIIZ(C556930Lm4 c556930Lm4);

    void LJIIJ(int i);

    InterfaceC1755020vf7 LJIIJJI(Object obj);

    void LJIIL(int i, String str);

    void LJIILIIL(FragmentActivity fragmentActivity, EnterRelationParams enterRelationParams);

    void LJIILJJIL(BaseBottomShareDialog baseBottomShareDialog, C1839010xqa c1839010xqa, Function0 function0);

    void LJIILL(String str, Function1<? super String, Unit> function1);

    void LJIILLIIL(CreateGroupParams createGroupParams, Function1<? super AbstractC1838200xpH, Unit> function1);

    InterfaceC1837500xo9 LJIIZILJ();

    Fragment LJIJ(int i, String str, boolean z);

    void LJIJI(Context context, Intent intent);

    void LJIJJ(String str, String str2);

    void LJIJJLI(FragmentActivity fragmentActivity, C1839010xqa c1839010xqa, PasswordDetail passwordDetail);

    boolean LJIL();

    void LJJ();

    int LJJI();

    void LJJIFFI(Activity activity, int i, String str);

    void LJJII(String str, String str2, Integer num, FragmentManager fragmentManager, boolean z, int i);

    BottomSheetDialogFragment LJJIII(Conversation conversation, String str);

    void LJJIIJ(Context context, String str);

    float getBigFontScale();

    Object getGroupActionCheck(Integer num, Integer num2, Integer num3, Continuation<? super C097D> continuation);

    Object getGroupPanelInfo(long j, String str, Boolean bool, Continuation<? super C0MS1> continuation);
}

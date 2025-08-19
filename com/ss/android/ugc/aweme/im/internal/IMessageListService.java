package com.ss.android.ugc.aweme.im.internal;

import X.C1727770uxA;
import X.C1836190xm2;
import X.InterfaceC1733960v79;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;

/* loaded from: classes29.dex */
public interface IMessageListService {
    boolean LIZ();

    void LIZIZ();

    String LIZJ(Integer num, IMUser iMUser);

    void LIZLLL(String str);

    void LJ(String str, int i, IRequestListener iRequestListener);

    String LJFF(Message message, BaseContent baseContent);

    void LJI();

    void LJII();

    boolean LJIIIIZZ();

    void LJIIIZ(boolean z);

    void LJIIJ(Long l, boolean z);

    void LJIIJJI(Long l);

    boolean LJIIL(Fragment fragment);

    C1836190xm2 LJIILIIL(LifecycleOwner lifecycleOwner, String str);

    boolean LJIILJJIL();

    void LJIILL(FragmentActivity fragmentActivity);

    boolean LJIILLIIL(Conversation conversation);

    boolean LJIIZILJ(Fragment fragment);

    void LJIJ(String str, boolean z);

    boolean LJIJI(Fragment fragment);

    void LJIJJ(String str, C1727770uxA c1727770uxA);

    void LJIJJLI(FragmentManager fragmentManager, Conversation conversation);

    void LJIL(EnterImSearchParams enterImSearchParams);

    boolean LJJ(Fragment fragment);

    String LJJI(String str, BaseContent baseContent, Message message);

    void LJJIFFI(Context context, Conversation conversation, HashMap<String, String> map);

    InterfaceC1733960v79 LJJII();

    void LJJIII(Context context);

    void LJJIIJ(String str, boolean z);

    String LJJIIJZLJL(Conversation conversation);

    void LJJIIZ();

    String LJJIIZI(Conversation conversation);

    void LJJIJ(String str, boolean z);

    boolean LJJIJIIJI();

    IMBaseSession LJJIJIIJIL(Conversation conversation, String str, boolean z);

    MessageReadStatusModel LJJIJIL(FragmentActivity fragmentActivity, String str);

    void LJJIJL(Context context);

    void LJJIJLIJ();

    NextLiveData<Integer> LJJIL(FragmentActivity fragmentActivity, Fragment fragment, boolean z);

    void forceRefresh();

    boolean isSupportImEnterpriseMode();
}

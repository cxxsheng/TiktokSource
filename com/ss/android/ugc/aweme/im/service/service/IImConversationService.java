package com.ss.android.ugc.aweme.im.service.service;

import X.C1835810xlQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl$checkInNotBotherbMode$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackage;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IImConversationService {
    String LIZ();

    DialogFragment LIZIZ(Activity activity);

    void LIZLLL(Context context, Function1<? super Boolean, Unit> function1);

    void LJ();

    boolean LJFF(Activity activity);

    boolean LJII(FragmentActivity fragmentActivity);

    void LJIIIIZZ(Context context, String str, IMUser iMUser, String str2, String str3, Function1 function1);

    EnterChatParamsV2 LJIIIZ(Uri uri);

    void LJIIL(AppCompatActivity appCompatActivity);

    long LJIILIIL(String str);

    boolean LJIILJJIL(Context context, String str, String str2, String str3, boolean z);

    void LJIILL(Context context, EnterChatParamsV2 enterChatParamsV2, Function1<? super C1835810xlQ, Unit> function1);

    boolean LJIILLIIL();

    void LJIIZILJ(int i);

    void LJIJ(Context context, String str, IMGameSharePackage iMGameSharePackage);

    void LJIJI(Context context, int i, String str, Map<String, String> map, Function0<Unit> function0);

    String LJIJJ(String str);

    String LJIJJLI(String str);

    @Deprecated(message = "")
    void LJJI(String str, String str2, Function1<? super C1835810xlQ, Unit> function1);

    HalfFastReplyInfo LJJII(List list, Long l, String str, boolean z);

    LifecycleOwner LJJIII(Activity activity);

    void LJJIIJ(String str, XrtcImProxyImpl$checkInNotBotherbMode$1 xrtcImProxyImpl$checkInNotBotherbMode$1);

    @Deprecated(message = "AdsCommands专用，其他业务请使用SmartRouter，方便快捷功能更全，维护有保障")
    boolean LJJIIJZLJL(long j, Activity activity, IMAdLog iMAdLog, String str, String str2, String str3, String str4);

    void LJJIIZ(FragmentActivity fragmentActivity, Intent intent);

    boolean canShowOnceViewForCamera(String str);

    void getIMContactListForFGShare(int i, Function1<? super List<? extends IMContact>, Unit> function1);
}
